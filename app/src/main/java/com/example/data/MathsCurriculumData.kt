package com.example.data

import com.example.model.*

object MathsCurriculumData {
    val subject = SubjectInfo(
        id = SubjectId.MATHS,
        name = lt("Mathematics", "गणित", "Maths (Ganit)"),
        bookTitle = lt("NCERT Class 10 Mathematics", "एनसीईआरटी कक्षा 10 गणित", "NCERT Class 10 Maths"),
        tagline = lt(
            "14 Chapters • Line-by-line NCERT Solutions + 'How?' Step Explainer",
            "14 अध्याय • लाइन-दर-लाइन एनसीईआरटी हल + 'कैसे आया?' समझाव",
            "14 Chapters • Line-by-line NCERT Solutions + 'Kaise Aaya?' Button"
        ),
        chapters = listOf(
            Chapter(
                id = "math_ch1",
                subjectId = SubjectId.MATHS,
                number = 1,
                bookSection = lt("NCERT Mathematics", "एनसीईआरटी गणित", "NCERT Maths"),
                title = lt("1. Real Numbers", "1. वास्तविक संख्याएँ", "1. Real Numbers (Vastavik Sankhyaen)"),
                ncertSummary = lt(
                    "Covers the Fundamental Theorem of Arithmetic (every composite number factorizes uniquely into primes), HCF and LCM relationship (HCF × LCM = a × b), and proving irrationality of √2, √3, √5 using contradiction.",
                    "अंकगणित की आधारभूत प्रमेय (प्रत्येक भाज्य संख्या को अभाज्य संख्याओं के गुणनफल के रूप में अद्वितीय रूप से लिखा जा सकता है), HCF × LCM = दोनों संख्याओं का गुणनफल, तथा √2, √3, √5 को अपरिमेय सिद्ध करना।",
                    "Is chapter me Fundamental Theorem of Arithmetic (har composite number prime factors me toot-ta hai), HCF × LCM = a × b formula, aur √2, √3, √5 ko irrational prove karna sikhaya gaya hai."
                ),
                kidSimpleExplain = lt(
                    "Imagine Lego bricks! Every big number (like 12) is built from tiny unbreakable prime bricks (2 × 2 × 3). HCF is the biggest Lego block two friends share, and LCM is the smallest tower both can build!",
                    "लेगो ब्लॉक्स की तरह सोचो! हर बड़ी संख्या (जैसे 12) छोटे अभाज्य टुकड़ों (2 × 2 × 3) से बनती है। HCF वह सबसे बड़ा टुकड़ा है जो दोनों में कॉमन हो, और LCM वह सबसे छोटी संख्या है जो दोनों से कट जाए!",
                    "Lego blocks ki tarah samjho! Har bada number (jaise 12) chhote-chhote prime pieces (2 × 2 × 3) se banta hai. HCF matlab dono me sabse bada common tukda, aur LCM matlab sabse chhota common table number!"
                ),
                notes = listOf(
                    NotePoint(
                        lt("Fundamental Theorem of Arithmetic", "अंकगणित की आधारभूत प्रमेय", "Fundamental Theorem of Arithmetic"),
                        lt("Every composite number can be expressed as a product of primes, and this factorisation is unique apart from the order of prime factors.",
                           "प्रत्येक भाज्य संख्या को अभाज्य गुणनखंडों के गुणनफल के रूप में व्यक्त किया जा सकता है, और यह क्रम को छोड़कर अद्वितीय होता है।",
                           "Har composite number ko prime factors ke multiply me likh sakte hain aur ye factorisation bilkul unique hota hai."),
                        "Composite = Prime₁ × Prime₂ × ..."
                    ),
                    NotePoint(
                        lt("HCF & LCM Formula", "HCF और LCM सूत्र", "HCF & LCM Formula"),
                        lt("For any two positive integers a and b, HCF(a, b) × LCM(a, b) = a × b. Note: Not valid directly for 3 numbers!",
                           "किन्हीं दो धनात्मक पूर्णांकों a और b के लिए: HCF(a, b) × LCM(a, b) = a × b। (यह सीधे 3 संख्याओं पर लागू नहीं होता)",
                           "Do numbers a aur b ke liye: HCF(a, b) × LCM(a, b) = a × b. Dhyan rahe ye 3 numbers par seedha nahi lagta!"),
                        "HCF(a,b) × LCM(a,b) = a × b"
                    )
                ),
                keyTerms = listOf(
                    KeyTerm("Prime Factorisation", lt("Breaking a number into prime factors only.", "संख्या को केवल अभाज्य गुणनखंडों में तोड़ना।", "Number ko sirf prime tukdon me todna.")),
                    KeyTerm("Theorem 1.2 (Irrationality)", lt("If prime p divides a², then p divides a.", "यदि अभाज्य संख्या p, a² को विभाजित करती है, तो p, a को भी विभाजित करेगी।", "Agar prime p, a² ko divide kare, to p, a ko bhi divide karega."))
                ),
                questions = listOf(
                    PassbookQuestion(
                        id = "math_ch1_q1",
                        type = QuestionType.NUMERICAL,
                        marks = 2,
                        sourceTag = "NCERT Ex 1.1 Q2",
                        question = lt(
                            "Find the LCM and HCF of 26 and 91 and verify that LCM × HCF = product of the two numbers.",
                            "26 और 91 का LCM और HCF ज्ञात कीजिए तथा जाँच कीजिए कि LCM × HCF = दोनों संख्याओं का गुणनफल है।",
                            "26 aur 91 ka LCM aur HCF nikalo aur verify karo ki LCM × HCF = dono numbers ka multiply hai."
                        ),
                        answer = lt("HCF = 13, LCM = 182. Verified: 13 × 182 = 2366 and 26 × 91 = 2366.", "HCF = 13, LCM = 182। सत्यापित: 13 × 182 = 2366 और 26 × 91 = 2366।", "HCF = 13, LCM = 182. Verified: 13 × 182 = 2366 aur 26 × 91 = 2366."),
                        kidExplain = lt(
                            "First break 26 and 91 into prime pieces. Common piece = HCF. All pieces with highest count = LCM!",
                            "पहले 26 और 91 के अभाज्य टुकड़े करो। जो दोनों में मिले वह HCF, और सारे टुकड़ों की सबसे बड़ी घात का गुणा LCM!",
                            "Pehle 26 aur 91 ke prime tukde karo. Jo dono me mile wo HCF, aur sabhi tukdon ki badi power ka multiply LCM!"
                        ),
                        mathSteps = listOf(
                            MathStep(1, "26 = 2 × 13", lt("Prime Factorisation", "अभाज्य गुणनखंडन", "Prime Factorisation"),
                                lt("26 divided by 2 gives 13, and 13 is already a prime number, so 26 = 2¹ × 13¹.", "26 को 2 से भाग देने पर 13 आता है और 13 स्वयं अभाज्य है, इसलिए 26 = 2 × 13।", "26 ko 2 se divide karne par 13 aata hai aur 13 prime hai, isliye 26 = 2 × 13 likha.")),
                            MathStep(2, "91 = 7 × 13", lt("Prime Factorisation", "अभाज्य गुणनखंडन", "Prime Factorisation"),
                                lt("91 is not divisible by 2, 3, or 5. Dividing by 7 gives 13 (7 × 13 = 91).", "91, 2, 3 या 5 से नहीं कटता। 7 से भाग देने पर 13 आता है (7 × 13 = 91)।", "91 ko 7 se divide karne par 13 aata hai (7 × 13 = 91).")),
                            MathStep(3, "HCF(26, 91) = 13", lt("Smallest power of common prime", "उभयनिष्ठ अभाज्य की न्यूनतम घात", "Common prime ki sabse chhoti power"),
                                lt("Only 13 appears in both 26 and 91 with power 1. So HCF = 13.", "दोनों में केवल 13 उभयनिष्ठ (common) है, इसलिए HCF = 13 आया।", "26 aur 91 dono me sirf 13 common hai, isliye HCF = 13 aaya.")),
                            MathStep(4, "LCM(26, 91) = 2 × 7 × 13 = 182", lt("Greatest power of all primes", "सभी अभाज्य गुणनखंडों की उच्चतम घात", "Sabhi prime factors ki badi power"),
                                lt("Take every prime factor appearing in either number (2, 7, 13) and multiply: 2 × 7 × 13 = 182.", "दोनों संख्याओं में आए सभी अभाज्य (2, 7, 13) को एक साथ गुणा किया: 2 × 7 × 13 = 182।", "Dono me aane wale sabhi primes (2, 7, 13) ko multiply kiya: 2 × 7 × 13 = 182.")),
                            MathStep(5, "LHS = HCF × LCM = 13 × 182 = 2366", lt("Verification LHS", "बायाँ पक्ष जाँच", "Verification LHS"),
                                lt("Multiply the HCF (13) and LCM (182) we just found: 13 × 182 = 2366.", "निकाले गए HCF (13) और LCM (182) का गुणा करने पर 2366 आया।", "Jo HCF (13) aur LCM (182) nikla unhe multiply kiya to 2366 aaya.")),
                            MathStep(6, "RHS = 26 × 91 = 2366  ⇒  LHS = RHS (Verified)", lt("Product of two numbers", "दोनों संख्याओं का गुणनफल", "Dono numbers ka multiply"),
                                lt("Multiplying the original numbers 26 × 91 also gives 2366. Both sides match!", "मूल संख्याओं 26 × 91 का गुणा भी 2366 आया। दोनों पक्ष बराबर हैं, अतः सत्यापित!", "Original numbers 26 × 91 ka multiply bhi 2366 aaya. Dono barabar hain!"))
                        )
                    ),
                    PassbookQuestion(
                        id = "math_ch1_q2",
                        type = QuestionType.NUMERICAL,
                        marks = 3,
                        sourceTag = "NCERT Ex 1.2 Q1",
                        question = lt(
                            "Prove that √5 is irrational.",
                            "सिद्ध कीजिए कि √5 एक अपरिमेय संख्या है।",
                            "Prove karo ki √5 ek irrational number hai."
                        ),
                        answer = lt("Proved by contradiction assuming √5 = a/b where a, b are coprime integers.", "विरोधाभास विधि द्वारा सिद्ध कि √5 अपरिमेय है।", "Contradiction method se prove kiya ki √5 irrational hai."),
                        kidExplain = lt(
                            "Suppose we pretend √5 is a simple fraction with no common factor. After squaring, we catch a lie—both top and bottom share 5! So it can't be rational!",
                            "हम झूठ मान लेते हैं कि √5 को साधारण भिन्न a/b लिख सकते हैं। वर्ग करने पर पकड़ा जाता है कि दोनों 5 से कटते हैं, इसलिए हमारा मानना गलत था!",
                            "Hum jhooth maan lete hain ki √5 = a/b (bina common factor ke). Square karne par pakda jata hai ki a aur b dono 5 se kat-te hain—matlab √5 irrational hai!"
                        ),
                        mathSteps = listOf(
                            MathStep(1, "Let √5 = a / b  (a, b are coprime integers, b ≠ 0)", lt("Proof by Contradiction", "विरोधाभास कल्पना", "Ulta Maan Lena"),
                                lt("Assume the opposite: √5 is rational, so it can be written as a/b in lowest terms (no common factor other than 1).", "उल्टा मान लें कि √5 परिमेय है, जिसे सह-अभाज्य (coprime) a/b के रूप में लिख सकते हैं।", "Ulta maan liya ki √5 rational hai aur coprime a/b ke barabar hai.")),
                            MathStep(2, "5 = a² / b²  ⇒  5b² = a²", lt("Squaring both sides", "दोनों पक्षों का वर्ग", "Dono taraf square"),
                                lt("Square both sides to remove the root: (√5)² = 5, and multiply both sides by b².", "वर्गमूल हटाने के लिए दोनों पक्षों का वर्ग किया और b² को बाईं ओर ले गए।", "Root hatane ke liye dono side square kiya aur b² ko cross-multiply kiya.")),
                            MathStep(3, "5 divides a²  ⇒  5 divides a", lt("Theorem 1.2", "प्रमेय 1.2", "Theorem 1.2"),
                                lt("Since a² = 5 × b², a² is a multiple of 5. By Theorem 1.2, prime 5 must also divide a.", "चूँकि a² = 5b², अर्थात 5, a² को विभाजित करता है, इसलिए प्रमेय से 5, a को भी विभाजित करेगा।", "Kyunki a² = 5b², matlab 5 se a² kat-ta hai, to 5 se a bhi katega.")),
                            MathStep(4, "Let a = 5c  ⇒  5b² = (5c)² = 25c²  ⇒  b² = 5c²", lt("Substitution", "मान रखना", "Value put karna"),
                                lt("Since 5 divides a, write a = 5c. Put this back in 5b² = a² and divide both sides by 5.", "a = 5c रखने पर 5b² = 25c², दोनों तरफ 5 से भाग देने पर b² = 5c² मिला।", "a = 5c rakhne par 5b² = 25c² bana, 5 se divide karne par b² = 5c² aaya.")),
                            MathStep(5, "5 divides b²  ⇒  5 divides b", lt("Theorem 1.2", "प्रमेय 1.2", "Theorem 1.2"),
                                lt("Now b² is a multiple of 5, so 5 also divides b. Thus a and b have common factor 5.", "अब 5, b को भी विभाजित करता है। अतः a और b दोनों का उभयनिष्ठ गुणनखंड 5 है।", "Ab 5 se b bhi katega. Matlab a aur b dono me 5 common aa gaya!")),
                            MathStep(6, "Contradiction! Therefore √5 is irrational.", lt("Conclusion", "निष्कर्ष", "Conclusion"),
                                lt("This contradicts our assumption that a and b are coprime. Hence √5 must be irrational.", "यह हमारी सह-अभाज्य वाली बात का विरोध करता है। अतः सिद्ध हुआ कि √5 अपरिमेय है।", "Ye hamari coprime wali baat ke khilaf hai. Isliye √5 pakka irrational hai!"))
                        )
                    )
                )
            ),
            Chapter(
                id = "math_ch2",
                subjectId = SubjectId.MATHS,
                number = 2,
                bookSection = lt("NCERT Mathematics", "एनसीईआरटी गणित", "NCERT Maths"),
                title = lt("2. Polynomials", "2. बहुपद", "2. Polynomials (Bahupad)"),
                ncertSummary = lt(
                    "Geometrical meaning of zeroes of a polynomial (x-axis intersections) and relationship between zeroes (α, β) and coefficients of a quadratic polynomial ax² + bx + c: α + β = -b/a and αβ = c/a.",
                    "बहुपद के शून्यकों का ज्यामितीय अर्थ (x-अक्ष पर प्रतिच्छेद बिंदु) तथा द्विघात बहुपद ax² + bx + c के शून्यकों (α, β) और गुणांकों के बीच संबंध: α + β = -b/a और αβ = c/a।",
                    "Polynomial ke zeroes ka graph par matlab (x-axis par kitni baar cut karta hai) aur quadratic polynomial ax² + bx + c ke zeroes (α, β) aur coefficients ka relation: α + β = -b/a aur αβ = c/a."
                ),
                kidSimpleExplain = lt(
                    "Zeroes of a polynomial are the 'magic secret numbers' that turn the whole math machine into 0! On a graph, count how many times the roller-coaster track touches the flat ground (x-axis).",
                    "शून्यक वह 'जादुई संख्या' है जिसे रखने पर पूरा बहुपद शून्य (0) बन जाता है! ग्राफ पर जितनी बार लाइन ज़मीन (x-अक्ष) को छुए, उतने ही शून्यक होते हैं।",
                    "Zeroes wo 'jaadui number' hote hain jinhe x ki jagah rakhne par poora answer 0 ban jaye! Graph par jitni baar line x-axis ko touch kare, utne hi zeroes hote hain."
                ),
                notes = listOf(
                    NotePoint(
                        lt("Sum & Product of Zeroes", "शून्यकों का योग व गुणनफल", "Sum & Product of Zeroes"),
                        lt("For ax² + bx + c: Sum (α + β) = -b/a, Product (αβ) = c/a.", "ax² + bx + c के लिए: योग (α + β) = -b/a, गुणनफल (αβ) = c/a।", "ax² + bx + c me: Sum (α + β) = -b/a, Product (αβ) = c/a."),
                        "x² - (Sum)x + Product = 0"
                    )
                ),
                keyTerms = listOf(
                    KeyTerm("Quadratic Polynomial", lt("Degree 2 polynomial: ax² + bx + c, a ≠ 0", "घात 2 वाला बहुपद: ax² + bx + c, a ≠ 0", "Power 2 wala polynomial: ax² + bx + c")),
                    KeyTerm("α + β = -b/a", lt("Sum of zeroes formula", "शून्यकों के योग का सूत्र", "Zeroes ke sum ka formula"))
                ),
                questions = listOf(
                    PassbookQuestion(
                        id = "math_ch2_q1",
                        type = QuestionType.NUMERICAL,
                        marks = 3,
                        sourceTag = "NCERT Ex 2.2 Q1(i)",
                        question = lt(
                            "Find the zeroes of the quadratic polynomial x² - 2x - 8 and verify the relationship between the zeroes and the coefficients.",
                            "द्विघात बहुपद x² - 2x - 8 के शून्यक ज्ञात कीजिए और शून्यकों तथा गुणांकों के बीच संबंध की सत्यता की जाँच कीजिए।",
                            "x² - 2x - 8 ke zeroes nikalo aur zeroes aur coefficients ke relation ko verify karo."
                        ),
                        answer = lt("Zeroes are 4 and -2. Sum = 4 + (-2) = 2 = -(-2)/1; Product = 4 × (-2) = -8 = -8/1.", "शून्यक 4 और -2 हैं। योग = 2 = -(-2)/1; गुणनफल = -8 = -8/1।", "Zeroes 4 aur -2 hain. Sum = 2 = -b/a; Product = -8 = c/a."),
                        kidExplain = lt(
                            "Split the middle number -2 into two numbers that multiply to -8 and add to -2. Those two magic numbers are -4 and +2!",
                            "बीच वाले -2 को ऐसे दो टुकड़ों में तोड़ो जिनका गुणा -8 और जोड़ -2 हो। वे दो संख्याएँ -4 और +2 हैं!",
                            "Beech wale -2 ko aise do tukdon me todo jinka multiply -8 aur add -2 ho. Wo -4 aur +2 hain!"
                        ),
                        mathSteps = listOf(
                            MathStep(1, "p(x) = x² - 2x - 8 = x² - 4x + 2x - 8", lt("Splitting the middle term", "मध्य पद विभाजन", "Middle term todna"),
                                lt("We need two numbers whose product is 1 × (-8) = -8 and sum is -2. Since -4 × 2 = -8 and -4 + 2 = -2, replace -2x with -4x + 2x.", "हमें दो संख्याएँ चाहिए जिनका गुणा -8 और जोड़ -2 हो। -4 और +2 लेने पर -2x = -4x + 2x लिखा।", "Do numbers chahiye jinka multiply -8 aur sum -2 ho: -4 aur +2. Isliye -2x ko -4x + 2x likha.")),
                            MathStep(2, "p(x) = x(x - 4) + 2(x - 4) = (x - 4)(x + 2)", lt("Taking common factors", "उभयनिष्ठ गुणनखंड निकालना", "Common nikalna"),
                                lt("Take x common from first two terms and +2 common from last two terms. Both brackets become (x - 4).", "पहले दो पदों से x और अंतिम दो से +2 कॉमन लिया, जिससे दोनों कोष्ठक (x - 4) बन गए।", "Pehle do terms se x aur aakhri do se +2 common liya, to (x - 4)(x + 2) ban gaya.")),
                            MathStep(3, "x - 4 = 0 ⇒ x = 4 ;  x + 2 = 0 ⇒ x = -2", lt("Putting p(x) = 0", "शून्यक निकालने के लिए p(x) = 0", "Zeroes ke liye = 0 rakhna"),
                                lt("Zeroes are values where p(x) = 0. Setting each bracket to 0 flips the signs: x = 4 and x = -2.", "शून्यक के लिए दोनों कोष्ठकों को 0 के बराबर रखा, चिह्न बदलने पर α = 4 और β = -2 मिले।", "Zeroes ke liye dono brackets ko 0 rakha, sign palatne par x = 4 aur x = -2 aaya.")),
                            MathStep(4, "Sum = 4 + (-2) = 2  |  -b/a = -(-2)/1 = 2", lt("Verification of Sum", "योग की जाँच", "Sum verify karna"),
                                lt("Compare with ax² + bx + c: here a = 1, b = -2, c = -8. Both α + β and -b/a equal 2!", "ax² + bx + c से तुलना करने पर a = 1, b = -2, c = -8 हैं। दोनों तरफ मान 2 बराबर है।", "ax² + bx + c se compare karne par a = 1, b = -2, c = -8 mila. Dono side 2 barabar hai!")),
                            MathStep(5, "Product = 4 × (-2) = -8  |  c/a = -8/1 = -8", lt("Verification of Product", "गुणनफल की जाँच", "Product verify karna"),
                                lt("α × β = 4 × (-2) = -8, and c/a = -8/1 = -8. Verified!", "α × β = -8 तथा c/a = -8/1 = -8। अतः संबंध सत्यापित हुआ।", "α × β = -8 aur c/a = -8/1 = -8. Relation verify ho gaya!"))
                        )
                    )
                )
            ),
            Chapter(
                id = "math_ch3",
                subjectId = SubjectId.MATHS,
                number = 3,
                bookSection = lt("NCERT Mathematics", "एनसीईआरटी गणित", "NCERT Maths"),
                title = lt("3. Pair of Linear Equations in Two Variables", "3. दो चर वाले रैखिक समीकरण युग्म", "3. Pair of Linear Equations in Two Variables"),
                ncertSummary = lt(
                    "Graphical consistency (intersecting, parallel, coincident lines using a₁/a₂, b₁/b₂, c₁/c₂ ratios) and algebraic methods: Substitution Method and Elimination Method.",
                    "दो चरों वाले रैखिक समीकरणों का ग्राफीय हल (प्रतिच्छेदी, समांतर, संपाती रेखाएँ) तथा बीजगणितीय विधियाँ: प्रतिस्थापन विधि और विलोपन विधि।",
                    "Do lines ka graph (intersecting, parallel, coincident — a₁/a₂ ratio se check) aur solve karne ke 2 tarike: Substitution Method aur Elimination Method."
                ),
                kidSimpleExplain = lt(
                    "Think of two secret puzzles about apples (x) and bananas (y). Elimination means cancelling out apples so only bananas remain—super easy to count!",
                    "सेब (x) और केले (y) की दो पहेलियाँ समझो। विलोपन विधि में हम सेब को बराबर करके काट देते हैं, फिर केवल केले बचते हैं जिनका दाम आसानी से मिल जाता है!",
                    "Socho seb (x) aur kele (y) ki 2 paheliyan hain. Elimination me hum x ko barabar karke cut kar dete hain, fir sirf y bachta hai jo turant nikal aata hai!"
                ),
                notes = listOf(
                    NotePoint(
                        lt("Line Consistency Table", "रेखाओं की स्थिति तालिका", "Lines Check Table"),
                        lt("a₁/a₂ ≠ b₁/b₂ → Intersecting (1 solution)\na₁/a₂ = b₁/b₂ ≠ c₁/c₂ → Parallel (No solution)\na₁/a₂ = b₁/b₂ = c₁/c₂ → Coincident (Infinite solutions)",
                           "a₁/a₂ ≠ b₁/b₂ → प्रतिच्छेदी (अद्वितीय हल)\na₁/a₂ = b₁/b₂ ≠ c₁/c₂ → समांतर (कोई हल नहीं)\na₁/a₂ = b₁/b₂ = c₁/c₂ → संपाती (अपरिमित अनेक हल)",
                           "a₁/a₂ ≠ b₁/b₂ → Intersecting (1 hal)\na₁/a₂ = b₁/b₂ ≠ c₁/c₂ → Parallel (Koi hal nahi)\na₁/a₂ = b₁/b₂ = c₁/c₂ → Coincident (Infinite hal)"),
                        "a₁/a₂ vs b₁/b₂ vs c₁/c₂"
                    )
                ),
                keyTerms = listOf(
                    KeyTerm("Substitution", lt("Find x in terms of y from eq(1) and put in eq(2).", "एक समीकरण से x का मान निकालकर दूसरे में रखना।", "Ek eq se x nikal kar doosri me rakhna.")),
                    KeyTerm("Elimination", lt("Make coefficients equal and add/subtract equations.", "गुणांक बराबर करके जोड़ना या घटाना।", "Coefficient barabar karke add/subtract karna."))
                ),
                questions = listOf(
                    PassbookQuestion(
                        id = "math_ch3_q1",
                        type = QuestionType.NUMERICAL,
                        marks = 3,
                        sourceTag = "NCERT Ex 3.3 Q1(i)",
                        question = lt(
                            "Solve by elimination method: x + y = 5 and 2x - 3y = 4.",
                            "विलोपन विधि से हल कीजिए: x + y = 5 और 2x - 3y = 4।",
                            "Elimination method se solve karo: x + y = 5 aur 2x - 3y = 4."
                        ),
                        answer = lt("x = 19/5, y = 6/5.", "x = 19/5, y = 6/5।", "x = 19/5, y = 6/5."),
                        kidExplain = lt(
                            "Multiply the first puzzle by 3 so +3y cancels with -3y when we add them!",
                            "पहले समीकरण को 3 से गुणा करो ताकि +3y और -3y जोड़ने पर कट जाएँ!",
                            "Pehli equation ko 3 se multiply karo taaki +3y aur -3y add karne par cut jayein!"
                        ),
                        mathSteps = listOf(
                            MathStep(1, "Eq(1) × 3 ⇒ 3x + 3y = 15", lt("Equalising y coefficients", "y के गुणांक बराबर करना", "y ka coefficient barabar karna"),
                                lt("In Eq(2) y has -3. Multiplying Eq(1) (x + y = 5) completely by 3 gives +3y so y can cancel.", "समीकरण (2) में -3y है। समीकरण (1) को 3 से गुणा करने पर +3y बन गया ताकि दोनों कट सकें।", "Eq(2) me -3y hai, isliye Eq(1) ko 3 se multiply kiya taaki +3y ban jaye.")),
                            MathStep(2, "(3x + 3y) + (2x - 3y) = 15 + 4  ⇒  5x = 19", lt("Adding equations", "समीकरण जोड़ना", "Dono equation add karna"),
                                lt("Opposite signs (+3y and -3y) cancel to 0 on addition! 3x + 2x = 5x and 15 + 4 = 19.", "जोड़ने पर +3y और -3y कटकर शून्य हो गए; 3x + 2x = 5x और 15 + 4 = 19 मिला।", "+3y aur -3y add karne par cut gaye; 3x + 2x = 5x aur 15 + 4 = 19 bacha.")),
                            MathStep(3, "x = 19 / 5", lt("Transposition", "पक्षांतरण", "Divide karne par"),
                                lt("Divide both sides by 5 to isolate x: x = 19/5.", "x का मान निकालने के लिए 5 को दाईं ओर भाग में भेजा: x = 19/5।", "5 ko right side divide me bheja: x = 19/5.")),
                            MathStep(4, "19/5 + y = 5  ⇒  y = 5 - 19/5 = (25 - 19)/5 = 6/5", lt("Substituting x in Eq(1)", "x का मान समीकरण (1) में रखना", "x ki value Eq(1) me rakhna"),
                                lt("Put x = 19/5 into x + y = 5, shift 19/5 to the right, and take LCM 5: (25 - 19)/5 = 6/5.", "x + y = 5 में x = 19/5 रखा, पक्षांतरण और ल.स. (LCM) 5 लेने पर y = 6/5 प्राप्त हुआ।", "x + y = 5 me x = 19/5 rakha, minus karne par (25 - 19)/5 = 6/5 aaya."))
                        )
                    )
                )
            ),
            Chapter(
                id = "math_ch4",
                subjectId = SubjectId.MATHS,
                number = 4,
                bookSection = lt("NCERT Mathematics", "एनसीईआरटी गणित", "NCERT Maths"),
                title = lt("4. Quadratic Equations", "4. द्विघात समीकरण", "4. Quadratic Equations"),
                ncertSummary = lt(
                    "Standard form ax² + bx + c = 0 (a ≠ 0), solving by Factorisation and Quadratic Formula x = [-b ± √(b² - 4ac)] / 2a, and Nature of Roots using Discriminant D = b² - 4ac.",
                    "मानक रूप ax² + bx + c = 0 (a ≠ 0), गुणनखंड विधि व द्विघाती सूत्र x = [-b ± √(b² - 4ac)] / 2a, तथा विविक्तकर D = b² - 4ac द्वारा मूलों की प्रकृति।",
                    "Standard form ax² + bx + c = 0, Factorisation aur Quadratic Formula, aur Discriminant D = b² - 4ac se roots ka nature pata lagana."
                ),
                kidSimpleExplain = lt(
                    "D = b² - 4ac is like a traffic light for answers! D > 0 (Green) = 2 different real answers; D = 0 (Yellow) = 2 equal answers; D < 0 (Red) = No real answer!",
                    "D = b² - 4ac एक ट्रैफिक लाइट है! D > 0 मतलब 2 अलग उत्तर; D = 0 मतलब 2 बराबर उत्तर; D < 0 मतलब कोई वास्तविक उत्तर नहीं!",
                    "D = b² - 4ac ek traffic light hai! D > 0 to 2 alag answers; D = 0 to 2 barabar answers; D < 0 to koi real answer nahi!"
                ),
                notes = listOf(
                    NotePoint(
                        lt("Quadratic Formula & Discriminant", "द्विघाती सूत्र व विविक्तकर", "Quadratic Formula & D"),
                        lt("x = (-b ± √D) / 2a where D = b² - 4ac.", "x = (-b ± √D) / 2a जहाँ D = b² - 4ac।", "x = (-b ± √D) / 2a jahan D = b² - 4ac."),
                        "D = b² - 4ac"
                    )
                ),
                keyTerms = listOf(
                    KeyTerm("D > 0", lt("Two distinct real roots", "दो भिन्न वास्तविक मूल", "2 alag real roots")),
                    KeyTerm("D = 0", lt("Two equal real roots", "दो बराबर वास्तविक मूल", "2 equal real roots"))
                ),
                questions = listOf(
                    PassbookQuestion(
                        id = "math_ch4_q1",
                        type = QuestionType.NUMERICAL,
                        marks = 3,
                        sourceTag = "NCERT Ex 4.3 Q1",
                        question = lt(
                            "Find the nature of roots of 2x² - 3x + 5 = 0, and find roots if they exist. Also solve 2x² - 6x + 3 = 0.",
                            "2x² - 3x + 5 = 0 के मूलों की प्रकृति ज्ञात कीजिए। साथ ही 2x² - 6x + 3 = 0 के मूल ज्ञात कीजिए।",
                            "2x² - 3x + 5 = 0 ke roots ka nature batao, aur 2x² - 6x + 3 = 0 ke roots nikalo."
                        ),
                        answer = lt("For 2x² - 3x + 5 = 0, D = -31 < 0 (No real roots). For 2x² - 6x + 3 = 0, x = (3 ± √3)/2.", "पहले का D = -31 < 0 (कोई वास्तविक मूल नहीं)। दूसरे के मूल (3 ± √3)/2 हैं।", "Pehle ka D = -31 < 0 (no real roots). Doosre ke roots (3 ± √3)/2 hain."),
                        kidExplain = lt("Just find a, b, c and plug into D = b² - 4ac. Negative D stops right there!", "बस a, b, c पहचानो और D = b² - 4ac में रखो। ऋणात्मक D आने पर वहीं रुक जाओ!", "Bas a, b, c nikalo aur D = b² - 4ac me daalo. Negative aaye to ruk jao!"),
                        mathSteps = listOf(
                            MathStep(1, "For 2x² - 3x + 5 = 0: a = 2, b = -3, c = 5", lt("Comparing with ax²+bx+c=0", "मानक रूप से तुलना", "Standard form comparison"),
                                lt("Coefficient of x² is a (2), coefficient of x is b (-3), constant term is c (5).", "x² का गुणांक a=2, x का गुणांक b=-3, और अचर पद c=5 है।", "x² ke aage wala a=2, x ke aage b=-3, aur akela number c=5 hai.")),
                            MathStep(2, "D = (-3)² - 4(2)(5) = 9 - 40 = -31 < 0", lt("Discriminant Formula", "विविक्तकर सूत्र", "D Formula"),
                                lt("(-3)² = +9 and 4×2×5 = 40. Since 9 - 40 = -31 is negative, no real roots exist.", "(-3)² = 9 और 4×2×5 = 40। चूँकि D = -31 < 0 है, अतः कोई वास्तविक मूल नहीं है।", "(-3)² = 9 aur 4×2×5 = 40. Kyunki -31 zero se chhota hai, iske real roots nahi hain.")),
                            MathStep(3, "For 2x² - 6x + 3 = 0: D = (-6)² - 4(2)(3) = 36 - 24 = 12 > 0", lt("Discriminant Formula", "विविक्तकर सूत्र", "D Formula"),
                                lt("Here a=2, b=-6, c=3. D = 12 > 0, so two distinct real roots exist.", "यहाँ a=2, b=-6, c=3 रखने पर D = 12 > 0 मिला, अतः दो भिन्न वास्तविक मूल होंगे।", "Yahan D = 12 > 0 aaya, matlab 2 alag real roots niklenge.")),
                            MathStep(4, "x = [6 ± √12] / (2×2) = [6 ± 2√3] / 4 = (3 ± √3) / 2", lt("Quadratic Formula", "द्विघाती सूत्र", "Quadratic Formula"),
                                lt("√12 = √(4×3) = 2√3. Divide numerator and denominator both by 2 to simplify to (3 ± √3)/2.", "√12 को 2√3 लिखा, फिर अंश और हर दोनों को 2 से भाग देकर (3 ± √3)/2 सरल किया।", "√12 ko 2√3 likha, fir upar aur neeche 2 se divide karke (3 ± √3)/2 bana diya."))
                        )
                    )
                )
            ),
            Chapter(
                id = "math_ch5",
                subjectId = SubjectId.MATHS,
                number = 5,
                bookSection = lt("NCERT Mathematics", "एनसीईआरटी गणित", "NCERT Maths"),
                title = lt("5. Arithmetic Progressions (AP)", "5. समांतर श्रेढ़ियाँ (AP)", "5. Arithmetic Progressions (AP)"),
                ncertSummary = lt(
                    "Sequences with constant common difference d: a, a+d, a+2d... nth term aₙ = a + (n-1)d and sum of n terms Sₙ = (n/2)[2a + (n-1)d] = (n/2)(a + l).",
                    "निश्चित सार्व अंतर d वाली श्रेणी: a, a+d, a+2d... nवाँ पद aₙ = a + (n-1)d तथा n पदों का योग Sₙ = (n/2)[2a + (n-1)d]।",
                    "Ek fixed gap (d) se badhne wali number list: aₙ = a + (n-1)d aur n terms ka total Sₙ = (n/2)[2a + (n-1)d]."
                ),
                kidSimpleExplain = lt(
                    "AP is climbing stairs where every single step has the exact same height 'd'! Knowing the first step 'a' and step height 'd' tells you how high step 50 is!",
                    "समांतर श्रेढ़ी सीढ़ियाँ चढ़ने जैसी है जहाँ हर सीढ़ी की ऊँचाई 'd' एक जैसी होती है! पहली सीढ़ी 'a' पता हो तो 50वीं सीढ़ी की ऊँचाई तुरंत बता सकते हैं!",
                    "AP bilkul stairs chadhne jaisi hai jahan har seedhi ki height 'd' bilkul same hoti hai!"
                ),
                notes = listOf(
                    NotePoint(
                        lt("Two Core AP Formulas", "AP के दो मुख्य सूत्र", "AP ke 2 Main Formulas"),
                        lt("1) nth term: aₙ = a + (n - 1)d\n2) Sum: Sₙ = (n/2)[2a + (n - 1)d]", "1) aₙ = a + (n - 1)d\n2) Sₙ = (n/2)[2a + (n - 1)d]", "1) aₙ = a + (n-1)d\n2) Sₙ = (n/2)(a + l)"),
                        "d = a₂ - a₁"
                    )
                ),
                keyTerms = listOf(
                    KeyTerm("aₙ = a + (n-1)d", lt("nth term formula", "nवाँ पद सूत्र", "nth term formula")),
                    KeyTerm("Sₙ = n/2(a + l)", lt("Sum when last term l is given", "अंतिम पद ज्ञात होने पर योग", "Last term diya ho to sum"))
                ),
                questions = listOf(
                    PassbookQuestion(
                        id = "math_ch5_q1",
                        type = QuestionType.NUMERICAL,
                        marks = 2,
                        sourceTag = "NCERT Ex 5.2 Q4",
                        question = lt(
                            "Which term of the AP: 3, 8, 13, 18, ... is 78?",
                            "AP: 3, 8, 13, 18, ... का कौन-सा पद 78 है?",
                            "AP: 3, 8, 13, 18, ... ka kaun-sa term 78 hai?"
                        ),
                        answer = lt("16th term of the AP is 78.", "इस AP का 16वाँ पद 78 है।", "Is AP ka 16th term 78 hai."),
                        kidExplain = lt("First stair is 3, each jump is +5. Subtract 3 from 78 (=75), divide by jump 5 (=15 jumps), then add 1 for the starting stair = 16th!", "पहली सीढ़ी 3, हर छलांग 5 की। 78 में से 3 घटाओ (75), 5 से भाग दो (15 छलांग), और पहली गिनो = 16वाँ पद!", "Pehli seedhi 3, har jump 5 ki. 78 - 3 = 75, 75/5 = 15 jumps + 1 = 16th!"),
                        mathSteps = listOf(
                            MathStep(1, "a = 3,  d = 8 - 3 = 5,  aₙ = 78", lt("Extracting given values", "दिए गए मान लिखना", "Given values likhna"),
                                lt("First term a is 3, common difference d = second term - first term = 8 - 3 = 5, and target term aₙ = 78.", "प्रथम पद a=3, सार्व अंतर d = 8 - 3 = 5, तथा अंतिम पद aₙ = 78 है।", "Pehla number a=3, gap d = 8 - 3 = 5, aur target aₙ = 78 hai.")),
                            MathStep(2, "78 = 3 + (n - 1) × 5", lt("Formula aₙ = a + (n - 1)d", "सूत्र aₙ = a + (n - 1)d", "Formula lagana"),
                                lt("Substitute a=3, d=5, and aₙ=78 into the nth term formula.", "aₙ = a + (n - 1)d में a=3, d=5 और aₙ=78 का मान रखा।", "aₙ = a + (n - 1)d me sab values daal di.")),
                            MathStep(3, "78 - 3 = (n - 1) × 5  ⇒  75 = 5(n - 1)", lt("Transposition of 3", "3 का पक्षांतरण", "3 ko left side bhejna"),
                                lt("Move +3 from right to left side so it becomes -3: 78 - 3 = 75.", "+3 को बाईं ओर लाने पर -3 हो गया, जिससे 75 बचा।", "+3 ko left bhejne par 78 - 3 = 75 ho gaya.")),
                            MathStep(4, "n - 1 = 75 / 5 = 15  ⇒  n = 16", lt("Dividing by 5 & adding 1", "5 से भाग व 1 जोड़ना", "5 se divide & +1"),
                                lt("Divide 75 by 5 to get 15, then add 1 to get n = 16. So 78 is the 16th term!", "75 को 5 से भाग देने पर 15 आया, फिर -1 उधर जाकर +1 हुआ तो n = 16 मिला।", "75/5 = 15 aaya, fir -1 right jaakar +1 hua to n = 16 aa gaya!"))
                        )
                    )
                )
            ),
            Chapter(
                id = "math_ch6",
                subjectId = SubjectId.MATHS,
                number = 6,
                bookSection = lt("NCERT Mathematics", "एनसीईआरटी गणित", "NCERT Maths"),
                title = lt("6. Triangles", "6. त्रिभुज", "6. Triangles (Tribhuj)"),
                ncertSummary = lt(
                    "Similarity of triangles (AAA, SAS, SSS criteria) and Basic Proportionality Theorem (Thales Theorem): A line parallel to one side of a triangle divides the other two sides in the same ratio.",
                    "त्रिभुजों की समरूपता (AAA, SAS, SSS कसौटियाँ) तथा आधारभूत आनुपातिकता प्रमेय (थेल्स प्रमेय): किसी त्रिभुज की एक भुजा के समांतर खींची गई रेखा अन्य दो भुजाओं को समान अनुपात में विभाजित करती है।",
                    "Triangles ki Similarity (AAA, SAS, SSS) aur Thales Theorem (BPT): Agar ek side ke parallel line kheenchein to baaki dono sides barabar ratio me kat-ti hain."
                ),
                kidSimpleExplain = lt(
                    "Congruent = exact photocopy same size. Similar = same shape, just zoomed in or zoomed out like a phone photo!",
                    "सर्वांगसम = बिल्कुल एक ही साइज की कॉपी। समरूप = एक जैसा आकार, बस फोटो को ज़ूम-इन या ज़ूम-आउट किया हो!",
                    "Similar matlab same shape, bas phone me photo ko zoom-in ya zoom-out kar diya ho!"
                ),
                notes = listOf(
                    NotePoint(
                        lt("Thales Theorem (BPT)", "थेल्स प्रमेय (BPT)", "Thales Theorem (BPT)"),
                        lt("In ΔABC, if DE ∥ BC, then AD/DB = AE/EC.", "ΔABC में यदि DE ∥ BC, तो AD/DB = AE/EC।", "ΔABC me agar DE ∥ BC ho, to AD/DB = AE/EC."),
                        "AD / DB = AE / EC"
                    )
                ),
                keyTerms = listOf(
                    KeyTerm("BPT / Thales", lt("Parallel line divides sides in equal ratio.", "समांतर रेखा भुजाओं को समान अनुपात में बाँटती है।", "Parallel line sides ko equal ratio me baant-ti hai.")),
                    KeyTerm("AAA Criterion", lt("Equal corresponding angles mean similar triangles.", "संगत कोण बराबर हों तो त्रिभुज समरूप होते हैं।", "Angles equal to triangles similar."))
                ),
                questions = listOf(
                    PassbookQuestion(
                        id = "math_ch6_q1",
                        type = QuestionType.NUMERICAL,
                        marks = 2,
                        sourceTag = "NCERT Ex 6.2 Q1(i)",
                        question = lt(
                            "In ΔABC, DE ∥ BC. If AD = 1.5 cm, DB = 3 cm and AE = 1 cm, find EC.",
                            "ΔABC में DE ∥ BC है। यदि AD = 1.5 cm, DB = 3 cm और AE = 1 cm है, तो EC ज्ञात कीजिए।",
                            "ΔABC me DE ∥ BC hai. Agar AD = 1.5 cm, DB = 3 cm aur AE = 1 cm hai, to EC nikalo."
                        ),
                        answer = lt("EC = 2 cm.", "EC = 2 cm।", "EC = 2 cm."),
                        kidExplain = lt("Notice bottom DB (3) is double of top AD (1.5). So bottom EC must also be double of top AE (1) = 2 cm!", "देखो नीचे DB (3) ऊपर AD (1.5) का दोगुना है। इसलिए नीचे EC भी ऊपर AE (1) का दोगुना = 2 cm होगा!", "Dekho neeche DB (3) upar AD (1.5) ka double hai. To EC bhi AE (1) ka double = 2 cm hoga!"),
                        mathSteps = listOf(
                            MathStep(1, "Since DE ∥ BC,  AD / DB = AE / EC", lt("Basic Proportionality Theorem (Thales)", "थेल्स प्रमेय (BPT)", "Thales Theorem (BPT)"),
                                lt("Because line DE is parallel to base BC, BPT guarantees both side ratios are equal.", "चूँकि DE ∥ BC दिया है, इसलिए थेल्स प्रमेय से भुजाओं का अनुपात बराबर होगा।", "Kyunki DE ∥ BC diya hai, Thales theorem se dono sides ka ratio barabar hota hai.")),
                            MathStep(2, "1.5 / 3 = 1 / EC", lt("Substituting given values", "दिए गए मान रखना", "Values put karna"),
                                lt("Plug in AD = 1.5, DB = 3, and AE = 1 into the ratio.", "AD = 1.5, DB = 3 और AE = 1 का मान सूत्र में रखा।", "AD = 1.5, DB = 3 aur AE = 1 ki value daal di.")),
                            MathStep(3, "1 / 2 = 1 / EC  ⇒  EC = 2 cm", lt("Cross multiplication", "वज्र गुणन व सरलीकरण", "Simplification & Cross multiply"),
                                lt("1.5 / 3 simplifies to 1 / 2 (since 1.5 × 2 = 3). Cross multiplying gives EC = 2 cm.", "1.5/3 काटने पर 1/2 बना। वज्र गुणन करने पर EC = 2 cm आ गया।", "1.5/3 ko cut karne par 1/2 bana, cross multiply se EC = 2 cm aaya."))
                        )
                    )
                )
            ),
            Chapter(
                id = "math_ch7",
                subjectId = SubjectId.MATHS,
                number = 7,
                bookSection = lt("NCERT Mathematics", "एनसीईआरटी गणित", "NCERT Maths"),
                title = lt("7. Coordinate Geometry", "7. निर्देशांक ज्यामिति", "7. Coordinate Geometry"),
                ncertSummary = lt(
                    "Distance Formula √[(x₂-x₁)² + (y₂-y₁)²], Section Formula [(m₁x₂+m₂x₁)/(m₁+m₂), (m₁y₂+m₂y₁)/(m₁+m₂)], and Midpoint Formula [(x₁+x₂)/2, (y₁+y₂)/2].",
                    "दूरी सूत्र √[(x₂-x₁)² + (y₂-y₁)²], विभाजन सूत्र [(m₁x₂+m₂x₁)/(m₁+m₂), (m₁y₂+m₂y₁)/(m₁+m₂)], और मध्य-बिंदु सूत्र।",
                    "Distance Formula, Section Formula (line ko m₁:m₂ me baantna) aur Midpoint Formula (beech ka point nikalna)."
                ),
                kidSimpleExplain = lt(
                    "Coordinates (x, y) are like GPS house addresses! Distance formula uses Pythagoras to measure the straight crow-fly distance between two houses.",
                    "निर्देशांक (x, y) घर के GPS पते जैसे हैं! दूरी सूत्र से हम दो घरों के बीच की सीधी दूरी नापते हैं।",
                    "Coordinates (x, y) ghar ke address jaise hain! Distance formula do gharon ke beech ki seedhi doori naapta hai."
                ),
                notes = listOf(
                    NotePoint(
                        lt("Distance & Section Formulas", "दूरी व विभाजन सूत्र", "Distance & Section Formulas"),
                        lt("Distance = √[(x₂-x₁)² + (y₂-y₁)²]\nMidpoint = ((x₁+x₂)/2, (y₁+y₂)/2)", "दूरी = √[(x₂-x₁)² + (y₂-y₁)²]\nमध्य-बिंदु = ((x₁+x₂)/2, (y₁+y₂)/2)", "Distance = √[(x₂-x₁)² + (y₂-y₁)²]\nMidpoint = ((x₁+x₂)/2, (y₁+y₂)/2)"),
                        "d = √[(x₂-x₁)² + (y₂-y₁)²]"
                    )
                ),
                keyTerms = listOf(
                    KeyTerm("Origin", lt("(0, 0) where X and Y axes meet", "(0, 0) जहाँ X और Y अक्ष मिलते हैं", "(0, 0) jahan X aur Y axis milte hain"))
                ),
                questions = listOf(
                    PassbookQuestion(
                        id = "math_ch7_q1",
                        type = QuestionType.NUMERICAL,
                        marks = 2,
                        sourceTag = "NCERT Ex 7.1 Q1(i)",
                        question = lt(
                            "Find the distance between the points (2, 3) and (4, 1).",
                            "बिंदुओं (2, 3) और (4, 1) के बीच की दूरी ज्ञात कीजिए।",
                            "Points (2, 3) aur (4, 1) ke beech ki distance nikalo."
                        ),
                        answer = lt("Distance = 2√2 units.", "दूरी = 2√2 मात्रक।", "Distance = 2√2 units."),
                        kidExplain = lt("Find x gap (4-2=2) and y gap (1-3=-2). Square both (4+4=8) and put root √8 = 2√2!", "x का अंतर (2) और y का अंतर (-2) लो। दोनों का वर्ग जोड़ो (4+4=8) और वर्गमूल √8 = 2√2 निकालो!", "x ka gap (2) aur y ka gap (-2) lo. Square karke add karo (4+4=8) aur root √8 = 2√2!"),
                        mathSteps = listOf(
                            MathStep(1, "x₁=2, y₁=3 ;  x₂=4, y₂=1", lt("Label coordinates", "निर्देशांक पहचानना", "Points label karna"),
                                lt("First point is (x₁, y₁) and second point is (x₂, y₂).", "पहला बिंदु (x₁, y₁) और दूसरा बिंदु (x₂, y₂) माना।", "Pehla point (x₁, y₁) aur doosra (x₂, y₂) liya.")),
                            MathStep(2, "d = √[(4 - 2)² + (1 - 3)²]", lt("Distance Formula", "दूरी सूत्र", "Distance Formula"),
                                lt("Substitute values into √[(x₂ - x₁)² + (y₂ - y₁)²].", "दूरी सूत्र √[(x₂ - x₁)² + (y₂ - y₁)²] में मान रखा।", "Distance formula me values daal di.")),
                            MathStep(3, "d = √[(2)² + (-2)²] = √(4 + 4) = √8", lt("Simplification", "सरलीकरण", "Square karke jodna"),
                                lt("2² = 4 and (-2)² = +4 (minus squared becomes plus). Adding gives √8.", "2² = 4 और (-2)² = 4, जोड़ने पर √8 आया।", "2² = 4 aur (-2)² = +4 (minus ka square plus hota hai), add karke √8 bana.")),
                            MathStep(4, "d = √(4 × 2) = 2√2 units", lt("Simplifying surd", "करणी सरल करना", "Root simplify karna"),
                                lt("Break 8 into 4 × 2; √4 comes out as 2, leaving 2√2.", "8 को 4×2 लिखा, 4 का वर्गमूल 2 बाहर आ गया, अतः 2√2 उत्तर आया।", "8 = 4×2 me 4 ka root 2 bahar aa gaya, to 2√2 answer bana."))
                        )
                    )
                )
            ),
            Chapter(
                id = "math_ch8",
                subjectId = SubjectId.MATHS,
                number = 8,
                bookSection = lt("NCERT Mathematics", "एनसीईआरटी गणित", "NCERT Maths"),
                title = lt("8. Introduction to Trigonometry", "8. त्रिकोणमिति का परिचय", "8. Trigonometry"),
                ncertSummary = lt(
                    "Six trigonometric ratios (sin, cos, tan, cosec, sec, cot) in a right triangle, standard angle table (0°, 30°, 45°, 60°, 90°), and 3 fundamental identities: sin²A+cos²A=1, 1+tan²A=sec²A, 1+cot²A=cosec²A.",
                    "समकोण त्रिभुज में 6 त्रिकोणमितीय अनुपात, मानक कोण सारणी (0° से 90°), और 3 मुख्य सर्वसमिकाएँ: sin²A+cos²A=1, 1+tan²A=sec²A, 1+cot²A=cosec²A।",
                    "Right triangle ke 6 ratios (Pandit Badri Prasad / लाल बटे कक्का), 0°–90° table aur 3 main identities."
                ),
                kidSimpleExplain = lt(
                    "Remember 'Pandit Badri Prasad / Har Har Bhole' (P/H = sin, B/H = cos, P/B = tan) or 'लाल / कक्का'! It just compares two sides of a right-angled ramp!",
                    "'लाल / कक्का' (L/K = sin, A/K = cos, L/A = tan) याद रखो! त्रिकोणमिति बस एक समकोण त्रिभुज की दो भुजाओं की तुलना है!",
                    "'Pandit Badri Prasad / Har Har Bhole' (P/H = sin, B/H = cos, P/B = tan) yaad rakho! Bas triangle ki 2 sides ka ratio hai!"
                ),
                notes = listOf(
                    NotePoint(
                        lt("3 Trigonometric Identities", "3 त्रिकोणमितीय सर्वसमिकाएँ", "3 Main Identities"),
                        lt("1) sin²A + cos²A = 1\n2) 1 + tan²A = sec²A\n3) 1 + cot²A = cosec²A", "1) sin²A + cos²A = 1\n2) 1 + tan²A = sec²A\n3) 1 + cot²A = cosec²A", "sin²A + cos²A = 1"),
                        "sin θ = P/H, cos θ = B/H, tan θ = P/B"
                    )
                ),
                keyTerms = listOf(
                    KeyTerm("sin 30° = 1/2", lt("Also cos 60° = 1/2", "cos 60° भी 1/2 होता है", "cos 60° bhi 1/2")),
                    KeyTerm("tan 45° = 1", lt("Also cot 45° = 1", "cot 45° भी 1 होता है", "cot 45° bhi 1"))
                ),
                questions = listOf(
                    PassbookQuestion(
                        id = "math_ch8_q1",
                        type = QuestionType.NUMERICAL,
                        marks = 2,
                        sourceTag = "NCERT Ex 8.2 Q1(i)",
                        question = lt(
                            "Evaluate: sin 60° cos 30° + sin 30° cos 60°.",
                            "मान ज्ञात कीजिए: sin 60° cos 30° + sin 30° cos 60°।",
                            "Value nikalo: sin 60° cos 30° + sin 30° cos 60°."
                        ),
                        answer = lt("1", "1", "1"),
                        kidExplain = lt("Put table values: √3/2 × √3/2 = 3/4 and 1/2 × 1/2 = 1/4. Three quarters + one quarter = 1 full pizza!", "सारणी से मान रखो: 3/4 + 1/4 = 4/4 = 1 पूरा पिज़्ज़ा!", "Table se values rakho: 3/4 + 1/4 = 4/4 = 1 poora pizza!"),
                        mathSteps = listOf(
                            MathStep(1, "sin 60° = √3/2, cos 30° = √3/2, sin 30° = 1/2, cos 60° = 1/2", lt("Trigonometric Table Values", "त्रिकोणमितीय सारणी के मान", "Table se values"),
                                lt("Recall standard values from the NCERT 0°–90° table.", "एनसीईआरटी की कोण सारणी से चारों के मान लिए।", "NCERT angle table se charo values yaad karke likhi.")),
                            MathStep(2, "= (√3/2)(√3/2) + (1/2)(1/2)", lt("Substitution", "मान रखना", "Values rakhna"),
                                lt("Substitute each value into the expression.", "दिए गए व्यंजक में मान रख दिए।", "Question me sab values put kar di.")),
                            MathStep(3, "= 3/4 + 1/4", lt("Multiplying fractions", "भिन्नों का गुणा", "Fractions multiply karna"),
                                lt("√3 × √3 = 3 and 2 × 2 = 4, so first term is 3/4. Second term 1/2 × 1/2 = 1/4.", "√3 × √3 = 3 तथा 2 × 2 = 4 से 3/4 बना, और 1/2 × 1/2 = 1/4 बना।", "√3×√3 = 3 aur 2×2 = 4 se 3/4 bana, aur 1/2 × 1/2 = 1/4 bana.")),
                            MathStep(4, "= (3 + 1)/4 = 4/4 = 1", lt("Adding like fractions", "समान हर वाले भिन्नों का जोड़", "LCM lekar add karna"),
                                lt("Same denominator 4: add numerators 3 + 1 = 4, and 4/4 = 1.", "हर 4 समान है, अंश जोड़ने पर 4/4 = 1 प्राप्त हुआ।", "Neeche 4 same hai, 3 + 1 = 4 hua, aur 4/4 = 1 answer aaya!"))
                        )
                    )
                )
            ),
            Chapter(
                id = "math_ch9",
                subjectId = SubjectId.MATHS,
                number = 9,
                bookSection = lt("NCERT Mathematics", "एनसीईआरटी गणित", "NCERT Maths"),
                title = lt("9. Some Applications of Trigonometry", "9. त्रिकोणमिति के कुछ अनुप्रयोग", "9. Applications of Trigonometry (Height & Distance)"),
                ncertSummary = lt(
                    "Heights and distances using Angle of Elevation (looking up) and Angle of Depression (looking down), mainly applying tan θ = Height / Base and sin θ = Height / Hypotenuse.",
                    "उन्नयन कोण (ऊपर देखना) और अवनमन कोण (नीचे देखना) की सहायता से ऊँचाई और दूरी ज्ञात करना।",
                    "Angle of Elevation (upar dekhna) aur Angle of Depression (neeche dekhna) use karke tower/ped ki height aur doori nikalna."
                ),
                kidSimpleExplain = lt(
                    "Without climbing a tall tower with a measuring tape, just stand on the ground, look up at its top, and let 'tan θ' measure the tower for you!",
                    "बिना मीनार पर चढ़े नीचे खड़े-खड़े ऊपर देखकर 'tan θ' से उसकी ऊँचाई नाप सकते हैं!",
                    "Bina tower par chadhe neeche se upar dekhkar 'tan θ' se uski height naap sakte ho!"
                ),
                notes = listOf(
                    NotePoint(
                        lt("Elevation vs Depression", "उन्नयन बनाम अवनमन कोण", "Elevation vs Depression"),
                        lt("Angle of Elevation = Angle of Depression (alternate interior angles when horizontal lines are parallel).", "उन्नयन कोण = अवनमन कोण (एकांतर अंतः कोण)।", "Elevation = Depression (alternate interior angles)."),
                        "tan θ = Opposite / Adjacent"
                    )
                ),
                keyTerms = listOf(
                    KeyTerm("Line of Sight", lt("Line from eye to the object viewed.", "आँख से वस्तु को जोड़ने वाली रेखा।", "Aankh se object tak ki seedhi line."))
                ),
                questions = listOf(
                    PassbookQuestion(
                        id = "math_ch9_q1",
                        type = QuestionType.NUMERICAL,
                        marks = 3,
                        sourceTag = "NCERT Ex 9.1 Q4",
                        question = lt(
                            "The angle of elevation of the top of a tower from a point on the ground, 30 m away from the foot of the tower, is 30°. Find the height of the tower.",
                            "भूमि के एक बिंदु से, जो मीनार के पाद-बिंदु से 30 m की दूरी पर है, मीनार के शिखर का उन्नयन कोण 30° है। मीनार की ऊँचाई ज्ञात कीजिए।",
                            "Zameen par tower se 30 m door ek point se tower ke top ka angle of elevation 30° hai. Tower ki height nikalo."
                        ),
                        answer = lt("Height of the tower = 10√3 m.", "मीनार की ऊँचाई = 10√3 m।", "Tower ki height = 10√3 m."),
                        kidExplain = lt("We know ground base (30 m) and want height (P). P and B together means use tan 30°!", "हमें आधार (30 m) पता है और ऊँचाई (लंब) चाहिए। लंब और आधार के लिए tan 30° लगाओ!", "Hume base (30 m) pata hai aur height (P) chahiye. P aur B ke liye tan 30° lagao!"),
                        mathSteps = listOf(
                            MathStep(1, "Base AB = 30 m,  Angle = 30°,  Let Height BC = h", lt("Right triangle setup", "समकोण त्रिभुज बनाना", "Triangle setup"),
                                lt("In right ΔABC, BC is tower height (Opposite/Perpendicular) and AB = 30 m is ground distance (Adjacent/Base).", "समकोण त्रिभुज में BC ऊँचाई (लंब) और AB = 30 m आधार है।", "Right triangle me BC height (P) hai aur AB = 30 m base (B) hai.")),
                            MathStep(2, "tan 30° = BC / AB = h / 30", lt("Using tan θ = P / B", "tan θ = लंब / आधार", "tan θ = P / B"),
                                lt("Since we connect Perpendicular (h) and Base (30), we choose tan θ.", "लंब और आधार का संबंध tan θ देता है।", "P aur B ka relation tan θ deta hai.")),
                            MathStep(3, "1 / √3 = h / 30  ⇒  h = 30 / √3", lt("Value of tan 30° = 1/√3", "tan 30° = 1/√3 रखना", "tan 30° ki value rakhna"),
                                lt("Put tan 30° = 1/√3 and cross-multiply 30 to the numerator.", "tan 30° = 1/√3 रखा और 30 को गुणा में भेजा।", "tan 30° = 1/√3 rakha aur 30 ko cross-multiply kiya.")),
                            MathStep(4, "h = (30 × √3) / (√3 × √3) = 30√3 / 3 = 10√3 m", lt("Rationalising denominator", "हर का परिमेयकरण", "Rationalise karna"),
                                lt("Multiply top and bottom by √3 so √3×√3 = 3 in denominator, then divide 30 by 3 = 10√3 m.", "हर से √3 हटाने के लिए ऊपर-नीचे √3 का गुणा किया; 30/3 = 10√3 m उत्तर आया।", "Neeche se √3 hatane ke liye upar-neeche √3 se multiply kiya; 30/3 = 10√3 m aa gaya!"))
                        )
                    )
                )
            ),
            Chapter(
                id = "math_ch10",
                subjectId = SubjectId.MATHS,
                number = 10,
                bookSection = lt("NCERT Mathematics", "एनसीईआरटी गणित", "NCERT Maths"),
                title = lt("10. Circles", "10. वृत्त", "10. Circles (Vritt)"),
                ncertSummary = lt(
                    "Theorem 10.1: Tangent at any point of a circle is perpendicular to the radius through the point of contact. Theorem 10.2: Lengths of two tangents drawn from an external point to a circle are equal.",
                    "प्रमेय 10.1: वृत्त के किसी बिंदु पर स्पर्श रेखा, स्पर्श बिंदु से जाने वाली त्रिज्या पर लंब होती है। प्रमेय 10.2: बाह्य बिंदु से वृत्त पर खींची गई स्पर्श रेखाओं की लंबाइयाँ बराबर होती हैं।",
                    "Theorem 10.1: Tangent aur radius hamesha 90° par milte hain. Theorem 10.2: Bahar ke ek point se circle par kheechi dono tangents ki length equal hoti hai."
                ),
                kidSimpleExplain = lt(
                    "Imagine a bicycle wheel resting on a flat road. The road (tangent) touches the wheel at one point, and the spoke (radius) stands straight up at 90°!",
                    "साइकिल का पहिया सड़क पर टिका समझो। सड़क (स्पर्श रेखा) और पहिये की तीली (त्रिज्या) हमेशा 90° पर सीधे खड़े होते हैं!",
                    "Cycle ka pahiya sadak par tika samjho. Sadak (tangent) aur pahiye ki teeli (radius) hamesha 90° par hote hain!"
                ),
                notes = listOf(
                    NotePoint(
                        lt("Two Board Theorems", "बोर्ड के 2 प्रमुख प्रमेय", "2 Main Theorems"),
                        lt("1) Tangent ⊥ Radius (90°)\n2) External point tangents PA = PB", "1) स्पर्श रेखा ⊥ त्रिज्या (90°)\n2) बाह्य बिंदु से स्पर्श रेखाएँ PA = PB", "1) Tangent ⊥ Radius (90°)\n2) Bahar se tangents PA = PB"),
                        "OP² = OQ² + PQ²"
                    )
                ),
                keyTerms = listOf(
                    KeyTerm("Tangent", lt("Line touching circle at exactly 1 point.", "वृत्त को केवल 1 बिंदु पर छूने वाली रेखा।", "Circle ko sirf 1 point par chhoone wali line.")),
                    KeyTerm("Secant", lt("Line intersecting circle at 2 points.", "वृत्त को 2 बिंदुओं पर काटने वाली रेखा।", "Circle ko 2 points par cut karne wali line."))
                ),
                questions = listOf(
                    PassbookQuestion(
                        id = "math_ch10_q1",
                        type = QuestionType.NUMERICAL,
                        marks = 2,
                        sourceTag = "NCERT Ex 10.1 Q3",
                        question = lt(
                            "A tangent PQ at a point P of a circle of radius 5 cm meets a line through the centre O at a point Q so that OQ = 12 cm. Find length PQ.",
                            "5 cm त्रिज्या वाले एक वृत्त के बिंदु P पर स्पर्श रेखा PQ केंद्र O से जाने वाली एक रेखा से बिंदु Q पर इस प्रकार मिलती है कि OQ = 12 cm। PQ की लंबाई ज्ञात कीजिए।",
                            "5 cm radius wale circle ke point P par tangent PQ centre O wali line se Q par milti hai, OQ = 12 cm hai. PQ nikalo."
                        ),
                        answer = lt("PQ = √119 cm.", "PQ = √119 cm।", "PQ = √119 cm."),
                        kidExplain = lt("Since tangent makes 90° with radius, ΔOPQ is a right triangle! Just use Pythagoras: PQ² = 12² - 5² = 144 - 25 = 119.", "स्पर्श रेखा त्रिज्या पर 90° बनाती है, इसलिए पाइथागोरस प्रमेय लगाओ: 12² - 5² = 119, तो PQ = √119!", "Tangent aur radius 90° par milte hain, to Pythagoras lagao: 12² - 5² = 119, matlab PQ = √119!"),
                        mathSteps = listOf(
                            MathStep(1, "∠OPQ = 90°", lt("Theorem 10.1 (Tangent ⊥ Radius)", "प्रमेय 10.1 (स्पर्श रेखा ⊥ त्रिज्या)", "Theorem 10.1"),
                                lt("Tangent PQ is perpendicular to radius OP at point of contact P.", "स्पर्श रेखा PQ, त्रिज्या OP पर लंब होती है, अतः ∠OPQ = 90°।", "Tangent PQ radius OP par 90° banati hai.")),
                            MathStep(2, "OQ² = OP² + PQ²", lt("Pythagoras Theorem in ΔOPQ", "समकोण ΔOPQ में पाइथागोरस प्रमेय", "Pythagoras Theorem"),
                                lt("Side opposite to 90° is hypotenuse OQ. By Pythagoras, Hypotenuse² = Base² + Perpendicular².", "90° के सामने वाली भुजा OQ कर्ण है, इसलिए OQ² = OP² + PQ²।", "90° ke samne OQ hypotenuse hai, to OQ² = OP² + PQ².")),
                            MathStep(3, "12² = 5² + PQ²  ⇒  144 = 25 + PQ²", lt("Substituting OP=5, OQ=12", "OP=5 व OQ=12 रखने पर", "Values rakhna"),
                                lt("12² = 144 and 5² = 25.", "12 का वर्ग 144 और 5 का वर्ग 25 रखा।", "12² = 144 aur 5² = 25 rakha.")),
                            MathStep(4, "PQ² = 144 - 25 = 119  ⇒  PQ = √119 cm", lt("Subtracting & taking root", "घटाकर वर्गमूल लेना", "Subtract aur root lena"),
                                lt("Subtract 25 from 144 to get 119, then take square root on both sides.", "144 में से 25 घटाने पर 119 आया, वर्गमूल लेने पर PQ = √119 cm मिला।", "144 - 25 = 119 aaya, fir root lene par PQ = √119 cm."))
                        )
                    )
                )
            ),
            Chapter(
                id = "math_ch11",
                subjectId = SubjectId.MATHS,
                number = 11,
                bookSection = lt("NCERT Mathematics", "एनसीईआरटी गणित", "NCERT Maths"),
                title = lt("11. Areas Related to Circles", "11. वृत्तों से संबंधित क्षेत्रफल", "11. Areas Related to Circles"),
                ncertSummary = lt(
                    "Area of Sector = (θ/360°) × πr², Length of Arc = (θ/360°) × 2πr, and Area of Segment = Area of Sector - Area of corresponding Triangle.",
                    "त्रिज्यखंड का क्षेत्रफल = (θ/360°) × πr², चाप की लंबाई = (θ/360°) × 2πr, और वृत्तखंड का क्षेत्रफल = त्रिज्यखंड का क्षेत्रफल - त्रिभुज का क्षेत्रफल।",
                    "Sector (pizza slice) ka area = (θ/360°) × πr², Arc length = (θ/360°) × 2πr, aur Segment = Sector - Triangle."
                ),
                kidSimpleExplain = lt(
                    "A Sector is a pizza slice cut from the center! If the pizza angle is θ out of 360°, your slice gets θ/360 of the whole pizza area!",
                    "त्रिज्यखंड (Sector) बिल्कुल एक पिज़्ज़ा के टुकड़े जैसा है! पूरे गोल पिज़्ज़ा (360°) में से जितना कोण θ लिया, उतना हिस्सा मिल गया!",
                    "Sector matlab pizza ka ek slice! Poore 360° gol pizza me se jitna angle θ hai, utna hissa area mil gaya!"
                ),
                notes = listOf(
                    NotePoint(
                        lt("Sector & Segment Formulas", "त्रिज्यखंड व वृत्तखंड सूत्र", "Sector & Segment Formulas"),
                        lt("Area of Sector = (θ/360)×πr²\nArc Length = (θ/360)×2πr\nSegment = Sector - (1/2)r²sinθ", "त्रिज्यखंड = (θ/360)×πr²\nचाप = (θ/360)×2πr\nवृत्तखंड = त्रिज्यखंड - त्रिभुज", "Sector = (θ/360)×πr²\nSegment = Sector - Triangle"),
                        "Area of Quadrant (90°) = ¼ πr²"
                    )
                ),
                keyTerms = listOf(
                    KeyTerm("Sector", lt("Region between two radii and an arc.", "दो त्रिज्याओं और चाप के बीच का क्षेत्र।", "Do radius aur arc ke beech ka pizza slice."))
                ),
                questions = listOf(
                    PassbookQuestion(
                        id = "math_ch11_q1",
                        type = QuestionType.NUMERICAL,
                        marks = 2,
                        sourceTag = "NCERT Ex 11.1 Q1",
                        question = lt(
                            "Find the area of a sector of a circle with radius 6 cm if angle of the sector is 60°.",
                            "6 cm त्रिज्या वाले एक वृत्त के एक त्रिज्यखंड का क्षेत्रफल ज्ञात कीजिए, जिसका कोण 60° है।",
                            "6 cm radius wale circle ke sector ka area nikalo jiska angle 60° hai."
                        ),
                        answer = lt("132/7 cm² (or 18.86 cm²).", "132/7 cm² (या 18.86 cm²)।", "132/7 cm² (ya 18.86 cm²)."),
                        kidExplain = lt("60° is 1/6th of a full 360° pizza! Find full circle area and divide by 6!", "60° पूरे 360° का 1/6 हिस्सा है! बस पूरे वृत्त को 6 से भाग दो!", "60° poore 360° ka 1/6th hissa hai! Bas circle ke area ko 6 se divide kar do!"),
                        mathSteps = listOf(
                            MathStep(1, "r = 6 cm,  θ = 60°,  π = 22/7", lt("Given values", "दिए गए मान", "Given values"),
                                lt("Radius r = 6 cm and central angle θ = 60°.", "त्रिज्या r = 6 cm और कोण θ = 60° दिया है।", "Radius r = 6 cm aur angle θ = 60° diya hai.")),
                            MathStep(2, "Area = (θ / 360°) × πr² = (60 / 360) × (22/7) × 6 × 6", lt("Area of Sector Formula", "त्रिज्यखंड क्षेत्रफल सूत्र", "Sector Area Formula"),
                                lt("Substitute θ=60, r=6 and π=22/7 into the sector area formula.", "त्रिज्यखंड के क्षेत्रफल के सूत्र में मान रखा।", "Sector area ke formula me sab values daali.")),
                            MathStep(3, "= (1 / 6) × (22 / 7) × 36", lt("Cancelling 60/360 = 1/6", "60/360 को 1/6 करना", "60/360 ko cut karna"),
                                lt("60 divides 360 six times (60/360 = 1/6), and 6×6 = 36.", "60 से 360 छह बार कटा और 6×6 = 36 हुआ।", "60/360 = 1/6 bana aur 6×6 = 36.")),
                            MathStep(4, "= (22 × 6) / 7 = 132 / 7 cm²", lt("Final simplification", "अंतिम सरलीकरण", "Final calculation"),
                                lt("Cancel 6 with 36 (36/6 = 6), then multiply 22 × 6 = 132 over 7.", "6 से 36 छह बार कटा, फिर 22 × 6 = 132/7 cm² आया।", "6 se 36 karke 6 bacha, fir 22 × 6 = 132/7 cm² answer aaya."))
                        )
                    )
                )
            ),
            Chapter(
                id = "math_ch12",
                subjectId = SubjectId.MATHS,
                number = 12,
                bookSection = lt("NCERT Mathematics", "एनसीईआरटी गणित", "NCERT Maths"),
                title = lt("12. Surface Areas and Volumes", "12. पृष्ठीय क्षेत्रफल और आयतन", "12. Surface Areas and Volumes"),
                ncertSummary = lt(
                    "Surface area and volume of combinations of solids (cube, cuboid, cylinder, cone, sphere, hemisphere)—such as tent (cylinder + cone), capsule (cylinder + 2 hemispheres), and toy (cone + hemisphere).",
                    "ठोसों के संयोजन का पृष्ठीय क्षेत्रफल एवं आयतन (जैसे कैप्सूल, तंबू, खिलौना आदि)।",
                    "Do ya zyada 3D shapes ko jodkar (jaise tent = cylinder + cone, capsule = cylinder + 2 hemispheres) unka surface area aur volume nikalna."
                ),
                kidSimpleExplain = lt(
                    "Surface Area = how much gift-wrapping paper covers the outside! Volume = how much water or ice-cream fits inside!",
                    "पृष्ठीय क्षेत्रफल = बाहर लपेटने वाला रंगीन कागज़! आयतन = अंदर कितना पानी या आइसक्रीम भर सकते हैं!",
                    "Surface Area = bahar gift wrapper kitna lagega! Volume = andar kitna paani ya ice-cream bharega!"
                ),
                notes = listOf(
                    NotePoint(
                        lt("All 3D Formulas Cheat-Sheet", "सभी 3D सूत्र तालिका", "All 3D Formulas"),
                        lt("Cylinder: CSA=2πrh, Vol=πr²h\nCone: CSA=πrl, Vol=⅓πr²h (l=√(r²+h²))\nSphere: SA=4πr², Vol=(4/3)πr³\nHemisphere: CSA=2πr², Vol=(2/3)πr³",
                           "बेलन: वक्र=2πrh, आयतन=πr²h\nशंकु: वक्र=πrl, आयतन=⅓πr²h\nगोला: क्षेत्र=4πr², आयतन=(4/3)πr³\nअर्धगोला: वक्र=2πr², आयतन=(2/3)πr³",
                           "Cylinder: CSA=2πrh, Vol=πr²h\nCone: CSA=πrl, Vol=⅓πr²h\nSphere: SA=4πr², Vol=(4/3)πr³\nHemisphere: CSA=2πr², Vol=(2/3)πr³"),
                        "Total Paint Area = Add visible CSAs only!"
                    )
                ),
                keyTerms = listOf(
                    KeyTerm("l = √(r² + h²)", lt("Slant height of a cone", "शंकु की तिर्यक ऊँचाई", "Cone ki tirchi height"))
                ),
                questions = listOf(
                    PassbookQuestion(
                        id = "math_ch12_q1",
                        type = QuestionType.NUMERICAL,
                        marks = 3,
                        sourceTag = "NCERT Ex 12.1 Q1",
                        question = lt(
                            "2 cubes each of volume 64 cm³ are joined end to end. Find the surface area of the resulting cuboid.",
                            "दो घनों, जिनमें से प्रत्येक का आयतन 64 cm³ है, के संलग्न फलकों को मिलाकर एक ठोस बनाया जाता है। इससे प्राप्त घनाभ का पृष्ठीय क्षेत्रफल ज्ञात कीजिए।",
                            "2 cubes jinka har ek ka volume 64 cm³ hai, unhe chipka kar ek cuboid banaya. Cuboid ka surface area nikalo."
                        ),
                        answer = lt("160 cm²", "160 cm²", "160 cm²"),
                        kidExplain = lt("Each cube side is 4 cm (4×4×4=64). Glue two 4cm dice together: length doubles to 8 cm, while breadth=4 and height=4 stay the same!", "हर घन की भुजा 4 cm है (4×4×4=64)। दो पासे चिपकाने पर लंबाई 4+4=8 cm हो गई, पर चौड़ाई 4 और ऊँचाई 4 वही रही!", "Har cube ki side 4 cm hai. Do dice chipkane par length 4+4=8 cm ho gayi, breadth 4 aur height 4 same rahi!"),
                        mathSteps = listOf(
                            MathStep(1, "a³ = 64  ⇒  a = ∛64 = 4 cm", lt("Volume of Cube = a³", "घन का आयतन = भुजा³", "Cube Volume = a³"),
                                lt("Since 4 × 4 × 4 = 64, the side length of each cube is 4 cm.", "चूँकि 4³ = 64 होता है, इसलिए प्रत्येक घन की भुजा a = 4 cm है।", "Kyunki 4 × 4 × 4 = 64, har cube ki side a = 4 cm aayi.")),
                            MathStep(2, "Cuboid dimensions: l = 4 + 4 = 8 cm,  b = 4 cm,  h = 4 cm", lt("Joining two cubes end-to-end", "दो घनों को जोड़ने पर विमाएँ", "Dono cubes jodne par l, b, h"),
                                lt("Only the length doubles when placed side by side; breadth and height remain 4 cm.", "दो घनों को साथ रखने पर केवल लंबाई 4+4 = 8 cm होती है; चौड़ाई व ऊँचाई 4 cm ही रहते हैं।", "Do cubes jodne par sirf length double (8 cm) hoti hai; b aur h 4 cm hi rehte hain.")),
                            MathStep(3, "TSA = 2(lb + bh + hl) = 2(8×4 + 4×4 + 4×8)", lt("Surface Area of Cuboid", "घनाभ का कुल पृष्ठीय क्षेत्रफल", "Cuboid TSA Formula"),
                                lt("Plug l=8, b=4, h=4 into 2(lb + bh + hl).", "घनाभ के पृष्ठीय क्षेत्रफल के सूत्र में l=8, b=4, h=4 रखा।", "Formula 2(lb + bh + hl) me l=8, b=4, h=4 rakha.")),
                            MathStep(4, "= 2(32 + 16 + 32) = 2 × 80 = 160 cm²", lt("Arithmetic simplification", "जोड़ और गुणा", "Calculate karna"),
                                lt("8×4=32, 4×4=16, 4×8=32. Their sum is 80, and 2 × 80 = 160 cm².", "32 + 16 + 32 = 80, और 2 × 80 = 160 cm² उत्तर प्राप्त हुआ।", "32 + 16 + 32 = 80, aur 2 × 80 = 160 cm² answer aaya."))
                        )
                    )
                )
            ),
            Chapter(
                id = "math_ch13",
                subjectId = SubjectId.MATHS,
                number = 13,
                bookSection = lt("NCERT Mathematics", "एनसीईआरटी गणित", "NCERT Maths"),
                title = lt("13. Statistics", "13. सांख्यिकी", "13. Statistics (Sankhyiki)"),
                ncertSummary = lt(
                    "Mean (Direct x̄ = Σfᵢxᵢ/Σfᵢ, Assumed Mean), Mode = l + [(f₁-f₀)/(2f₁-f₀-f₂)]×h, Median = l + [(n/2 - cf)/f]×h, and Empirical Relation: 3 Median = Mode + 2 Mean.",
                    "माध्य (प्रत्यक्ष व कल्पित माध्य विधि), बहुलक = l + [(f₁-f₀)/(2f₁-f₀-f₂)]×h, माध्यक = l + [(n/2 - cf)/f]×h, तथा संबंध: 3 माध्यक = बहुलक + 2 माध्य।",
                    "Mean (Direct & Assumed Mean), Mode, Median ke formulas aur Empirical Relation: 3 Median = Mode + 2 Mean."
                ),
                kidSimpleExplain = lt(
                    "Mean = sharing candies equally! Mode = the most popular candy! Median = standing in height line and picking the exact middle kid!",
                    "माध्य = सब में बराबर टॉफी बाँटना! बहुलक = सबसे ज़्यादा पसंद की जाने वाली टॉफी! माध्यक = ऊँचाई की लाइन में बिल्कुल बीच वाला बच्चा!",
                    "Mean = sabko barabar chocolate baantna! Mode = jo sabse zyada baar aaye! Median = line me bilkul beech wala!"
                ),
                notes = listOf(
                    NotePoint(
                        lt("Statistics 3 Core Formulas", "सांख्यिकी के 3 मुख्य सूत्र", "Statistics 3 Main Formulas"),
                        lt("Mean = Σfᵢxᵢ / Σfᵢ\nMode = l + [(f₁-f₀)/(2f₁-f₀-f₂)] × h\nMedian = l + [(n/2 - cf)/f] × h",
                           "माध्य = Σfᵢxᵢ / Σfᵢ\nबहुलक = l + [(f₁-f₀)/(2f₁-f₀-f₂)] × h\nमाध्यक = l + [(n/2 - cf)/f] × h",
                           "Mean = Σfᵢxᵢ / Σfᵢ\nMode = l + [(f₁-f₀)/(2f₁-f₀-f₂)] × h\nMedian = l + [(n/2 - cf)/f] × h"),
                        "3 Median = Mode + 2 Mean"
                    )
                ),
                keyTerms = listOf(
                    KeyTerm("Class Mark (xᵢ)", lt("(Upper limit + Lower limit) / 2", "(ऊपरी सीमा + निचली सीमा) / 2", "(Upper + Lower) / 2"))
                ),
                questions = listOf(
                    PassbookQuestion(
                        id = "math_ch13_q1",
                        type = QuestionType.NUMERICAL,
                        marks = 3,
                        sourceTag = "NCERT Ex 13.1 Q1",
                        question = lt(
                            "Find the mean number of plants per house from: 0-2(1), 2-4(2), 4-6(1), 6-8(5), 8-10(6), 10-12(2), 12-14(3).",
                            "पौधों का माध्य ज्ञात कीजिए: 0-2(1), 2-4(2), 4-6(1), 6-8(5), 8-10(6), 10-12(2), 12-14(3)।",
                            "Mean nikalo: 0-2(1), 2-4(2), 4-6(1), 6-8(5), 8-10(6), 10-12(2), 12-14(3)."
                        ),
                        answer = lt("Mean = 8.1 plants.", "माध्य = 8.1 पौधे।", "Mean = 8.1 plants."),
                        kidExplain = lt("Find middle number xᵢ of each group (1, 3, 5, 7, 9, 11, 13), multiply by house count fᵢ, add them all (162) and divide by total 20 houses!", "हर वर्ग के बीच की संख्या xᵢ (1, 3, 5, 7, 9, 11, 13) निकालो, घरों की संख्या से गुणा करके जोड़ो (162), फिर कुल 20 से भाग दो!", "Har group ka beech wala number xᵢ nikalo, fᵢ se multiply karke add karo (162) aur total 20 se divide kar do!"),
                        mathSteps = listOf(
                            MathStep(1, "xᵢ (Class Marks) = 1, 3, 5, 7, 9, 11, 13", lt("Class Mark = (Lower + Upper)/2", "वर्ग चिह्न = (निचली + ऊपरी)/2", "Mid-value xᵢ nikalna"),
                                lt("Take average of each class interval: (0+2)/2=1, (2+4)/2=3, (4+6)/2=5, and so on.", "प्रत्येक वर्ग अंतराल का मध्य मान निकाला जैसे (0+2)/2 = 1, (2+4)/2 = 3।", "Har interval ka middle number nikala: (0+2)/2=1, (2+4)/2=3...")),
                            MathStep(2, "Σfᵢ = 1+2+1+5+6+2+3 = 20", lt("Total frequency Σfᵢ", "कुल बारंबारता Σfᵢ", "Total fᵢ jodna"),
                                lt("Add all frequencies (number of houses) to get 20.", "सभी बारंबारताओं का योग Σfᵢ = 20 प्राप्त हुआ।", "Sabhi houses ko add karne par Σfᵢ = 20 aaya.")),
                            MathStep(3, "Σfᵢxᵢ = 1×1 + 2×3 + 1×5 + 5×7 + 6×9 + 2×11 + 3×13 = 1+6+5+35+54+22+39 = 162", lt("Multiplying fᵢ and xᵢ", "fᵢ × xᵢ का योग", "fᵢ aur xᵢ multiply karke add"),
                                lt("Multiply each frequency by its class mark and add all 7 products.", "प्रत्येक fᵢ और xᵢ का गुणा करके सबको जोड़ा तो 162 मिला।", "Har fᵢ ko uske xᵢ se multiply karke add kiya to 162 bana.")),
                            MathStep(4, "Mean x̄ = Σfᵢxᵢ / Σfᵢ = 162 / 20 = 8.1 plants", lt("Direct Mean Formula", "प्रत्यक्ष माध्य सूत्र", "Direct Mean Formula"),
                                lt("Divide 162 by 20: 162/2 = 81, then divide by 10 = 8.1.", "162 को 20 से भाग देने पर 8.1 पौधे माध्य प्राप्त हुआ।", "162 ko 20 se divide karne par 8.1 answer aaya!"))
                        )
                    )
                )
            ),
            Chapter(
                id = "math_ch14",
                subjectId = SubjectId.MATHS,
                number = 14,
                bookSection = lt("NCERT Mathematics", "एनसीईआरटी गणित", "NCERT Maths"),
                title = lt("14. Probability", "14. प्रायिकता", "14. Probability (Prayikta)"),
                ncertSummary = lt(
                    "Theoretical probability P(E) = Favourable outcomes / Total possible outcomes. 0 ≤ P(E) ≤ 1, P(E) + P(not E) = 1. Covers coins, dice, and 52 playing cards.",
                    "प्रायिकता P(E) = अनुकूल परिणामों की संख्या / कुल संभव परिणाम। 0 ≤ P(E) ≤ 1 तथा P(E) + P(Ē) = 1। सिक्के, पासे व ताश के 52 पत्ते।",
                    "P(E) = Jo chahiye / Total options. Hamesha 0 aur 1 ke beech hoti hai. P(E) + P(not E) = 1."
                ),
                kidSimpleExplain = lt(
                    "If you have 1 red ball and 3 blue balls in a bag, your chance of picking red is 1 out of 4 (1/4)! Certain = 1, Impossible = 0!",
                    "थैले में 1 लाल और 3 नीली गेंद हैं, तो लाल आने का चांस 4 में से 1 (1/4) है! पक्का घटना = 1, असंभव घटना = 0!",
                    "Bag me 1 red aur 3 blue ball hain, to red aane ka chance 4 me se 1 (1/4) hai! Pakka = 1, Namumkin = 0!"
                ),
                notes = listOf(
                    NotePoint(
                        lt("52 Cards Quick Breakdown", "52 ताश के पत्तों का चार्ट", "52 Playing Cards Chart"),
                        lt("26 Red (13 Hearts, 13 Diamonds) + 26 Black (13 Spades, 13 Clubs). 12 Face cards (4 Kings, 4 Queens, 4 Jacks).",
                           "26 लाल (13 पान, 13 ईंट) + 26 काले (13 हुकुम, 13 चिड़ी)। 12 तस्वीर वाले पत्ते (4 बादशाह, 4 बेगम, 4 गुलाम)।",
                           "26 Red + 26 Black. 12 Face cards (King, Queen, Jack × 4)."),
                        "P(E) + P(not E) = 1"
                    )
                ),
                keyTerms = listOf(
                    KeyTerm("Sure Event", lt("Probability = 1", "प्रायिकता = 1", "Probability = 1")),
                    KeyTerm("Impossible Event", lt("Probability = 0", "प्रायिकता = 0", "Probability = 0"))
                ),
                questions = listOf(
                    PassbookQuestion(
                        id = "math_ch14_q1",
                        type = QuestionType.NUMERICAL,
                        marks = 2,
                        sourceTag = "NCERT Ex 14.1 Q13",
                        question = lt(
                            "A die is thrown once. Find the probability of getting (i) a prime number (ii) a number lying between 2 and 6.",
                            "एक पासे को एक बार फेंका जाता है। निम्नलिखित को प्राप्त करने की प्रायिकता ज्ञात कीजिए: (i) एक अभाज्य संख्या (ii) 2 और 6 के बीच स्थित कोई संख्या।",
                            "Ek dice ek baar fenka gaya. Probability nikalo: (i) prime number aane ki (ii) 2 aur 6 ke beech ka number aane ki."
                        ),
                        answer = lt("(i) 1/2  (ii) 1/2.", "(i) 1/2  (ii) 1/2।", "(i) 1/2  (ii) 1/2."),
                        kidExplain = lt("Dice has 6 sides: 1, 2, 3, 4, 5, 6. Primes are 2, 3, 5 (3 out of 6 = half!). Between 2 & 6 are 3, 4, 5 (again 3 out of 6 = half!).", "पासे पर 6 नंबर हैं। अभाज्य (2,3,5) तीन हैं = 3/6 = 1/2। 2 व 6 के बीच (3,4,5) भी तीन हैं = 3/6 = 1/2!", "Dice par 6 numbers hain. Primes (2,3,5) 3 hain = 3/6 = 1/2. 2 aur 6 ke beech (3,4,5) bhi 3 hain = 1/2!"),
                        mathSteps = listOf(
                            MathStep(1, "Total possible outcomes = {1, 2, 3, 4, 5, 6} ⇒ n(S) = 6", lt("Sample Space of a die", "पासे के कुल परिणाम", "Total outcomes"),
                                lt("A standard die has 6 faces numbered 1 through 6.", "एक सामान्य पासे पर 1 से 6 तक 6 संख्याएँ होती हैं।", "Ek dice par 1 se 6 tak 6 numbers hote hain.")),
                            MathStep(2, "(i) Prime numbers on die = {2, 3, 5} ⇒ Favourable = 3", lt("Counting primes (note: 1 is NOT prime)", "अभाज्य संख्याएँ गिनना (1 अभाज्य नहीं है)", "Primes ginn-na (1 prime nahi hai)"),
                                lt("Remember 1 is neither prime nor composite. Only 2, 3, and 5 are prime.", "ध्यान रहे 1 अभाज्य नहीं है। केवल 2, 3 और 5 अभाज्य हैं (कुल 3)।", "Yaad rakho 1 prime nahi hai. Sirf 2, 3 aur 5 prime hain = 3 numbers.")),
                            MathStep(3, "P(prime) = 3 / 6 = 1 / 2", lt("Probability Formula", "प्रायिकता सूत्र", "P(E) = Fav / Total"),
                                lt("Divide favourable outcomes (3) by total outcomes (6) and simplify: 3/6 = 1/2.", "अनुकूल (3) / कुल (6) = 3/6 को 3 से काटने पर 1/2 मिला।", "3 / 6 ko 3 se cut karne par 1/2 aaya.")),
                            MathStep(4, "(ii) Numbers between 2 and 6 = {3, 4, 5} ⇒ Favourable = 3 ⇒ P = 3/6 = 1/2", lt("Counting outcomes between 2 and 6", "2 व 6 के बीच संख्याएँ", "2 aur 6 ke beech numbers"),
                                lt("Strictly between 2 and 6 means 3, 4, and 5 (3 numbers). So 3/6 = 1/2.", "2 और 6 के बीच केवल 3, 4, 5 आते हैं (कुल 3), अतः प्रायिकता 3/6 = 1/2।", "2 aur 6 ke beech sirf 3, 4, 5 hain (3 numbers), to 3/6 = 1/2."))
                        )
                    )
                )
            )
        )
    )
}
