package com.example.data

import com.example.model.*

object PyqData {
    // 10 Years of RBSE Class 10 Board Question Papers (2016 to 2025) across all 7 subjects!
    val allPapers: List<PyqPaper> = listOf(
        PyqPaper(
            id = "pyq_2025_math", year = 2025, subjectId = SubjectId.MATHS,
            boardLabel = "RBSE Board Paper 2025", totalMarks = 80, duration = "3 Hrs 15 Min",
            sections = listOf(
                PyqSection(
                    lt("Section A & B • Objective & Step-by-Step Numericals", "खंड अ व ब • बहुविकल्पीय व गणित हल", "Section A & B • Maths"),
                    listOf(
                        PassbookQuestion(
                            id = "pyq25_m1", type = QuestionType.MCQ, marks = 1, sourceTag = "RBSE 2025 Q1",
                            question = lt("Find the HCF of 96 and 404.", "96 और 404 का महत्तम समापवर्तक (HCF) है:", "96 aur 404 ka HCF kya hoga?"),
                            answer = lt("4 (since 96 = 2⁵ × 3 and 404 = 2² × 101, common smallest power = 2² = 4).", "4 (क्योंकि 96 = 2⁵ × 3 व 404 = 2² × 101, उभयनिष्ठ = 2² = 4)।", "4 (kyunki dono me sirf 2² common hai)."),
                            kidExplain = lt("4 divides both 96 and 404 cleanly—nothing bigger divides both!", "4 ही वह सबसे बड़ी संख्या है जो 96 और 404 दोनों को पूरा काटती है!", "4 dono ko poora divide karta hai!"),
                            options = listOf("2", "4", "8", "96"), correctOptionIndex = 1
                        ),
                        PassbookQuestion(
                            id = "pyq25_m2", type = QuestionType.NUMERICAL, marks = 3, sourceTag = "RBSE 2025 Q12",
                            question = lt("Find the 10th term of the AP: 2, 7, 12, ...", "समांतर श्रेढ़ी 2, 7, 12, ... का 10वाँ पद ज्ञात कीजिए।", "AP 2, 7, 12, ... ka 10th term nikalo."),
                            answer = lt("47", "47", "47"),
                            kidExplain = lt("Start at 2 and take 9 jumps of +5: 2 + 45 = 47!", "2 से शुरू कर 5-5 की 9 छलांग लगाओ: 2 + 45 = 47!", "2 se shuru karke 9 baar +5 jump karo = 47!"),
                            mathSteps = listOf(
                                MathStep(1, "a = 2,  d = 7 - 2 = 5,  n = 10", lt("Identify AP terms", "AP के पद पहचानना", "a, d, n likhna"),
                                    lt("First term a = 2, common difference d = 7 - 2 = 5, term number n = 10.", "प्रथम पद a=2, सार्व अंतर d=7-2=5, और n=10 लिया।", "Pehla number a=2, gap d=5, aur n=10 hai.")),
                                MathStep(2, "a₁₀ = 2 + (10 - 1) × 5", lt("Formula aₙ = a + (n - 1)d", "सूत्र aₙ = a + (n - 1)d", "Formula lagana"),
                                    lt("Substitute a=2, n=10, d=5 into the nth term formula.", "सूत्र में a, n और d के मान रखे।", "Formula me values daal di.")),
                                MathStep(3, "a₁₀ = 2 + 9 × 5 = 2 + 45 = 47", lt("BODMAS calculation", "गुणा और जोड़", "Multiply then add"),
                                    lt("First multiply 9 × 5 = 45 (bracket first), then add 2 = 47.", "पहले कोष्ठक 10-1=9, फिर 9×5=45 और 2 जोड़कर 47 आया।", "9 × 5 = 45, fir 2 + 45 = 47 answer aaya!"))
                            )
                        )
                    )
                )
            )
        ),
        PyqPaper(
            id = "pyq_2024_sci", year = 2024, subjectId = SubjectId.SCIENCE,
            boardLabel = "RBSE Board Paper 2024", totalMarks = 80, duration = "3 Hrs 15 Min",
            sections = listOf(
                PyqSection(
                    lt("Section A & C • Physics, Chemistry & Biology", "खंड अ व स • विज्ञान बोर्ड प्रश्न", "Science Board Questions"),
                    listOf(
                        PassbookQuestion(
                            id = "pyq24_s1", type = QuestionType.MCQ, marks = 1, sourceTag = "RBSE 2024 Q1",
                            question = lt("Which metal is found in liquid state at room temperature?", "कमरे के ताप पर द्रव अवस्था में पाई जाने वाली धातु कौन-सी है?", "Room temperature par liquid rehne wala metal kaunsa hai?"),
                            answer = lt("Mercury (Hg).", "पारा / मरकरी (Hg)।", "Mercury (Para / Hg)."),
                            kidExplain = lt("Mercury is the shiny silver liquid inside old glass thermometers!", "पारा वही चाँदी जैसा तरल है जो थर्मामीटर के अंदर होता है!", "Mercury thermometer ke andar wala chamakdar liquid hai!"),
                            options = listOf("Sodium", "Mercury", "Iron", "Magnesium"), correctOptionIndex = 1
                        ),
                        PassbookQuestion(
                            id = "pyq24_s2", type = QuestionType.SHORT, marks = 3, sourceTag = "RBSE 2024 Q14",
                            question = lt("Write chemical formula of Baking Soda and two uses. What happens on heating it?", "बेकिंग सोडा का रासायनिक सूत्र व दो उपयोग लिखिए। इसे गर्म करने पर क्या होता है?", "Baking Soda ka formula, 2 uses aur garm karne ki reaction likho."),
                            answer = lt("Formula: NaHCO₃ (Sodium hydrogen carbonate). Uses: (1) Making crispy pakoras & baking powder (soft cake/bread), (2) Antacid to relieve stomach acidity, (3) Soda-acid fire extinguisher. Heating: 2NaHCO₃ → Na₂CO₃ + H₂O + CO₂↑.", "सूत्र: NaHCO₃। उपयोग: (1) बेकिंग पाउडर व पकौड़े खस्ता बनाने में, (2) पेट की अम्लता दूर करने (एंटासिड) में, (3) अग्निशामक यंत्र में। गर्म करने पर: 2NaHCO₃ → Na₂CO₃ + H₂O + CO₂↑।", "Formula: NaHCO₃. Uses: Cake/pakora phulane me aur acidity theek karne me. Garm karne par CO₂ gas nikalti hai: 2NaHCO₃ → Na₂CO₃ + H₂O + CO₂."),
                            kidExplain = lt("Baking soda makes bubbles of CO₂ when heated—that's why cakes rise fluffy and soft!", "गर्म होने पर बेकिंग सोडा CO₂ के बुलबुले छोड़ता है जिससे केक और भटूरे फूले-फूले बनते हैं!", "Garm karne par CO₂ gas ke bubbles nikalte hain—isliye cake fluffy phool jata hai!")
                        )
                    )
                )
            )
        ),
        PyqPaper(
            id = "pyq_2023_sst", year = 2023, subjectId = SubjectId.SOCIAL_SCIENCE,
            boardLabel = "RBSE Board Paper 2023", totalMarks = 80, duration = "3 Hrs 15 Min",
            sections = listOf(
                PyqSection(
                    lt("History, Geography & Civics Board Questions", "इतिहास, भूगोल व नागरिक शास्त्र", "SST Board Questions"),
                    listOf(
                        PassbookQuestion(
                            id = "pyq23_sst1", type = QuestionType.VERY_SHORT, marks = 1, sourceTag = "RBSE 2023 Q2",
                            question = lt("When and between whom was the Poona Pact signed?", "पूना पैक्ट कब और किनके बीच हुआ था?", "Poona Pact kab aur kiske beech hua tha?"),
                            answer = lt("September 1932 between Mahatma Gandhi and Dr. B.R. Ambedkar (giving depressed classes reserved seats in provincial/central councils via general electorate).", "सितंबर 1932 में महात्मा गाँधी और डॉ. भीमराव अंबेडकर के बीच।", "September 1932 me Mahatma Gandhi aur Dr. B.R. Ambedkar ke beech."),
                            kidExplain = lt("Gandhiji and Ambedkarji shook hands in 1932 to keep India united while giving fair seats to Dalits!", "1932 में गाँधीजी और अंबेडकरजी ने मिलकर दलितों को आरक्षित सीटें देने का समझौता किया!", "1932 me Gandhiji aur Ambedkar ji ne milkar reserved seats ka samjhauta kiya!")
                        ),
                        PassbookQuestion(
                            id = "pyq23_sst2", type = QuestionType.SHORT, marks = 3, sourceTag = "RBSE 2023 Q15",
                            question = lt("Explain any three differences between Formal and Informal sources of credit.", "ऋण के औपचारिक और अनौपचारिक स्रोतों में कोई तीन अंतर लिखिए।", "Formal aur Informal loans me 3 differences batao."),
                            answer = lt("1) Supervision: Formal (Banks/Cooperatives) are supervised by RBI; Informal (moneylenders) have no regulator. 2) Interest: Formal charges low, fixed rates; Informal charges very high rates. 3) Purpose: Formal protects borrowers legally; Informal may trap poor people in debt.", "1) निगरानी: औपचारिक स्रोतों पर RBI की निगरानी होती है, अनौपचारिक पर नहीं। 2) ब्याज: बैंक कम ब्याज लेते हैं, साहूकार अत्यधिक ब्याज। 3) सुरक्षा: बैंक कानूनी सुरक्षा देते हैं जबकि साहूकार ऋण-जाल में फँसाते हैं।", "1) Banks par RBI check rakhta hai, sahukar par nahi. 2) Bank kam interest leta hai, sahukar bahut zyada. 3) Bank safe hai, sahukar debt trap me phansata hai."),
                            kidExplain = lt("Bank = safe, cheap, supervised by RBI! Moneylender = huge interest, risky!", "बैंक = सस्ता व सुरक्षित; साहूकार = भारी ब्याज व जोखिम!", "Bank = sasta aur safe; Sahukar = mehenga aur risky!")
                        )
                    )
                )
            )
        ),
        PyqPaper(
            id = "pyq_2022_eng", year = 2022, subjectId = SubjectId.ENGLISH,
            boardLabel = "RBSE Board Paper 2022", totalMarks = 80, duration = "3 Hrs 15 Min",
            sections = listOf(
                PyqSection(
                    lt("Grammar & Textbooks", "व्याकरण व पाठ्यपुस्तक", "Grammar & Books"),
                    listOf(
                        PassbookQuestion(
                            id = "pyq22_e1", type = QuestionType.GRAMMAR, marks = 2, sourceTag = "RBSE 2022 Q6",
                            question = lt("Change into Indirect Speech: He said to me, \"Do you play cricket?\"", "Indirect Speech में बदलिए: He said to me, \"Do you play cricket?\"", "Indirect banao: He said to me, \"Do you play cricket?\""),
                            answer = lt("He asked me if I played cricket.", "He asked me if I played cricket.", "He asked me if I played cricket."),
                            kidExplain = lt("Yes/No question uses 'asked' + 'if' + past tense 'played'!", "हाँ/ना वाले प्रश्न में asked + if + भूतकाल (played) लगाते हैं!", "Yes/No sawal me asked + if + V2 (played) lagao!")
                        ),
                        PassbookQuestion(
                            id = "pyq22_e2", type = QuestionType.SHORT, marks = 3, sourceTag = "RBSE 2022 Q11",
                            question = lt("How did Peggy and Maddie feel when they read Wanda's letter? (or How did Bholi's father worry about her?)", "भोली के पिता रामलाल उसकी शादी के लिए चिंतित क्यों रहते थे?", "Ramlal Bholi ki shaadi ko lekar pareshan kyon the?"),
                            answer = lt("Ramlal worried because Bholi had neither good looks (due to smallpox pockmarks) nor intelligence (a childhood fall damaged part of her brain) and she stammered, making it hard to find a match.", "रामलाल चिंतित थे क्योंकि चेचक के दागों से भोली सुंदर नहीं दिखती थी, बचपन में गिरने से वह कमज़ोर व हकलाती थी—इसलिए कोई उससे शादी क्यों करेगा!", "Chechak ke daag aur haklane ke karan Ramlal ko darr tha ki Bholi se koi shaadi nahi karega."),
                            kidExplain = lt("Bholi had scars and stammered, so her dad feared nobody would marry her—until education made her shine!", "दागों व हकलाने के कारण पिता को विवाह की चिंता थी—पर पढ़ाई ने भोली को सबसे काबिल बना दिया!", "Daag aur haklane ki wajah se Papa chinta karte the—par padhai ne sab badal diya!")
                        )
                    )
                )
            )
        ),
        PyqPaper(
            id = "pyq_2021_hin", year = 2021, subjectId = SubjectId.HINDI,
            boardLabel = "RBSE Board Paper 2021", totalMarks = 80, duration = "3 Hrs 15 Min",
            sections = listOf(
                PyqSection(
                    lt("हिन्दी गद्य, पद्य एवं व्याकरण", "हिन्दी गद्य, पद्य एवं व्याकरण", "Hindi Books & Vyakaran"),
                    listOf(
                        PassbookQuestion(
                            id = "pyq21_h1", type = QuestionType.SHORT, marks = 3, sourceTag = "RBSE 2021 Q8",
                            question = lt("सेनानी न होते हुए भी चश्मेवाले को लोग 'कैप्टन' क्यों कहते थे?", "सेनानी न होते हुए भी चश्मेवाले को लोग 'कैप्टन' क्यों कहते थे?", "Fauji na hote hue bhi log Chashmewale ko 'Captain' kyon kehte the?"),
                            answer = lt("वह नेताजी सुभाषचंद्र बोस की बिना चश्मे की मूर्ति को देखकर आहत होता था और अपनी छोटी दुकान से रोज़ उस पर नया चश्मा लगाता था। उसकी इसी असीम देशभक्ति व सम्मान भावना के कारण लोग उसे 'कैप्टन' कहते थे।", "वह नेताजी सुभाषचंद्र बोस की बिना चश्मे की मूर्ति देखकर उस पर असली चश्मा लगाता था। उसकी इसी सच्ची देशभक्ति के कारण लोग उसे 'कैप्टन' कहते थे।", "Wo Netaji ki murti ko bina chashme ke dekh nahi sakta tha aur hamesha asli chashma lagata tha—isi deshbhakti ke liye log use Captain kehte the."),
                            kidExplain = lt("True patriotism makes an ordinary street seller feel like an Army Captain!", "सच्ची देशभक्ति एक गरीब फेरीवाले को भी लोगों की नज़र में 'कैप्टन' बना देती है!", "Sacchi deshbhakti ek chhote dukandaar ko bhi Captain bana deti hai!")
                        )
                    )
                )
            )
        ),
        PyqPaper(
            id = "pyq_2020_urd", year = 2020, subjectId = SubjectId.URDU,
            boardLabel = "RBSE Board Paper 2020", totalMarks = 80, duration = "3 Hrs 15 Min",
            sections = listOf(
                PyqSection(
                    lt("اردو نثر، نظم اور قواعد", "उर्दू गद्य, नज़्म व क़वाइद", "Urdu Board Questions"),
                    listOf(
                        PassbookQuestion(
                            id = "pyq20_u1", type = QuestionType.SHORT, marks = 3, sourceTag = "RBSE 2020 Q9",
                            question = lt("اسپین/بھارت یا حمد و نعت: 'اپنی مدد آپ' مضمون کا خلاصہ اپنے الفاظ میں لکھیے۔", "'अपनी मदद आप' निबंध का सारांश अपने शब्दों में लिखिए।", "'Apni Madad Aap' essay ka summary apne shabdon me likho."),
                            answer = lt("سر سید احمد خاں فرماتے ہیں کہ قوموں اور انسانوں کی ترقی کا راز خود اعتمادی اور محنت میں ہے۔ دوسروں کے سہارے رہنے والی قومیں پستی میں چلی جاتی ہیں؛ اللہ بھی ان کی مدد کرتا ہے جو اپنی مدد خود کرتے ہیں۔", "सर सैयद अहमद ख़ाँ समझाते हैं कि मनुष्य और समाज की उन्नति आत्मनिर्भरता व परिश्रम से होती है। ईश्वर भी उन्हीं की सहायता करता है जो स्वयं प्रयास करते हैं।", "Sir Syed samjhate hain ki insaan aur desh ki tarakki khud ki mehnat aur self-confidence se hoti hai; Khuda bhi unhi ki madad karta hai jo khud koshish karte hain."),
                            kidExplain = lt("Roll up your sleeves and work hard—help arrives when you start trying!", "खुद कोशिश शुरू करो—मेहनत करने वालों की मदद ईश्वर भी करते हैं!", "Khud mehnat shuru karo—Khuda bhi himmat walon ka saath deta hai!")
                        )
                    )
                )
            )
        ),
        PyqPaper(
            id = "pyq_2019_skt", year = 2019, subjectId = SubjectId.SANSKRIT,
            boardLabel = "RBSE Board Paper 2019", totalMarks = 80, duration = "3 Hrs 15 Min",
            sections = listOf(
                PyqSection(
                    lt("शेमुषी एवं संस्कृत व्याकरणम्", "शेमुषी एवं संस्कृत व्याकरण", "Sanskrit Board Questions"),
                    listOf(
                        PassbookQuestion(
                            id = "pyq19_skt1", type = QuestionType.SHORT, marks = 3, sourceTag = "RBSE 2019 Q10",
                            question = lt("लोके महतो भयात् कः मुच्यते? ('बुद्धिर्बलवती सदा' पाठानुसारम्)", "संसार में बड़े भय से कौन मुक्त हो जाता है? ('बुद्धिर्बलवती सदा' के अनुसार)", "Is duniya me bade darr se kaun bach jata hai?"),
                            answer = lt("लोके महतो भयात् 'बुद्धिमान्' (बुद्धिमती) जनः मुच्यते, यतः बुद्धिः सर्वकार्येषु बलवती भवति।", "संसार में बड़े से बड़े भय से 'बुद्धिमान' व्यक्ति मुक्त हो जाता है, क्योंकि बुद्धि हर कार्य में सबसे बलवान होती है।", "Bade se bade darr se 'Buddhimaan' (samajhdar) insaan bach jata hai kyunki buddhi sabse taqatwar hai."),
                            kidExplain = lt("Smart thinking rescues you from even the scariest tiger!", "चतुर बुद्धि बड़े से बड़े बाघ जैसे डर से भी बचा लेती है!", "Tez dimag bade se bade darr se bacha leta hai!")
                        )
                    )
                )
            )
        ),
        PyqPaper(
            id = "pyq_2018_math", year = 2018, subjectId = SubjectId.MATHS,
            boardLabel = "RBSE Board Paper 2018", totalMarks = 80, duration = "3 Hrs 15 Min",
            sections = listOf(
                PyqSection(
                    lt("Coordinate Geometry & Trigonometry", "निर्देशांक व त्रिकोणमिति", "Maths 2018 Paper"),
                    listOf(
                        PassbookQuestion(
                            id = "pyq18_m1", type = QuestionType.NUMERICAL, marks = 2, sourceTag = "RBSE 2018 Q13",
                            question = lt("Find the midpoint of line joining A(2, 3) and B(4, 7).", "बिंदुओं A(2, 3) और B(4, 7) को मिलाने वाले रेखाखंड का मध्य-बिंदु ज्ञात कीजिए।", "Points A(2, 3) aur B(4, 7) ka midpoint nikalo."),
                            answer = lt("(3, 5)", "(3, 5)", "(3, 5)"),
                            kidExplain = lt("Average of x's (2+4)/2 = 3, and average of y's (3+7)/2 = 5!", "x का औसत (2+4)/2 = 3 और y का औसत (3+7)/2 = 5!", "x ka half (2+4)/2 = 3, aur y ka half (3+7)/2 = 5!"),
                            mathSteps = listOf(
                                MathStep(1, "Midpoint = ( (x₁ + x₂)/2 , (y₁ + y₂)/2 )", lt("Midpoint Formula", "मध्य-बिंदु सूत्र", "Midpoint Formula"),
                                    lt("The middle point of two points is simply the average of their x and y coordinates.", "दो बिंदुओं के बीच का बिंदु उनके x व y निर्देशांकों का औसत होता है।", "Do points ka beech ka point unke x aur y ka average hota hai.")),
                                MathStep(2, "x = (2 + 4)/2 = 6/2 = 3", lt("Finding x-coordinate", "x निर्देशांक निकालना", "x calculate karna"),
                                    lt("Add x₁=2 and x₂=4 to get 6, then divide by 2 = 3.", "2 और 4 जोड़कर 6 आया, 2 से भाग देने पर 3 मिला।", "2 + 4 = 6, aur 6 / 2 = 3 aaya.")),
                                MathStep(3, "y = (3 + 7)/2 = 10/2 = 5  ⇒  Point = (3, 5)", lt("Finding y-coordinate", "y निर्देशांक निकालना", "y calculate karna"),
                                    lt("Add y₁=3 and y₂=7 to get 10, divide by 2 = 5. So midpoint is (3, 5).", "3 + 7 = 10, 2 से भाग देने पर 5 आया। अतः मध्य-बिंदु (3, 5) है।", "3 + 7 = 10, aur 10 / 2 = 5 aaya. Answer (3, 5)!"))
                            )
                        )
                    )
                )
            )
        ),
        PyqPaper(
            id = "pyq_2017_sci", year = 2017, subjectId = SubjectId.SCIENCE,
            boardLabel = "RBSE Board Paper 2017", totalMarks = 80, duration = "3 Hrs 15 Min",
            sections = listOf(
                PyqSection(
                    lt("Electricity & Light", "विद्युत व प्रकाश", "Science 2017 Paper"),
                    listOf(
                        PassbookQuestion(
                            id = "pyq17_s1", type = QuestionType.SHORT, marks = 2, sourceTag = "RBSE 2017 Q16",
                            question = lt("State Ohm's Law and draw its V–I graph nature.", "ओम का नियम लिखिए तथा V–I ग्राफ की प्रकृति बताइए।", "Ohm's Law kya hai aur V–I graph kaisa banta hai?"),
                            answer = lt("At constant temperature, electric current (I) flowing through a metallic conductor is directly proportional to potential difference (V) across its ends: V ∝ I ⇒ V = IR (R = Resistance in Ohms Ω). The V–I graph is a straight line passing through the origin (0,0).", "नियत ताप पर किसी चालक से बहने वाली विद्युत धारा (I) उसके सिरों के बीच विभवांतर (V) के समानुपाती होती है: V = IR। इसका V–I ग्राफ मूल बिंदु (0,0) से जाने वाली सीधी रेखा होता है।", "Constant temperature par Voltage (V) Current (I) ke direct proportional hota hai: V = IR. Iska graph (0,0) se guzarti seedhi line hota hai."),
                            kidExplain = lt("Double the battery push (V), double the electricity flow (I) — a neat straight climbing line!", "जितना ज़्यादा बैटरी का धक्का (V), उतनी तेज़ बिजली बहेगी (I) — बिल्कुल सीधी चढ़ती लाइन!", "Jitna zyada Voltage badhaoge, utna hi Current badhega—seedhi line graph!")
                        )
                    )
                )
            )
        ),
        PyqPaper(
            id = "pyq_2016_sst", year = 2016, subjectId = SubjectId.SOCIAL_SCIENCE,
            boardLabel = "RBSE Board Paper 2016", totalMarks = 80, duration = "3 Hrs 15 Min",
            sections = listOf(
                PyqSection(
                    lt("History & Civics Classic Questions", "इतिहास व नागरिक शास्त्र", "SST 2016 Paper"),
                    listOf(
                        PassbookQuestion(
                            id = "pyq16_sst1", type = QuestionType.LONG, marks = 4, sourceTag = "RBSE 2016 Q21",
                            question = lt("Why did Mahatma Gandhi launch the Dandi Salt March (1930)? Explain its significance.", "महात्मा गाँधी ने दांडी नमक यात्रा (1930) क्यों प्रारंभ की? इसका महत्व समझाइए।", "Gandhiji ne 1930 me Dandi Salt March kyon kiya aur uska kya asar hua?"),
                            answer = lt("Salt was consumed by rich and poor alike, yet the British held a monopoly and taxed it heavily. On 12 March 1930, Gandhiji walked 240 miles from Sabarmati Ashram to Dandi with 78 trusted volunteers and broke the salt law on 6 April by boiling seawater. It united all Indians and launched the nationwide Civil Disobedience Movement.", "नमक अमीर-गरीब सबका भोजन था, पर अंग्रेजों ने उस पर कर व एकाधिकार लगा रखा था। 12 मार्च 1930 को गाँधीजी ने 78 साथियों के साथ साबरमती से दांडी तक 240 मील पैदल चलकर 6 अप्रैल को समुद्र जल से नमक बनाकर कानून तोड़ा। इससे देश भर में सविनय अवज्ञा आंदोलन शुरू हुआ।", "Namak ameer-garib sab khate the par British uspar tax lete the. 12 March 1930 ko Gandhiji 78 logon ke saath 240 mile chalkar Dandi pahunche aur 6 April ko namak banakar Civil Disobedience shuru kiya."),
                            kidExplain = lt("Everyone needs salt in dal! Walking 240 miles to make free sea salt united the whole nation peacefully!", "दाल में नमक तो हर कोई खाता है! 240 मील चलकर मुफ्त नमक बनाने से पूरा भारत एक हो गया!", "Namak har ghar me use hota hai—240 mile paidal chalkar namak banaya aur poora desh jud gaya!")
                        )
                    )
                )
            )
        )
    )
}
