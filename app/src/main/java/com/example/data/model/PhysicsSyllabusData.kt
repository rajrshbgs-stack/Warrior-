package com.example.data.model

object PhysicsSyllabusData {
    val chapters: List<ChapterNote> = listOf(
        // Class 11 Physics
        ChapterNote(
            id = "phy_11_01", subject = Subject.PHYSICS, classLevel = ClassLevel.CLASS_11, unitNumber = 1,
            title = "Units, Dimensions & Error Analysis", jeeWeightage = "HIGH",
            englishNotes = "Dimensional homogeneity requires every additive term in an equation to share identical [M L T] powers. Percentage error in Z = A^a B^b / C^c is ΔZ/Z = a(ΔA/A) + b(ΔB/B) + c(ΔC/C). Vernier & Screw Gauge least count problems appear every year in JEE Mains.",
            hinglishNotes = "Bhai yeh chapter free ke +4 marks deta hai! Bas har physical quantity ko [M, L, T] mein todna seekh lo. Error mein hamesha powers ko multiply karke sabko ADD karna hota hai — minus mat karna kabhi!",
            keyFormulas = listOf("ΔZ/Z = a(ΔA/A) + b(ΔB/B) + c(ΔC/C)", "LC (Vernier) = 1 MSD - 1 VSD", "LC (Screw Gauge) = Pitch / N"),
            visualizerType = VisualizerType.SHM_OSCILLATION_WAVE,
            visualizerFormulaLabel = "Precision & Oscillation Period T = 2π√(L/g)"
        ),
        ChapterNote(
            id = "phy_11_02", subject = Subject.PHYSICS, classLevel = ClassLevel.CLASS_11, unitNumber = 2,
            title = "Motion in a Straight Line", jeeWeightage = "CORE",
            englishNotes = "Instantaneous velocity v = dx/dt (slope of x-t graph); acceleration a = dv/dt = v(dv/dx). Area under v-t graph gives displacement, while area under a-t graph gives change in velocity Δv.",
            hinglishNotes = "Graphs se darna band karo! x-t ka slope velocity deta hai, v-t ka slope acceleration aur v-t ka area displacement deta hai. Agar acceleration constant hai toh 3 golden equations lagao; variable hai toh calculus (integration/differentiation) zindabad!",
            keyFormulas = listOf("v = u + at", "s = ut + ½at²", "v² - u² = 2as", "a = v(dv/dx)"),
            visualizerType = VisualizerType.CALCULUS_DERIVATIVE_INTEGRAL,
            visualizerFormulaLabel = "v = dx/dt (Slope) & Δx = ∫v dt (Area)"
        ),
        ChapterNote(
            id = "phy_11_03", subject = Subject.PHYSICS, classLevel = ClassLevel.CLASS_11, unitNumber = 3,
            title = "Motion in a Plane (Projectile & Vectors)", jeeWeightage = "HIGH",
            englishNotes = "Horizontal velocity ux = u cosθ stays constant (ax = 0). Vertical motion has ay = -g. Trajectory is a parabola: y = x tanθ - gx²/(2u²cos²θ). Relative velocity v_AB = v_A - v_B solves river-boat & rain-man problems cleanly.",
            hinglishNotes = "Projectile ka sabse bada secret: X aur Y direction ko alag-alag solve karo! X mein koi acceleration nahi hai toh speed constant, aur Y mein seedha g neeche kheench raha hai. Maximum height par vy = 0 hota hai, par vx = u cosθ zinda rehta hai!",
            keyFormulas = listOf("T = 2u sinθ / g", "Hmax = u² sin²θ / 2g", "R = u² sin(2θ) / g", "y = x tanθ(1 - x/R)"),
            visualizerType = VisualizerType.PROJECTILE_KINEMATICS,
            visualizerFormulaLabel = "y = x tanθ - gx² / (2u²cos²θ)"
        ),
        ChapterNote(
            id = "phy_11_04", subject = Subject.PHYSICS, classLevel = ClassLevel.CLASS_11, unitNumber = 4,
            title = "Laws of Motion & Friction", jeeWeightage = "HIGH",
            englishNotes = "Draw clean Free Body Diagrams (FBD). Constraint relations connect pulley-block accelerations via string length conservation Σ(T·a) = 0. Static friction f_s ≤ μ_s N self-adjusts; kinetic friction f_k = μ_k N opposes relative slipping.",
            hinglishNotes = "FBD banana aa gaya toh NLM khatam! Har block par kaun-kaun se force lag rahe hain bas woh arrow banao. Friction hamesha relative motion ko rokta hai, aur pulley mein string tension power zero trick ΣT·a = 0 se 5 second mein constraint mil jaata hai!",
            keyFormulas = listOf("F_net = dp/dt = ma", "f_max = μ_s N", "F_pseudo = -m a_frame", "Σ T·a = 0"),
            visualizerType = VisualizerType.CONIC_VECTOR_GEOMETRY,
            visualizerFormulaLabel = "Vector Force Resolution: F_net = ΣF_i"
        ),
        ChapterNote(
            id = "phy_11_05", subject = Subject.PHYSICS, classLevel = ClassLevel.CLASS_11, unitNumber = 5,
            title = "Work, Energy, Power & Circular Motion", jeeWeightage = "HIGH",
            englishNotes = "Work-Energy Theorem: W_all = ΔK holds even for non-conservative forces and variable forces. Conservative force F = -dU/dx. Vertical circular motion requires minimum speed √(5gR) at the bottom to complete a full loop.",
            hinglishNotes = "Jab time na pucha ho aur speed/height puchi ho, seedha Work-Energy Theorem lagao: saare forces ka work = ΔKE. Vertical circle ke bottom par √(5gR) aur top par √(gR) yaad rakhna — JEE Mains ka favourite hai!",
            keyFormulas = listOf("W_all = K_f - K_i", "F = -∇U", "P = F·v", "v_min(bottom) = √(5gR)"),
            visualizerType = VisualizerType.PROJECTILE_KINEMATICS,
            visualizerFormulaLabel = "Energy Conservation: ½mv² + mgh = Const"
        ),
        ChapterNote(
            id = "phy_11_06", subject = Subject.PHYSICS, classLevel = ClassLevel.CLASS_11, unitNumber = 6,
            title = "System of Particles & Rotational Motion", jeeWeightage = "VERY HIGH",
            englishNotes = "Parallel Axis Theorem: I = I_cm + Md². Perpendicular Axis Theorem (planar bodies): I_z = I_x + I_y. Pure rolling requires v_cm = ωR and a_cm = αR. Angular momentum L = Iω + m(r × v) is conserved when τ_ext = 0.",
            hinglishNotes = "JEE Advanced ka king chapter! Daro mat — bas translational aur rotational ka mirror mapping samjho: F -> τ, m -> I, a -> α, p -> L. Pure rolling mein bottom point ki velocity zero hoti hai aur angular momentum conservation sabse powerful tool hai!",
            keyFormulas = listOf("τ = r × F = Iα", "I = I_cm + Md²", "K_roll = ½mv²(1 + k²/R²)", "L = Iω = const (τ_ext = 0)"),
            visualizerType = VisualizerType.ELECTROMAGNETIC_ORBIT,
            visualizerFormulaLabel = "Angular Momentum L = r × p = Iω"
        ),
        ChapterNote(
            id = "phy_11_07", subject = Subject.PHYSICS, classLevel = ClassLevel.CLASS_11, unitNumber = 7,
            title = "Gravitation & Orbital Mechanics", jeeWeightage = "MEDIUM",
            englishNotes = "Gravitational field inside solid sphere varies linearly (g ∝ r); outside varies as 1/r². Escape velocity v_e = √(2GM/R) = √2 v_o. Kepler's 3rd Law: T² ∝ a³; areal velocity dA/dt = L/(2m) is constant.",
            hinglishNotes = "Gravitation aur Electrostatics bhai-bhai hain! Formula almost same hai bas k*q1*q2 ki jagah G*m1*m2 aur minus sign (attraction) aata hai. Satellite ke liye TE = -KE = PE/2 yaad rakho — har question banega!",
            keyFormulas = listOf("g = GM/R²", "U = -GMm/r", "v_e = √(2gR)", "T² = (4π²/GM)a³"),
            visualizerType = VisualizerType.ELECTROMAGNETIC_ORBIT,
            visualizerFormulaLabel = "Orbital Speed v_o = √(GM/r) & L = mvr"
        ),
        ChapterNote(
            id = "phy_11_08", subject = Subject.PHYSICS, classLevel = ClassLevel.CLASS_11, unitNumber = 8,
            title = "Mechanical Properties of Solids", jeeWeightage = "LOW",
            englishNotes = "Young's Modulus Y = (FL)/(AΔL). Elastic energy density u = ½ × Stress × Strain = σ²/(2Y). Bulk modulus B = -V(dP/dV). Thermal stress when clamped: σ = YαΔT.",
            hinglishNotes = "Solids ekdum spring ki tarah behave karte hain! Wire ki stiffness k = YA/L hoti hai. Bas Stress = Force/Area aur Strain = ΔL/L yaad rakho, saare questions spring ke F=kx jaise solve ho jaate hain.",
            keyFormulas = listOf("Y = FL/(AΔL)", "u = ½ σ·ε", "σ_thermal = YαΔT"),
            visualizerType = VisualizerType.SHM_OSCILLATION_WAVE,
            visualizerFormulaLabel = "Hooke's Law Analog: F = (YA/L)ΔL"
        ),
        ChapterNote(
            id = "phy_11_09", subject = Subject.PHYSICS, classLevel = ClassLevel.CLASS_11, unitNumber = 9,
            title = "Mechanical Properties of Fluids", jeeWeightage = "HIGH",
            englishNotes = "Equation of Continuity: A₁v₁ = A₂v₂. Bernoulli's Theorem: P + ½ρv² + ρgh = constant along a streamline. Stokes' Law F = 6πηrv gives terminal velocity; excess pressure inside a soap bubble is 4T/R.",
            hinglishNotes = "Fluids mein 2 super weapons hain: Continuity (pipe patli toh speed tez) aur Bernoulli (speed tez toh pressure kam!). Surface tension mein soap bubble ki 2 surfaces hoti hain isliye 4T/R aur liquid drop mein 2T/R!",
            keyFormulas = listOf("P + ½ρv² + ρgh = const", "A₁v₁ = A₂v₂", "v_efflux = √(2gh)", "ΔP_bubble = 4T/R"),
            visualizerType = VisualizerType.THERMO_KINETIC,
            visualizerFormulaLabel = "Bernoulli Pressure Flow: P + ½ρv² + ρgh = C"
        ),
        ChapterNote(
            id = "phy_11_10", subject = Subject.PHYSICS, classLevel = ClassLevel.CLASS_11, unitNumber = 10,
            title = "Thermal Properties of Matter", jeeWeightage = "MEDIUM",
            englishNotes = "Linear expansion ΔL = LαΔT; γ = 3α. Conduction heat current H = dQ/dt = kAΔT/L (thermal resistance R_th = L/kA). Newton's Law of Cooling & Stefan-Boltzmann Law E = eσAT⁴.",
            hinglishNotes = "Heat conduction bilkul Current Electricity jaisa hai! Temperature difference = Voltage, Heat current = Electric current, aur Thermal resistance = L/(kA). Series-parallel rod questions seedhe resistor ki tarah solve karo!",
            keyFormulas = listOf("ΔL = LαΔT", "dQ/dt = kAΔT/L", "R_th = L/(kA)", "E = eσAT⁴"),
            visualizerType = VisualizerType.THERMO_KINETIC,
            visualizerFormulaLabel = "Thermal Energy Transfer & Molecular Agitation"
        ),
        ChapterNote(
            id = "phy_11_11", subject = Subject.PHYSICS, classLevel = ClassLevel.CLASS_11, unitNumber = 11,
            title = "Thermodynamics", jeeWeightage = "VERY HIGH",
            englishNotes = "First Law: ΔQ = ΔU + ΔW (Physics sign convention: work done BY gas is +ve). ΔU = nC_vΔT ALWAYS for an ideal gas. Polytropic process PV^x = const has C = C_v + R/(1-x). Carnot efficiency η = 1 - T_c/T_h.",
            hinglishNotes = "Chemistry aur Physics ke Thermodynamics mein sirf Work ke sign ka farak hai — Physics mein gas work kare toh +W! Aur yaad rakhna: process koi bhi ho, ΔU hamesha nC_vΔT hota hai. Polytropic molar heat capacity formula rat lo — Mains mein har shift mein aata hai!",
            keyFormulas = listOf("ΔQ = ΔU + W", "W_iso = nRT ln(V₂/V₁)", "PV^γ = const (Adiabatic)", "η = 1 - T₂/T₁"),
            visualizerType = VisualizerType.THERMO_KINETIC,
            visualizerFormulaLabel = "First Law: ΔQ = nC_vΔT + ∫P dV"
        ),
        ChapterNote(
            id = "phy_11_12", subject = Subject.PHYSICS, classLevel = ClassLevel.CLASS_11, unitNumber = 12,
            title = "Kinetic Theory of Gases", jeeWeightage = "HIGH",
            englishNotes = "Ideal gas pressure P = ⅓ ρ v_rms². Average translational KE per molecule = (3/2)k_B T, independent of gas molar mass. Degrees of freedom f: monoatomic = 3, diatomic (rigid) = 5. γ = 1 + 2/f.",
            hinglishNotes = "Temperature sirf molecules ki bhaag-daud (KE) ka naap hai! Chahe H2 ho ya O2, same temperature par translational KE same hogi. v_rms = √(3RT/M) mein M hamesha kg/mol mein rakhna warna answer 1000x galat aayega!",
            keyFormulas = listOf("PV = nRT", "v_rms = √(3RT/M)", "U = (f/2)nRT", "γ = 1 + 2/f"),
            visualizerType = VisualizerType.THERMO_KINETIC,
            visualizerFormulaLabel = "v_rms = √(3RT/M) & P = ⅓ρv_rms²"
        ),
        ChapterNote(
            id = "phy_11_13", subject = Subject.PHYSICS, classLevel = ClassLevel.CLASS_11, unitNumber = 13,
            title = "Oscillations (SHM)", jeeWeightage = "HIGH",
            englishNotes = "Restoring acceleration a = -ω²x. Displacement x = A sin(ωt + φ), velocity v = ω√(A² - x²). Total energy E = ½mω²A² is constant. Springs in series: 1/k_eq = 1/k₁ + 1/k₂; in parallel: k_eq = k₁ + k₂.",
            hinglishNotes = "SHM ko uniform circular motion ka shadow (projection) samjho — saare phase questions 10 second mein solve ho jaayenge! Mean position par speed max, acceleration zero; extreme par speed zero, acceleration max!",
            keyFormulas = listOf("a = -ω²x", "T = 2π√(m/k)", "T_pendulum = 2π√(L/g)", "v = ω√(A² - x²)"),
            visualizerType = VisualizerType.SHM_OSCILLATION_WAVE,
            visualizerFormulaLabel = "x(t) = A sin(ωt + φ), F = -kx"
        ),
        ChapterNote(
            id = "phy_11_14", subject = Subject.PHYSICS, classLevel = ClassLevel.CLASS_11, unitNumber = 14,
            title = "Waves & Sound (Doppler Effect)", jeeWeightage = "HIGH",
            englishNotes = "Travelling wave y = A sin(kx - ωt) moves along +x with speed v = ω/k. String speed v = √(T/μ). Organ pipes: closed pipe gives only odd harmonics f = (2n+1)v/4L. Beats f_beat = |f₁ - f₂|.",
            hinglishNotes = "Agar -ωt aur +kx ke beech opposite sign hai toh wave +X ja rahi hai, same sign hai toh -X! Organ pipe mein closed end par hamesha Node aur open end par Antinode banta hai.",
            keyFormulas = listOf("v = fλ = ω/k", "v_string = √(T/μ)", "f' = f(v ± v_o)/(v ∓ v_s)", "f_closed = (2n-1)v/4L"),
            visualizerType = VisualizerType.OPTICS_INTERFERENCE,
            visualizerFormulaLabel = "y(x,t) = A sin(kx - ωt) & Standing Harmonics"
        ),

        // Class 12 Physics
        ChapterNote(
            id = "phy_12_01", subject = Subject.PHYSICS, classLevel = ClassLevel.CLASS_12, unitNumber = 1,
            title = "Electric Charges & Fields (Gauss Law)", jeeWeightage = "VERY HIGH",
            englishNotes = "Coulomb's Law F = kq₁q₂/r². Gauss's Law Φ = ∮E·dA = q_in/ε₀ exploits symmetry (sphere, infinite line 2kλ/r, infinite sheet σ/2ε₀). Electric dipole torque τ = p × E and potential energy U = -p·E.",
            hinglishNotes = "Gauss Law tabhi lagao jab charge distribution symmetric ho! Enclosed charge dekho, bahar ke charges flux mein zero contribute karte hain par E mein contribute karte hain — yeh JEE ka classic trap hai!",
            keyFormulas = listOf("E_line = 2kλ/r", "E_sheet = σ/(2ε₀)", "Φ = q_enclosed / ε₀", "τ = pE sinθ"),
            visualizerType = VisualizerType.ELECTROMAGNETIC_ORBIT,
            visualizerFormulaLabel = "Gauss Flux Φ = ∮E·dA = q_in / ε₀"
        ),
        ChapterNote(
            id = "phy_12_02", subject = Subject.PHYSICS, classLevel = ClassLevel.CLASS_12, unitNumber = 2,
            title = "Electrostatic Potential & Capacitance", jeeWeightage = "VERY HIGH",
            englishNotes = "Potential V is scalar; E = -dV/dr points toward decreasing V. Parallel plate capacitor C = ε₀A/d; with dielectric slab of thickness t: C = ε₀A/(d - t + t/K). Stored energy U = ½CV² = Q²/(2C).",
            hinglishNotes = "Capacitor ke questions mein battery connected hai ya disconnected? Battery connected -> V constant; Battery removed -> Q constant! Nodal analysis se koi bhi messy capacitor circuit easily solve hota hai.",
            keyFormulas = listOf("V = kq/r", "E = -∇V", "C = Kε₀A/d", "U = ½CV²"),
            visualizerType = VisualizerType.CONIC_VECTOR_GEOMETRY,
            visualizerFormulaLabel = "Potential Gradient E = -dV/dr & Energy ½CV²"
        ),
        ChapterNote(
            id = "phy_12_03", subject = Subject.PHYSICS, classLevel = ClassLevel.CLASS_12, unitNumber = 3,
            title = "Current Electricity", jeeWeightage = "VERY HIGH",
            englishNotes = "Drift velocity v_d = I/(neA). Kirchhoff's Junction (KCL) & Loop (KVL) rules govern all circuits. Wheatstone bridge balances when P/Q = R/S. RC charging: q = CV(1 - e^(-t/RC)).",
            hinglishNotes = "JEE Mains mein Current Electricity se 1-2 guaranteed sawal aate hain! KVL lagane se pehle symmetric branches aur Wheatstone bridge check kar lo — aadhe circuit toh wahi gayab ho jaate hain!",
            keyFormulas = listOf("I = neAv_d", "R = ρL/A", "P_diss = I²R = V²/R", "τ_RC = R_eq C"),
            visualizerType = VisualizerType.CALCULUS_DERIVATIVE_INTEGRAL,
            visualizerFormulaLabel = "RC Exponential Growth q(t) = Q₀(1 - e^-t/RC)"
        ),
        ChapterNote(
            id = "phy_12_04", subject = Subject.PHYSICS, classLevel = ClassLevel.CLASS_12, unitNumber = 4,
            title = "Moving Charges & Magnetism", jeeWeightage = "VERY HIGH",
            englishNotes = "Biot-Savart Law dB = (μ₀I dl×r̂)/(4πr²). Magnetic force F = q(v × B) does zero work since F ⊥ v; radius r = mv/(qB), time period T = 2πm/(qB) is speed-independent. Ampere's law ∮B·dl = μ₀I_in.",
            hinglishNotes = "Magnetic force kabhi particle ki speed nahi badalta, sirf direction ghumata hai! Aur circle ka time period speed par depend hi nahi karta — yeh cyclotron ka main funda hai!",
            keyFormulas = listOf("B_center = μ₀I/(2R)", "B_wire = μ₀I/(2πr)", "r = mv/(qB)", "F = I(L × B)"),
            visualizerType = VisualizerType.ELECTROMAGNETIC_ORBIT,
            visualizerFormulaLabel = "Lorentz Force F = q(v × B), r = mv/(qB)"
        ),
        ChapterNote(
            id = "phy_12_05", subject = Subject.PHYSICS, classLevel = ClassLevel.CLASS_12, unitNumber = 5,
            title = "Magnetism & Matter", jeeWeightage = "LOW",
            englishNotes = "Bar magnet dipole M = m(2l); axial field = 2k_m M/r³. Diamagnetic (χ < 0, repelled), Paramagnetic (χ > 0, Curie's Law χ ∝ 1/T), Ferromagnetic (domains, hysteresis).",
            hinglishNotes = "Yeh chapter electrostatics dipole ka exact carbon copy hai! Bas p ko M se aur 1/4πε₀ ko μ₀/4π se replace kar do. Dia-Para-Ferro table ek baar revise kar lo, pakka MCQ banega.",
            keyFormulas = listOf("τ = M × B", "U = -M·B", "χ = C/T (Curie Law)", "μ_r = 1 + χ"),
            visualizerType = VisualizerType.CONIC_VECTOR_GEOMETRY,
            visualizerFormulaLabel = "Magnetic Dipole Alignment τ = M × B"
        ),
        ChapterNote(
            id = "phy_12_06", subject = Subject.PHYSICS, classLevel = ClassLevel.CLASS_12, unitNumber = 6,
            title = "Electromagnetic Induction (EMI)", jeeWeightage = "HIGH",
            englishNotes = "Faraday's Law: e = -dΦ/dt; Lenz's Law ensures energy conservation by opposing flux change. Motional EMF in rod: e = BvL (when B, v, L mutually perpendicular); rotating rod: e = ½BωL². Inductor energy U = ½LI².",
            hinglishNotes = "Lenz Law ka simple rule: 'Jo ho raha hai uska virodh karo!' Flux badh raha hai toh kam karne wali direction mein current chalao, aur motional EMF mein rod ko battery ki tarah replace kar do (e = BvL)!",
            keyFormulas = listOf("e = -dΦ/dt", "e_motional = BvL", "e_rot = ½BωL²", "U = ½LI²"),
            visualizerType = VisualizerType.CALCULUS_DERIVATIVE_INTEGRAL,
            visualizerFormulaLabel = "Induced EMF e = -dΦ_B/dt"
        ),
        ChapterNote(
            id = "phy_12_07", subject = Subject.PHYSICS, classLevel = ClassLevel.CLASS_12, unitNumber = 7,
            title = "Alternating Current (AC)", jeeWeightage = "HIGH",
            englishNotes = "RMS value I_rms = I₀/√2. Reactances: X_L = ωL, X_C = 1/(ωC). Impedance Z = √(R² + (X_L - X_C)²). Resonance occurs at ω₀ = 1/√(LC) where Z = R and power factor cosφ = 1. Average power P = V_rms I_rms cosφ.",
            hinglishNotes = "AC circuits ko vector (phasor) se solve karo! Resistor mein V aur I saath-saath, Inductor mein V 90° aage ('CIVIL' trick), Capacitor mein I 90° aage! Resonance par circuit pure resistive ban jaata hai.",
            keyFormulas = listOf("Z = √(R² + (X_L - X_C)²)", "ω₀ = 1/√(LC)", "P = V_rms I_rms cosφ", "Q-factor = (1/R)√(L/C)"),
            visualizerType = VisualizerType.SHM_OSCILLATION_WAVE,
            visualizerFormulaLabel = "Phasor Waveforms & Resonance ω₀ = 1/√(LC)"
        ),
        ChapterNote(
            id = "phy_12_08", subject = Subject.PHYSICS, classLevel = ClassLevel.CLASS_12, unitNumber = 8,
            title = "Electromagnetic Waves", jeeWeightage = "MEDIUM",
            englishNotes = "E and B oscillate perpendicular to each other and to propagation direction c = E₀/B₀ = 1/√(μ₀ε₀). Poynting vector S = (E × B)/μ₀. Radiation pressure = I/c (absorbing), 2I/c (reflecting).",
            hinglishNotes = "Chhota aur scoring chapter! E × B hamesha wave ke chalne ki direction deta hai, aur E₀ = c B₀ se direct numerical aate hain. EM spectrum order (Radio -> Micro -> IR -> Visible -> UV -> X -> Gamma) yaad rakho.",
            keyFormulas = listOf("c = E₀/B₀ = 1/√(μ₀ε₀)", "u_avg = ½ε₀E₀²", "P_rad = I/c"),
            visualizerType = VisualizerType.OPTICS_INTERFERENCE,
            visualizerFormulaLabel = "Transverse E ⊥ B Propagation at c"
        ),
        ChapterNote(
            id = "phy_12_09", subject = Subject.PHYSICS, classLevel = ClassLevel.CLASS_12, unitNumber = 9,
            title = "Ray Optics & Optical Instruments", jeeWeightage = "VERY HIGH",
            englishNotes = "Snell's Law: n₁ sin i = n₂ sin r; Critical angle sin C = n_r/n_d. Mirror formula 1/v + 1/u = 1/f; Lens maker's formula 1/f = (n - 1)(1/R₁ - 1/R₂). Prism min deviation δ_m when i = e and r₁ = r₂ = A/2.",
            hinglishNotes = "Ray Optics mein sign convention hi sab kuch hai — incident ray ki direction ko +ve lo aur saare distances Pole/Optical Center se naapo! Lens cutting aur silvered lens ke shortcuts JEE mein bahut time bachate hain.",
            keyFormulas = listOf("1/v - 1/u = 1/f (Lens)", "1/v + 1/u = 1/f (Mirror)", "1/f = (n-1)(1/R₁ - 1/R₂)", "δ = i + e - A"),
            visualizerType = VisualizerType.OPTICS_INTERFERENCE,
            visualizerFormulaLabel = "Snell's Law n₁sinθ₁ = n₂sinθ₂ & Ray Refraction"
        ),
        ChapterNote(
            id = "phy_12_10", subject = Subject.PHYSICS, classLevel = ClassLevel.CLASS_12, unitNumber = 10,
            title = "Wave Optics (YDSE & Diffraction)", jeeWeightage = "HIGH",
            englishNotes = "YDSE path difference Δx = d sinθ ≈ yd/D. Maxima at Δx = nλ; Minima at Δx = (n - ½)λ. Fringe width β = λD/d. Intensity I = I_max cos²(Δφ/2) for equal slits. Inserting glass slab shifts pattern by (μ - 1)t(D/d).",
            hinglishNotes = "YDSE mein sirf ek cheez nikalni hoti hai: Path Difference Δx! Agar Δx = nλ toh bright, (n - ½)λ toh dark. Slab daalne par central maxima us side shift hota hai jis slit ke saamne slab rakha hai!",
            keyFormulas = listOf("β = λD/d", "Δφ = (2π/λ)Δx", "I = 4I₀ cos²(Δφ/2)", "Shift = (μ-1)tD/d"),
            visualizerType = VisualizerType.OPTICS_INTERFERENCE,
            visualizerFormulaLabel = "YDSE Path Difference Δx = d sinθ, β = λD/d"
        ),
        ChapterNote(
            id = "phy_12_11", subject = Subject.PHYSICS, classLevel = ClassLevel.CLASS_12, unitNumber = 11,
            title = "Dual Nature of Radiation & Matter", jeeWeightage = "HIGH",
            englishNotes = "Einstein's Photoelectric Equation: K_max = eV_s = hν - φ₀ = hc/λ - φ₀. Stopping potential V_s depends on frequency (not intensity), while photocurrent depends on intensity. de Broglie wavelength λ = h/p = 12.27/√V Å (electron).",
            hinglishNotes = "Modern Physics = Guaranteed Marks! Intensity badhaoge toh photons ka number badhega -> current badhega, par har electron ki max energy sirf frequency par depend karti hai!",
            keyFormulas = listOf("K_max = hν - φ₀", "eV_s = hc/λ - φ₀", "λ_dB = h/√(2mK)", "E(eV) = 12400 / λ(Å)"),
            visualizerType = VisualizerType.ELECTROMAGNETIC_ORBIT,
            visualizerFormulaLabel = "Quantum Photon Energy E = hν & λ = h/p"
        ),
        ChapterNote(
            id = "phy_12_12", subject = Subject.PHYSICS, classLevel = ClassLevel.CLASS_12, unitNumber = 12,
            title = "Atoms (Bohr Model & Spectra)", jeeWeightage = "HIGH",
            englishNotes = "Quantized angular momentum mvr = nh/(2π). Radius r_n = 0.529 n²/Z Å; Velocity v_n = 2.18×10⁶ Z/n m/s; Energy E_n = -13.6 Z²/n² eV. Number of emission lines from level n to ground = n(n-1)/2.",
            hinglishNotes = "Bohr model ke 3 magic ratios rat lo: r ∝ n²/Z, v ∝ Z/n, E ∝ -Z²/n²! Hydrogen ke -13.6, -3.4, -1.51, -0.85 eV levels yaad honge toh calculation bina pen uthaye ho jaati hai.",
            keyFormulas = listOf("r_n = 0.529 n²/Z Å", "E_n = -13.6 Z²/n² eV", "1/λ = RZ²(1/n₁² - 1/n₂²)", "Lines = n(n-1)/2"),
            visualizerType = VisualizerType.ELECTROMAGNETIC_ORBIT,
            visualizerFormulaLabel = "Bohr Quantized Orbits L = nℏ, E_n = -13.6/n² eV"
        ),
        ChapterNote(
            id = "phy_12_13", subject = Subject.PHYSICS, classLevel = ClassLevel.CLASS_12, unitNumber = 13,
            title = "Nuclei (Radioactivity & Binding Energy)", jeeWeightage = "HIGH",
            englishNotes = "Nuclear radius R = R₀ A^(1/3) (constant nuclear density). Binding Energy = Δm·931.5 MeV; Q-value = (M_reactants - M_products)c² = BE_products - BE_reactants. Radioactive decay N = N₀ e^(-λt), t_1/2 = ln(2)/λ.",
            hinglishNotes = "Q-value nikalte waqt dhyan rakhna: agar mass diya hai toh Reactants - Products, aur agar Binding Energy di hai toh Products - Reactants! Half-life questions N = N₀/(2^n) se seconds mein bante hain.",
            keyFormulas = listOf("R = R₀ A^(1/3)", "N = N₀ e^(-λt)", "t_1/2 = 0.693/λ", "Q = BE_prod - BE_react"),
            visualizerType = VisualizerType.CALCULUS_DERIVATIVE_INTEGRAL,
            visualizerFormulaLabel = "Exponential Decay N(t) = N₀ e^(-λt)"
        ),
        ChapterNote(
            id = "phy_12_14", subject = Subject.PHYSICS, classLevel = ClassLevel.CLASS_12, unitNumber = 14,
            title = "Semiconductor Electronics & Logic Gates", jeeWeightage = "HIGH",
            englishNotes = "Mass-action law n_e n_h = n_i². Forward bias lowers depletion barrier; Zener diode regulates voltage in reverse breakdown. Logic Gates (AND, OR, NOT, NAND, NOR): NAND & NOR are universal gates. De Morgan: (A+B)' = A'·B'.",
            hinglishNotes = "Logic Gates ka 1 question JEE Mains mein 100% fixed hai! Truth table aur De Morgan's theorem (Break the line, change the sign!) se har gate circuit 15 second mein solve hota hai.",
            keyFormulas = listOf("n_e n_h = n_i²", "(A + B)' = A' · B'", "(A · B)' = A' + B'", "I_E = I_B + I_C"),
            visualizerType = VisualizerType.CHEM_MOLECULAR_REACTION,
            visualizerFormulaLabel = "Band Gap Energy & P-N Barrier Potential"
        )
    )
}
