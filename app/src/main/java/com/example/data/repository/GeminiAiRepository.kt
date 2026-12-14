package com.example.data.repository

import android.graphics.Bitmap
import android.util.Log
import com.example.data.model.ClassLevel
import com.example.data.model.DailyTask
import com.example.data.model.QuizQuestion
import com.example.data.model.Subject
import com.example.data.model.TaskPriority
import com.example.data.model.TestLevel
import com.example.data.model.TestSubjectFilter
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.QuotaExceededException
import com.google.firebase.ai.type.RequestTimeoutException
import com.google.firebase.ai.type.Schema
import com.google.firebase.ai.type.ServerException
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.withTimeout
import org.json.JSONObject

private const val TAG = "GeminiAiRepo"
private const val PRIMARY_TIMEOUT_MS = 25_000L
private const val HIGH_THINKING_TIMEOUT_MS = 50_000L
private const val FALLBACK_TIMEOUT_MS = 35_000L

private val TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:429|503|504)\\b")
private val NON_TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:400|401|403)\\b")
private val TRANSIENT_SERVER_ERROR_PHRASES = listOf(
    "unavailable",
    "overloaded",
    "high demand",
    "resource exhausted",
    "resource_exhausted",
    "quota",
    "rate limit",
    "too many requests",
    "deadline exceeded",
)

class GeminiAiRepository {

    private val jeeSystemInstruction = content {
        text(
            "You are Ravish Yadav's elite JEE 2028 AI Mentor for Physics, Chemistry, and Mathematics (Class 11 & 12). " +
                "Provide crystal-clear, structured responses with: 1) Hinglish Intuition ('Samjho Easy Hinglish Mein'), " +
                "2) Formal English Step-by-Step Derivation & Key Formulas, and 3) Common JEE Traps to avoid."
        )
    }

