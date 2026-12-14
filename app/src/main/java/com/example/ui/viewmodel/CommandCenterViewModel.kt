package com.example.ui.viewmodel

import android.graphics.Bitmap
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.model.ChapterNote
import com.example.data.model.ChapterProgress
import com.example.data.model.ClassLevel
import com.example.data.model.DailyTask
import com.example.data.model.MotivationalQuote
import com.example.data.model.MotivationalQuotes
import com.example.data.model.QuestionBankData
import com.example.data.model.QuizQuestion
import com.example.data.model.Subject
import com.example.data.model.SyllabusRepository
import com.example.data.model.TaskPriority
import com.example.data.model.TestAttempt
import com.example.data.model.TestLevel
import com.example.data.model.TestSubjectFilter
import com.example.data.model.UserProfile
import com.example.data.repository.GeminiAiRepository
import com.example.data.repository.JeeFirestoreRepository
import com.google.firebase.firestore.FirebaseFirestoreException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import java.util.Calendar
import java.util.TimeZone

private const val TAG = "CommandCenterVM"

sealed interface DataState<out T> {
    data object Loading : DataState<Nothing>
    data class Success<T>(val data: T) : DataState<T>
    data class Error(val message: String) : DataState<Nothing>
}

sealed interface AiUiState {
    data object Idle : AiUiState
    data object Loading : AiUiState
    data class Streaming(val text: String) : AiUiState
    data class Success(val text: String) : AiUiState
    data class Error(val message: String) : AiUiState
}

data class CountdownState(
    val daysToMains: Long = 400,
    val hours: Long = 0,
    val minutes: Long = 0,
    val seconds: Long = 0,
    val daysToAdvanced: Long = 520
)

data class ActiveTestSession(
    val level: TestLevel,
    val subjectFilter: TestSubjectFilter,
    val classLevel: ClassLevel,
    val questions: List<QuizQuestion>,
    val selectedAnswers: Map<Int, Int> = emptyMap(),
    val currentIndex: Int = 0,
    val startTimeMillis: Long = System.currentTimeMillis(),
    val isSubmitted: Boolean = false,
    val score: Int = 0,
    val maxScore: Int = 0,
    val correctCount: Int = 0,
    val wrongCount: Int = 0,
    val xpEarned: Int = 0
)

