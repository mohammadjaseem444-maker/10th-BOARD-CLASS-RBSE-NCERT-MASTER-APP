package com.example.data

import com.example.model.*

object ScienceCurriculumData {
    val subject = SubjectInfo(
        id = SubjectId.SCIENCE,
        name = lt("Science", "विज्ञान", "Science (Vigyan)"),
        bookTitle = lt("NCERT Class 10 Science", "एनसीईआरटी कक्षा 10 विज्ञान", "NCERT Class 10 Science"),
        tagline = lt(
            "13 Chapters • NCERT Notes, Equations, Diagrams-in-Words & Passbook Q&A",
            "13 अध्याय • विज्ञान नोट्स, रासायनिक समीकरण और संपूर्ण पासबुक",
            "13 Chapters • Complete Science Notes, Equations & Passbook Q&A"
        ),
        chapters = listOf(
            Chapter(
                id = "sci_ch1", subjectId = SubjectId.SCIENCE, number = 1,
                bookSection = lt("Chemistry • Ch 1", "रसायन विज्ञान • पाठ 1", "Chemistry • Ch 1"),
                title = lt("1. Chemical Reactions and Equations", "1. रासायनिक अभिक्रियाएँ एवं समीकरण", "1. Chemical Reactions & Equations"),
                ncertSummary = lt(
                    "Explains balancing chemical equations (Law of Conservation of Mass) and 5 reaction types: Combination, Decomposition (Thermal, Electrolytic, Photolytic), Displacement, Double Displacement (Precipitation), and Redox (Oxidation-Reduction), plus Corrosion and Rancidity.",
                    "द्रव्यमान संरक्षण के नियम से रासायनिक समीकरण संतुलित करना तथा अभिक्रियाओं के प्रकार: संयोजन, वियोजन (ऊष्मीय, वैद्युत, प्रकाशीय), विस्थापन, द्विविस्थापन (अवक्षेपण), उपचयन-अपचयन (रेडॉक्स), संक्षारण व विकृतगंधिता।",
                    "Chemical equations balance karna (Mass conservation) aur 5 types: Combination, Decomposition, Displacement, Double Displacement, aur Redox + Corrosion & Rancidity."
                ),
                kidSimpleExplain = lt(
                    "A chemical reaction is like baking a cake—once flour, sugar, and eggs bake together, you can't un-bake them back into eggs! Balancing means counting atoms on both sides of a seesaw so both sides weigh the exact same.",
                    "रासायनिक अभिक्रिया केक बनाने जैसी है—आटा, चीनी और दूध मिलकर केक बन गए तो वापस अलग नहीं हो सकते! समीकरण संतुलित करना तराजू के दोनों पलड़े बराबर करने जैसा है।",
                    "Chemical reaction cake banane jaisi hai—ban gaya to wapas kachcha nahi ho sakta! Balance karna matlab taraju ke dono side atoms barabar rakhna."
                ),
                notes = listOf(
                    NotePoint(
                        lt("5 Main Types of Reactions", "अभिक्रियाओं के 5 मुख्य प्रकार", "5 Main Reaction Types"),
                        lt("• Combination: A + B → AB (CaO + H₂O → Ca(OH)₂ + Heat)\n• Decomposition: AB → A + B (2FeSO₄ → Fe₂O₃ + SO₂ + SO₃)\n• Displacement: Zn + CuSO₄ → ZnSO₄ + Cu\n• Double Displacement: Na₂SO₄ + BaCl₂ → BaSO₄↓ + 2NaCl\n• Redox: CuO + H₂ → Cu + H₂O (O₂ loss = Reduction, O₂ gain = Oxidation)",
                           "• संयोजन: CaO + H₂O → Ca(OH)₂ + ऊष्मा\n• वियोजन: 2FeSO₄ → Fe₂O₃ + SO₂ + SO₃\n• विस्थापन: Zn + CuSO₄ → ZnSO₄ + Cu\n• द्विविस्थापन: Na₂SO₄ + BaCl₂ → BaSO₄↓ + 2NaCl\n• रेडॉक्स: CuO + H₂ → Cu + H₂O (O₂ जुड़ना = उपचयन, हटना = अपचयन)",
                           "• Combination: CaO + H₂O → Ca(OH)₂ + Heat\n• Decomposition: 2FeSO₄ → Fe₂O₃ + SO₂ + SO₃\n• Displacement: Zn + CuSO₄ → ZnSO₄ + Cu\n• Double Displacement: Na₂SO₄ + BaCl₂ → BaSO₄↓ + 2NaCl\n• Redox: CuO + H₂ → Cu + H₂O"),
                        "Whitewash: Ca(OH)₂ + CO₂ → CaCO₃ + H₂O"
                    ),
                    NotePoint(
                        lt("Rancidity Prevention", "विकृतगंधिता से बचाव", "Rancidity Rokna"),
                        lt("Chips packets are flushed with Nitrogen (N₂) gas to stop oil oxidation and keep chips crispy.",
                           "चिप्स की थैलियों में ऑक्सीजन हटाकर नाइट्रोजन (N₂) गैस भरी जाती है ताकि तेल खराब न हो।",
                           "Chips packets me Nitrogen (N₂) gas bharte hain taaki oil kharab (oxidise) na ho."),
                        "Antioxidants + N₂ gas + Airtight container"
                    )
                ),
                keyTerms = listOf(
                    KeyTerm("Exothermic", lt("Reaction releasing heat (e.g. Respiration).", "ऊष्मा निकलने वाली अभिक्रिया (जैसे श्वसन)।", "Jisme garmi (heat) nikle.")),
                    KeyTerm("Endothermic", lt("Reaction absorbing heat (e.g. Photosynthesis).", "ऊष्मा सोखने वाली अभिक्रिया।", "Jisme heat/light absorb ho."))
                ),
                questions = listOf(
                    PassbookQuestion(
                        id = "sci_ch1_q1", type = QuestionType.SHORT, marks = 2, sourceTag = "NCERT In-Text",
                        question = lt("Why should a magnesium ribbon be cleaned before burning in air?", "वायु में जलाने से पहले मैग्नीशियम रिबन को साफ क्यों किया जाता है?", "Hawa me jalane se pehle Magnesium ribbon ko saaf kyon karte hain?"),
                        answer = lt("Magnesium reacts slowly with moist air to form a protective layer of basic magnesium carbonate/oxide on its surface. Cleaning with sandpaper removes this layer so it burns easily with a dazzling white flame.", "मैग्नीशियम हवा की नमी से अभिक्रिया करके अपने ऊपर मैग्नीशियम ऑक्साइड की परत बना लेता है। रेगमाल से साफ करने पर यह परत हट जाती है और वह आसानी से चमकदार श्वेत ज्वाला से जलता है।", "Magnesium par hawa se Magnesium Oxide ki parat jam jaati hai. Sandpaper se saaf karne par parat hat jaati hai aur wo tez white light ke saath aasani se jalta hai."),
                        kidExplain = lt("Just like scraping off rust or dust from a matchstick head so it lights fast!", "जैसे माचिस या लोहे पर जमी धूल साफ करते हैं ताकि वह फटाफट जल सके!", "Jaise kisi cheez par jami dhool saaf karte hain taaki wo turant jal sake!")
                    ),
                    PassbookQuestion(
                        id = "sci_ch1_q2", type = QuestionType.SHORT, marks = 2, sourceTag = "NCERT Ex Q10",
                        question = lt("Why is respiration considered an exothermic reaction? Explain.", "श्वसन को ऊष्माक्षेपी अभिक्रिया क्यों कहते हैं? वर्णन कीजिए।", "Respiration (saans lena) ko exothermic reaction kyon kehte hain?"),
                        answer = lt("During digestion, carbohydrates break into glucose. Glucose combines with oxygen in our cells and releases energy needed to stay alive: C₆H₁₂O₆ + 6O₂ → 6CO₂ + 6H₂O + Energy. Since energy/heat is released, respiration is exothermic.", "पाचन में भोजन ग्लूकोज़ में बदलता है। कोशिकाओं में यह ग्लूकोज़ ऑक्सीजन से जुड़कर ऊर्जा (ऊष्मा) मुक्त करता है: C₆H₁₂O₆ + 6O₂ → 6CO₂ + 6H₂O + ऊर्जा। ऊर्जा निकलने के कारण यह ऊष्माक्षेपी है।", "Khana digest hokar glucose banta hai. Cells me glucose Oxygen se milkar Energy nikalta hai: C₆H₁₂O₆ + 6O₂ → 6CO₂ + 6H₂O + Energy. Energy nikalne se ye exothermic hai."),
                        kidExplain = lt("Our body is a friendly engine—food + oxygen burns gently inside to keep our body warm (37°C) and give us energy to play!", "हमारा शरीर एक इंजन है—खाना और ऑक्सीजन मिलकर अंदर से गर्मी और खेलने की ताकत बनाते हैं!", "Hamara body ek engine hai—khana + oxygen milkar andar garmi aur khelne ki energy banate hain!")
                    )
                )
            ),
            Chapter(
                id = "sci_ch2", subjectId = SubjectId.SCIENCE, number = 2,
                bookSection = lt("Chemistry • Ch 2", "रसायन विज्ञान • पाठ 2", "Chemistry • Ch 2"),
                title = lt("2. Acids, Bases and Salts", "2. अम्ल, क्षारक एवं लवण", "2. Acids, Bases and Salts"),
                ncertSummary = lt(
                    "Acids (sour, turn blue litmus red, release H⁺ in water) vs Bases (bitter, soapy, turn red litmus blue, release OH⁻). Covers pH scale (0–14), Neutralisation, Chlor-Alkali process, Baking Soda, Washing Soda, Bleaching Powder, and Plaster of Paris.",
                    "अम्ल (खट्टे, नीले लिटमस को लाल, H⁺ आयन) व क्षारक (कड़वे, लाल को नीला, OH⁻ आयन)। pH स्केल (0-14), उदासीनीकरण, क्लोर-क्षार प्रक्रिया, बेकिंग सोडा, धोने का सोडा, विरंजक चूर्ण और प्लास्टर ऑफ पेरिस।",
                    "Acids (khatte, H⁺) vs Bases (kadve, OH⁻), pH scale (0–14), Neutralisation, aur 5 board chemicals: NaOH, Bleaching Powder, Baking Soda, Washing Soda, Plaster of Paris."
                ),
                kidSimpleExplain = lt(
                    "pH scale is a 0-to-14 sourness meter! 7 is neutral pure water. Below 7 (0–6) is sour Lemon/Acid land. Above 7 (8–14) is soapy Soap/Base land!",
                    "pH स्केल 0 से 14 तक खट्टा-कड़वा नापने का थर्मामीटर है! 7 पर साफ पानी बिल्कुल शांत है। 7 से कम खट्टा (अम्ल) और 7 से ज़्यादा साबुन जैसा (क्षारक)!",
                    "pH scale 0 se 14 tak ek meter hai! 7 par paani bilkul neutral. 7 se neeche khatta Acid (nimbu) aur 7 se upar saabun jaisa Base!"
                ),
                notes = listOf(
                    NotePoint(
                        lt("5 Must-Memorise Chemical Formulas", "5 सबसे महत्वपूर्ण रासायनिक सूत्र", "5 Board Chemical Formulas"),
                        lt("1) Bleaching Powder: CaOCl₂\n2) Baking Soda: NaHCO₃\n3) Washing Soda: Na₂CO₃·10H₂O\n4) Plaster of Paris (POP): CaSO₄·½H₂O\n5) Gypsum: CaSO₄·2H₂O",
                           "1) विरंजक चूर्ण: CaOCl₂\n2) बेकिंग सोडा: NaHCO₃\n3) धोने का सोडा: Na₂CO₃·10H₂O\n4) प्लास्टर ऑफ पेरिस (POP): CaSO₄·½H₂O\n5) जिप्सम: CaSO₄·2H₂O",
                           "1) Bleaching Powder: CaOCl₂\n2) Baking Soda: NaHCO₃\n3) Washing Soda: Na₂CO₃·10H₂O\n4) POP: CaSO₄·½H₂O\n5) Gypsum: CaSO₄·2H₂O"),
                        "POP + 1½ H₂O → Gypsum (Hard solid)"
                    )
                ),
                keyTerms = listOf(
                    KeyTerm("pH < 5.5", lt("Tooth decay begins when mouth pH drops below 5.5.", "मुँह का pH 5.5 से कम होने पर दाँत सड़ने लगते हैं।", "Mouth pH 5.5 se kam hone par daant sadte hain."))
                ),
                questions = listOf(
                    PassbookQuestion(
                        id = "sci_ch2_q1", type = QuestionType.SHORT, marks = 2, sourceTag = "NCERT Ex Q12",
                        question = lt("Why does Plaster of Paris need to be stored in a moisture-proof container?", "प्लास्टर ऑफ पेरिस को आर्द्र-रोधी बर्तन में क्यों रखा जाना चाहिए?", "Plaster of Paris ko moisture-proof (sookhe) dabbe me kyon rakhte hain?"),
                        answer = lt("POP (CaSO₄·½H₂O) absorbs moisture/water and sets into a hard solid mass called Gypsum (CaSO₄·2H₂O), making it useless for moulding: CaSO₄·½H₂O + 1½H₂O → CaSO₄·2H₂O.", "POP नमी सोखकर कठोर ठोस जिप्सम में बदल जाता है, जिससे वह बेकार हो जाता है: CaSO₄·½H₂O + 1½H₂O → CaSO₄·2H₂O।", "POP paani/nami sokh kar hard pathar Gypsum ban jata hai, isliye use sookhe dabbe me rakhte hain."),
                        kidExplain = lt("Just like cement turns into rock if rain touches the bag!", "जैसे सीमेंट की बोरी में पानी पड़ने पर वह पत्थर बन जाती है!", "Jaise cement me paani lagne par wo patthar ban jata hai!")
                    )
                )
            ),
            Chapter(
                id = "sci_ch3", subjectId = SubjectId.SCIENCE, number = 3,
                bookSection = lt("Chemistry • Ch 3", "रसायन विज्ञान • पाठ 3", "Chemistry • Ch 3"),
                title = lt("3. Metals and Non-metals", "3. धातु एवं अधातु", "3. Metals and Non-metals"),
                ncertSummary = lt(
                    "Physical & chemical properties, Reactivity Series (K Na Ca Mg Al Zn Fe Pb H Cu Hg Ag Au), Ionic bond formation (electron transfer), Metallurgy (Roasting vs Calcination, Thermit reaction), and Prevention of Corrosion (Galvanisation).",
                    "भौतिक व रासायनिक गुण, सक्रियता श्रेणी, आयनिक यौगिकों का बनना, धातु निष्कर्षण (भर्जन बनाम निस्तापन, थर्मिट अभिक्रिया) और संक्षारण से बचाव (यशदलेपन)।",
                    "Metals vs Non-metals properties, Reactivity Series, Ionic compounds, Roasting vs Calcination, Thermit reaction aur Galvanisation."
                ),
                kidSimpleExplain = lt(
                    "Metals are generous givers—they love donating extra electrons! Non-metals are takers. When a giver meets a taker (Na + Cl), they lock together tightly as table salt!",
                    "धातु दानी हैं—वे अपने इलेक्ट्रॉन दे देते हैं! अधातु लेने वाले हैं। जब दानी (Na) और लेने वाला (Cl) मिलते हैं, तो मजबूत नमक बन जाता है!",
                    "Metals daani hain (electrons dete hain) aur Non-metals lene wale! Dono milkar strong ionic bond banate hain jaise NaCl namak!"
                ),
                notes = listOf(
                    NotePoint(
                        lt("Roasting vs Calcination", "भर्जन बनाम निस्तापन", "Roasting vs Calcination"),
                        lt("Roasting: Heating Sulphide ores in excess air (2ZnS + 3O₂ → 2ZnO + 2SO₂).\nCalcination: Heating Carbonate ores in limited air (ZnCO₃ → ZnO + CO₂).",
                           "भर्जन: सल्फाइड अयस्क को अधिक वायु में गर्म करना।\nनिस्तापन: कार्बोनेट अयस्क को सीमित वायु में गर्म करना।",
                           "Roasting: Sulphide ore + zyada hawa.\nCalcination: Carbonate ore + kam hawa."),
                        "Thermit: Fe₂O₃ + 2Al → 2Fe + Al₂O₃ + Heat"
                    )
                ),
                keyTerms = listOf(
                    KeyTerm("Amphoteric Oxides", lt("Metal oxides reacting with both acids and bases (Al₂O₃, ZnO).", "अम्ल व क्षार दोनों से अभिक्रिया करने वाले ऑक्साइड (Al₂O₃, ZnO)।", "Jo acid aur base dono se react karein (Al₂O₃, ZnO)."))
                ),
                questions = listOf(
                    PassbookQuestion(
                        id = "sci_ch3_q1", type = QuestionType.VERY_SHORT, marks = 1, sourceTag = "NCERT In-Text",
                        question = lt("Why is sodium kept immersed in kerosene oil?", "सोडियम को किरोसिन में डुबोकर क्यों रखा जाता है?", "Sodium ko kerosene (mitti ke tel) me dubokar kyon rakhte hain?"),
                        answer = lt("Sodium is highly reactive and catches fire vigorously when exposed to air or moisture. Kerosene blocks air and water contact.", "सोडियम अत्यंत अभिक्रियाशील है और हवा व नमी के संपर्क में आते ही आग पकड़ लेता है, इसलिए इसे केरोसिन में रखते हैं।", "Sodium bahut zyada reactive hai aur hawa/paani se turant aag pakad leta hai, isliye kerosene me rakhte hain."),
                        kidExplain = lt("Sodium is so hyper it sparks on touching air or water—kerosene acts like a safety blanket!", "सोडियम हवा-पानी छूते ही जलने लगता है, इसलिए मिट्टी का तेल उसके लिए सुरक्षा कवच है!", "Sodium hawa lagte hi jalne lagta hai, kerosene uska safety blanket hai!")
                    )
                )
            ),
            Chapter(
                id = "sci_ch4", subjectId = SubjectId.SCIENCE, number = 4,
                bookSection = lt("Chemistry • Ch 4", "रसायन विज्ञान • पाठ 4", "Chemistry • Ch 4"),
                title = lt("4. Carbon and its Compounds", "4. कार्बन एवं उसके यौगिक", "4. Carbon and its Compounds"),
                ncertSummary = lt(
                    "Covalent bonding, Versatile nature of Carbon (Catenation & Tetravalency), Saturated (Alkanes CₙH₂ₙ₊₂) vs Unsaturated (Alkenes CₙH₂ₙ, Alkynes CₙH₂ₙ₋₂), Functional Groups, Homologous Series, Ethanol, Ethanoic Acid (Esterification), and Soaps & Micelles.",
                    "सहसंयोजी आबंध, शृंखलन व चतुःसंयोजकता, संतृप्त (ऐल्केन) व असंतृप्त (ऐल्कीन, ऐल्काइन), प्रकार्यात्मक समूह, समजातीय श्रेणी, एथेनॉल, एथेनॉइक अम्ल और साबुन के मिसेल।",
                    "Covalent bond, Catenation, Alkanes/Alkenes/Alkynes, Functional Groups, Homologous Series, Ethanol, Ethanoic Acid aur Soap Micelles."
                ),
                kidSimpleExplain = lt(
                    "Carbon has 4 hands (tetravalency) and loves holding hands with other carbons in long trains (catenation)! Soap molecules are tiny tadpoles—water-loving head, grease-grabbing tail—that trap dirt in a Micelle bubble!",
                    "कार्बन के 4 हाथ हैं और यह दूसरे कार्बन का हाथ पकड़कर लंबी रेलगाड़ी बना लेता है! साबुन का अणु मैल को मिसेल गोले में पकड़कर पानी से बाहर निकाल देता है!",
                    "Carbon ke 4 haath hain aur ye lambi train bana leta hai! Soap ki poonch mail pakadti hai aur sir paani me ghulkar dirt saaf kar deta hai!"
                ),
                notes = listOf(
                    NotePoint(
                        lt("Hydrocarbon Formulas & Esterification", "हाइड्रोकार्बन व एस्टरीकरण", "Hydrocarbons & Esterification"),
                        lt("• Alkane: CₙH₂ₙ₊₂ (Single bond)\n• Alkene: CₙH₂ₙ (Double bond)\n• Alkyne: CₙH₂ₙ₋₂ (Triple bond)\n• Esterification: CH₃COOH + C₂H₅OH → CH₃COOC₂H₅ (Sweet Ester) + H₂O",
                           "• ऐल्केन: CₙH₂ₙ₊₂ (एकल आबंध)\n• ऐल्कीन: CₙH₂ₙ (द्वि-आबंध)\n• ऐल्काइन: CₙH₂ₙ₋₂ (त्रि-आबंध)\n• एस्टरीकरण: CH₃COOH + C₂H₅OH → एस्टर (मीठी गंध) + H₂O",
                           "• Alkane: CₙH₂ₙ₊₂\n• Alkene: CₙH₂ₙ\n• Alkyne: CₙH₂ₙ₋₂\n• Ester: Acid + Alcohol → Sweet smelling Ester + Water"),
                        "Homologous gap = -CH₂- (14 u)"
                    )
                ),
                keyTerms = listOf(
                    KeyTerm("Micelle", lt("Cluster of soap molecules trapping oily dirt at the center.", "साबुन के अणुओं का गोला जो बीच में तेल-मैल को फँसाता है।", "Soap molecules ka guchha jo oil/mail ko pakadta hai."))
                ),
                questions = listOf(
                    PassbookQuestion(
                        id = "sci_ch4_q1", type = QuestionType.SHORT, marks = 3, sourceTag = "NCERT Ex Q15",
                        question = lt("Explain the mechanism of the cleaning action of soaps.", "साबुन की सफाई प्रक्रिया की क्रियाविधि समझाइए।", "Soap se kapde kaise saaf hote hain (Micelle mechanism)?"),
                        answer = lt("Soap molecules have a hydrophobic (water-repelling, oil-soluble) hydrocarbon tail and a hydrophilic (water-loving) ionic head. In water, tails attach to oily dirt and heads face outward forming spherical Micelles, which rinse away with water.", "साबुन के अणु के दो सिरे होते हैं: जलरागी (आयनिक सिरा) और जलविरागी (हाइड्रोकार्बन पूँछ)। पूँछ तेल के मैल से जुड़ती है और सिरे बाहर पानी की ओर रहते हैं, जिससे मिसेल बनता है जो पानी के साथ धुल जाता है।", "Soap ke 2 hisse hote hain: water-loving head aur oil-loving tail. Tail mail ko pakad kar andar band karti hai aur head paani me ghulkar Micelle ko baha le jata hai."),
                        kidExplain = lt("Imagine 20 friends holding a dirty muddy ball in the middle and holding water's hand outside—water pulls the whole circle away!", "जैसे 20 दोस्त मिलकर गंदी गेंद को बीच में पकड़ें और बाहर से पानी का हाथ पकड़ लें—पानी सबको बहा ले जाता है!", "Jaise 20 dost mail ko beech me pakad kar circle bana lein aur paani sabko baha le jaye!")
                    )
                )
            ),
            Chapter(
                id = "sci_ch5", subjectId = SubjectId.SCIENCE, number = 5,
                bookSection = lt("Biology • Ch 5", "जीव विज्ञान • पाठ 5", "Biology • Ch 5"),
                title = lt("5. Life Processes", "5. जैव प्रक्रम", "5. Life Processes (Jaiv Prakram)"),
                ncertSummary = lt(
                    "Four vital processes: Nutrition (Photosynthesis 6CO₂+6H₂O→C₆H₁₂O₆+6O₂, Human Digestion), Respiration (Aerobic vs Anaerobic, Alveoli), Transportation (Double circulation in Human Heart, Xylem & Phloem), and Excretion (Nephron urine formation).",
                    "चार मुख्य प्रक्रम: पोषण (प्रकाश संश्लेषण, मानव पाचन), श्वसन (वायवीय व अवायवीय), वहन (मानव हृदय में दोहरा परिसंचरण, जाइलम व फ्लोएम) और उत्सर्जन (नेफ्रॉन/वृक्काणु)।",
                    "4 main processes: Nutrition (Photosynthesis & Digestion), Respiration (Aerobic/Anaerobic), Transportation (Heart double circulation, Xylem/Phloem), aur Excretion (Kidney Nephron)."
                ),
                kidSimpleExplain = lt(
                    "Our body is a busy city: Stomach is the kitchen, Lungs are air windows, Heart is the 4-room water pump pushing red delivery trucks (blood), and Kidneys (Nephrons) are the city water filters!",
                    "हमारा शरीर एक शहर है: पेट रसोईघर है, फेफड़े हवा की खिड़की, हृदय 4 कमरों वाला पंप और गुर्दे (नेफ्रॉन) सफाई के फिल्टर हैं!",
                    "Body ek shehar hai: Pet kitchen, Lungs hawa ki khidki, Heart 4-room pump aur Kidney/Nephron paani saaf karne wala filter!"
                ),
                notes = listOf(
                    NotePoint(
                        lt("Xylem vs Phloem & Double Circulation", "जाइलम व फ्लोएम एवं दोहरा परिसंचरण", "Xylem vs Phloem & Heart"),
                        lt("• Xylem: Water & minerals UP only (roots → leaves).\n• Phloem: Food UP & DOWN (translocation).\n• Double Circulation: Blood passes through heart twice per body cycle—keeps O₂-rich and CO₂-rich blood separate!",
                           "• जाइलम: जल व खनिज केवल ऊपर ले जाता है।\n• फ्लोएम: भोजन को ऊपर-नीचे दोनों तरफ ले जाता है।\n• दोहरा परिसंचरण: एक चक्र में रक्त हृदय से दो बार गुजरता है ताकि शुद्ध और अशुद्ध रक्त न मिलें।",
                           "• Xylem: Paani sirf upar.\n• Phloem: Khana upar-neeche.\n• Double Circulation: Blood heart se 2 baar guzarta hai taaki O₂ aur CO₂ blood mix na ho."),
                        "Kidney structural unit = Nephron"
                    )
                ),
                keyTerms = listOf(
                    KeyTerm("ATP", lt("Energy currency of the cell.", "कोशिका की ऊर्जा मुद्रा।", "Cell ki energy currency."))
                ),
                questions = listOf(
                    PassbookQuestion(
                        id = "sci_ch5_q1", type = QuestionType.LONG, marks = 4, sourceTag = "NCERT Ex Q11",
                        question = lt("Describe double circulation of blood in human beings. Why is it necessary?", "मनुष्य में दोहरे परिसंचरण की व्याख्या कीजिए। यह क्यों आवश्यक है?", "Humans me Double Circulation kya hai aur kyon zaroori hai?"),
                        answer = lt("In one complete cycle, blood enters the human heart twice: (1) Deoxygenated blood goes from right ventricle to lungs for oxygen and returns to left atrium (Pulmonary circulation). (2) Oxygenated blood goes from left ventricle to the whole body and returns to right atrium (Systemic circulation). It is necessary for warm-blooded mammals/birds to prevent mixing of oxygenated and deoxygenated blood, ensuring high energy supply.", "मानव हृदय में एक चक्र पूरा करने के लिए रक्त दो बार गुजरता है: (1) अशुद्ध रक्त दाएँ निलय से फेफड़ों में शुद्ध होकर बाएँ अलिंद में आता है। (2) शुद्ध रक्त बाएँ निलय से पूरे शरीर में जाकर दाएँ अलिंद में लौटता है। यह आवश्यक है ताकि ऑक्सीजनित और विऑक्सीजनित रक्त न मिलें और शरीर के तापमान हेतु अधिक ऊर्जा मिल सके।", "Ek round me blood heart se 2 baar guzarta hai (Heart→Lungs→Heart aur Heart→Body→Heart). Isse O₂ aur CO₂ blood mix nahi hota aur hume zyada energy milti hai."),
                        kidExplain = lt("Two separate lanes on a highway so fresh oxygen trucks never crash into dirty CO₂ trucks!", "हाईवे पर दो अलग लेन—ताकि साफ ऑक्सीजन और गंदी गैस वाले ट्रक आपस में न मिलें!", "Highway par 2 alag lanes—taaki fresh oxygen aur ganda CO₂ blood mix na hon!")
                    )
                )
            ),
            Chapter(
                id = "sci_ch6", subjectId = SubjectId.SCIENCE, number = 6,
                bookSection = lt("Biology • Ch 6", "जीव विज्ञान • पाठ 6", "Biology • Ch 6"),
                title = lt("6. Control and Coordination", "6. नियंत्रण एवं समन्वय", "6. Control & Coordination"),
                ncertSummary = lt(
                    "Nervous system (Neuron structure, Synapse, Reflex Arc, Brain: Forebrain-thinking, Midbrain, Hindbrain-Cerebellum balance & Medulla involuntary actions), Plant hormones (Auxin, Gibberellin, Cytokinin, Abscisic acid), and Animal Endocrine hormones (Thyroxine, Insulin, Adrenaline).",
                    "तंत्रिका तंत्र (न्यूरॉन, सिनैप्स, प्रतिवर्ती चाप, मस्तिष्क के भाग: अग्रमस्तिष्क, अनुमस्तिष्क व मेडुला), पादप हार्मोन (ऑक्सिन, जिबरेलिन, साइटोकाइनिन, एब्सिसिक अम्ल) और जंतु हार्मोन (थायरॉक्सिन, इंसुलिन, एड्रेनेलिन)।",
                    "Neuron & Reflex Arc, Brain parts (Cerebrum, Cerebellum, Medulla), Plant hormones (Auxin, ABA) aur Human hormones (Insulin, Thyroxine, Adrenaline)."
                ),
                kidSimpleExplain = lt(
                    "Touch a hot pan? Your spinal cord pulls your hand back BEFORE your brain even hears about it—that's a Reflex Arc! And hormones are slow mail-letters in blood telling you when to grow or fight fear!",
                    "गर्म तवा छूते ही दिमाग के सोचने से पहले रीढ़ की हड्डी हाथ खींच लेती है—यही प्रतिवर्ती क्रिया है! और हार्मोन खून में चलने वाली चिट्ठियाँ हैं!",
                    "Garam tawa chhoote hi dimag ke sochne se pehle spinal cord haath hata deti hai—yahi Reflex Action hai!"
                ),
                notes = listOf(
                    NotePoint(
                        lt("Brain Parts & Hormones Table", "मस्तिष्क व हार्मोन सारणी", "Brain & Hormones"),
                        lt("• Forebrain (Cerebrum): Thinking & memory\n• Cerebellum: Posture & walking balance\n• Medulla: BP, salivation, vomiting\n• Insulin (Pancreas): Lowers blood sugar\n• Thyroxine (Thyroid): Needs Iodine; prevents Goitre",
                           "• अग्रमस्तिष्क: सोचना और याददाश्त\n• अनुमस्तिष्क: शरीर का संतुलन\n• मेडुला: रक्तदाब, लार, वमन\n• इंसुलिन: रक्त शर्करा कम करता है\n• थायरॉक्सिन: आयोडीन से बनता है (घेंघा रोकता है)",
                           "• Cerebrum: Sochna\n• Cerebellum: Balance\n• Medulla: BP/vomiting\n• Insulin: Sugar control\n• Thyroxine: Iodine needed"),
                        "Gap between neurons = Synapse"
                    )
                ),
                keyTerms = listOf(
                    KeyTerm("Auxin", lt("Plant hormone causing phototropism (bending toward light).", "पौधों को प्रकाश की ओर मोड़ने वाला हार्मोन।", "Plant ko light ki taraf modne wala hormone."))
                ),
                questions = listOf(
                    PassbookQuestion(
                        id = "sci_ch6_q1", type = QuestionType.SHORT, marks = 2, sourceTag = "NCERT Ex Q8",
                        question = lt("Why are some patients of diabetes treated by giving injections of insulin?", "मधुमेह के कुछ रोगियों की चिकित्सा इंसुलिन का इंजेक्शन देकर क्यों की जाती है?", "Diabetes ke patients ko Insulin ka injection kyon dete hain?"),
                        answer = lt("Insulin hormone produced by pancreas regulates blood sugar level. In diabetic patients, pancreas produces insufficient insulin, causing high blood sugar; hence insulin injections lower and control sugar levels.", "अग्न्याशय द्वारा निर्मित इंसुलिन हार्मोन रक्त में शर्करा के स्तर को नियंत्रित करता है। मधुमेह रोगियों में इंसुलिन कम बनने से शुगर बढ़ जाती है, इसलिए इंजेक्शन से इसे नियंत्रित करते हैं।", "Insulin hormone blood sugar control karta hai. Diabetes me ye kam banta hai, isliye injection dekar sugar kam rakhte hain."),
                        kidExplain = lt("Insulin is the key that opens body doors so sugar can enter cells instead of crowding the blood!", "इंसुलिन वह चाबी है जो कोशिकाओं का दरवाजा खोलकर खून की अतिरिक्त चीनी अंदर भेजती है!", "Insulin wo chaabi hai jo extra sugar ko blood se nikal kar cells ke andar bhejti hai!")
                    )
                )
            ),
            Chapter(
                id = "sci_ch7", subjectId = SubjectId.SCIENCE, number = 7,
                bookSection = lt("Biology • Ch 7", "जीव विज्ञान • पाठ 7", "Biology • Ch 7"),
                title = lt("7. How do Organisms Reproduce?", "7. जीव जनन कैसे करते हैं?", "7. How do Organisms Reproduce?"),
                ncertSummary = lt(
                    "Importance of DNA copying & variations, Asexual modes (Fission in Amoeba/Leishmania, Fragmentation, Regeneration in Planaria, Budding in Hydra/Yeast, Vegetative propagation, Spore formation), Sexual reproduction in Flowering Plants (Pollination & Fertilisation) and Human Reproductive Health.",
                    "DNA प्रतिकृति व विभिन्नता का महत्व, अलैंगिक जनन (विखंडन, खंडन, पुनरुद्भवन, मुकुलन, कायिक प्रवर्धन, बीजाणु समासंघ), पुष्पी पादपों में लैंगिक जनन और मानव जनन स्वास्थ्य।",
                    "DNA copying, Asexual reproduction (Fission, Budding, Regeneration, Spore formation), Flower Pollination/Fertilisation aur Reproductive Health."
                ),
                kidSimpleExplain = lt(
                    "Reproduction is making a new copy of life using a DNA recipe book! Asexual = 1 parent makes an exact clone (like Hydra growing a mini-me bud). Sexual = 2 parents mix recipes for healthy variety!",
                    "जनन जीवन की डीएनए रेसिपी किताब की नई कॉपी बनाना है! अलैंगिक में एक ही जनक से नया जीव (जैसे हाइड्रा पर कली) बनता है, और लैंगिक में दोनों से मिलकर विभिन्नता आती है!",
                    "Reproduction matlab DNA recipe ki copy banana! Asexual me 1 parent (jaise Hydra budding), Sexual me 2 parents se nayi variety aati hai!"
                ),
                notes = listOf(
                    NotePoint(
                        lt("Asexual Modes Quick Match", "अलैंगिक जनन के उदाहरण", "Asexual Modes Match"),
                        lt("• Binary Fission: Amoeba, Leishmania\n• Multiple Fission: Plasmodium\n• Budding: Hydra, Yeast\n• Regeneration: Planaria\n• Spore Formation: Rhizopus (Bread mould)",
                           "• द्विखंडन: अमीबा, लेस्मानिया\n• बहुखंडन: प्लैज्मोडियम\n• मुकुलन: हाइड्रा, यीस्ट\n• पुनरुद्भवन: प्लैनेरिया\n• बीजाणु: राइजोपस (कवक)",
                           "• Binary Fission: Amoeba\n• Multiple: Plasmodium\n• Budding: Hydra, Yeast\n• Regeneration: Planaria\n• Spores: Rhizopus"),
                        "Self vs Cross Pollination"
                    )
                ),
                keyTerms = listOf(
                    KeyTerm("Placenta", lt("Disc tissue supplying nutrition from mother to embryo.", "माँ से भ्रूण को पोषण देने वाला विशेष ऊतक।", "Maa se baby ko khana/oxygen dene wala tissue."))
                ),
                questions = listOf(
                    PassbookQuestion(
                        id = "sci_ch7_q1", type = QuestionType.SHORT, marks = 2, sourceTag = "NCERT In-Text",
                        question = lt("How does binary fission differ from multiple fission?", "द्विखंडन, बहुखंडन से किस प्रकार भिन्न है?", "Binary fission aur Multiple fission me kya antar hai?"),
                        answer = lt("In binary fission (e.g., Amoeba), one parent cell divides into two equal daughter cells under favourable conditions. In multiple fission (e.g., Plasmodium), one cell divides repeatedly inside a cyst into many daughter cells simultaneously.", "द्विखंडन (जैसे अमीबा) में एक कोशिका दो बराबर भागों में बँटती है। बहुखंडन (जैसे प्लैज्मोडियम) में एक कोशिका एक साथ अनेक संतति कोशिकाओं में विभाजित होती है।", "Binary fission (Amoeba) me 1 cell 2 hisson me toot-ti hai. Multiple fission (Plasmodium) me 1 cell ek saath bahut saari cells banati hai."),
                        kidExplain = lt("Binary = cutting 1 apple into 2 halves; Multiple = breaking 1 pomegranate into dozens of seeds!", "द्विखंडन = सेब के 2 टुकड़े; बहुखंडन = अनार के ढेर सारे दाने!", "Binary = 1 ke 2 tukde; Multiple = 1 ke bahut saare tukde!")
                    )
                )
            ),
            Chapter(
                id = "sci_ch8", subjectId = SubjectId.SCIENCE, number = 8,
                bookSection = lt("Biology • Ch 8", "जीव विज्ञान • पाठ 8", "Biology • Ch 8"),
                title = lt("8. Heredity", "8. आनुवंशिकता", "8. Heredity (Aanuvanshikta)"),
                ncertSummary = lt(
                    "Accumulation of variations, Mendel's Pea Plant experiments (Monohybrid cross 3:1 phenotypic / 1:2:1 genotypic ratio, Dihybrid cross 9:3:3:1), Dominant vs Recessive traits, and Sex Determination in Humans (XX = Girl, XY = Boy, 50-50 chance from father's chromosome).",
                    "विभिन्नताओं का संचयन, मेंडल के मटर पर प्रयोग (एकल संकर अनुपात 3:1 व द्विसंकर 9:3:3:1), प्रभावी व अप्रभावी लक्षण, तथा मानव में लिंग निर्धारण (XX लड़की, XY लड़का)।",
                    "Mendel ke Pea Plant experiments (3:1 aur 9:3:3:1 ratio), Dominant vs Recessive traits aur Human Sex Determination (XX/XY)."
                ),
                kidSimpleExplain = lt(
                    "Genes are height/eye-color cards passed from parents! If a loud Dominant card (Tall 'T') sits next to a quiet Recessive card (Short 't'), the plant looks Tall!",
                    "जीन माता-पिता से मिलने वाले गुण-कार्ड हैं! अगर तेज 'लंबा' कार्ड (T) और शांत 'बौना' कार्ड (t) साथ आएँ, तो पौधा लंबा ही दिखेगा!",
                    "Genes parents se milne wale cards hain! Loud Dominant card (T) ke samne chhota card (t) chhup jata hai, isliye plant Tall dikhta hai!"
                ),
                notes = listOf(
                    NotePoint(
                        lt("Mendel's Ratios & Sex Determination", "मेंडल के अनुपात व लिंग निर्धारण", "Mendel Ratios & Sex Determination"),
                        lt("• Monohybrid F₂ Phenotype: 3 Tall : 1 Dwarf (Genotype 1:2:1)\n• Dihybrid F₂ Ratio: 9 : 3 : 3 : 1\n• Sex Determination: Mother always gives X; Father gives X (Girl XX) or Y (Boy XY).",
                           "• एकल संकर F₂ लक्षणप्ररूप: 3:1 (जीनप्ररूप 1:2:1)\n• द्विसंकर F₂ अनुपात: 9:3:3:1\n• लिंग निर्धारण: माँ हमेशा X देती है; पिता का X (लड़की) या Y (लड़का) लिंग तय करता है।",
                           "• Monohybrid F₂: 3:1\n• Dihybrid F₂: 9:3:3:1\n• Sex: Mother X + Father X = Girl; Father Y = Boy."),
                        "Father's Y chromosome decides Boy"
                    )
                ),
                keyTerms = listOf(
                    KeyTerm("Gene", lt("Segment of DNA coding for a specific protein/trait.", "DNA का वह खंड जो किसी लक्षण/प्रोटीन को नियंत्रित करता है।", "DNA ka wo hissa jo ek trait control karta hai."))
                ),
                questions = listOf(
                    PassbookQuestion(
                        id = "sci_ch8_q1", type = QuestionType.SHORT, marks = 2, sourceTag = "NCERT In-Text",
                        question = lt("How is the sex of a child determined in human beings?", "मानव में बच्चे का लिंग निर्धारण कैसे होता है?", "Humans me baby boy ya girl kaise decide hota hai?"),
                        answer = lt("Women have XX sex chromosomes and always pass X. Men have XY chromosomes and pass either X or Y. If sperm carrying X fertilises the egg (X), the child is XX (girl); if sperm carrying Y fertilises it, the child is XY (boy).", "स्त्रियों में XX और पुरुषों में XY गुणसूत्र होते हैं। माँ से हमेशा X आता है। यदि पिता का X गुणसूत्र मिले तो XX (लड़की) और Y मिले तो XY (लड़का) होता है।", "Mother ke paas XX aur Father ke paas XY hota hai. Maa se hamesha X milta hai; Father se X mile to XX (girl) aur Y mile to XY (boy)."),
                        kidExplain = lt("Mother always deals an X card; Father flips a coin between X and Y!", "माँ हमेशा X कार्ड देती है; पिता के पास से X या Y में से कोई एक आता है!", "Maa hamesha X deti hai; Papa ki side se X ya Y decide karta hai!")
                    )
                )
            ),
            Chapter(
                id = "sci_ch9", subjectId = SubjectId.SCIENCE, number = 9,
                bookSection = lt("Physics • Ch 9", "भौतिक विज्ञान • पाठ 9", "Physics • Ch 9"),
                title = lt("9. Light – Reflection and Refraction", "9. प्रकाश – परावर्तन तथा अपवर्तन", "9. Light – Reflection & Refraction"),
                ncertSummary = lt(
                    "Laws of reflection, Spherical mirrors (Concave & Convex) ray diagrams, Mirror Formula (1/v + 1/u = 1/f), Magnification m = -v/u, Refraction, Snell's Law (sin i / sin r = n), Lens Formula (1/v - 1/u = 1/f), and Power of Lens P = 1/f (Dioptre).",
                    "परावर्तन के नियम, गोलीय दर्पण (अवतल व उत्तल), दर्पण सूत्र (1/v + 1/u = 1/f), आवर्धन, अपवर्तन व स्नेल का नियम, लेंस सूत्र (1/v - 1/u = 1/f) और लेंस की क्षमता P = 1/f (डायोप्टर)।",
                    "Reflection laws, Concave/Convex Mirrors, Mirror Formula (1/v + 1/u = 1/f), Refraction, Snell's Law, Lens Formula (1/v - 1/u = 1/f) aur Power (Dioptre)."
                ),
                kidSimpleExplain = lt(
                    "Reflection = light bouncing off a mirror like a rubber ball off a wall! Refraction = light bending when stepping from fast air into thick water like a runner slowing in mud!",
                    "परावर्तन = गेंद का दीवार से टकराकर लौटना! अपवर्तन = हवा से पानी में घुसते ही प्रकाश की चाल धीमी होकर मुड़ जाना!",
                    "Reflection = ball ka mirror se takra kar wapas aana! Refraction = hawa se paani me ghuste hi light ka mud jana!"
                ),
                notes = listOf(
                    NotePoint(
                        lt("Mirror vs Lens Formulas (Sign Convention)", "दर्पण बनाम लेंस सूत्र", "Mirror vs Lens Formulas"),
                        lt("• Mirror Formula: 1/v + 1/u = 1/f  |  m = -v/u\n• Lens Formula: 1/v - 1/u = 1/f  |  m = v/u\n• Power P = 1 / f (in metres), unit Dioptre (D).\n• u is ALWAYS negative! Concave f = -ve, Convex f = +ve.",
                           "• दर्पण सूत्र: 1/v + 1/u = 1/f  |  m = -v/u\n• लेंस सूत्र: 1/v - 1/u = 1/f  |  m = v/u\n• क्षमता P = 1 / f (मीटर में), मात्रक डायोप्टर (D)।\n• u हमेशा ऋणात्मक! अवतल f = -ve, उत्तल f = +ve।",
                           "• Mirror: 1/v + 1/u = 1/f | m = -v/u\n• Lens: 1/v - 1/u = 1/f | m = v/u\n• Power P = 1/f(m) Dioptre\n• u hamesha minus!"),
                        "Concave f = (-), Convex f = (+)"
                    )
                ),
                keyTerms = listOf(
                    KeyTerm("1 Dioptre", lt("Power of a lens of focal length 1 metre.", "1 मीटर फोकस दूरी वाले लेंस की क्षमता।", "1 metre focal length wale lens ki power."))
                ),
                questions = listOf(
                    PassbookQuestion(
                        id = "sci_ch9_q1", type = QuestionType.SHORT, marks = 2, sourceTag = "NCERT In-Text",
                        question = lt("Why do we prefer a convex mirror as a rear-view mirror in vehicles?", "हम वाहनों में उत्तल दर्पण को पश्च-दृश्य दर्पण के रूप में वरीयता क्यों देते हैं?", "Gaadiyon me peeche dekhne ke liye Convex Mirror kyon lagate hain?"),
                        answer = lt("A convex mirror always forms an erect (upright) and diminished image of distant objects and curves outward giving a much wider field of view than a plane mirror.", "उत्तल दर्पण सदैव सीधा तथा छोटा प्रतिबिंब बनाता है और बाहर की ओर उभरा होने के कारण इसका दृष्टि-क्षेत्र (field of view) बहुत बड़ा होता है।", "Convex mirror hamesha seedha aur chhota image banata hai aur iska view area bahut bada hota hai, jisse peeche ki poori road dikhti hai."),
                        kidExplain = lt("It shrinks big trucks into small upright pictures so you can see the whole road behind you!", "यह बड़े ट्रकों को छोटा करके सीधा दिखाता है ताकि पीछे की पूरी सड़क एक छोटे शीशे में दिख जाए!", "Ye bade trucks ko chhota aur seedha dikha kar poori road ek mirror me dikha deta hai!")
                    )
                )
            ),
            Chapter(
                id = "sci_ch10", subjectId = SubjectId.SCIENCE, number = 10,
                bookSection = lt("Physics • Ch 10", "भौतिक विज्ञान • पाठ 10", "Physics • Ch 10"),
                title = lt("10. The Human Eye and the Colourful World", "10. मानव नेत्र तथा रंगबिरंगा संसार", "10. Human Eye & Colourful World"),
                ncertSummary = lt(
                    "Structure of Human Eye & Power of Accommodation, 3 Defects (Myopia → Concave lens, Hypermetropia → Convex lens, Presbyopia → Bifocal), Dispersion through Prism (VIBGYOR), Atmospheric Refraction (Twinkling of stars), and Tyndall / Scattering (Blue sky, Red sunset).",
                    "मानव नेत्र की संरचना व समंजन क्षमता, दृष्टि दोष (निकट दृष्टि → अवतल लेंस, दूर दृष्टि → उत्तल लेंस, जरा-दूरदृष्टिता → द्विफोकसी), प्रिज्म द्वारा विक्षेपण, वायुमंडलीय अपवर्तन (तारों का टिमटिमाना) और प्रकीर्णन (नीला आकाश)।",
                    "Eye & Accommodation, Defects (Myopia = Concave, Hypermetropia = Convex), Prism VIBGYOR, Stars Twinkling (Refraction) & Blue Sky (Scattering)."
                ),
                kidSimpleExplain = lt(
                    "Blue light has short hops so air dust scatters it everywhere—making the sky blue! Red light takes long giant leaps—so it reaches our eyes straight at sunset and danger signals!",
                    "नीला रंग छोटी छलांग लगाता है इसलिए हवा में फैलकर आकाश को नीला बना देता है! लाल रंग लंबी छलांग लगाकर दूर तक जाता है—इसलिए खतरे के सिग्नल लाल होते हैं!",
                    "Blue light hawa me har taraf bikhar jati hai—isliye sky blue dikhta hai! Red light bina bikhre door tak jati hai—isliye danger signal red hote hain!"
                ),
                notes = listOf(
                    NotePoint(
                        lt("Eye Defects & Correction", "दृष्टि दोष व निवारण", "Eye Defects Trick"),
                        lt("• Myopia (Near-sighted): Can see near, not far → Concave lens (-).\n• Hypermetropia (Far-sighted): Can see far, not near → Convex lens (+).\n• Presbyopia: Old age weak ciliary muscles → Bifocal lens.",
                           "• निकट-दृष्टि दोष: पास दिखे, दूर नहीं → अवतल लेंस।\n• दूर-दृष्टि दोष: दूर दिखे, पास नहीं → उत्तल लेंस।\n• जरा-दूरदृष्टिता: बुढ़ापे में दोनों दोष → द्विफोकसी लेंस।",
                           "• Myopia (door dhundhla): Concave lens\n• Hypermetropia (paas dhundhla): Convex lens\n• Presbyopia: Bifocal lens"),
                        "Least distance of distinct vision = 25 cm"
                    )
                ),
                keyTerms = listOf(
                    KeyTerm("Dispersion", lt("Splitting of white light into 7 VIBGYOR colours by a prism.", "प्रिज्म द्वारा श्वेत प्रकाश का 7 रंगों में बँटना।", "White light ka 7 rangon me tootna."))
                ),
                questions = listOf(
                    PassbookQuestion(
                        id = "sci_ch10_q1", type = QuestionType.SHORT, marks = 2, sourceTag = "NCERT Ex Q10",
                        question = lt("Why do stars twinkle but planets do not?", "तारे क्यों टिमटिमाते हैं, परंतु ग्रह नहीं?", "Taare kyon timtimate hain par planets kyon nahi?"),
                        answer = lt("Stars are very far and act as point sources of light; continuous atmospheric refraction bends their thin light beam repeatedly, changing apparent brightness. Planets are much closer and act as extended sources of many points, cancelling out brightness changes.", "तारे बहुत दूर होने से प्रकाश के बिंदु स्रोत लगते हैं, वायुमंडलीय अपवर्तन से उनकी किरणें लगातार मुड़ती हैं इसलिए वे टिमटिमाते हैं। ग्रह पास होने से विस्तृत स्रोत हैं, अतः औसत प्रभाव शून्य होने से वे नहीं टिमटिमाते।", "Taare bahut door hain (point source), hawa ki paraton se light baar-baar mudti hai to wo timtimate hain. Planets paas hain (bada source), isliye unki chamak steady rehti hai."),
                        kidExplain = lt("A distant tiny candle flickers in wind, while a big nearby headlight stays steady!", "दूर की एक छोटी मोमबत्ती हवा में हिलती दिखती है, पर पास की बड़ी हेडलाइट स्थिर रहती है!", "Door ki chhoti mombatti hilti dikhti hai, par paas ki badi torch steady rehti hai!")
                    )
                )
            ),
            Chapter(
                id = "sci_ch11", subjectId = SubjectId.SCIENCE, number = 11,
                bookSection = lt("Physics • Ch 11", "भौतिक विज्ञान • पाठ 11", "Physics • Ch 11"),
                title = lt("11. Electricity", "11. विद्युत", "11. Electricity (Vidyut)"),
                ncertSummary = lt(
                    "Electric Current I = Q/t (Ampere), Potential Difference V = W/Q (Volt), Ohm's Law V = IR, Resistance R = ρl/A, Series (Rₛ = R₁+R₂+R₃) vs Parallel (1/Rₚ = 1/R₁+1/R₂), Joule's Heating Law H = I²Rt, and Electric Power P = VI = I²R = V²/R (1 kWh = 3.6×10⁶ J).",
                    "विद्युत धारा I = Q/t, विभवांतर V = W/Q, ओम का नियम V = IR, प्रतिरोध R = ρl/A, श्रेणीक्रम व पार्श्वक्रम संयोजन, जूल का तापन नियम H = I²Rt, और विद्युत शक्ति P = VI (1 kWh = 3.6×10⁶ J)।",
                    "Current I=Q/t, Voltage V=W/Q, Ohm's Law V=IR, Series vs Parallel, Heating H=I²Rt aur Power P=VI (1 Unit = 3.6×10⁶ J)."
                ),
                kidSimpleExplain = lt(
                    "Imagine water in a pipe: Voltage (V) is water pressure, Current (I) is water flow speed, and Resistance (R) is a narrow bumpy pipe slowing the water down!",
                    "पाइप में पानी की तरह समझो: वोल्टेज (V) पानी का दबाव है, करंट (I) बहने की रफ्तार और प्रतिरोध (R) पाइप के अंदर के पत्थर जो पानी को रोकते हैं!",
                    "Pipe me paani ki tarah samjho: Voltage = pressure, Current = flow speed, Resistance = rukawat!"
                ),
                notes = listOf(
                    NotePoint(
                        lt("Electricity Complete Formula Box", "विद्युत के सभी सूत्र", "Electricity All Formulas"),
                        lt("• I = Q/t  (1 C = 6×10¹⁸ electrons)\n• V = W/Q  |  V = IR  |  R = ρl/A\n• Series: R = R₁ + R₂\n• Parallel: 1/R = 1/R₁ + 1/R₂\n• Heat: H = I²Rt  |  Power: P = VI = I²R = V²/R",
                           "• I = Q/t  |  V = W/Q  |  V = IR\n• श्रेणीक्रम: R = R₁ + R₂\n• पार्श्वक्रम: 1/R = 1/R₁ + 1/R₂\n• ऊष्मा: H = I²Rt  |  शक्ति: P = VI = I²R",
                           "• I=Q/t | V=IR | R=ρl/A\n• Series: R₁+R₂ | Parallel: 1/R₁+1/R₂\n• H=I²Rt | P=VI"),
                        "1 kWh (1 Unit) = 3.6 × 10⁶ Joules"
                    )
                ),
                keyTerms = listOf(
                    KeyTerm("Tungsten", lt("High melting point (3380°C) metal used in bulb filaments.", "उच्च गलनांक (3380°C) के कारण बल्ब के तंतु में प्रयुक्त धातु।", "High melting point ke karan bulb filament me use hota hai."))
                ),
                questions = listOf(
                    PassbookQuestion(
                        id = "sci_ch11_q1", type = QuestionType.SHORT, marks = 2, sourceTag = "NCERT In-Text",
                        question = lt("Why are coils of electric toasters and irons made of an alloy rather than a pure metal?", "विद्युत टोस्टर तथा विद्युत इस्तरी के तापन अवयव शुद्ध धातु के न बनाकर किसी मिश्रातु के क्यों बनाए जाते हैं?", "Electric iron aur toaster ka coil pure metal ki jagah alloy ka kyon banate hain?"),
                        answer = lt("1) Alloys have much higher resistivity than pure metals, producing more heat (H = I²Rt). 2) Alloys do not oxidise (burn) readily at high temperatures.", "1) मिश्रातुओं की प्रतिरोधकता शुद्ध धातु से अधिक होती है जिससे अधिक ऊष्मा बनती है। 2) उच्च ताप पर मिश्रातुओं का शीघ्र उपचयन (दहन) नहीं होता।", "1) Alloy ki resistivity zyada hoti hai to garmi achhi banti hai. 2) High heat par ye jalkar kharab (oxidise) nahi hote."),
                        kidExplain = lt("Alloys like Nichrome glow red-hot without melting or burning away!", "मिश्रातु बिना पिघले और जले लाल होकर भरपूर गर्मी देते हैं!", "Alloy bina pighle aur jale garam hokar khoob heat deta hai!")
                    )
                )
            ),
            Chapter(
                id = "sci_ch12", subjectId = SubjectId.SCIENCE, number = 12,
                bookSection = lt("Physics • Ch 12", "भौतिक विज्ञान • पाठ 12", "Physics • Ch 12"),
                title = lt("12. Magnetic Effects of Electric Current", "12. विद्युत धारा के चुंबकीय प्रभाव", "12. Magnetic Effects of Current"),
                ncertSummary = lt(
                    "Magnetic field lines (North→South outside, never intersect), Right-Hand Thumb Rule, Solenoid & Electromagnet, Fleming's Left-Hand Rule (Force on current-carrying conductor), and Domestic Electric Circuits (Live-Red, Neutral-Black, Earth-Green, Fuse & Overloading).",
                    "चुंबकीय क्षेत्र रेखाएँ (कभी नहीं काटतीं), दक्षिण-हस्त अंगुष्ठ नियम, परिनालिका, फ्लेमिंग का वामहस्त नियम, और घरेलू विद्युत परिपथ (विद्युन्मय-लाल, उदासीन-काला, भूसंपर्क-हरा, फ्यूज)।",
                    "Magnetic field lines, Right-Hand Thumb Rule, Solenoid, Fleming's Left-Hand Rule aur Domestic Circuit (Live/Neutral/Earth wire + Fuse)."
                ),
                kidSimpleExplain = lt(
                    "Electricity and magnetism are best buddies! Send current through a coiled wire (Solenoid) and it turns into a magic magnet you can switch ON and OFF!",
                    "बिजली और चुंबक पक्के दोस्त हैं! तार की कुंडली (परिनालिका) में करंट भेजते ही वह जादुई चुंबक बन जाती है जिसे बटन से बंद-चालू कर सकते हैं!",
                    "Bijli aur chumbak pakke dost hain! Coil (Solenoid) me current bhejte hi wo switch-ON/OFF magnet ban jata hai!"
                ),
                notes = listOf(
                    NotePoint(
                        lt("Domestic Wire Colours & Rules", "घरेलू तारों के रंग व नियम", "Domestic Wires & Rules"),
                        lt("• Live wire: Red (220 V, 50 Hz in India)\n• Neutral wire: Black\n• Earth wire: Green (prevents electric shock on metallic appliances)\n• Fleming's Left-Hand Rule: Thumb = Force, Forefinger = Field, Middle = Current (FBI).",
                           "• विद्युन्मय तार: लाल (220V, 50Hz)\n• उदासीन तार: काला\n• भूसंपर्क तार: हरा (करंट लगने से बचाता है)\n• फ्लेमिंग वामहस्त: अंगूठा=बल, तर्जनी=चुंबकीय क्षेत्र, मध्यमा=धारा।",
                           "• Live: Red (220V, 50Hz)\n• Neutral: Black\n• Earth: Green (shock se bachata hai)\n• Left-Hand Rule: Father(Force)-Mother(Mag Field)-Child(Current)."),
                        "Field lines NEVER intersect!"
                    )
                ),
                keyTerms = listOf(
                    KeyTerm("Electric Fuse", lt("Safety wire with low melting point that melts during short-circuit.", "कम गलनांक का सुरक्षा तार जो अतिभारण में पिघलकर उपकरण बचाता है।", "Kam melting point wala safety wire jo short circuit me toot jata hai."))
                ),
                questions = listOf(
                    PassbookQuestion(
                        id = "sci_ch12_q1", type = QuestionType.SHORT, marks = 2, sourceTag = "NCERT In-Text",
                        question = lt("Why don't two magnetic field lines intersect each other?", "दो चुंबकीय क्षेत्र रेखाएँ एक-दूसरे को प्रतिच्छेद क्यों नहीं करतीं?", "Do magnetic field lines aapas me cross (cut) kyon nahi karti?"),
                        answer = lt("If two magnetic field lines intersected, a compass needle placed at that point would have to point in two directions simultaneously, which is impossible.", "यदि दो रेखाएँ काटेंगी तो प्रतिच्छेद बिंदु पर दिक्सूचक की सुई दो दिशाओं की ओर संकेत करेगी, जो कि असंभव है।", "Agar wo cross karengi to ek hi point par compass ki sui 2 alag directions dikhayegi, jo bilkul namumkin hai."),
                        kidExplain = lt("One compass needle cannot point North and East at the exact same moment!", "एक सुई एक ही समय में दो अलग दिशाएँ नहीं दिखा सकती!", "Ek sui ek hi time par 2 alag taraf ishara nahi kar sakti!")
                    )
                )
            ),
            Chapter(
                id = "sci_ch13", subjectId = SubjectId.SCIENCE, number = 13,
                bookSection = lt("Biology • Ch 13", "जीव विज्ञान • पाठ 13", "Biology • Ch 13"),
                title = lt("13. Our Environment", "13. हमारा पर्यावरण", "13. Our Environment (Hamara Paryavaran)"),
                ncertSummary = lt(
                    "Ecosystem (Biotic + Abiotic), Food Chains & Food Webs, 10% Energy Law (only 10% energy transfers to next trophic level), Biological Magnification (DDT/pesticides increasing up the food chain), Ozone Layer depletion by CFCs (O₂ + UV → O + O; O + O₂ → O₃), and Biodegradable vs Non-biodegradable waste.",
                    "पारितंत्र (जैव व अजैव घटक), आहार शृंखला व जाल, 10% ऊर्जा नियम, जैव आवर्धन, ओजोन परत क्षरण (CFC द्वारा O₃ को हानि), और जैव निम्नीकरणीय बनाम अजैव निम्नीकरणीय कचरा।",
                    "Ecosystem, Food Chain, 10% Energy Law, Biological Magnification, Ozone Layer (O₃ + CFC) aur Biodegradable vs Non-biodegradable waste."
                ),
                kidSimpleExplain = lt(
                    "10% Rule: If grass has 1000 calories of sun energy, the deer gets 100, and the lion gets only 10! And Ozone (O₃) is Earth's giant sunglasses blocking burning UV rays!",
                    "10% नियम: घास में 1000 ऊर्जा है तो हिरण को 100 और शेर को केवल 10 मिलेगी! और ओजोन (O₃) धरती का काला चश्मा है जो धूप की खतरनाक UV किरणें रोकता है!",
                    "10% Law: Ghaas ke paas 1000 energy hai to hiran ko 100 aur sher ko sirf 10 milti hai! Ozone (O₃) dharti ka sunglasses hai jo UV rays rokta hai!"
                ),
                notes = listOf(
                    NotePoint(
                        lt("10% Law & Ozone Layer", "10% नियम व ओजोन परत", "10% Law & Ozone"),
                        lt("• Unidirectional energy flow: Sun → Producers (1% captured) → Herbivores (10%) → Carnivores (10%).\n• Ozone (O₃) shields Earth from UV radiation causing skin cancer.\n• UNEP 1987 froze CFC production.",
                           "• ऊर्जा प्रवाह एकदिशिक होता है (सूर्य → उत्पादक → उपभोक्ता, हर स्तर पर 10%)।\n• ओजोन परत पराबैंगनी (UV) किरणों से त्वचा कैंसर को रोकती है।",
                           "• Energy flow ek hi direction me hota hai (har step par 10%).\n• Ozone UV rays se skin cancer rokta hai; CFCs se bachaav zaroori hai."),
                        "Green waste = Biodegradable | Plastic = Non-biodegradable"
                    )
                ),
                keyTerms = listOf(
                    KeyTerm("Biomagnification", lt("Increase in toxic chemical concentration at each higher trophic level.", "आहार शृंखला के हर अगले स्तर पर हानिकारक रसायनों की मात्रा बढ़ना।", "Food chain me upar jaate hue zehrile chemicals badhna."))
                ),
                questions = listOf(
                    PassbookQuestion(
                        id = "sci_ch13_q1", type = QuestionType.SHORT, marks = 2, sourceTag = "NCERT Ex Q7",
                        question = lt("What is ozone and how does it affect any ecosystem?", "ओजोन क्या है तथा यह किसी पारितंत्र को किस प्रकार प्रभावित करती है?", "Ozone kya hai aur ye ecosystem ko kaise bachati hai?"),
                        answer = lt("Ozone (O₃) is a molecule formed by three oxygen atoms in the upper atmosphere. It forms a protective shield blocking harmful ultraviolet (UV) radiations from the Sun, preventing skin cancer, cataracts, and crop damage.", "ओजोन (O₃) ऑक्सीजन के तीन परमाणुओं से बना अणु है। वायुमंडल के ऊपरी स्तर में यह सूर्य से आने वाली हानिकारक पराबैंगनी (UV) विकिरणों से पृथ्वी की रक्षा करती है, जिससे त्वचा कैंसर व मोतियाबिंद से बचाव होता है।", "Ozone (O₃) oxygen ke 3 atoms se banta hai. Ye upar aasmaan me Surya ki khatarnak UV rays ko rok kar insaan, jaanwar aur fasalon ki raksha karti hai."),
                        kidExplain = lt("Earth's invisible sunscreen umbrella!", "धरती के ऊपर लगा एक अदृश्य सनस्क्रीन छाता!", "Dharti ke upar laga ek invisible sunscreen chhata!")
                    )
                )
            )
        )
    )
}
