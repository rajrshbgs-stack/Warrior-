package com.example.data.model

object SyllabusRepository {
    val allChapters: List<ChapterNote> by lazy {
        PhysicsSyllabusData.chapters + ChemistrySyllabusData.chapters + MathSyllabusData.chapters
    }
}

object QuestionBankData {
    val curatedQuestions: List<QuizQuestion> = listOf(
        // PHYSICS - BOARD, MAINS, ADVANCED
        QuizQuestion(
            id = "q_phy_b1", subject = Subject.PHYSICS, classLevel = ClassLevel.CLASS_11,
            level = TestLevel.BOARD, chapterTag = "Motion in a Plane",
            questionText = "A projectile is fired at angle θ with horizontal. At the highest point of its trajectory, what is the angle between its velocity and acceleration?",
            options = listOf("0°", "45°", "90°", "180°"),
            correctIndex = 2,
            englishSolution = "At the highest point, vertical velocity vy = 0, so velocity is purely horizontal (vx = u cosθ). Acceleration due to gravity g acts vertically downward. Hence angle = 90°.",
            hinglishExplanation = "Top point par vertical speed zero hoti hai, toh ball sirf horizontal chal rahi hoti hai aur gravity neeche kheench rahi hai — dono ke beech 90° angle banta hai!"
        ),
        QuizQuestion(
            id = "q_phy_b2", subject = Subject.PHYSICS, classLevel = ClassLevel.CLASS_12,
            level = TestLevel.BOARD, chapterTag = "Electrostatics",
            questionText = "What is the net electric flux through a closed spherical surface enclosing an electric dipole of dipole moment p?",
            options = listOf("p / ε₀", "2q / ε₀", "Zero", "q / 4πε₀"),
            correctIndex = 2,
            englishSolution = "By Gauss's Law, Φ = q_enclosed / ε₀. A dipole has +q and -q, so net enclosed charge = +q - q = 0. Therefore net flux is zero.",
            hinglishExplanation = "Dipole mein +q aur -q dono hote hain, toh total enclosed charge zero hua. Gauss Law se Φ = 0/ε₀ = Zero!"
        ),
        QuizQuestion(
            id = "q_phy_m1", subject = Subject.PHYSICS, classLevel = ClassLevel.CLASS_11,
            level = TestLevel.MAINS, chapterTag = "Rotational Motion",
            questionText = "A solid sphere rolls without slipping down an inclined plane of angle 30°. What is its linear acceleration down the incline?",
            options = listOf("g / 2", "5g / 14", "g / 3", "2g / 7"),
            correctIndex = 1,
            englishSolution = "a = g sinθ / (1 + k²/R²). For solid sphere, k²/R² = 2/5 and sin 30° = 1/2. Thus a = (g/2) / (1 + 2/5) = (g/2) / (7/5) = 5g/14.",
            hinglishExplanation = "Rolling acceleration formula a = g sinθ / (1 + I/mR²) lagao! Solid sphere ke liye I/mR² = 2/5 aur sin30° = ½, seedha 5g/14 mil gaya!"
        ),
        QuizQuestion(
            id = "q_phy_m2", subject = Subject.PHYSICS, classLevel = ClassLevel.CLASS_12,
            level = TestLevel.MAINS, chapterTag = "Modern Physics",
            questionText = "In a hydrogen atom, what is the ratio of kinetic energy to total energy of an electron in the nth Bohr orbit?",
            options = listOf("1 : 1", "1 : -1", "2 : -1", "-1 : 2"),
            correctIndex = 1,
            englishSolution = "In Bohr's model, KE = +13.6/n² eV while Total Energy E = -13.6/n² eV. Thus KE : E = 1 : -1.",
            hinglishExplanation = "Bohr orbit mein KE = -TE hota hai (magnitude same, bas TE negative hoti hai). Toh ratio 1 : -1!"
        ),
        QuizQuestion(
            id = "q_phy_a1", subject = Subject.PHYSICS, classLevel = ClassLevel.CLASS_11,
            level = TestLevel.ADVANCED, chapterTag = "Thermodynamics",
            questionText = "One mole of an ideal monoatomic gas undergoes a process P = P₀ - αV (α > 0). The maximum temperature attained by the gas during this process is:",
            options = listOf("P₀² / (4αR)", "P₀² / (2αR)", "P₀² / (αR)", "3P₀² / (4αR)"),
            correctIndex = 0,
            englishSolution = "T = PV/R = (P₀V - αV²)/R. Setting dT/dV = 0 gives V = P₀/(2α). Substituting back yields T_max = P₀² / (4αR).",
            hinglishExplanation = "Ideal gas hai toh T = PV/R likho -> T = (P₀V - αV²)/R. Yeh ek downward parabola hai jiski max value vertex V = P₀/(2α) par P₀²/(4αR) aati hai!"
        ),
        QuizQuestion(
            id = "q_phy_a2", subject = Subject.PHYSICS, classLevel = ClassLevel.CLASS_12,
            level = TestLevel.ADVANCED, chapterTag = "Electromagnetic Induction",
            questionText = "A conducting rod of length L rotates with angular speed ω about one end in a uniform magnetic field B parallel to the axis of rotation. The EMF between its center and tip is:",
            options = listOf("½ BωL²", "⅜ BωL²", "⅛ BωL²", "¼ BωL²"),
            correctIndex = 1,
            englishSolution = "∫_{L/2}^{L} B(ωr)dr = ½Bω(L² - L²/4) = ⅜ BωL².",
            hinglishExplanation = "Poori rod par ½BωL² hota hai, center tak ½Bω(L/2)² = ⅛BωL². Center se tip ke beech difference = ½ - ⅛ = ⅜ BωL²!"
        ),

        // CHEMISTRY - BOARD, MAINS, ADVANCED
        QuizQuestion(
            id = "q_chem_b1", subject = Subject.CHEMISTRY, classLevel = ClassLevel.CLASS_11,
            level = TestLevel.BOARD, chapterTag = "Chemical Bonding",
            questionText = "According to VSEPR theory, what is the shape of XeF₄?",
            options = listOf("Tetrahedral", "Square Planar", "See-saw", "Octahedral"),
            correctIndex = 1,
            englishSolution = "Xe has 8 valence electrons: 4 bond pairs + 2 lone pairs => Steric number 6 (sp³d², octahedral geometry). With 2 lone pairs opposite each other, the shape is Square Planar.",
            hinglishExplanation = "Xe ke 8 valence e⁻ mein se 4 F ke saath bond aur 2 lone pair bache! Total 6 -> Octahedral arrangement, 2 lone pair upar-neeche toh shape Square Planar!"
        ),
        QuizQuestion(
            id = "q_chem_b2", subject = Subject.CHEMISTRY, classLevel = ClassLevel.CLASS_12,
            level = TestLevel.BOARD, chapterTag = "Biomolecules",
            questionText = "Which of the following disaccharides is a NON-REDUCING sugar?",
            options = listOf("Maltose", "Lactose", "Sucrose", "Cellobiose"),
            correctIndex = 2,
            englishSolution = "In sucrose, the glycosidic linkage connects C1 of α-D-glucose and C2 of β-D-fructose, locking both anomeric carbons so no free aldehyde/ketone group can form.",
            hinglishExplanation = "Sucrose mein dono reducing carbons (glucose ka C1 aur fructose ka C2) lock ho jaate hain — isliye yeh non-reducing sugar hai!"
        ),
        QuizQuestion(
            id = "q_chem_m1", subject = Subject.CHEMISTRY, classLevel = ClassLevel.CLASS_11,
            level = TestLevel.MAINS, chapterTag = "Chemical Bonding & MOT",
            questionText = "Which of the following species is paramagnetic according to Molecular Orbital Theory?",
            options = listOf("N₂", "CO", "O₂²⁻", "B₂"),
            correctIndex = 3,
            englishSolution = "B₂ has 10 electrons: σ1s² σ*1s² σ2s² σ*2s² (π2px¹ = π2py¹), giving 2 unpaired electrons, hence paramagnetic. N₂ (14), CO (14), and O₂²⁻ (18) have all paired electrons.",
            hinglishExplanation = "10 electrons wale B2 mein 2121 order lagta hai, toh π2px aur π2py mein 1-1 unpaired electron reh jaata hai — isliye B2 paramagnetic hai!"
        ),
        QuizQuestion(
            id = "q_chem_m2", subject = Subject.CHEMISTRY, classLevel = ClassLevel.CLASS_12,
            level = TestLevel.MAINS, chapterTag = "Chemical Kinetics",
            questionText = "For a first-order reaction, how much time is required for 87.5% completion compared to its half-life (t₁/₂)?",
            options = listOf("2 t₁/₂", "3 t₁/₂", "4 t₁/₂", "8 t₁/₂"),
            correctIndex = 1,
            englishSolution = "87.5% complete means 12.5% = (1/2)³ remains. Since each half-life halves the remaining reactant, it takes 3 half-lives (3 t₁/₂).",
            hinglishExplanation = "50% -> 1 half life, 75% -> 2 half lives, 87.5% (bacha 12.5% = 1/8 = (1/2)³) -> seedha 3 t₁/₂!"
        ),
        QuizQuestion(
            id = "q_chem_a1", subject = Subject.CHEMISTRY, classLevel = ClassLevel.CLASS_11,
            level = TestLevel.ADVANCED, chapterTag = "GOC & Aromaticity",
            questionText = "Which of the following compounds will undergo the fastest SN1 solvolysis in aqueous ethanol?",
            options = listOf("1-Bromobutane", "Benzyl bromide", "3-Bromo-1-butene", "1-Bromo-1-methylcyclohexane"),
            correctIndex = 3,
            englishSolution = "Wait: compare resonance-stabilized 1° benzyl/allyl vs 3° carbocation! 1-Bromo-1-methylcyclohexane forms a 3° carbocation (also hyperconjugated with 7 α-H), whereas benzyl bromide forms a 1° benzylic carbocation which is slightly less or comparable; actually 3° alkyl with 7 α-H vs 2° allylic (3-bromo-1-butene): 3° alkyl carbocation solvolysis is faster than 1° benzylic!",
            hinglishExplanation = "SN1 rate seedha Carbocation stability par depend karta hai! 1-Bromo-1-methylcyclohexane 3° carbocation (7 α-H) banata hai jo 1° benzylic se bhi fast solvolysis deta hai."
        ),
        QuizQuestion(
            id = "q_chem_a2", subject = Subject.CHEMISTRY, classLevel = ClassLevel.CLASS_12,
            level = TestLevel.ADVANCED, chapterTag = "Electrochemistry",
            questionText = "Given E°(Fe³⁺/Fe²⁺) = +0.77 V and E°(Fe²⁺/Fe) = -0.44 V, what is E°(Fe³⁺/Fe)?",
            options = listOf("+0.33 V", "-0.04 V", "+0.11 V", "-0.33 V"),
            correctIndex = 1,
            englishSolution = "Use ΔG° = -nFE°: n₃E₃° = n₁E₁° + n₂E₂° => 3E° = 1(0.77) + 2(-0.44) = 0.77 - 0.88 = -0.11 V => E° = -0.037 ≈ -0.04 V.",
            hinglishExplanation = "Kabhi E° direct add mat karna! n*E° add karo: 3*E° = 1*(0.77) + 2*(-0.44) = -0.11 -> E° = -0.04 V!"
        ),

        // MATHEMATICS - BOARD, MAINS, ADVANCED
        QuizQuestion(
            id = "q_math_b1", subject = Subject.MATHEMATICS, classLevel = ClassLevel.CLASS_11,
            level = TestLevel.BOARD, chapterTag = "Complex Numbers",
            questionText = "What is the value of i²⁰²⁸ + ω²⁰²⁸ (where ω is a non-real cube root of unity)?",
            options = listOf("0", "1", "2", "-1"),
            correctIndex = 2,
            englishSolution = "2028 is divisible by both 4 (2028 = 4×507) and 3 (2+0+2+8 = 12). Thus i²⁰²⁸ = 1 and ω²⁰²⁸ = 1, so sum = 1 + 1 = 2.",
            hinglishExplanation = "2028 number 4 aur 3 dono se divide hota hai! Toh i²⁰²⁸ = 1 aur ω²⁰²⁸ = 1. Answer = 1 + 1 = 2 (tera JEE year lucky hai!)."
        ),
        QuizQuestion(
            id = "q_math_b2", subject = Subject.MATHEMATICS, classLevel = ClassLevel.CLASS_12,
            level = TestLevel.BOARD, chapterTag = "Matrices & Determinants",
            questionText = "If A is a 3×3 square matrix with |A| = 5, what is the value of |2A|?",
            options = listOf("10", "20", "40", "25"),
            correctIndex = 2,
            englishSolution = "For an n×n matrix, |kA| = k^n |A|. Here n = 3, k = 2, so |2A| = 2³ × 5 = 8 × 5 = 40.",
            hinglishExplanation = "Determinant se constant nikalne par power mein order lagta hai: |2A| = 2³ |A| = 8 × 5 = 40!"
        ),
        QuizQuestion(
            id = "q_math_m1", subject = Subject.MATHEMATICS, classLevel = ClassLevel.CLASS_11,
            level = TestLevel.MAINS, chapterTag = "Conic Sections",
            questionText = "If one end of a focal chord of the parabola y² = 16x is at (1, 4), the coordinates of the other end are:",
            options = listOf("(16, -16)", "(4, -8)", "(16, 16)", "(1, -4)"),
            correctIndex = 0,
            englishSolution = "Here 4a = 16 => a = 4. Parametric point (at₁², 2at₁) = (1, 4) => t₁ = 1/2. For focal chord t₁t₂ = -1 => t₂ = -2. Other end = (4(-2)², 8(-2)) = (16, -16).",
            hinglishExplanation = "Focal chord ka magic formula: t₁t₂ = -1! Pehle point se t₁ = 1/2 nikla, toh t₂ = -2 hoga. Point (at₂², 2at₂) = (16, -16)!"
        ),
        QuizQuestion(
            id = "q_math_m2", subject = Subject.MATHEMATICS, classLevel = ClassLevel.CLASS_12,
            level = TestLevel.MAINS, chapterTag = "Definite Integrals",
            questionText = "Evaluate the definite integral ∫₀^(π/2) [sin²x / (sin x + cos x)] dx:",
            options = listOf("(1/√2) ln(√2 + 1)", "π / 4", "ln(√2 + 1)", "1 / √2"),
            correctIndex = 0,
            englishSolution = "Using King's Property I = ∫₀^(π/2) [cos²x / (sin x + cos x)] dx. Adding both: 2I = ∫₀^(π/2) [1 / (sin x + cos x)] dx = (1/√2) ∫₀^(π/2) sec(x - π/4) dx = √2 ln(√2 + 1). Hence I = (1/√2) ln(√2 + 1).",
            hinglishExplanation = "King's Property lagate hi sin²x + cos²x = 1 ban jaata hai numerator mein! Fir ∫1/(sinx+cosx) ko √2 cos(x-π/4) likh kar seedha answer (1/√2) ln(√2 + 1)!"
        ),
        QuizQuestion(
            id = "q_math_a1", subject = Subject.MATHEMATICS, classLevel = ClassLevel.CLASS_11,
            level = TestLevel.ADVANCED, chapterTag = "Sequences & Inequalities",
            questionText = "For positive real numbers a, b, c satisfying abc = 8, the minimum value of (a + 2)(b + 2)(c + 2) is:",
            options = listOf("27", "64", "32", "16"),
            correctIndex = 1,
            englishSolution = "By AM ≥ GM: (a+2)/2 ≥ √(2a), (b+2)/2 ≥ √(2b), (c+2)/2 ≥ √(2c). Multiplying all three gives (a+2)(b+2)(c+2)/8 ≥ √(8abc) = √64 = 8 => Product ≥ 64 (at a=b=c=2).",
            hinglishExplanation = "Symmetric inequality dekhte hi a = b = c = 2 check karo (2×2×2 = 8)! (2+2)(2+2)(2+2) = 64, aur AM≥GM se prove bhi ho gaya!"
        ),
        QuizQuestion(
            id = "q_math_a2", subject = Subject.MATHEMATICS, classLevel = ClassLevel.CLASS_12,
            level = TestLevel.ADVANCED, chapterTag = "Vector & 3D Geometry",
            questionText = "If |a| = 1, |b| = 2, |c| = 3 and a + b + c = 0, what is the value of a·b + b·c + c·a?",
            options = listOf("-7", "-14", "7", "-6"),
            correctIndex = 0,
            englishSolution = "Squaring (a + b + c) = 0 gives |a|² + |b|² + |c|² + 2(a·b + b·c + c·a) = 0 => 1 + 4 + 9 + 2S = 0 => S = -7.",
            hinglishExplanation = "Classic trick: (a+b+c)² = 0 karo -> 1² + 2² + 3² + 2(a·b + b·c + c·a) = 0 -> 14 + 2S = 0 -> S = -7!"
        )
    )

    fun filterQuestions(
        level: TestLevel,
        subjectFilter: TestSubjectFilter,
        classLevel: ClassLevel
    ): List<QuizQuestion> {
        val exact = curatedQuestions.filter { q ->
            q.level == level &&
                (subjectFilter == TestSubjectFilter.FULL_PCM || q.subject.name == subjectFilter.name) &&
                (classLevel == ClassLevel.BOTH || q.classLevel == classLevel)
        }
        if (exact.isNotEmpty()) return exact
        val levelAndSubject = curatedQuestions.filter { q ->
            q.level == level &&
                (subjectFilter == TestSubjectFilter.FULL_PCM || q.subject.name == subjectFilter.name)
        }
        if (levelAndSubject.isNotEmpty()) return levelAndSubject
        return curatedQuestions.filter {
            subjectFilter == TestSubjectFilter.FULL_PCM || it.subject.name == subjectFilter.name
        }.ifEmpty { curatedQuestions }
    }
}
