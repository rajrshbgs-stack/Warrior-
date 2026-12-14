package com.example.data.model

object MathSyllabusData {
    val chapters: List<ChapterNote> = listOf(
        // Class 11 Mathematics
        ChapterNote(
            id = "math_11_01", subject = Subject.MATHEMATICS, classLevel = ClassLevel.CLASS_11, unitNumber = 1,
            title = "Sets, Relations & Functions", jeeWeightage = "HIGH",
            englishNotes = "Number of relations from A(m) to B(n) is 2^(mn). Equivalence relation = Reflexive + Symmetric + Transitive. Domain checks: denominator ≠ 0, even root ≥ 0, log argument > 0, base > 0 & ≠ 1.",
            hinglishNotes = "Domain aur Range poori Calculus ki neev hai! Bas 3 golden rules check karo: denominator zero na ho, root ke andar negative na aaye, aur log ke andar strictly positive ho!",
            keyFormulas = listOf("n(A ∪ B) = n(A) + n(B) - n(A ∩ B)", "Equivalence = R + S + T", "Functions from A(m) to B(n) = n^m"),
            visualizerType = VisualizerType.CALCULUS_DERIVATIVE_INTEGRAL,
            visualizerFormulaLabel = "Function Mapping y = f(x) Domain & Range"
        ),
        ChapterNote(
            id = "math_11_02", subject = Subject.MATHEMATICS, classLevel = ClassLevel.CLASS_11, unitNumber = 2,
            title = "Trigonometric Functions & Equations", jeeWeightage = "HIGH",
            englishNotes = "Compound & transformation formulas convert sums to products and back. Principal & general solutions: sin θ = sin α => θ = nπ + (-1)^n α; cos θ = cos α => θ = 2nπ ± α. Range of a sinθ + b cosθ is [-√(a²+b²), √(a²+b²)].",
            hinglishNotes = "Trigonometry ke formulas bina yaad kiye Calculus nahi hilegi! Range wala shortcut √(a²+b²) aur 2sinAcosB formulas daily subah 5 minute revise karo, speed 3x ho jaayegi.",
            keyFormulas = listOf("sin(A±B) = sinA cosB ± cosA sinB", "1 + tan²θ = sec²θ", "|a sinθ + b cosθ| ≤ √(a²+b²)"),
            visualizerType = VisualizerType.SHM_OSCILLATION_WAVE,
            visualizerFormulaLabel = "Unit Circle Phase & Harmonic Wave sin(ωt)"
        ),
        ChapterNote(
            id = "math_11_03", subject = Subject.MATHEMATICS, classLevel = ClassLevel.CLASS_11, unitNumber = 3,
            title = "Complex Numbers & Quadratic Equations", jeeWeightage = "VERY HIGH",
            englishNotes = "Euler form z = r e^(iθ) rotates vectors by θ. Cube roots of unity: 1 + ω + ω² = 0, ω³ = 1. Triangle inequality |z₁ + z₂| ≤ |z₁| + |z₂|. Quadratic ax²+bx+c=0 location of roots uses D ≥ 0, af(k), and -b/2a.",
            hinglishNotes = "Complex numbers ko sirf x + iy mat samjho — yeh Argand plane mein 2D vectors aur rotation hain! Multiplication by i matlab 90° anti-clockwise rotation. Location of roots ke 3 condition (D, af(k), -b/2a) Advanced ke favourite hain.",
            keyFormulas = listOf("z = r(cosθ + i sinθ) = r e^(iθ)", "z·z̄ = |z|²", "1 + ω + ω² = 0", "α + β = -b/a, αβ = c/a"),
            visualizerType = VisualizerType.CONIC_VECTOR_GEOMETRY,
            visualizerFormulaLabel = "Argand Rotation z₂ = z₁ · e^(iθ) & Locus"
        ),
        ChapterNote(
            id = "math_11_04", subject = Subject.MATHEMATICS, classLevel = ClassLevel.CLASS_11, unitNumber = 4,
            title = "Permutations, Combinations & Binomial Theorem", jeeWeightage = "VERY HIGH",
            englishNotes = "Beggar's / Stars-and-Bars: non-negative integer solutions of x₁+..+x_r = n is C(n+r-1, r-1). Derangement D_n = n!(1 - 1/1! + 1/2! - ...). Binomial general term T_{r+1} = C(n,r) x^(n-r) y^r.",
            hinglishNotes = "P&C mein sochne ka tareeka: 'Gap Method' jab cheezein saath NA rakhni ho, 'Tie Method' jab saath rakhni ho, aur 'Distribution' ke liye Beggar's method! Binomial mein T_{r+1} likhte hi har term aur coefficient question ban jaata hai.",
            keyFormulas = listOf("ⁿP_r = n!/(n-r)!", "ⁿC_r + ⁿC_{r-1} = ⁿ⁺¹C_r", "T_{r+1} = ⁿC_r a^(n-r) b^r", "D₄ = 9, D₅ = 44"),
            visualizerType = VisualizerType.CALCULUS_DERIVATIVE_INTEGRAL,
            visualizerFormulaLabel = "Binomial Expansion & Coefficient Curve"
        ),
        ChapterNote(
            id = "math_11_05", subject = Subject.MATHEMATICS, classLevel = ClassLevel.CLASS_11, unitNumber = 5,
            title = "Sequences & Series", jeeWeightage = "HIGH",
            englishNotes = "AM ≥ GM ≥ HM for positive numbers (equality when all terms equal). Method of Difference (Telescoping V_n - V_{n-1}) solves most JEE series. AGP sum uses multiply-by-r and subtract.",
            hinglishNotes = "Jab bhi weird series dikhe, sabse pehle Telescoping (V_r - V_{r-1}) try karo! Aur maxima-minima wale algebra questions mein AM ≥ GM lagane se bina differentiation answer milta hai.",
            keyFormulas = listOf("S_n(AP) = n/2[2a + (n-1)d]", "S_∞(GP) = a/(1-r), |r|<1", "AM ≥ GM ≥ HM", "Σk² = n(n+1)(2n+1)/6"),
            visualizerType = VisualizerType.CALCULUS_DERIVATIVE_INTEGRAL,
            visualizerFormulaLabel = "Series Partial Sum Convergence"
        ),
        ChapterNote(
            id = "math_11_06", subject = Subject.MATHEMATICS, classLevel = ClassLevel.CLASS_11, unitNumber = 6,
            title = "Straight Lines & Circles", jeeWeightage = "VERY HIGH",
            englishNotes = "Distance of point (x₁, y₁) from ax+by+c=0 is |ax₁+by₁+c|/√(a²+b²). Family of lines L₁ + λL₂ = 0. Circle: x² + y² + 2gx + 2fy + c = 0 has center (-g,-f) and radius √(g²+f²-c). Tangent condition: p = r.",
            hinglishNotes = "Coordinate Geometry mein figure zaroor banao — 50% geometry toh diagram dekhte hi solve ho jaati hai! Circle mein tangent ka ek hi golden rule: Center se line ki perpendicular distance = Radius!",
            keyFormulas = listOf("tanθ = |(m₁ - m₂)/(1 + m₁m₂)|", "d = |ax₁+by₁+c|/√(a²+b²)", "r = √(g²+f²-c)", "Tangent: T = 0"),
            visualizerType = VisualizerType.CONIC_VECTOR_GEOMETRY,
            visualizerFormulaLabel = "Line Distance, Slope & Circle Tangency"
        ),
        ChapterNote(
            id = "math_11_07", subject = Subject.MATHEMATICS, classLevel = ClassLevel.CLASS_11, unitNumber = 7,
            title = "Conic Sections (Parabola, Ellipse, Hyperbola)", jeeWeightage = "VERY HIGH",
            englishNotes = "SP = e·PM defines all conics (e=1 Parabola, e<1 Ellipse, e>1 Hyperbola). Parabola y² = 4ax has parametric (at², 2at) and focal chord t₁t₂ = -1. Ellipse x²/a² + y²/b² = 1: b² = a²(1-e²), tangent y = mx ± √(a²m²+b²).",
            hinglishNotes = "Conics mein saare formulas parametric form mein yaad karo! Parabola ka (at², 2at) aur Ellipse ka (a cosθ, b sinθ) bahut clean hai. Focal chord t₁t₂ = -1 aur T = 0 tangent har saal aate hain.",
            keyFormulas = listOf("y² = 4ax: t₁t₂ = -1 (Focal chord)", "Ellipse: b² = a²(1 - e²)", "Hyperbola: b² = a²(e² - 1)", "Director Circle: x²+y² = a²+b²"),
            visualizerType = VisualizerType.CONIC_VECTOR_GEOMETRY,
            visualizerFormulaLabel = "Focus-Directrix Locus: SP = e · PM"
        ),
        ChapterNote(
            id = "math_11_08", subject = Subject.MATHEMATICS, classLevel = ClassLevel.CLASS_11, unitNumber = 8,
            title = "Limits, Continuity & Basic Derivatives", jeeWeightage = "VERY HIGH",
            englishNotes = "Standard limits: lim (sin x)/x = 1, lim (1 + f(x))^(g(x)) = e^(lim f·g) for 1^∞ form. L'Hôpital's rule applies strictly to 0/0 or ∞/∞. Taylor expansions save massive time over repeated L'Hôpital.",
            hinglishNotes = "1^∞ indeterminate form JEE ka favourite hai! Seedha e^(lim (base - 1)*power) lagao — 10 second mein answer! Aur sin x = x - x³/6, cos x = 1 - x²/2 expansions yaad rakhna, L'Hôpital se 5x fast hain.",
            keyFormulas = listOf("lim_{x->0} (sin x)/x = 1", "1^∞ -> exp(lim (f(x)-1)g(x))", "lim_{x->0} (e^x - 1)/x = 1"),
            visualizerType = VisualizerType.CALCULUS_DERIVATIVE_INTEGRAL,
            visualizerFormulaLabel = "Secant -> Tangent Limit: lim Δy/Δx"
        ),
        ChapterNote(
            id = "math_11_09", subject = Subject.MATHEMATICS, classLevel = ClassLevel.CLASS_11, unitNumber = 9,
            title = "Statistics & Probability Basics", jeeWeightage = "MEDIUM",
            englishNotes = "Variance σ² = (Σx_i²)/n - (x̄)². Adding a constant shifts mean but leaves variance unchanged; multiplying by k scales variance by k². Conditional probability P(A|B) = P(A∩B)/P(B).",
            hinglishNotes = "Statistics JEE Mains mein 100% 1 sawal deta hai! Bas Variance ka shortcut σ² = Mean of Squares - Square of Mean rat lo aur shift/scale property yaad rakho.",
            keyFormulas = listOf("σ² = Σx_i²/n - x̄²", "Var(aX + b) = a² Var(X)", "P(A∪B) = P(A)+P(B)-P(A∩B)"),
            visualizerType = VisualizerType.CALCULUS_DERIVATIVE_INTEGRAL,
            visualizerFormulaLabel = "Distribution Spread & Variance σ²"
        ),

        // Class 12 Mathematics
        ChapterNote(
            id = "math_12_01", subject = Subject.MATHEMATICS, classLevel = ClassLevel.CLASS_12, unitNumber = 1,
            title = "Inverse Trigonometric Functions", jeeWeightage = "MEDIUM",
            englishNotes = "Principal ranges: sin⁻¹x ∈ [-π/2, π/2], cos⁻¹x ∈ [0, π], tan⁻¹x ∈ (-π/2, π/2). Identities: sin⁻¹x + cos⁻¹x = π/2; tan⁻¹x + tan⁻¹y = tan⁻¹((x+y)/(1-xy)) when xy < 1.",
            hinglishNotes = "ITF mein sabse bada trap hai principal value branch! sin⁻¹(sin 4) ko kabhi 4 mat likhna — pehle 4 radian ko [-π/2, π/2] mein lao (π - 4)! Aur tan⁻¹x + tan⁻¹y mein xy < 1 check karna mat bhoolna.",
            keyFormulas = listOf("sin⁻¹x + cos⁻¹x = π/2", "tan⁻¹x + tan⁻¹y (xy<1)", "2tan⁻¹x = sin⁻¹(2x/(1+x²))"),
            visualizerType = VisualizerType.SHM_OSCILLATION_WAVE,
            visualizerFormulaLabel = "Principal Branch Inversion & Wave Symmetry"
        ),
        ChapterNote(
            id = "math_12_02", subject = Subject.MATHEMATICS, classLevel = ClassLevel.CLASS_12, unitNumber = 2,
            title = "Matrices & Determinants", jeeWeightage = "VERY HIGH",
            englishNotes = "A·adj(A) = |A|I; |adj(A)| = |A|^(n-1); |kA| = k^n |A|. Cayley-Hamilton: every square matrix satisfies its own characteristic equation |A - λI| = 0. Cramer's rule solves linear systems AX = B.",
            hinglishNotes = "Matrices & Determinants JEE Mains mein har paper mein 2 sawal deta hai! |adj(A)| = |A|^(n-1) aur |kA| = k^n |A| ke powers mein galti mat karna. Cayley-Hamilton se A^10 jaise high powers turant nikalte hain.",
            keyFormulas = listOf("A⁻¹ = adj(A)/|A|", "|adj(A)| = |A|^(n-1)", "|A·B| = |A||B|", "(AB)⁻¹ = B⁻¹A⁻¹"),
            visualizerType = VisualizerType.CONIC_VECTOR_GEOMETRY,
            visualizerFormulaLabel = "Linear Transformation & Determinant Area Scaling"
        ),
        ChapterNote(
            id = "math_12_03", subject = Subject.MATHEMATICS, classLevel = ClassLevel.CLASS_12, unitNumber = 3,
            title = "Continuity, Differentiability & AOD", jeeWeightage = "VERY HIGH",
            englishNotes = "Differentiability implies Continuity; check LHD = RHD at sharp corners and |f(x)| zeros. AOD: Rolle's & LMVT theorems; increasing f'(x) ≥ 0; local extrema f'(c)=0, f''(c)<0 (max). Tangent & Normal slopes m_T·m_N = -1.",
            hinglishNotes = "Sharp corner matlab Non-differentiable! Modulus |g(x)| jahan zero ho aur sign change kare wahan sharp corner banta hai. Maxima-Minima mein f'(x) = 0 ka sign chart banao — saare inflection aur extrema clear ho jaate hain.",
            keyFormulas = listOf("LHL = RHL = f(a)", "LHD = RHD", "LMVT: f'(c) = (f(b)-f(a))/(b-a)", "m_T · m_N = -1"),
            visualizerType = VisualizerType.CALCULUS_DERIVATIVE_INTEGRAL,
            visualizerFormulaLabel = "Tangent Slope f'(x) & Local Extrema f'(c)=0"
        ),
        ChapterNote(
            id = "math_12_04", subject = Subject.MATHEMATICS, classLevel = ClassLevel.CLASS_12, unitNumber = 4,
            title = "Indefinite & Definite Integrals + Area", jeeWeightage = "VERY HIGH",
            englishNotes = "King's Property: ∫_a^b f(x)dx = ∫_a^b f(a+b-x)dx solves 70% of JEE definite integrals! Leibniz Rule differentiates under the integral sign: d/dx ∫_{g(x)}^{h(x)} f(t)dt = f(h)h' - f(g)g'.",
            hinglishNotes = "King's Property ∫f(x) = ∫f(a+b-x) definite integration ka Brahmastra hai! Jab bhi limits dekh ke mushkil lage, King lagao aur dono integrals ko ADD kar do! Area under curves mein vertical ya horizontal strip clear draw karo.",
            keyFormulas = listOf("∫_a^b f(x)dx = ∫_a^b f(a+b-x)dx", "∫e^x[f(x)+f'(x)]dx = e^x f(x)", "Wallis Formula", "Leibniz Rule"),
            visualizerType = VisualizerType.CALCULUS_DERIVATIVE_INTEGRAL,
            visualizerFormulaLabel = "Riemann Sum & Definite Area ∫_a^b f(x)dx"
        ),
        ChapterNote(
            id = "math_12_05", subject = Subject.MATHEMATICS, classLevel = ClassLevel.CLASS_12, unitNumber = 5,
            title = "Differential Equations", jeeWeightage = "HIGH",
            englishNotes = "Order = highest derivative; Degree = power of highest derivative after removing radicals. Linear ODE: dy/dx + Py = Q has Integrating Factor IF = e^(∫P dx) and solution y·IF = ∫(Q·IF)dx + C. Bernoulli reduces via z = y^(1-n).",
            hinglishNotes = "JEE Mains ka pakka +4 chapter! Bas 3 patterns pehchano: Variable Separable, Homogeneous (y=vx), ya Linear ODE (IF = e^∫Pdx). Exact differential combinations d(xy), d(y/x) dikhte hi 2 line mein answer aata hai!",
            keyFormulas = listOf("IF = e^(∫P dx)", "y·IF = ∫(Q·IF)dx + C", "d(x/y) = (ydx - xdy)/y²"),
            visualizerType = VisualizerType.CALCULUS_DERIVATIVE_INTEGRAL,
            visualizerFormulaLabel = "Slope Field & Integral Solution Curve y(x)"
        ),
        ChapterNote(
            id = "math_12_06", subject = Subject.MATHEMATICS, classLevel = ClassLevel.CLASS_12, unitNumber = 6,
            title = "Vector Algebra & 3D Geometry", jeeWeightage = "VERY HIGH",
            englishNotes = "Scalar triple product [a b c] = a·(b×c) gives parallelepiped volume; Vector triple a×(b×c) = (a·c)b - (a·b)c. Shortest distance between skew lines = |(a₂-a₁)·(b₁×b₂)| / |b₁×b₂|. Line-plane & foot of perpendicular.",
            hinglishNotes = "Vector & 3D JEE Mains mein 2-3 sawal (8-12 marks!) akele deta hai! Shortest distance between skew lines ka formula aur Foot of Perpendicular (x-x₁)/a = (y-y₁)/b = (z-z₁)/c = -(ax₁+by₁+cz₁+d)/(a²+b²+c²) bilkul rat lo!",
            keyFormulas = listOf("a×(b×c) = (a·c)b - (a·b)c", "SD = |(a₂-a₁)·(b₁×b₂)| / |b₁×b₂|", "Lagrange: |a×b|² + (a·b)² = |a|²|b|²"),
            visualizerType = VisualizerType.CONIC_VECTOR_GEOMETRY,
            visualizerFormulaLabel = "3D Vector Resultant & Cross Product Normal"
        ),
        ChapterNote(
            id = "math_12_07", subject = Subject.MATHEMATICS, classLevel = ClassLevel.CLASS_12, unitNumber = 7,
            title = "Probability (Bayes' Theorem & Binomial Dist.)", jeeWeightage = "HIGH",
            englishNotes = "Bayes' Theorem: P(E_i|A) = P(E_i)P(A|E_i) / ΣP(E_k)P(A|E_k). Binomial distribution: P(X=r) = ⁿC_r p^r q^(n-r), Mean = np, Variance = npq.",
            hinglishNotes = "Bayes' Theorem mein tree diagram banao — numerator mein desired branch aur denominator mein saari branches ka total! Binomial distribution ke Mean = np aur Variance = npq se seedhe Mains questions aate hain.",
            keyFormulas = listOf("Bayes: P(E_i|A) = P(E_i)P(A|E_i)/P(A)", "Mean = np, Var = npq", "E(X) = Σ x_i p_i"),
            visualizerType = VisualizerType.CALCULUS_DERIVATIVE_INTEGRAL,
            visualizerFormulaLabel = "Probability Mass Distribution & Expected Value"
        )
    )
}
