package com.example.data.repository

import android.content.Context
import com.example.R
import com.example.data.model.AwardSystem
import com.example.data.model.ChapterProgress
import com.example.data.model.ClassLevel
import com.example.data.model.DailyTask
import com.example.data.model.Subject
import com.example.data.model.TaskPriority
import com.example.data.model.TestAttempt
import com.example.data.model.UserProfile
import com.example.util.OperationType
import com.example.util.handleFirestoreError
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class JeeFirestoreRepository(
    private val db: FirebaseFirestore,
    private val auth: FirebaseAuth = Firebase.auth
) {
    constructor(context: Context) : this(
        FirebaseFirestore.getInstance(
            context.applicationContext.getString(R.string.firestore_database_id)
        )
    )

    private fun requireUserId(expectedUid: String): String {
        val uid = auth.currentUser?.uid
            ?: throw IllegalStateException("User must be signed in with Google before accessing Firestore.")
        check(uid == expectedUid) { "Signed-in user changed; refusing cross-user access." }
        return uid
    }

    private fun todayDateString(): String =
        SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())

    fun observeProfile(userId: String): Flow<UserProfile?> = flow {
        val uid = requireUserId(userId)
        val docRef = db.collection("users").document(uid)
        emitAll(
            docRef.snapshots()
                .map { snapshot ->
                    if (!snapshot.exists()) null
                    else snapshot.toObject(UserProfile::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                }
                .catch { error ->
                    val firestoreError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (firestoreError == null && error is CancellationException) throw error
                    val ex = firestoreError ?: (error as? Exception)
                    if (ex != null && auth.currentUser?.uid == uid) {
                        handleFirestoreError(ex, OperationType.GET, docRef.path)
                    }
                    throw error
                }
        )
    }

    fun observeTasks(userId: String): Flow<List<DailyTask>> = flow {
        val uid = requireUserId(userId)
        val colRef = db.collection("users").document(uid).collection("tasks")
        emitAll(
            colRef.snapshots()
                .map { snapshot ->
                    snapshot.toObjects(DailyTask::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                        .sortedWith(compareBy<DailyTask> { it.completed }.thenByDescending { it.pinnedToHome })
                }
                .catch { error ->
                    val firestoreError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (firestoreError == null && error is CancellationException) throw error
                    val ex = firestoreError ?: (error as? Exception)
                    if (ex != null && auth.currentUser?.uid == uid) {
                        handleFirestoreError(ex, OperationType.LIST, colRef.path)
                    }
                    throw error
                }
        )
    }

    fun observeTestAttempts(userId: String): Flow<List<TestAttempt>> = flow {
        val uid = requireUserId(userId)
        val colRef = db.collection("users").document(uid).collection("testAttempts")
        emitAll(
            colRef.snapshots()
                .map { snapshot ->
                    snapshot.toObjects(TestAttempt::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                        .sortedByDescending { it.createdAt?.seconds ?: 0L }
                }
                .catch { error ->
                    val firestoreError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (firestoreError == null && error is CancellationException) throw error
                    val ex = firestoreError ?: (error as? Exception)
                    if (ex != null && auth.currentUser?.uid == uid) {
                        handleFirestoreError(ex, OperationType.LIST, colRef.path)
                    }
                    throw error
                }
        )
    }

    fun observeChapterProgress(userId: String): Flow<Map<String, ChapterProgress>> = flow {
        val uid = requireUserId(userId)
        val colRef = db.collection("users").document(uid).collection("chapterProgress")
        emitAll(
            colRef.snapshots()
                .map { snapshot ->
                    snapshot.toObjects(ChapterProgress::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                        .associateBy { it.chapterId }
                }
                .catch { error ->
                    val firestoreError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (firestoreError == null && error is CancellationException) throw error
                    val ex = firestoreError ?: (error as? Exception)
                    if (ex != null && auth.currentUser?.uid == uid) {
                        handleFirestoreError(ex, OperationType.LIST, colRef.path)
                    }
                    throw error
                }
        )
    }

    suspend fun ensureInitialized(userId: String): Result<Unit> {
        val profilePath = "users/$userId"
        return try {
            val uid = requireUserId(userId)
            val profileRef = db.collection("users").document(uid)
            val snap = profileRef.get().await()
            if (!snap.exists()) {
                val today = todayDateString()
                val profilePayload = mapOf(
                    "userId" to uid,
                    "commanderName" to "Ravish Yadav",
                    "stream" to "PCM",
                    "targetYear" to 2028,
                    "xp" to 100,
                    "streakDays" to 1,
                    "lastActiveDate" to today,
                    "tasksCompletedCount" to 0,
                    "testsTakenCount" to 0,
                    "unlockedBadges" to listOf("cadet_init"),
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                profileRef.set(profilePayload).await()

                val starterTasks = listOf(
                    Triple("Solve 25 Projectile & Vector PYQs", Subject.PHYSICS, "Motion in a Plane (Projectile & Vectors)"),
                    Triple("Revise Mole Concept & Limiting Reagent", Subject.CHEMISTRY, "Some Basic Concepts (Mole Concept)"),
                    Triple("Practice 20 Quadratic & Complex Roots", Subject.MATHEMATICS, "Complex Numbers & Quadratic Equations")
                )
                val tasksCol = profileRef.collection("tasks")
                starterTasks.forEach { (title, subj, chapter) ->
                    val docRef = tasksCol.document()
                    docRef.set(
                        mapOf(
                            "userId" to uid,
                            "title" to title,
                            "subject" to subj.name,
                            "classLevel" to ClassLevel.CLASS_11.name,
                            "chapterName" to chapter,
                            "priority" to TaskPriority.HIGH.name,
                            "targetDate" to today,
                            "durationMinutes" to 60,
                            "xpReward" to 75,
                            "completed" to false,
                            "pinnedToHome" to true,
                            "createdAt" to FieldValue.serverTimestamp(),
                            "updatedAt" to FieldValue.serverTimestamp()
                        )
                    ).await()
                }
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, profilePath)
            Result.failure(e)
        }
    }

    suspend fun addDailyTask(
        userId: String,
        title: String,
        subject: Subject,
        classLevel: ClassLevel,
        chapterName: String,
        priority: TaskPriority,
        durationMinutes: Int,
        pinnedToHome: Boolean
    ): Result<Unit> {
        val path = "users/$userId/tasks"
        return try {
            val uid = requireUserId(userId)
            val cleanTitle = title.trim().take(140)
            require(cleanTitle.isNotEmpty()) { "Task title cannot be empty" }
            val cleanChapter = chapterName.trim().take(100)
            val clampedDuration = durationMinutes.coerceIn(5, 600)
            val xp = priority.defaultXp.coerceIn(10, 500)

            val docRef = db.collection("users").document(uid).collection("tasks").document()
            docRef.set(
                mapOf(
                    "userId" to uid,
                    "title" to cleanTitle,
                    "subject" to subject.name,
                    "classLevel" to classLevel.name,
                    "chapterName" to cleanChapter,
                    "priority" to priority.name,
                    "targetDate" to todayDateString(),
                    "durationMinutes" to clampedDuration,
                    "xpReward" to xp,
                    "completed" to false,
                    "pinnedToHome" to pinnedToHome,
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, path)
            Result.failure(e)
        }
    }

    suspend fun toggleTaskCompleted(
        userId: String,
        task: DailyTask,
        profile: UserProfile?
    ): Result<Unit> {
        val taskPath = "users/$userId/tasks/${task.id}"
        return try {
            val uid = requireUserId(userId)
            require(task.id.isNotBlank()) { "Task ID required" }
            val newCompleted = !task.completed
            db.collection("users").document(uid)
                .collection("tasks").document(task.id)
                .update(
                    mapOf(
                        "completed" to newCompleted,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()

            if (newCompleted && profile != null) {
                val newTasksCount = profile.tasksCompletedCount + 1
                val today = todayDateString()
                val newStreak = if (profile.lastActiveDate != today) profile.streakDays + 1 else profile.streakDays
                val newBadges = AwardSystem.evaluateNewBadges(
                    currentUnlocked = profile.unlockedBadges,
                    tasksCompleted = newTasksCount,
                    testsTaken = profile.testsTakenCount,
                    streakDays = newStreak,
                    tookAdvancedTest = "test_advanced" in profile.unlockedBadges,
                    studiedSubjectsCount = 1
                )
                val badgeBonus = (newBadges.size - profile.unlockedBadges.size) * 50
                val newXp = (profile.xp + task.xpReward + badgeBonus).coerceAtLeast(0)
                db.collection("users").document(uid).update(
                    mapOf(
                        "xp" to newXp,
                        "tasksCompletedCount" to newTasksCount,
                        "streakDays" to newStreak,
                        "lastActiveDate" to today,
                        "unlockedBadges" to newBadges,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, taskPath)
            Result.failure(e)
        }
    }

    suspend fun togglePinTaskToHome(userId: String, task: DailyTask): Result<Unit> {
        val taskPath = "users/$userId/tasks/${task.id}"
        return try {
            val uid = requireUserId(userId)
            require(task.id.isNotBlank()) { "Task ID required" }
            db.collection("users").document(uid)
                .collection("tasks").document(task.id)
                .update(
                    mapOf(
                        "pinnedToHome" to !task.pinnedToHome,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, taskPath)
            Result.failure(e)
        }
    }

    suspend fun deleteTask(userId: String, taskId: String): Result<Unit> {
        val taskPath = "users/$userId/tasks/$taskId"
        return try {
            val uid = requireUserId(userId)
            require(taskId.isNotBlank()) { "Task ID required" }
            db.collection("users").document(uid)
                .collection("tasks").document(taskId)
                .delete().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, taskPath)
            Result.failure(e)
        }
    }

    suspend fun updateStreamPreference(userId: String, stream: String): Result<Unit> {
        val path = "users/$userId"
        return try {
            val uid = requireUserId(userId)
            require(stream in listOf("PCM", "PCM_CS", "PCM_PE")) { "Invalid stream" }
            db.collection("users").document(uid)
                .update(
                    mapOf(
                        "stream" to stream,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, path)
            Result.failure(e)
        }
    }

    suspend fun recordTestAttempt(
        userId: String,
        attempt: TestAttempt,
        profile: UserProfile?,
        tookAdvancedTest: Boolean
    ): Result<Unit> {
        val path = "users/$userId/testAttempts"
        return try {
            val uid = requireUserId(userId)
            val docRef = db.collection("users").document(uid).collection("testAttempts").document()
            docRef.set(
                mapOf(
                    "userId" to uid,
                    "level" to attempt.level,
                    "subject" to attempt.subject,
                    "classLevel" to attempt.classLevel,
                    "score" to attempt.score.coerceIn(-200, 400),
                    "maxScore" to attempt.maxScore.coerceIn(1, 400),
                    "correctCount" to attempt.correctCount.coerceIn(0, 100),
                    "wrongCount" to attempt.wrongCount.coerceIn(0, 100),
                    "totalQuestions" to attempt.totalQuestions.coerceIn(1, 100),
                    "xpEarned" to attempt.xpEarned.coerceIn(0, 1000),
                    "durationSeconds" to attempt.durationSeconds.coerceIn(0, 14400),
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()

            if (profile != null) {
                val newTestsCount = profile.testsTakenCount + 1
                val today = todayDateString()
                val newStreak = if (profile.lastActiveDate != today) profile.streakDays + 1 else profile.streakDays
                val newBadges = AwardSystem.evaluateNewBadges(
                    currentUnlocked = profile.unlockedBadges,
                    tasksCompleted = profile.tasksCompletedCount,
                    testsTaken = newTestsCount,
                    streakDays = newStreak,
                    tookAdvancedTest = tookAdvancedTest || ("test_advanced" in profile.unlockedBadges),
                    studiedSubjectsCount = 2
                )
                val badgeBonus = (newBadges.size - profile.unlockedBadges.size) * 75
                val newXp = (profile.xp + attempt.xpEarned + badgeBonus).coerceAtLeast(0)
                db.collection("users").document(uid).update(
                    mapOf(
                        "xp" to newXp,
                        "testsTakenCount" to newTestsCount,
                        "streakDays" to newStreak,
                        "lastActiveDate" to today,
                        "unlockedBadges" to newBadges,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, path)
            Result.failure(e)
        }
    }

    suspend fun upsertChapterProgress(
        userId: String,
        chapterId: String,
        subject: Subject,
        classLevel: ClassLevel,
        masteryPercent: Int,
        notesRead: Boolean,
        bookmarked: Boolean,
        existingProgress: ChapterProgress?,
        profile: UserProfile?,
        studiedSubjectsCount: Int
    ): Result<Unit> {
        val path = "users/$userId/chapterProgress/$chapterId"
        return try {
            val uid = requireUserId(userId)
            require(chapterId.isNotBlank()) { "Chapter ID required" }
            val docRef = db.collection("users").document(uid)
                .collection("chapterProgress").document(chapterId)
            val clampedMastery = masteryPercent.coerceIn(0, 100)
            val resolvedClass = if (classLevel == ClassLevel.BOTH) ClassLevel.CLASS_11 else classLevel

            if (existingProgress == null) {
                docRef.set(
                    mapOf(
                        "userId" to uid,
                        "chapterId" to chapterId,
                        "subject" to subject.name,
                        "classLevel" to resolvedClass.name,
                        "masteryPercent" to clampedMastery,
                        "notesRead" to notesRead,
                        "bookmarked" to bookmarked,
                        "revisionCount" to if (notesRead) 1 else 0,
                        "createdAt" to FieldValue.serverTimestamp(),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            } else {
                val nextRev = if (notesRead && !existingProgress.notesRead) {
                    existingProgress.revisionCount + 1
                } else {
                    existingProgress.revisionCount
                }
                docRef.update(
                    mapOf(
                        "masteryPercent" to clampedMastery,
                        "notesRead" to notesRead,
                        "bookmarked" to bookmarked,
                        "revisionCount" to nextRev.coerceIn(0, 500),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            }

            if (notesRead && existingProgress?.notesRead != true && profile != null) {
                val newBadges = AwardSystem.evaluateNewBadges(
                    currentUnlocked = profile.unlockedBadges,
                    tasksCompleted = profile.tasksCompletedCount,
                    testsTaken = profile.testsTakenCount,
                    streakDays = profile.streakDays,
                    tookAdvancedTest = "test_advanced" in profile.unlockedBadges,
                    studiedSubjectsCount = studiedSubjectsCount
                )
                db.collection("users").document(uid).update(
                    mapOf(
                        "xp" to profile.xp + 35,
                        "unlockedBadges" to newBadges,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, path)
            Result.failure(e)
        }
    }
}