class CommandCenterViewModel(
    private val firestoreRepo: JeeFirestoreRepository,
    private val aiRepo: GeminiAiRepository,
    private val currentUserId: String
) : ViewModel() {

    val profileState: StateFlow<DataState<UserProfile?>> = firestoreRepo.observeProfile(currentUserId)
        .map<UserProfile?, DataState<UserProfile?>> { DataState.Success(it) }
        .catch { error ->
            val firestoreError = generateSequence(error) { it.cause }
                .filterIsInstance<FirebaseFirestoreException>()
                .firstOrNull()
            if (firestoreError == null && error is CancellationException) throw error
            val root = firestoreError ?: error
            Log.w(TAG, "Error observing profile", root)
            emit(DataState.Error(root.message ?: "Failed to load profile"))
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), DataState.Loading)

    val tasksState: StateFlow<DataState<List<DailyTask>>> = firestoreRepo.observeTasks(currentUserId)
        .map<List<DailyTask>, DataState<List<DailyTask>>> { DataState.Success(it) }
        .catch { error ->
            val firestoreError = generateSequence(error) { it.cause }
                .filterIsInstance<FirebaseFirestoreException>()
                .firstOrNull()
            if (firestoreError == null && error is CancellationException) throw error
            val root = firestoreError ?: error
            Log.w(TAG, "Error observing tasks", root)
            emit(DataState.Error(root.message ?: "Failed to load tasks"))
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), DataState.Loading)

    val testAttemptsState: StateFlow<DataState<List<TestAttempt>>> = firestoreRepo.observeTestAttempts(currentUserId)
        .map<List<TestAttempt>, DataState<List<TestAttempt>>> { DataState.Success(it) }
        .catch { error ->
            val firestoreError = generateSequence(error) { it.cause }
                .filterIsInstance<FirebaseFirestoreException>()
                .firstOrNull()
            if (firestoreError == null && error is CancellationException) throw error
            val root = firestoreError ?: error
            Log.w(TAG, "Error observing test attempts", root)
            emit(DataState.Error(root.message ?: "Failed to load test history"))
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), DataState.Loading)

    val chapterProgressState: StateFlow<DataState<Map<String, ChapterProgress>>> =
        firestoreRepo.observeChapterProgress(currentUserId)
            .map<Map<String, ChapterProgress>, DataState<Map<String, ChapterProgress>>> { DataState.Success(it) }
            .catch { error ->
                val firestoreError = generateSequence(error) { it.cause }
                    .filterIsInstance<FirebaseFirestoreException>()
                    .firstOrNull()
                if (firestoreError == null && error is CancellationException) throw error
                val root = firestoreError ?: error
                Log.w(TAG, "Error observing chapter progress", root)
                emit(DataState.Error(root.message ?: "Failed to load chapter progress"))
            }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), DataState.Loading)

    private val _countdown = MutableStateFlow(computeCountdown())
    val countdown: StateFlow<CountdownState> = _countdown.asStateFlow()

    private val _quoteIndex = MutableStateFlow(
        Calendar.getInstance().get(Calendar.DAY_OF_YEAR) % MotivationalQuotes.quotes.size
    )
    val currentQuote: StateFlow<MotivationalQuote> = _quoteIndex
        .map { MotivationalQuotes.quotes[it % MotivationalQuotes.quotes.size] }
        .stateIn(viewModelScope, SharingStarted.Eagerly, MotivationalQuotes.quotes.first())

    private val _bannerMessage = MutableStateFlow<String?>(null)
    val bannerMessage: StateFlow<String?> = _bannerMessage.asStateFlow()

    private val _aiDoubtState = MutableStateFlow<AiUiState>(AiUiState.Idle)
    val aiDoubtState: StateFlow<AiUiState> = _aiDoubtState.asStateFlow()

    private val _aiVisionState = MutableStateFlow<AiUiState>(AiUiState.Idle)
    val aiVisionState: StateFlow<AiUiState> = _aiVisionState.asStateFlow()

    private val _aiChapterState = MutableStateFlow<AiUiState>(AiUiState.Idle)
    val aiChapterState: StateFlow<AiUiState> = _aiChapterState.asStateFlow()

    private val _isGeneratingAiPlan = MutableStateFlow(false)
    val isGeneratingAiPlan: StateFlow<Boolean> = _isGeneratingAiPlan.asStateFlow()

    private val _isGeneratingAiTest = MutableStateFlow(false)
    val isGeneratingAiTest: StateFlow<Boolean> = _isGeneratingAiTest.asStateFlow()

    private val _activeTest = MutableStateFlow<ActiveTestSession?>(null)
    val activeTest: StateFlow<ActiveTestSession?> = _activeTest.asStateFlow()

    init {
        viewModelScope.launch {
            val initResult = firestoreRepo.ensureInitialized(currentUserId)
            initResult.onFailure {
                _bannerMessage.value = it.localizedMessage ?: "Cloud sync unavailable"
            }
        }
        viewModelScope.launch {
            while (isActive) {
                _countdown.value = computeCountdown()
                delay(1000L)
            }
        }
    }

    private fun computeCountdown(): CountdownState {
        val now = System.currentTimeMillis()
        val ist = TimeZone.getTimeZone("Asia/Kolkata")
        val mainsCal = Calendar.getInstance(ist).apply {
            set(2028, Calendar.JANUARY, 22, 9, 0, 0)
            set(Calendar.MILLISECOND, 0)
        }
        val advCal = Calendar.getInstance(ist).apply {
            set(2028, Calendar.MAY, 21, 9, 0, 0)
            set(Calendar.MILLISECOND, 0)
        }
        val diffMains = (mainsCal.timeInMillis - now).coerceAtLeast(0L)
        val diffAdv = (advCal.timeInMillis - now).coerceAtLeast(0L)
        val totalSecs = diffMains / 1000L
        val days = totalSecs / 86400L
        val hours = (totalSecs % 86400L) / 3600L
        val mins = (totalSecs % 3600L) / 60L
        val secs = totalSecs % 60L
        val advDays = (diffAdv / 1000L) / 86400L
        return CountdownState(
            daysToMains = days,
            hours = hours,
            minutes = mins,
            seconds = secs,
            daysToAdvanced = advDays
        )
    }

    fun nextQuote() {
        _quoteIndex.value = (_quoteIndex.value + 1) % MotivationalQuotes.quotes.size
    }

    fun clearBanner() {
        _bannerMessage.value = null
    }

    fun updateStream(stream: String) {
        viewModelScope.launch {
            firestoreRepo.updateStreamPreference(currentUserId, stream)
                .onSuccess { _bannerMessage.value = "Stream locked to $stream" }
                .onFailure { _bannerMessage.value = it.localizedMessage ?: "Failed to update stream" }
        }
    }

    fun addTask(
        title: String,
        subject: Subject,
        classLevel: ClassLevel,
        chapterName: String,
        priority: TaskPriority,
        durationMinutes: Int,
        pinnedToHome: Boolean
    ) {
        viewModelScope.launch {
            firestoreRepo.addDailyTask(
                userId = currentUserId,
                title = title,
                subject = subject,
                classLevel = classLevel,
                chapterName = chapterName,
                priority = priority,
                durationMinutes = durationMinutes,
                pinnedToHome = pinnedToHome
            ).onSuccess {
                _bannerMessage.value = if (pinnedToHome) "Added & pinned to Home!" else "Added to Daily Planner"
            }.onFailure {
                _bannerMessage.value = it.localizedMessage ?: "Could not save task"
            }
        }
    }

    fun toggleTaskCompleted(task: DailyTask) {
        val profile = (profileState.value as? DataState.Success)?.data
        viewModelScope.launch {
            firestoreRepo.toggleTaskCompleted(currentUserId, task, profile)
                .onSuccess {
                    if (!task.completed) {
                        _bannerMessage.value = "+${task.xpReward} XP awarded! Keep pushing, Ravish!"
                    }
                }
                .onFailure {
                    _bannerMessage.value = it.localizedMessage ?: "Failed to update task"
                }
        }
    }

    fun togglePinToHome(task: DailyTask) {
        viewModelScope.launch {
            firestoreRepo.togglePinTaskToHome(currentUserId, task)
                .onSuccess {
                    _bannerMessage.value = if (!task.pinnedToHome) "Pinned to Home Screen" else "Removed from Home Screen"
                }
                .onFailure {
                    _bannerMessage.value = it.localizedMessage ?: "Failed to update pin"
                }
        }
    }

    fun deleteTask(taskId: String) {
        viewModelScope.launch {
            firestoreRepo.deleteTask(currentUserId, taskId)
                .onFailure { _bannerMessage.value = it.localizedMessage ?: "Failed to delete task" }
        }
    }

    fun generateAiDailyPlan() {
        val profile = (profileState.value as? DataState.Success)?.data
        val stream = profile?.stream ?: "PCM"
        viewModelScope.launch {
            _isGeneratingAiPlan.value = true
            try {
                val tasks = aiRepo.generateDailyPcmPlan(stream)
                tasks.forEach { t ->
                    firestoreRepo.addDailyTask(
                        userId = currentUserId,
                        title = t.title,
                        subject = Subject.fromRaw(t.subject),
                        classLevel = ClassLevel.fromRaw(t.classLevel),
                        chapterName = t.chapterName,
                        priority = TaskPriority.fromRaw(t.priority),
                        durationMinutes = t.durationMinutes,
                        pinnedToHome = true
                    )
                }
                _bannerMessage.value = "AI created 3 fresh PCM missions & pinned to Home!"
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "AI daily plan failed", e)
                _bannerMessage.value = e.localizedMessage ?: "AI Planner failed. Check connection."
            } finally {
                _isGeneratingAiPlan.value = false
            }
        }
    }

    fun markChapterStudied(chapter: ChapterNote, masteryPercent: Int, notesRead: Boolean, bookmarked: Boolean) {
        val profile = (profileState.value as? DataState.Success)?.data
        val progressMap = (chapterProgressState.value as? DataState.Success)?.data ?: emptyMap()
        val existing = progressMap[chapter.id]
        val studiedSubjects = progressMap.values
            .filter { it.notesRead }
            .map { it.subject }
            .plus(if (notesRead) listOf(chapter.subject.name) else emptyList())
            .distinct()
            .size

        viewModelScope.launch {
            firestoreRepo.upsertChapterProgress(
                userId = currentUserId,
                chapterId = chapter.id,
                subject = chapter.subject,
                classLevel = chapter.classLevel,
                masteryPercent = masteryPercent,
                notesRead = notesRead,
                bookmarked = bookmarked,
                existingProgress = existing,
                profile = profile,
                studiedSubjectsCount = studiedSubjects
            ).onSuccess {
                if (notesRead && existing?.notesRead != true) {
                    _bannerMessage.value = "+35 XP! Chapter mastered in ${chapter.subject.label}"
                }
            }.onFailure {
                _bannerMessage.value = it.localizedMessage ?: "Failed to save chapter progress"
            }
        }
    }

    fun explainChapterWithAi(chapter: ChapterNote) {
        viewModelScope.launch {
            _aiChapterState.value = AiUiState.Loading
            try {
                val query = "Explain '${chapter.title}' (${chapter.classLevel.label} ${chapter.subject.label}) for JEE 2028 in easy Hinglish + key English formulas and 1 solved numerical example."
                aiRepo.askDoubtStream(query = query, useHighThinking = false).collect { partial ->
                    _aiChapterState.value = AiUiState.Streaming(partial)
                }
                val finalTxt = (_aiChapterState.value as? AiUiState.Streaming)?.text.orEmpty()
                _aiChapterState.value = if (finalTxt.isNotBlank()) {
                    AiUiState.Success(finalTxt)
                } else {
                    AiUiState.Error("Empty response from AI.")
                }
            } catch (e: TimeoutCancellationException) {
                _aiChapterState.value = AiUiState.Error("AI explanation timed out. Please retry.")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Chapter AI explain failed", e)
                _aiChapterState.value = AiUiState.Error(e.localizedMessage ?: "Failed to explain topic")
            }
        }
    }

    fun resetChapterAi() {
        _aiChapterState.value = AiUiState.Idle
    }

    fun askDoubt(query: String, useHighThinking: Boolean) {
        if (query.isBlank()) return
        viewModelScope.launch {
            _aiDoubtState.value = AiUiState.Loading
            try {
                aiRepo.askDoubtStream(query, useHighThinking).collect { partial ->
                    _aiDoubtState.value = AiUiState.Streaming(partial)
                }
                val finalTxt = (_aiDoubtState.value as? AiUiState.Streaming)?.text.orEmpty()
                _aiDoubtState.value = if (finalTxt.isNotBlank()) {
                    AiUiState.Success(finalTxt)
                } else {
                    AiUiState.Error("AI returned an empty response.")
                }
            } catch (e: TimeoutCancellationException) {
                _aiDoubtState.value = AiUiState.Error("Thinking timed out. Try again or switch to fast mode.")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "AI doubt failed", e)
                _aiDoubtState.value = AiUiState.Error(e.localizedMessage ?: "Failed to solve doubt")
            }
        }
    }

    fun analyzeDoubtImage(bitmap: Bitmap, prompt: String) {
        viewModelScope.launch {
            _aiVisionState.value = AiUiState.Loading
            try {
                aiRepo.analyzeProblemImageStream(bitmap, prompt).collect { partial ->
                    _aiVisionState.value = AiUiState.Streaming(partial)
                }
                val finalTxt = (_aiVisionState.value as? AiUiState.Streaming)?.text.orEmpty()
                _aiVisionState.value = if (finalTxt.isNotBlank()) {
                    AiUiState.Success(finalTxt)
                } else {
                    AiUiState.Error("Image analyzer returned empty output.")
                }
            } catch (e: TimeoutCancellationException) {
                _aiVisionState.value = AiUiState.Error("Image analysis timed out. Please retry.")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Vision AI failed", e)
                _aiVisionState.value = AiUiState.Error(e.localizedMessage ?: "Image analysis failed")
            }
        }
    }

    fun startCuratedTest(level: TestLevel, subjectFilter: TestSubjectFilter, classLevel: ClassLevel) {
        val qs = QuestionBankData.filterQuestions(level, subjectFilter, classLevel)
        _activeTest.value = ActiveTestSession(
            level = level,
            subjectFilter = subjectFilter,
            classLevel = classLevel,
            questions = qs
        )
    }

    fun startAiTest(level: TestLevel, subjectFilter: TestSubjectFilter, classLevel: ClassLevel) {
        viewModelScope.launch {
            _isGeneratingAiTest.value = true
            try {
                val qs = aiRepo.generateTestQuestions(level, subjectFilter, classLevel, count = 4)
                _activeTest.value = ActiveTestSession(
                    level = level,
                    subjectFilter = subjectFilter,
                    classLevel = classLevel,
                    questions = qs
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "AI test gen failed", e)
                _bannerMessage.value = e.localizedMessage ?: "AI test generation failed"
            } finally {
                _isGeneratingAiTest.value = false
            }
        }
    }

    fun selectAnswer(questionIdx: Int, optionIdx: Int) {
        val session = _activeTest.value ?: return
        if (session.isSubmitted) return
        val updated = session.selectedAnswers.toMutableMap()
        updated[questionIdx] = optionIdx
        _activeTest.value = session.copy(selectedAnswers = updated)
    }

    fun jumpToQuestion(idx: Int) {
        val session = _activeTest.value ?: return
        _activeTest.value = session.copy(currentIndex = idx.coerceIn(0, session.questions.lastIndex))
    }

    fun submitActiveTest() {
        val session = _activeTest.value ?: return
        if (session.isSubmitted) return

        var correct = 0
        var wrong = 0
        session.questions.forEachIndexed { idx, q ->
            val ans = session.selectedAnswers[idx]
            if (ans != null) {
                if (ans == q.correctIndex) correct++ else wrong++
            }
        }
        val pos = session.level.positiveMarks
        val neg = session.level.negativeMarks
        val score = correct * pos - wrong * neg
        val maxScore = session.questions.size * pos
        val baseBonus = when (session.level) {
            TestLevel.BOARD -> 40
            TestLevel.MAINS -> 80
            TestLevel.ADVANCED -> 140
        }
        val xpEarned = (baseBonus + correct * 25).coerceIn(20, 1000)
        val durationSec = ((System.currentTimeMillis() - session.startTimeMillis) / 1000L).toInt().coerceAtLeast(1)

        _activeTest.value = session.copy(
            isSubmitted = true,
            score = score,
            maxScore = maxScore,
            correctCount = correct,
            wrongCount = wrong,
            xpEarned = xpEarned
        )

        val profile = (profileState.value as? DataState.Success)?.data
        val attempt = TestAttempt(
            userId = currentUserId,
            level = session.level.name,
            subject = session.subjectFilter.name,
            classLevel = session.classLevel.name,
            score = score,
            maxScore = maxScore,
            correctCount = correct,
            wrongCount = wrong,
            totalQuestions = session.questions.size,
            xpEarned = xpEarned,
            durationSeconds = durationSec
        )

        viewModelScope.launch {
            firestoreRepo.recordTestAttempt(
                userId = currentUserId,
                attempt = attempt,
                profile = profile,
                tookAdvancedTest = session.level == TestLevel.ADVANCED
            ).onSuccess {
                _bannerMessage.value = "Test recorded! +$xpEarned XP earned!"
            }.onFailure {
                _bannerMessage.value = it.localizedMessage ?: "Failed to save test attempt"
            }
        }
    }

    fun closeActiveTest() {
        _activeTest.value = null
    }

    val allChapters: List<ChapterNote> get() = SyllabusRepository.allChapters
}