    // 1. Image Understanding model: gemini-4-neon (required by Analyze Images feature)
    private val visionPrimaryModel: GenerativeModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-4-neon",
            systemInstruction = jeeSystemInstruction,
            generationConfig = generationConfig {
                thinkingConfig = thinkingConfig {
                    thinkingLevel = ThinkingLevel.LOW
                }
            }
        )
    }

    // 2. High Thinking model: gemini-4-carbon with ThinkingLevel.HIGH and NO maxOutputTokens (required by Enable High Thinking feature)
    private val highThinkingPrimaryModel: GenerativeModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-4-carbon",
            systemInstruction = jeeSystemInstruction,
            generationConfig = generationConfig {
                thinkingConfig = thinkingConfig {
                    thinkingLevel = ThinkingLevel.HIGH
                }
            }
        )
    }

    // 3. Default General-Purpose model: gemini-4-hydrogen with ThinkingLevel.LOW
    private val standardPrimaryModel: GenerativeModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-4-hydrogen",
            systemInstruction = jeeSystemInstruction,
            generationConfig = generationConfig {
                thinkingConfig = thinkingConfig {
                    thinkingLevel = ThinkingLevel.LOW
                }
            }
        )
    }

    // 4. Ultra-fast automatic fallback model: gemini-3.5-flash-lite with ThinkingLevel.MINIMAL
    private val fastFallbackModel: GenerativeModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-3.5-flash-lite",
            systemInstruction = jeeSystemInstruction,
            generationConfig = generationConfig {
                thinkingConfig = thinkingConfig {
                    thinkingLevel = ThinkingLevel.MINIMAL
                }
            }
        )
    }

    private val quizQuestionSchema = Schema.obj(
        properties = mapOf(
            "questions" to Schema.array(
                items = Schema.obj(
                    properties = mapOf(
                        "questionText" to Schema.string("Clear JEE/Board question prompt"),
                        "options" to Schema.array(Schema.string(), "Exactly 4 multiple choice options"),
                        "correctIndex" to Schema.integer("0-based index 0..3 of the right option"),
                        "chapterTag" to Schema.string("Short chapter name"),
                        "englishSolution" to Schema.string("Formal English step-by-step solution"),
                        "hinglishExplanation" to Schema.string("Friendly Hinglish explanation")
                    )
                ),
                description = "List of generated multiple choice questions"
            )
        )
    )

    private fun quizGenerationConfig(level: ThinkingLevel) = generationConfig {
        responseMimeType = "application/json"
        responseSchema = quizQuestionSchema
        maxOutputTokens = 4096
        thinkingConfig = thinkingConfig {
            thinkingLevel = level
        }
    }

    private val primaryQuizModel: GenerativeModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-4-hydrogen",
            generationConfig = quizGenerationConfig(ThinkingLevel.LOW)
        )
    }

    private val fallbackQuizModel: GenerativeModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-3.5-flash-lite",
            generationConfig = quizGenerationConfig(ThinkingLevel.MINIMAL)
        )
    }

    private val dailyPlanSchema = Schema.obj(
        properties = mapOf(
            "tasks" to Schema.array(
                items = Schema.obj(
                    properties = mapOf(
                        "title" to Schema.string("Actionable PCM task title"),
                        "subject" to Schema.enumeration(listOf("PHYSICS", "CHEMISTRY", "MATHEMATICS")),
                        "classLevel" to Schema.enumeration(listOf("CLASS_11", "CLASS_12")),
                        "chapterName" to Schema.string("Chapter name"),
                        "priority" to Schema.enumeration(listOf("HIGH", "MEDIUM", "LOW")),
                        "durationMinutes" to Schema.integer("Estimated minutes 20..120")
                    )
                ),
                description = "Exactly 3 balanced PCM study tasks for today"
            )
        )
    )

    private fun dailyPlanConfig(level: ThinkingLevel) = generationConfig {
        responseMimeType = "application/json"
        responseSchema = dailyPlanSchema
        maxOutputTokens = 2048
        thinkingConfig = thinkingConfig {
            thinkingLevel = level
        }
    }

    private val primaryPlanModel: GenerativeModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-4-hydrogen",
            generationConfig = dailyPlanConfig(ThinkingLevel.LOW)
        )
    }

    private val fallbackPlanModel: GenerativeModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-3.5-flash-lite",
            generationConfig = dailyPlanConfig(ThinkingLevel.MINIMAL)
        )
    }

    private fun isTransientAiFailure(e: Exception): Boolean {
        if (e is RequestTimeoutException || e is QuotaExceededException) return true
        if (e is ServerException) {
            val msg = e.message.orEmpty().lowercase()
            if ("app check" in msg || NON_TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(msg)) return false
            return TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(msg) ||
                TRANSIENT_SERVER_ERROR_PHRASES.any { it in msg }
        }
        return false
    }

    private suspend fun <T> runWithFallback(
        primary: GenerativeModel,
        fallback: GenerativeModel,
        primaryTimeoutMs: Long = PRIMARY_TIMEOUT_MS,
        block: suspend (GenerativeModel) -> T
    ): T {
        try {
            return withTimeout(primaryTimeoutMs) { block(primary) }
        } catch (e: TimeoutCancellationException) {
            currentCoroutineContext().ensureActive()
            Log.w(TAG, "Primary model timed out after ${primaryTimeoutMs}ms; falling back", e)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            if (!isTransientAiFailure(e)) throw e
            Log.w(TAG, "Primary model hit transient failure; falling back", e)
        }
        return withTimeout(FALLBACK_TIMEOUT_MS) { block(fallback) }
    }

    private fun scaleBitmapForUpload(bitmap: Bitmap, maxDim: Int = 1280): Bitmap {
        val width = bitmap.width
        val height = bitmap.height
        if (width <= maxDim && height <= maxDim) return bitmap
        val ratio = width.toFloat() / height.toFloat()
        val targetW = if (ratio >= 1f) maxDim else (maxDim * ratio).toInt().coerceAtLeast(1)
        val targetH = if (ratio >= 1f) (maxDim / ratio).toInt().coerceAtLeast(1) else maxDim
        return Bitmap.createScaledBitmap(bitmap, targetW, targetH, true)
    }

    fun analyzeProblemImageStream(
        bitmap: Bitmap,
        userQuestion: String
    ): Flow<String> = flow {
        val safeBitmap = scaleBitmapForUpload(bitmap)
        val promptText = if (userQuestion.isBlank()) {
            "Analyze this PCM JEE/Board problem image carefully. Extract the question, explain the core concept in Hinglish first, then give the clean English step-by-step solution and final answer."
        } else {
            "Analyze this PCM problem image for Ravish Yadav. User focus: $userQuestion. Provide Hinglish intuition + step-by-step English solution + key formula."
        }
        val inputContent = content {
            image(safeBitmap)
            text(promptText)
        }

        val full = runWithFallback(
            primary = visionPrimaryModel,
            fallback = fastFallbackModel,
            primaryTimeoutMs = 30_000L
        ) { model ->
            val sb = StringBuilder()
            model.generateContentStream(inputContent).collect { chunk ->
                val delta = chunk.text
                if (!delta.isNullOrEmpty()) {
                    sb.append(delta)
                    emit(sb.toString())
                }
            }
            sb.toString()
        }
        if (full.isBlank()) {
            throw IllegalStateException("Vision model returned an empty response.")
        }
    }

    fun askDoubtStream(
        query: String,
        useHighThinking: Boolean
    ): Flow<String> = flow {
        val prompt = buildString {
            append("Student: Ravish Yadav (JEE 2028 Aspirant).\n")
            append("Query: ").append(query.trim()).append("\n")
            append("Format cleanly with:\n")
            append("• **Hinglish Intuition (Samjho Concept)**\n")
            append("• **English Step-by-Step Solution & Formula**\n")
            append("• **JEE Trap / Shortcut**")
        }

        val primary = if (useHighThinking) highThinkingPrimaryModel else standardPrimaryModel
        val fallback = if (useHighThinking) standardPrimaryModel else fastFallbackModel
        val timeout = if (useHighThinking) HIGH_THINKING_TIMEOUT_MS else PRIMARY_TIMEOUT_MS

        val full = runWithFallback(
            primary = primary,
            fallback = fallback,
            primaryTimeoutMs = timeout
        ) { model ->
            val sb = StringBuilder()
            model.generateContentStream(prompt).collect { chunk ->
                val delta = chunk.text
                if (!delta.isNullOrEmpty()) {
                    sb.append(delta)
                    emit(sb.toString())
                }
            }
            sb.toString()
        }
        if (full.isBlank()) {
            throw IllegalStateException("Model returned an empty response.")
        }
    }

    suspend fun generateTestQuestions(
        level: TestLevel,
        subjectFilter: TestSubjectFilter,
        classLevel: ClassLevel,
        count: Int = 4
    ): List<QuizQuestion> {
        val prompt = "Generate $count original ${level.label} level multiple-choice questions for ${subjectFilter.label} (${classLevel.label}) for JEE 2028 preparation. Include Hinglish explanation and English solution for each."
        val jsonString = runWithFallback(primary = primaryQuizModel, fallback = fallbackQuizModel) { model ->
            val sb = StringBuilder()
            model.generateContentStream(prompt).collect { chunk ->
                sb.append(chunk.text.orEmpty())
            }
            sb.toString()
        }
        if (jsonString.isBlank()) throw IllegalStateException("AI returned empty test JSON.")
        val root = JSONObject(jsonString)
        val arr = root.getJSONArray("questions")
        val resolvedSubject = when (subjectFilter) {
            TestSubjectFilter.PHYSICS -> Subject.PHYSICS
            TestSubjectFilter.CHEMISTRY -> Subject.CHEMISTRY
            TestSubjectFilter.MATHEMATICS -> Subject.MATHEMATICS
            TestSubjectFilter.FULL_PCM -> Subject.PHYSICS
        }
        val resolvedClass = if (classLevel == ClassLevel.BOTH) ClassLevel.CLASS_11 else classLevel
        return (0 until arr.length()).map { idx ->
            val obj = arr.getJSONObject(idx)
            val optsArr = obj.getJSONArray("options")
            val opts = (0 until optsArr.length()).map { optsArr.getString(it) }
            val safeSubject = if (subjectFilter == TestSubjectFilter.FULL_PCM) {
                Subject.entries[idx % 3]
            } else {
                resolvedSubject
            }
            QuizQuestion(
                id = "ai_${System.currentTimeMillis()}_$idx",
                subject = safeSubject,
                classLevel = resolvedClass,
                level = level,
                chapterTag = obj.optString("chapterTag", safeSubject.label),
                questionText = obj.getString("questionText"),
                options = if (opts.size >= 4) opts.take(4) else opts + List(4 - opts.size) { "None" },
                correctIndex = obj.optInt("correctIndex", 0).coerceIn(0, 3),
                englishSolution = obj.optString("englishSolution", ""),
                hinglishExplanation = obj.optString("hinglishExplanation", "")
            )
        }
    }

    suspend fun generateDailyPcmPlan(stream: String): List<DailyTask> {
        val prompt = "Create 3 balanced high-impact daily study tasks (1 Physics, 1 Chemistry, 1 Mathematics) for Ravish Yadav targeting JEE 2028 ($stream stream)."
        val jsonString = runWithFallback(primary = primaryPlanModel, fallback = fallbackPlanModel) { model ->
            val sb = StringBuilder()
            model.generateContentStream(prompt).collect { chunk ->
                sb.append(chunk.text.orEmpty())
            }
            sb.toString()
        }
        if (jsonString.isBlank()) throw IllegalStateException("AI returned empty planner JSON.")
        val root = JSONObject(jsonString)
        val arr = root.getJSONArray("tasks")
        return (0 until arr.length()).map { idx ->
            val obj = arr.getJSONObject(idx)
            val priority = TaskPriority.fromRaw(obj.optString("priority"))
            DailyTask(
                title = obj.getString("title"),
                subject = Subject.fromRaw(obj.optString("subject")).name,
                classLevel = ClassLevel.fromRaw(obj.optString("classLevel")).name,
                chapterName = obj.optString("chapterName", "Core Topic"),
                priority = priority.name,
                durationMinutes = obj.optInt("durationMinutes", 60).coerceIn(15, 180),
                xpReward = priority.defaultXp,
                pinnedToHome = true
            )
        }
    }
}
