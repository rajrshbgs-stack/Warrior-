package com.example.data.model

object ChemistrySyllabusData {
    val chapters: List<ChapterNote> = listOf(
        // Class 11 Chemistry
        ChapterNote(
            id = "chem_11_01", subject = Subject.CHEMISTRY, classLevel = ClassLevel.CLASS_11, unitNumber = 1,
            title = "Some Basic Concepts (Mole Concept)", jeeWeightage = "HIGH",
            englishNotes = "1 mole = 6.022×10²³ entities = Molar Mass in grams = 22.4 L at STP (1 atm, 273 K). Limiting reagent has the minimum (moles / stoichiometric coeff) ratio. Molarity M = n/V(L); Molality m = n/W_solvent(kg) is temperature-independent.",
            hinglishNotes = "Poori Physical Chemistry ki jaan hai Mole Concept! Limiting reagent nikalne ke liye har reactant ke moles ko uske coefficient se divide karo — jo sabse chhota aaye wahi boss (limiting reagent) hai. POAC lagane se reaction balance karne ki zaroorat hi nahi padti!",
            keyFormulas = listOf("n = m/M = N/N_A", "M₁V₁ = M₂V₂ (Dilution)", "M = 10·d·(%w/w) / M_solute", "m = 1000·M / (1000d - M·M₂)"),
            visualizerType = VisualizerType.CHEM_MOLECULAR_REACTION,
            visualizerFormulaLabel = "Stoichiometric Conversion & Limiting Reagent"
        ),
        ChapterNote(
            id = "chem_11_02", subject = Subject.CHEMISTRY, classLevel = ClassLevel.CLASS_11, unitNumber = 2,
            title = "Structure of Atom (Quantum Mechanics)", jeeWeightage = "HIGH",
            englishNotes = "Quantum numbers (n, l, m, s) uniquely describe an electron; Aufbau (n+l rule), Pauli Exclusion, and Hund's Rule govern filling. Radial nodes = n - l - 1; Angular nodes = l; Total nodes = n - 1. Heisenberg: Δx·Δp ≥ h/(4π).",
            hinglishNotes = "Nodes ka formula rat lo: Radial = n - l - 1, Angular = l, Total = n - 1! Aur n+l rule se electronic configuration likhte waqt Cr (3d5 4s1) aur Cu (3d10 4s1) exceptions yaad rakhna.",
            keyFormulas = listOf("Radial Nodes = n - l - 1", "Angular Nodes = l", "Δx·Δp ≥ h/(4π)", "Ψ² = Probability Density"),
            visualizerType = VisualizerType.ELECTROMAGNETIC_ORBIT,
            visualizerFormulaLabel = "Quantum Orbitals (n, l, m) & Energy Levels"
        ),
        ChapterNote(
            id = "chem_11_03", subject = Subject.CHEMISTRY, classLevel = ClassLevel.CLASS_11, unitNumber = 3,
            title = "Classification & Periodicity", jeeWeightage = "MEDIUM",
            englishNotes = "Atomic radius decreases across a period (Z_eff increases) and increases down a group. Half-filled/full-filled subshells raise Ionization Enthalpy (IE: N > O, Be > B). Electron gain enthalpy: Cl > F > Br > I (due to 2p compactness in F).",
            hinglishNotes = "Inorganic samajhni hai toh yeh chapter master karo! Nitrogen aur Oxygen mein N ki IE zyada kyunki 2p3 half-filled stable hai; aur Chlorine ki Electron Affinity Fluorine se zyada hoti hai kyunki F chhota hone ke kaaran incoming electron ko repel karta hai!",
            keyFormulas = listOf("Z_eff = Z - σ (Slater)", "IE: Be > B, N > O", "EA: Cl > F > Br > I"),
            visualizerType = VisualizerType.ELECTROMAGNETIC_ORBIT,
            visualizerFormulaLabel = "Effective Nuclear Charge Z_eff = Z - σ"
        ),
        ChapterNote(
            id = "chem_11_04", subject = Subject.CHEMISTRY, classLevel = ClassLevel.CLASS_11, unitNumber = 4,
            title = "Chemical Bonding & VSEPR + MOT", jeeWeightage = "VERY HIGH",
            englishNotes = "Steric number = ½(V + M - C + A) gives hybridization (sp, sp², sp³, sp³d, sp³d²). MOT bond order = ½(N_b - N_a); O₂ is paramagnetic due to 2 unpaired electrons in π*2p. Fajan's rules predict covalent character.",
            hinglishNotes = "Inorganic ka sabse bada chapter! Steric number formula se 5 second mein hybridization aur shape nikalti hai. MOT mein 14 electrons tak 2121 order aur >14 ke liye 1221 order yaad rakho — paramagnetism & bond order ka har sawal pakka!",
            keyFormulas = listOf("SN = ½(V + M - C + A)", "BO = ½(N_b - N_a)", "μ = √(n(n+2)) BM", "Fajan: Small cation, Large anion -> Covalent"),
            visualizerType = VisualizerType.CONIC_VECTOR_GEOMETRY,
            visualizerFormulaLabel = "Dipole Moment Vector Sum μ_net = Σμ_i"
        ),
        ChapterNote(
            id = "chem_11_05", subject = Subject.CHEMISTRY, classLevel = ClassLevel.CLASS_11, unitNumber = 5,
            title = "Chemical Thermodynamics", jeeWeightage = "VERY HIGH",
            englishNotes = "IUPAC convention: ΔU = q + w (work done ON system is +ve, w = -∫P_ext dV). Enthalpy ΔH = ΔU + Δn_g RT. Gibbs Free Energy ΔG = ΔH - TΔS; ΔG < 0 for spontaneous process. Hess's law allows enthalpy summation.",
            hinglishNotes = "Dhyan rakhna: Chemistry mein work done ON the system +ve hota hai (w = -P_ext ΔV)! Spontaneity ke liye ΔG = ΔH - TΔS negative hona chahiye. Δn_g sirf gaseous moles ka (Products - Reactants) lena!",
            keyFormulas = listOf("ΔU = q + w", "ΔH = ΔU + Δn_g RT", "ΔG = ΔH - TΔS", "ΔG° = -RT ln K"),
            visualizerType = VisualizerType.THERMO_KINETIC,
            visualizerFormulaLabel = "Gibbs Spontaneity: ΔG = ΔH - TΔS < 0"
        ),
        ChapterNote(
            id = "chem_11_06", subject = Subject.CHEMISTRY, classLevel = ClassLevel.CLASS_11, unitNumber = 6,
            title = "Equilibrium (Chemical & Ionic)", jeeWeightage = "VERY HIGH",
            englishNotes = "K_p = K_c(RT)^Δn_g; Le Chatelier's Principle opposes applied stress. Ostwald Dilution Law α = √(K_a/C). Buffer pH (Henderson): pH = pK_a + log([Salt]/[Acid]). Solubility product K_sp governs precipitation.",
            hinglishNotes = "Ionic Equilibrium se sab darte hain, par sirf 3 cheezein samajh lo: Strong+Weak mixing -> Buffer ya Hydrolysis check karo! Henderson equation lagao aur pH = 7 wale trap se bacho (pure water at 90°C ka neutral pH < 7 hota hai!).",
            keyFormulas = listOf("K_p = K_c(RT)^Δn_g", "pH = pK_a + log([A⁻]/[HA])", "pH_salt(WA+SB) = 7 + ½(pK_a + log C)", "K_sp = x^x y^y S^(x+y)"),
            visualizerType = VisualizerType.CHEM_MOLECULAR_REACTION,
            visualizerFormulaLabel = "Dynamic Equilibrium: r_forward = r_backward"
        ),
        ChapterNote(
            id = "chem_11_07", subject = Subject.CHEMISTRY, classLevel = ClassLevel.CLASS_11, unitNumber = 7,
            title = "Redox Reactions & Equivalent Concept", jeeWeightage = "MEDIUM",
            englishNotes = "Oxidation = loss of electrons (ON increases); Reduction = gain (ON decreases). Law of Equivalence: N₁V₁ = N₂V₂ (n-factor × moles). Peroxide linkage (H₂O₂, CrO₅, H₂SO₅) gives special oxidation states.",
            hinglishNotes = "n-factor nikalna aa gaya toh Titration ke saare sawal 10 second mein: Equivalents of A = Equivalents of B! CrO5 mein butterfly structure ki wajah se Cr ka oxidation state +6 hota hai (+10 nahi!).",
            keyFormulas = listOf("Eq = moles × n-factor", "N = M × n-factor", "N₁V₁ = N₂V₂"),
            visualizerType = VisualizerType.CHEM_MOLECULAR_REACTION,
            visualizerFormulaLabel = "Electron Transfer & Oxidation State Shift"
        ),
        ChapterNote(
            id = "chem_11_08", subject = Subject.CHEMISTRY, classLevel = ClassLevel.CLASS_11, unitNumber = 8,
            title = "Organic Chemistry: GOC & Isomerism", jeeWeightage = "VERY HIGH",
            englishNotes = "Electronic effects: Inductive (-I/+I), Resonance (-M/+M), Hyperconjugation (no-bond resonance). Stability order of carbocations: Aromatic > Resonance > 3° > 2° > 1°. Aromaticity requires Huckel's (4n+2)π conjugated planar ring.",
            hinglishNotes = "GOC poori Organic Chemistry ki ABCD hai! Agar GOC strong hai toh 12th ki poori Organic makkhan ki tarah samajh aayegi. Stability order yaad rakho: Resonance > Hyperconjugation > Inductive (bas Halogen ke liye -I > +M hota hai!).",
            keyFormulas = listOf("Huckel Rule: (4n + 2)π e⁻", "Carbocation: 3° > 2° > 1°", "Carbanion: 1° > 2° > 3°", "Acidic Strength ∝ -I, -M"),
            visualizerType = VisualizerType.CHEM_MOLECULAR_REACTION,
            visualizerFormulaLabel = "Resonance Stabilization & Activation Barrier"
        ),
        ChapterNote(
            id = "chem_11_09", subject = Subject.CHEMISTRY, classLevel = ClassLevel.CLASS_11, unitNumber = 9,
            title = "Hydrocarbons (Alkanes, Alkenes, Alkynes, Benzene)", jeeWeightage = "HIGH",
            englishNotes = "Alkenes undergo electrophilic addition (Markovnikov via stable carbocation; anti-Markovnikov only with HBr + peroxide via radical). Ozonolysis cleaves C=C into C=O. Benzene prefers Electrophilic Aromatic Substitution (EAS).",
            hinglishNotes = "Markovnikov mein carbocation rearrangement check karna mat bhoolna! Ozonolysis ka shortcut: double bond todo aur dono taraf 'O' chipka do! Birch reduction trans-alkene deta hai aur Lindlar cis-alkene.",
            keyFormulas = listOf("R-CH=CH₂ + HBr -> Markovnikov", "HBr + ROOR -> Anti-Markovnikov", "O₃ / Zn-H₂O -> Reductive Ozonolysis"),
            visualizerType = VisualizerType.CHEM_MOLECULAR_REACTION,
            visualizerFormulaLabel = "Reaction Coordinate: Carbocation Intermediate"
        ),
        ChapterNote(
            id = "chem_11_10", subject = Subject.CHEMISTRY, classLevel = ClassLevel.CLASS_11, unitNumber = 10,
            title = "p-Block Elements (Groups 13 & 14)", jeeWeightage = "MEDIUM",
            englishNotes = "Inert pair effect stabilizes lower oxidation states down the group (+1 in Tl, +2 in Pb). Diborane B₂H₆ has 3-center-2-electron banana bonds. Back-bonding makes BF₃ weaker Lewis acid than BCl₃ < BBr₃ < BI₃.",
            hinglishNotes = "Boron family mein Lewis acidity ka order BBr3 > BCl3 > BF3 hota hai kyunki BF3 mein 2p-2p back-bonding zabardast hoti hai! Diborane mein 4 terminal aur 2 banana (3c-2e) bonds hote hain.",
            keyFormulas = listOf("Lewis Acid: BI₃ > BBr₃ > BCl₃ > BF₃", "B₂H₆: 4 (2c-2e) + 2 (3c-2e)", "Inert Pair: Tl⁺ > Tl³⁺"),
            visualizerType = VisualizerType.CONIC_VECTOR_GEOMETRY,
            visualizerFormulaLabel = "3c-2e Banana Bond & Planar sp² Geometry"
        ),

        // Class 12 Chemistry
        ChapterNote(
            id = "chem_12_01", subject = Subject.CHEMISTRY, classLevel = ClassLevel.CLASS_12, unitNumber = 1,
            title = "Solutions & Colligative Properties", jeeWeightage = "HIGH",
            englishNotes = "Raoult's Law: P_total = P_A°X_A + P_B°X_B. Colligative properties depend on solute particle count via van't Hoff factor i = 1 + (n-1)α: ΔT_b = i K_b m, ΔT_f = i K_f m, Osmotic pressure π = iCRT.",
            hinglishNotes = "Har colligative formula mein van't Hoff factor 'i' lagana mat bhoolna — NaCl ke liye i=2, CaCl2 ke liye i=3, Urea/Glucose ke liye i=1! Ideal solutions ke liye ΔH_mix = 0 aur ΔV_mix = 0 hota hai.",
            keyFormulas = listOf("ΔP/P° = i·n₂/(n₁+i·n₂)", "ΔT_b = i K_b m", "ΔT_f = i K_f m", "π = iCRT"),
            visualizerType = VisualizerType.THERMO_KINETIC,
            visualizerFormulaLabel = "Vapour Pressure Lowering & Osmotic Equilibrium"
        ),
        ChapterNote(
            id = "chem_12_02", subject = Subject.CHEMISTRY, classLevel = ClassLevel.CLASS_12, unitNumber = 2,
            title = "Electrochemistry (Nernst & Conductance)", jeeWeightage = "VERY HIGH",
            englishNotes = "Nernst Equation at 298 K: E = E° - (0.0591/n) log Q. ΔG° = -nFE°_cell. Kohlrausch's Law: Λ°_m = ν_+ λ°_+ + ν_- λ°_-. Faraday's 1st Law: W = (E·I·t)/96500.",
            hinglishNotes = "Nernst equation aur Kohlrausch law se har saal pakka numerical aata hai! Dhyan rakhna: E° intensive property hai toh reactions add karte waqt E° seedhe add mat karna — ΔG° = -nFE° add karke naya E° nikalo!",
            keyFormulas = listOf("E = E° - (0.0591/n)log Q", "ΔG° = -nFE°", "Λ_m = 1000κ / M", "W = ZIt"),
            visualizerType = VisualizerType.CHEM_MOLECULAR_REACTION,
            visualizerFormulaLabel = "Cell Potential E_cell & Electron Flow ΔG = -nFE"
        ),
        ChapterNote(
            id = "chem_12_03", subject = Subject.CHEMISTRY, classLevel = ClassLevel.CLASS_12, unitNumber = 3,
            title = "Chemical Kinetics", jeeWeightage = "VERY HIGH",
            englishNotes = "Zero order: [A] = [A]₀ - kt, t_1/2 = [A]₀/2k. First order: k = (2.303/t) log([A]₀/[A]), t_1/2 = 0.693/k (independent of [A]₀). Arrhenius Equation: k = A e^(-Ea/RT). Catalyst lowers E_a equally for forward & backward.",
            hinglishNotes = "First order kinetics sabse zyada puchi jaati hai: 50% time = t_1/2, 75% = 2 t_1/2, 87.5% = 3 t_1/2, 99.9% = 10 t_1/2! Catalyst sirf Activation Energy (Ea) kam karta hai, ΔH ya Equilibrium constant ko touch nahi karta.",
            keyFormulas = listOf("k₁ = (2.303/t) log(a/(a-x))", "t_1/2(1st) = 0.693/k", "ln(k₂/k₁) = (Ea/R)(1/T₁ - 1/T₂)"),
            visualizerType = VisualizerType.CHEM_MOLECULAR_REACTION,
            visualizerFormulaLabel = "Arrhenius Barrier Ea & Catalytic Rate Boost"
        ),
        ChapterNote(
            id = "chem_12_04", subject = Subject.CHEMISTRY, classLevel = ClassLevel.CLASS_12, unitNumber = 4,
            title = "d- and f-Block Elements", jeeWeightage = "HIGH",
            englishNotes = "Transition metals show variable oxidation states, colored ions (d-d transitions), and catalytic activity. Lanthanoid contraction causes 4d and 5d series (e.g., Zr & Hf) to have nearly identical radii. KMnO₄ & K₂Cr₂O₇ are strong oxidizers.",
            hinglishNotes = "KMnO4 ka n-factor alag mediums mein rat lo: Acidic mein 5 (Mn²⁺), Neutral/Faint alkaline mein 3 (MnO₂), Strong alkaline mein 1 (MnO₄²⁻)! Lanthanoid contraction ki wajah se Zr aur Hf judwa bhai jaise size ke hote hain.",
            keyFormulas = listOf("μ = √(n(n+2)) BM", "KMnO₄ (H⁺): n-factor = 5", "K₂Cr₂O₇ (H⁺): n-factor = 6"),
            visualizerType = VisualizerType.ELECTROMAGNETIC_ORBIT,
            visualizerFormulaLabel = "d-Orbital Splitting & Spin Magnetic Moment"
        ),
        ChapterNote(
            id = "chem_12_05", subject = Subject.CHEMISTRY, classLevel = ClassLevel.CLASS_12, unitNumber = 5,
            title = "Coordination Compounds (CFT & Isomerism)", jeeWeightage = "VERY HIGH",
            englishNotes = "Crystal Field Theory (CFT): octahedral splits into t_2g (lower) and e_g (higher) by Δ_o; Δ_t = (4/9)Δ_o. Strong field ligands (CO, CN⁻, NH₃) pair electrons (low spin). Check Geometrical & Optical isomerism in [Ma₂b₂], [M(AA)₃].",
            hinglishNotes = "JEE Mains & Advanced ka guaranteed jackpot chapter! Spectrochemical series ('I Brought Some ClotheS From Office...') yaad rakho toh pairing hogi ya nahi turant pata chal jaata hai. Optical isomerism ke liye check karo ki Plane of Symmetry (POS) absent ho!",
            keyFormulas = listOf("Δ_t = (4/9) Δ_o", "CFSE = (-0.4 n_t2g + 0.6 n_eg)Δ_o", "CN=4: sp³ (Tet) / dsp² (Sq Pl)"),
            visualizerType = VisualizerType.CONIC_VECTOR_GEOMETRY,
            visualizerFormulaLabel = "Octahedral / Tetrahedral Ligand Geometry"
        ),
        ChapterNote(
            id = "chem_12_06", subject = Subject.CHEMISTRY, classLevel = ClassLevel.CLASS_12, unitNumber = 6,
            title = "Haloalkanes & Haloarenes (SN1 / SN2)", jeeWeightage = "HIGH",
            englishNotes = "SN2 is concerted single-step backside attack with Walden inversion (1° > 2° > 3°, polar aprotic solvent). SN1 proceeds via planar carbocation with racemization (3° > 2° > 1°, polar protic). Elimination E2 gives Saytzeff major alkene.",
            hinglishNotes = "SN2 mein ek hi step mein peeche se attack -> umbrella flip (Inversion), bheed kam honi chahiye (1° best)! SN1 mein pehle carbocation banta hai toh 3° best aur rearrangement possible hai. Aryl halides resonance ke kaaran SN nahi dete easily.",
            keyFormulas = listOf("SN2 Rate = k[RX][Nu⁻] (1° > 2° > 3°)", "SN1 Rate = k[RX] (3° > 2° > 1°)", "Saytzeff: More substituted alkene"),
            visualizerType = VisualizerType.CHEM_MOLECULAR_REACTION,
            visualizerFormulaLabel = "SN2 1-Step Transition State vs SN1 Carbocation"
        ),
        ChapterNote(
            id = "chem_12_07", subject = Subject.CHEMISTRY, classLevel = ClassLevel.CLASS_12, unitNumber = 7,
            title = "Alcohols, Phenols & Ethers", jeeWeightage = "HIGH",
            englishNotes = "Lucas Test distinguishes 3° (immediate turbidity), 2° (5 min), 1° (no turbidity at RT). Phenols give Reimer-Tiemann (CHCl₃/NaOH -> Salicylaldehyde) and Kolbe reaction. Williamson ether synthesis requires 1° alkyl halide.",
            hinglishNotes = "Williamson ether synthesis mein dhyan rakhna: agar 3° halide le liya toh ether ki jagah alkene (elimination) ban jaayega! Phenoxide ion resonance se stable hota hai isliye Phenol alcohol se lakh guna zyada acidic hai.",
            keyFormulas = listOf("1° ROH + PCC -> RCHO", "R-ONa + R'-X (1°) -> R-O-R'", "Phenol + CHCl₃/KOH -> Salicylaldehyde"),
            visualizerType = VisualizerType.CHEM_MOLECULAR_REACTION,
            visualizerFormulaLabel = "Electrophilic Substitution & Acid-Base Shift"
        ),
        ChapterNote(
            id = "chem_12_08", subject = Subject.CHEMISTRY, classLevel = ClassLevel.CLASS_12, unitNumber = 8,
            title = "Aldehydes, Ketones & Carboxylic Acids", jeeWeightage = "VERY HIGH",
            englishNotes = "Aldehydes are more reactive than ketones toward nucleophilic addition (less steric + electronic hindrance). Aldol Condensation requires α-H; Cannizzaro occurs without α-H (HCHO, PhCHO). Tollens' & Fehling's distinguish aldehydes.",
            hinglishNotes = "Organic ka sabse important reaction cluster! Trick simple hai: α-Hydrogen hai + dilute NaOH -> Aldol! α-Hydrogen nahi hai + conc. NaOH -> Cannizzaro (ek oxidize, ek reduce)! Aur iodoform test CH₃-C(=O)- ya CH₃-CH(OH)- group wale dete hain.",
            keyFormulas = listOf("Aldol: α-H + dil. OH⁻ -> β-hydroxy carbonyl", "Cannizzaro: No α-H + conc. OH⁻", "HVZ: RCH₂COOH + X₂/Red P"),
            visualizerType = VisualizerType.CHEM_MOLECULAR_REACTION,
            visualizerFormulaLabel = "Nucleophilic Attack on Planar sp² Carbonyl"
        ),
        ChapterNote(
            id = "chem_12_09", subject = Subject.CHEMISTRY, classLevel = ClassLevel.CLASS_12, unitNumber = 9,
            title = "Amines & Diazonium Salts", jeeWeightage = "HIGH",
            englishNotes = "Basicity in aqueous solution: Et₂NH > Et₃N > EtNH₂ > NH₃ and Me₂NH > MeNH₂ > Me₃N > NH₃ (solvation + inductive + steric balance). Hofmann Bromamide degrades amide by 1 carbon. Diazonium salts couple & run Sandmeyer.",
            hinglishNotes = "Aqueous basicity ka code number yaad rakh lo: Ethyl ke liye 231 (2° > 3° > 1°) aur Methyl ke liye 213 (2° > 1° > 3°)! Carbylamine test sirf 1° amine dete hain (badbu daar isocyanide banta hai).",
            keyFormulas = listOf("Aqueous (Et): 2° > 3° > 1°", "Aqueous (Me): 2° > 1° > 3°", "RCONH₂ + Br₂/KOH -> RNH₂ (1 C less)"),
            visualizerType = VisualizerType.CHEM_MOLECULAR_REACTION,
            visualizerFormulaLabel = "Diazonium Coupling & Lone Pair Basicity"
        ),
        ChapterNote(
            id = "chem_12_10", subject = Subject.CHEMISTRY, classLevel = ClassLevel.CLASS_12, unitNumber = 10,
            title = "Biomolecules & Practical Organic", jeeWeightage = "MEDIUM",
            englishNotes = "Glucose exhibits cyclic hemiacetal pyranose forms (α and β anomers -> mutarotation). Sucrose is non-reducing (C1-α-glucose to C2-β-fructose); Maltose & Lactose are reducing. Essential amino acids, zwitterion at isoelectric pH.",
            hinglishNotes = "Free ke +4 marks in Mains! Bas yaad rakho: Sucrose non-reducing sugar hai aur mutarotation nahi dikhata, baaki Glucose, Fructose, Maltose, Lactose sab Tollens/Fehling positive dete hain!",
            keyFormulas = listOf("pI = ½(pKa₁ + pKa₂)", "Sucrose = α-D-Glucose + β-D-Fructose", "Peptide Bond: -CO-NH-"),
            visualizerType = VisualizerType.CHEM_MOLECULAR_REACTION,
            visualizerFormulaLabel = "Anomeric Equilibrium & Zwitterion pH Shift"
        )
    )
}
