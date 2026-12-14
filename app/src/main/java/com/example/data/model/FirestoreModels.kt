package com.example.data.model

import androidx.annotation.Keep
import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.IgnoreExtraProperties
import com.google.firebase.firestore.ServerTimestamp

enum class Subject(val label: String, val shortCode: String) {
    PHYSICS("Physics", "PHY"),
    CHEMISTRY("Chemistry", "CHEM"),
    MATHEMATICS("Mathematics", "MATH");

    companion object {
        fun fromRaw(raw: String?): Subject =
            entries.firstOrNull { it.name == raw } ?: PHYSICS
    }
}

enum class ClassLevel(val label: String) {
    CLASS_11("Class 11"),
    CLASS_12("Class 12"),
    BOTH("11 + 12");

    companion object {
        fun fromRaw(raw: String?): ClassLevel =
            entries.firstOrNull { it.name == raw } ?: CLASS_11
    }
}

enum class TaskPriority(val label: String, val defaultXp: Int) {
    HIGH("High Impact", 75),
    MEDIUM("Standard", 50),
    LOW("Quick Rev", 30);

    companion object {
        fun fromRaw(raw: String?): TaskPriority =
            entries.firstOrNull { it.name == raw } ?: MEDIUM
    }
}

enum class TestLevel(val label: String, val positiveMarks: Int, val negativeMarks: Int, val subtitle: String) {
    BOARD("Board Level", 1, 0, "CBSE / NCERT Conceptual (+1 / 0)"),
    MAINS("JEE Mains", 4, 1, "NTA Speed & Accuracy (+4 / -1)"),
    ADVANCED("JEE Advanced", 4, 2, "IIT Deep Multi-Concept (+4 / -2)");

    companion object {
        fun fromRaw(raw: String?): TestLevel =
            entries.firstOrNull { it.name == raw } ?: MAINS
    }
}

enum class TestSubjectFilter(val label: String) {
    PHYSICS("Physics"),
    CHEMISTRY("Chemistry"),
    MATHEMATICS("Mathematics"),
    FULL_PCM("Full PCM")
}

@Keep
@IgnoreExtraProperties
data class UserProfile(
    @DocumentId val id: String = "",
    val userId: String = "",
    val commanderName: String = "Ravish Yadav",
    val stream: String = "PCM",
    val targetYear: Int = 2028,
    val xp: Int = 0,
    val streakDays: Int = 1,
    val lastActiveDate: String = "",
    val tasksCompletedCount: Int = 0,
    val testsTakenCount: Int = 0,
    val unlockedBadges: List<String> = emptyList(),
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class DailyTask(
    @DocumentId val id: String = "",
    val userId: String = "",
    val title: String = "",
    val subject: String = Subject.PHYSICS.name,
    val classLevel: String = ClassLevel.CLASS_11.name,
    val chapterName: String = "",
    val priority: String = TaskPriority.HIGH.name,
    val targetDate: String = "",
    val durationMinutes: Int = 60,
    val xpReward: Int = 50,
    val completed: Boolean = false,
    val pinnedToHome: Boolean = true,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class TestAttempt(
    @DocumentId val id: String = "",
    val userId: String = "",
    val level: String = TestLevel.MAINS.name,
    val subject: String = TestSubjectFilter.FULL_PCM.name,
    val classLevel: String = ClassLevel.BOTH.name,
    val score: Int = 0,
    val maxScore: Int = 20,
    val correctCount: Int = 0,
    val wrongCount: Int = 0,
    val totalQuestions: Int = 5,
    val xpEarned: Int = 0,
    val durationSeconds: Int = 0,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class ChapterProgress(
    @DocumentId val id: String = "",
    val userId: String = "",
    val chapterId: String = "",
    val subject: String = Subject.PHYSICS.name,
    val classLevel: String = ClassLevel.CLASS_11.name,
    val masteryPercent: Int = 0,
    val notesRead: Boolean = false,
    val bookmarked: Boolean = false,
    val revisionCount: Int = 0,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)
