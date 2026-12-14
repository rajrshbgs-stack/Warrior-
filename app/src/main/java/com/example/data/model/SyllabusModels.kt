package com.example.data.model

enum class VisualizerType(val title: String, val hint: String) {
    PROJECTILE_KINEMATICS("2D Trajectory & Vector Motion", "Adjust initial velocity (u) & launch angle (θ) to see vx, vy, Hmax & Range"),
    SHM_OSCILLATION_WAVE("SHM & Harmonic Wave Lab", "Watch restoring force F = -kx & phase velocity across equilibrium"),
    THERMO_KINETIC("Kinetic Gas & Thermodynamics", "Increase Temperature (T) to accelerate gas molecules & piston pressure"),
    ELECTROMAGNETIC_ORBIT("Field, Orbit & Lorentz Force", "Observe radial field / Bohr orbit & perpendicular Lorentz deflection"),
    OPTICS_INTERFERENCE("Wavefront & Fringe Interference", "Slide slit separation (d) to inspect constructive & destructive fringes"),
    CHEM_MOLECULAR_REACTION("Reaction Energy & Activation Barrier", "Adjust catalyst barrier Ea to see rate surge & transition state ‡"),
    CALCULUS_DERIVATIVE_INTEGRAL("Tangent Slope & Riemann Integral", "Move x to inspect instantaneous dy/dx slope & shaded area ∫f(x)dx"),
    CONIC_VECTOR_GEOMETRY("Focus-Directrix & Vector Resultant", "Change eccentricity / angle to watch locus & resultant vector R")
}

data class ChapterNote(
    val id: String,
    val subject: Subject,
    val classLevel: ClassLevel,
    val unitNumber: Int,
    val title: String,
    val jeeWeightage: String,
    val englishNotes: String,
    val hinglishNotes: String,
    val keyFormulas: List<String>,
    val visualizerType: VisualizerType,
    val visualizerFormulaLabel: String
)

data class QuizQuestion(
    val id: String,
    val subject: Subject,
    val classLevel: ClassLevel,
    val level: TestLevel,
    val chapterTag: String,
    val questionText: String,
    val options: List<String>,
    val correctIndex: Int,
    val englishSolution: String,
    val hinglishExplanation: String
)

data class MotivationalQuote(
    val text: String,
    val hinglishPunchline: String,
    val tag: String
)

data class AwardBadge(
    val id: String,
    val title: String,
    val description: String,
    val xpBonus: Int,
    val iconKey: String
)

data class JeeRank(
    val title: String,
    val minXp: Int,
    val nextXp: Int,
    val callsign: String
)

object AwardSystem {
    val ranks = listOf(
        JeeRank("Cadet 2028", 0, 300, "LVL 01"),
        JeeRank("Orbit Navigator", 300, 800, "LVL 02"),
        JeeRank("Quantum Sprinter", 800, 1600, "LVL 03"),
        JeeRank("Mains Vanguard", 1600, 3000, "LVL 04"),
        JeeRank("Advanced Titan", 3000, 5000, "LVL 05"),
        JeeRank("IITian 2028 Commander", 5000, 10000, "MAX RANK")
    )

    val badges = listOf(
        AwardBadge("cadet_init", "Mission Activated", "Initialized Ravish Yadav's JEE 2028 Command Center", 50, "ROCKET"),
        AwardBadge("streak_3", "3-Day Ignition", "Completed daily PCM targets for 3 days", 100, "FLAME"),
        AwardBadge("streak_7", "7-Day Orbital Lock", "Maintained an unbroken 7-day study streak", 250, "BOLT"),
        AwardBadge("task_10", "Discipline Engine", "Checked off 10 planned PCM tasks", 150, "CHECK"),
        AwardBadge("test_mains", "Mains Contender", "Completed a JEE Mains level mock test", 150, "TARGET"),
        AwardBadge("test_advanced", "IIT Topper Mindset", "Conquered a JEE Advanced level challenge", 300, "TROPHY"),
        AwardBadge("pcm_scholar", "PCM All-Rounder", "Studied chapters across Physics, Chemistry & Math", 200, "ATOM")
    )

    fun rankForXp(xp: Int): JeeRank =
        ranks.lastOrNull { xp >= it.minXp } ?: ranks.first()

    fun evaluateNewBadges(
        currentUnlocked: List<String>,
        tasksCompleted: Int,
        testsTaken: Int,
        streakDays: Int,
        tookAdvancedTest: Boolean,
        studiedSubjectsCount: Int
    ): List<String> {
        val updated = currentUnlocked.toMutableSet()
        updated.add("cadet_init")
        if (streakDays >= 3) updated.add("streak_3")
        if (streakDays >= 7) updated.add("streak_7")
        if (tasksCompleted >= 10) updated.add("task_10")
        if (testsTaken >= 1) updated.add("test_mains")
        if (tookAdvancedTest) updated.add("test_advanced")
        if (studiedSubjectsCount >= 3) updated.add("pcm_scholar")
        return updated.toList()
    }
}

object MotivationalQuotes {
    val quotes = listOf(
        MotivationalQuote(
            "Every single numerical you solve today builds the rank that opens IIT gates in 2028.",
            "Aaj ka ek extra solved PYQ, 2028 mein hazaaron rank upar le jaayega — rukna mana hai, Ravish!",
            "RANK BUILDER"
        ),
        MotivationalQuote(
            "Toppers don't wait for motivation; they execute their daily PCM checklist at the same hour every day.",
            "Mood ka wait mat kar bhai — syllabus aur target dekh, aur bas shuru ho ja!",
            "CONSISTENCY"
        ),
        MotivationalQuote(
            "Hard concepts feel heavy only until you visualize how nature writes the equation.",
            "Physics aur Calculus tab tak tough lagte hain jab tak picture dimaag mein clear na ho — samajh aa gaya toh game khatam!",
            "CONCEPT CLARITY"
        ),
        MotivationalQuote(
            "2028 seems far only to those who waste 2026 and 2027. Champions lock Class 11 basics now.",
            "Class 11 strong kar liya toh Class 12 aur JEE Advanced dono makkhan lagenge!",
            "FOUNDATION"
        ),
        MotivationalQuote(
            "Mistakes in mock tests are cheap tuition fees; mistakes in the exam hall are expensive.",
            "Mock test mein galti hona best cheez hai — har galat question ek naya concept sikhata hai!",
            "TEST MASTERY"
        ),
        MotivationalQuote(
            "Discipline is doing the difficult organic reaction or integration set even when you feel tired.",
            "Jab sab so rahe honge tab tera revision tujhe Top 1000 mein laayega!",
            "IITIAN GRIT"
        )
    )
}
