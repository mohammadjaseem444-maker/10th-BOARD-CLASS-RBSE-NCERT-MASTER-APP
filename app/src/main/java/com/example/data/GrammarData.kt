package com.example.data

import com.example.model.*

object GrammarData {
    val allTopics: List<GrammarTopic> = listOf(
        // ENGLISH GRAMMAR
        GrammarTopic(
            id = "gram_eng_tenses",
            subjectId = SubjectId.ENGLISH,
            title = lt("1. Tenses (Present, Past, Future)", "1. काल (Tenses — Present, Past, Future)", "1. Tenses (Time Rules)"),
            ruleSummary = lt(
                "RBSE Class 10 tests Correct Form of the Verb (4 marks). Identify signal words: 'always/daily/universal truth' → Simple Present (V1+s/es); 'now/at this moment' → Present Continuous; 'yesterday/ago/last year' → Simple Past (V2); 'since/for' → Perfect Continuous; 'Before + V2' → had + V3.",
                "आरबीएसई बोर्ड में Correct Form of Verb के प्रश्न आते हैं। पहचान शब्द: daily/always = V1(+s/es); now = is/am/are + V-ing; yesterday/ago = V2; since/for = has/have been + V-ing; before = had + V3।",
                "RBSE me Verb bharne ke 4 marks aate hain! Keywords pakdo: daily/always = V1(+s/es); yesterday/last = V2; now = is/am/are+ing; since/for = has/have been+ing; before = had+V3."
            ),
            kidAnalogy = lt(
                "Tenses are a Time-Machine! Yesterday = Past (V2), Today = Present (V1), Tomorrow = Future (will + V1)!",
                "टेन्स एक टाइम मशीन है! बीता कल = Past (V2), आज = Present (V1), आने वाला कल = Future (will + V1)!",
                "Tense ek Time Machine hai! Kal tha = Past (V2), Aaj hai = Present (V1), Kal hoga = Future (will + V1)!"
            ),
            rules = listOf(
                NotePoint(lt("Signal Words Cheat-Sheet", "पहचान शब्दों का चार्ट", "Keyword Chart"),
                    lt("• always, daily, every day, usually → V1 / V1+s/es\n• yesterday, last night, ago, in 2010 → V2\n• already, just, yet → has/have + V3\n• since / for + time → has/have been + V-ing\n• Two past actions: Earlier one = had + V3, Later = V2",
                       "• daily/always → V1 (एकवचन में s/es)\n• yesterday/ago → V2\n• already/just → has/have + V3\n• since/for → has/have been + V-ing\n• पहले पूरा कार्य → had + V3, बाद वाला → V2",
                       "always/daily = V1(+s/es) | yesterday = V2 | just/already = has/have+V3 | before = had+V3"),
                    "The patient had died before the doctor came.")
            ),
            examples = listOf(
                GrammarExample("Water ______ (boil) at 100°C.", "boils",
                    lt("Universal scientific truth always takes Simple Present (singular 'water' → boils).", "सार्वभौमिक वैज्ञानिक सत्य सदैव Simple Present में रहता है।", "Scientific truth hamesha Simple Present hota hai → boils.")),
                GrammarExample("The train ______ (leave) before I reached the station.", "had left",
                    lt("Two past actions joined by 'before': earlier action takes Past Perfect (had + V3).", "भूतकाल की दो घटनाओं में जो पहले घटी हो उसमें had + V3 लगता है।", "Do past kaam me jo pehle hua usme had + V3 lagta hai.")),
                GrammarExample("She ______ (study) in this school since 2022.", "has been studying",
                    lt("'since 2022' indicates continuing action from past to present → Present Perfect Continuous.", "'since 2022' से पता चलता है कि काम तब से अब तक जारी है।", "'since 2022' dekh kar has been studying lagayein."))
            )
        ),
        GrammarTopic(
            id = "gram_eng_voice",
            subjectId = SubjectId.ENGLISH,
            title = lt("2. Active & Passive Voice", "2. वाच्य (Active & Passive Voice)", "2. Active & Passive Voice"),
            ruleSummary = lt(
                "Object becomes Subject, 'by + Subject' goes to end, and verb ALWAYS becomes Helping Verb + V3! Tense changes: V1 → is/am/are + V3; V2 → was/were + V3; has/have → has/have been + V3; Modal → Modal + be + V3; Imperative → Let + Obj + be + V3.",
                "कर्म (Object) को कर्ता (Subject) बनाएँ, मुख्य क्रिया को सदैव V3 में बदलें और अंत में 'by + कर्ता' लगाएँ। V1 → is/am/are + V3; V2 → was/were + V3; Modal → Modal + be + V3।",
                "Object ko aage lao, hamesha V3 lagao, aur 'by' lagao! V1 → is/am/are+V3; V2 → was/were+V3; can/must → can/must be + V3."
            ),
            kidAnalogy = lt(
                "Active: 'Ram ate a mango.' Passive: 'A mango was eaten by Ram!' Same story, just flip the front seat to the mango!",
                "Active: 'राम ने आम खाया।' Passive: 'आम राम के द्वारा खाया गया!' बात वही है, बस आम को आगे की सीट पर बैठा दो!",
                "Bas peeche wale Object ko front seat par bitha do aur V3 laga do!"
            ),
            rules = listOf(
                NotePoint(lt("Pronoun & Helping Verb Flip", "सर्वनाम व सहायक क्रिया बदलाव", "Quick Flip Rules"),
                    lt("I→me, we→us, he→him, she→her, they→them. Continuous (-ing) adds 'being + V3'.", "I→me, he→him, she→her, they→them। Continuous में 'being + V3' जोड़ते हैं।", "I→me, he→him, they→them. '-ing' wale me 'being + V3' lagao."),
                    "Always V3 in Passive!")
            ),
            examples = listOf(
                GrammarExample("He writes a letter.", "A letter is written by him.",
                    lt("Simple Present 'writes' → 'is written'; Subject 'He' → 'by him'.", "Present Simple 'writes' को 'is written' और 'He' को 'by him' किया।", "writes → is written, He → by him.")),
                GrammarExample("Open the door.", "Let the door be opened.",
                    lt("Imperative order starts with 'Let + Object + be + V3'.", "आदेशात्मक वाक्य 'Let + Object + be + V3' से बनता है।", "Order wale sentence me 'Let + Object + be + V3' lagao."))
            )
        ),
        GrammarTopic(
            id = "gram_eng_narration",
            subjectId = SubjectId.ENGLISH,
            title = lt("3. Direct & Indirect Speech (Narration)", "3. प्रत्यक्ष व अप्रत्यक्ष कथन (Narration)", "3. Direct & Indirect Speech"),
            ruleSummary = lt(
                "Reporting verb in Past ('said to' → 'told' / 'asked'): remove quotes, apply 'SON/123' pronoun rule, backshift tense (is→was, V1→V2, V2→had+V3, will→would, can→could), and change time words (now→then, today→that day, tomorrow→the next day).",
                "'said to' को 'told' (साधारण) या 'asked' (प्रश्न) में बदलें। SON/123 से सर्वनाम बदलें और टेंस एक कदम पीछे करें (is→was, V1→V2, will→would)।",
                "'said to' ko 'told' ya 'asked' karo, inverted comma hatao, aur tense ek step peeche karo (is→was, V1→V2, will→would)."
            ),
            kidAnalogy = lt(
                "Reporting speech is telling Mom what your friend told you yesterday—so 'I am happy today' becomes 'He said he was happy that day'!",
                "दोस्त की बात मम्मी को बताना! दोस्त बोला 'मैं आज खुश हूँ' → तुम मम्मी से कहोगे 'उसने कहा कि वह उस दिन खुश था'!",
                "Dost ki baat kisi aur ko batana! 'Main aaj khush hoon' → 'Usne kaha ki wo us din khush tha'!"
            ),
            rules = listOf(
                NotePoint(lt("Connectors & Interrogatives", "योजक व प्रश्नवाचक नियम", "Connectors"),
                    lt("• Statement: that | Yes/No Question: if / whether | Wh-Question: Same Wh-word (no 'that'!) | Order/Request: to + V1",
                       "• साधारण वाक्य: that | प्रश्न (Yes/No): if/whether | Wh-प्रश्न: वही Wh-शब्द | आदेश/विनती: to + V1",
                       "Statement = that | Yes/No Q = if | Wh-Q = same Wh word | Order = to + V1"),
                    "Always change question order into Subject + Verb!")
            ),
            examples = listOf(
                GrammarExample("Ram said to me, \"I am reading a book now.\"", "Ram told me that he was reading a book then.",
                    lt("'said to'→told, 'I' (1st person→Ram)→he, 'am'→was, 'now'→then.", "'said to'→told, 'I'→he, 'am'→was, 'now'→then में बदला।", "said to → told, I → he, am → was, now → then.")),
                GrammarExample("The teacher said to Hari, \"Where do you live?\"", "The teacher asked Hari where he lived.",
                    lt("Asked + wh-word 'where' + Subject 'he' + Past 'lived' (drop 'do').", "asked + where + कर्ता 'he' + lived (प्रश्न से साधारण वाक्य बना)।", "asked Hari where he lived (question ko simple banaya)."))
            )
        ),
        GrammarTopic(
            id = "gram_eng_modals_clauses",
            subjectId = SubjectId.ENGLISH,
            title = lt("4. Modals, Relative Pronouns & Conjunctions", "4. मॉडल्स, रिलेटिव प्रोनाउन व संयोजक", "4. Modals, Clauses & Conjunctions"),
            ruleSummary = lt(
                "Modals: can (ability), may (permission/possibility), must (strong obligation), should (advice), would (polite request). Relative Pronouns: who (person subject), whom (person object), whose (possession), which (things/animals), where (place). Conjunctions: not only...but also, either...or, neither...nor, too...to / so...that.",
                "मॉडल्स: can (क्षमता), may (अनुमति/संभावना), must (अनिवार्यता), should (सलाह)। रिलेटिव प्रोनाउन: who (व्यक्ति), which (वस्तु), whose (संबंध), where (स्थान)।",
                "Modals: can (taqat), may (permission), must (pakka zaroori), should (salah). Relative: who (insaan), which (cheez), where (jagah)."
            ),
            kidAnalogy = lt(
                "Modals show Mood! 'Can' = I have superpower! 'May' = Please teacher? 'Must' = Traffic helmet rule! 'Should' = Eat healthy veggies!",
                "मॉडल्स मूड बताते हैं! Can = मैं कर सकता हूँ; May = क्या मैं अंदर आऊँ?; Must = हेलमेट पहनना ही होगा; Should = सलाह!",
                "Can = Kar sakta hoon | May = Permission | Must = Zaroori rule | Should = Salah!"
            ),
            rules = listOf(
                NotePoint(lt("Who vs Whom vs Whose", "Who, Whom, Whose का ट्रिक", "Relative Pronoun Trick"),
                    lt("Blank followed by Verb → WHO. Blank followed by Noun + Verb → WHOSE. Blank followed by Pronoun/Person → WHOM.",
                       "खाली स्थान के तुरंत बाद Verb हो → WHO; कोई वस्तु/रिश्ता (Noun) हो → WHOSE; I/he/she हो → WHOM।",
                       "Blank ke baad Verb → WHO | Noun → WHOSE | I/we/he → WHOM."),
                    "Too...to ↔ So...that...cannot")
            ),
            examples = listOf(
                GrammarExample("The boy ______ won the prize is my brother.", "who",
                    lt("Person ('The boy') followed directly by verb ('won') → 'who'.", "'The boy' व्यक्ति है और आगे क्रिया 'won' है, अतः 'who' लगेगा।", "Person + verb 'won' → who.")),
                GrammarExample("Run fast, otherwise you will miss the bus. (Use 'unless')", "Unless you run fast, you will miss the bus.",
                    lt("'Unless' already means 'If not', so never put 'not' inside the unless clause!", "'Unless' में 'नहीं' पहले से शामिल है, इसलिए उसमें 'not' न लगाएँ।", "Unless ka matlab 'agar nahi' hota hai, isliye usme 'not' mat lagao."))
            )
        ),
        GrammarTopic(
            id = "gram_eng_writing",
            subjectId = SubjectId.ENGLISH,
            title = lt("5. Formal Letter, Email & Story Writing (RBSE Format)", "5. पत्र, ईमेल व कहानी लेखन (बोर्ड प्रारूप)", "5. Letter, Email & Story Format"),
            ruleSummary = lt(
                "RBSE Board awards 5 marks for Letter/Email and 4 marks for Story/Paragraph. Email needs a neat box with To, Cc, Bcc, Subject, Salutation, Body, and Sign-off. Formal Letters follow: Sender Address → Date → Receiver → Subject → Sir/Madam → Body → Yours faithfully.",
                "आरबीएसई में पत्र/ईमेल 5 अंक और कहानी/अनुच्छेद 4 अंक के आते हैं। ईमेल में बॉक्स बनाकर To, Subject, Sir/Madam और मुख्य संदेश साफ लिखें।",
                "RBSE me Email/Letter (5 marks) aur Story (4 marks) aate hain! Email hamesha neat box me To, Cc, Bcc, Subject ke saath likhein."
            ),
            kidAnalogy = lt(
                "An Email box is just an envelope drawn on paper: Who gets it (To), What it's about (Subject), and your polite message inside!",
                "ईमेल बॉक्स कागज़ पर बने लिफाफे जैसा है: ऊपर पता (To), विषय (Subject), और अंदर साफ संदेश!",
                "Email box ek envelope jaisa hai: To (kisko), Subject (kis baare me), aur andar message!"
            ),
            rules = listOf(
                NotePoint(lt("Email Box Layout", "ईमेल प्रारूप", "Email Box Layout"),
                    lt("To: principal@school.edu.in\nCc / Bcc: (leave blank)\nSubject: Request for Extra Maths Classes\nSir/Madam, ... Yours obediently, Name",
                       "To: principal@school.edu.in\nSubject: अतिरिक्त गणित कक्षा हेतु\nSir/Madam, ... Yours obediently, नाम",
                       "Box me: To | Cc | Bcc | Subject | Salutation | Body | Yours obediently"),
                    "Story always ends with a Moral!")
            ),
            examples = listOf(
                GrammarExample("Story Outline: A hungry fox... sees grapes... jumps... fails... 'Grapes are sour!'", "Title: The Fox and the Grapes | Moral: It is easy to despise what you cannot get.",
                    lt("Write stories in Simple Past Tense (V2), add a crisp Title at top and Moral at bottom.", "कहानी हमेशा भूतकाल (Past Tense) में लिखें, ऊपर शीर्षक और अंत में शिक्षा (Moral) लिखें।", "Story hamesha Past Tense me likho, upar Title aur neeche Moral zaroor likho."))
            )
        ),

        // HINDI GRAMMAR
        GrammarTopic(
            id = "gram_hin_sandhi_samas",
            subjectId = SubjectId.HINDI,
            title = lt("1. Sandhi & Samas (संधि और समास)", "1. संधि और समास (हिन्दी व्याकरण)", "1. Hindi Sandhi & Samas"),
            ruleSummary = lt(
                "संधि = दो वर्णों का मेल (स्वर: दीर्घ, गुण, वृद्धि, यण, अयादि; व्यंजन; विसर्ग)। समास = दो शब्दों का मेल (6 भेद: अव्ययीभाव, तत्पुरुष, कर्मधारय, द्विगु, द्वंद्व, बहुव्रीहि)।",
                "संधि में दो निकटवर्ती वर्ण जुड़ते हैं (जैसे विद्या + आलय = विद्यालय)। समास में विभक्ति चिह्न हटकर दो या अधिक शब्द एक छोटा पद बनते हैं (जैसे राजा का पुत्र = राजपुत्र)।",
                "Sandhi = 2 letters (varn) ka milna (Vidya+Alaya). Samas = 2 words ka milna (6 types: Avyayibhav, Tatpurush, Karmadharaya, Dvigu, Dvandva, Bahuvrihi)."
            ),
            kidAnalogy = lt(
                "संधि = दो ट्रेन के डिब्बों का जोड़ (अक्षर जुड़ते हैं)! समास = शब्दों का शॉर्टकट (जैसे 'दही में डूबा बड़ा' को छोटा करके 'दहीबड़ा' बोलना)!",
                "संधि = दो अक्षरों की दोस्ती! समास = बड़े वाक्य को छोटा प्यारा शब्द बनाना (जैसे 'रसोई के लिए घर' = 'रसोईघर')!",
                "Sandhi = 2 aksharon ka jod! Samas = bade phrase ko chhota banana ('Rasoi ke liye ghar' = 'Rasoighar')!"
            ),
            rules = listOf(
                NotePoint(lt("6 Samas Quick Trick", "6 समास पहचानने की आसान ट्रिक", "6 Samas Trick"),
                    lt("• अव्ययीभाव: पहला पद अव्यय/उपसर्ग (यथाशक्ति, आजीवन)\n• तत्पुरुष: बीच में कारक चिह्न छिपे (राजपुत्र = राजा का पुत्र)\n• कर्मधारय: विशेषण-विशेष्य (नीलकमल = नीला है जो कमल)\n• द्विगु: पहला पद संख्या (चौराहा = 4 राहों का समूह)\n• द्वंद्व: बीच में 'और' (माता-पिता)\n• बहुव्रीहि: तीसरा विशेष अर्थ (दशानन = रावण)",
                       "• अव्ययीभाव: पहला पद उपसर्ग (यथाशक्ति)\n• तत्पुरुष: कारक चिह्न (राजपुत्र)\n• कर्मधारय: विशेषता (नीलकमल)\n• द्विगु: संख्या (त्रिफला, चौराहा)\n• द्वंद्व: दोनों बराबर/और (माता-पिता)\n• बहुव्रीहि: तीसरा अर्थ (लंबोदर = गणेश)",
                       "Avyayibhav (upasarg) | Tatpurush (ka/ke/ki) | Karmadharaya (guna) | Dvigu (number) | Dvandva (aur) | Bahuvrihi (3rd meaning)"),
                    "सूर्य + उदय = सूर्योदय (गुण संधि)")
            ),
            examples = listOf(
                GrammarExample("महा + उत्सव = ? (संधि भेद बताओ)", "महोत्सव (गुण स्वर संधि)",
                    lt("आ + उ मिलकर 'ओ' बन गया, इसलिए यह गुण स्वर संधि है।", "आ + उ = ओ होने से गुण स्वर संधि है।", "Aa + U milkar 'O' bana → Gun Sandhi.")),
                GrammarExample("'चौराहा' और 'माता-पिता' में समास बताइए।", "चौराहा = द्विगु समास; माता-पिता = द्वंद्व समास",
                    lt("चौराहा में पहला शब्द संख्या (4) है अतः द्विगु; माता-पिता में 'और' है अतः द्वंद्व।", "प्रथम पद संख्या = द्विगु; योजक 'और' = द्वंद्व।", "4 (number) = Dvigu; Mata aur Pita = Dvandva."))
            )
        ),
        GrammarTopic(
            id = "gram_hin_upsarg_karak",
            subjectId = SubjectId.HINDI,
            title = lt("2. Upsarg-Pratyaya, Karak, Muhavare & Alankar", "2. उपसर्ग-प्रत्यय, कारक, मुहावरे व अलंकार", "2. Upsarg, Pratyaya, Karak & Alankar"),
            ruleSummary = lt(
                "उपसर्ग मूल शब्द के आगे लगते हैं (प्र + हार = प्रहार), प्रत्यय पीछे लगते हैं (सजा + आवट = सजावट)। कारक 8 हैं (कर्ता ने, कर्म को, करण से...)। अलंकार: अनुप्रास, यमक, श्लेष, उपमा, रूपक, उत्प्रेक्षा।",
                "उपसर्ग = शब्द के पहले जुड़ने वाले शब्दांश। प्रत्यय = शब्द के अंत में जुड़ने वाले शब्दांश। मुहावरा वाक्य में लक्ष्यार्थ देता है (जैसे 'नौ दो ग्यारह होना' = भाग जाना)।",
                "Upsarg = Word ke aage lagta hai; Pratyaya = Peeche! 8 Karak yaad rakhein. Alankar = Kavita ki sajawat (Anupras, Upma, Rupak)."
            ),
            kidAnalogy = lt(
                "उपसर्ग = ट्रेन का इंजन (आगे जुड़ता है); प्रत्यय = ट्रेन का गार्ड डिब्बा (पीछे जुड़ता है)!",
                "उपसर्ग आगे जुड़ने वाला इंजन है (अ + सत्य = असत्य) और प्रत्यय पीछे जुड़ने वाला डिब्बा (पढ़ + आई = पढ़ाई)!",
                "Upsarg = Engine (aage lagta hai); Pratyaya = Guard dabba (peeche lagta hai)!"
            ),
            rules = listOf(
                NotePoint(lt("8 Karak & Key Alankar", "8 कारक व प्रमुख अलंकार", "Karak & Alankar"),
                    lt("कर्ता ने, कर्म को, करण से (साधन), संप्रदान के लिए, अपादान से (अलग होना), संबंध का/के/की, अधिकरण में/पर, संबोधन हे/अरे। अलंकार: समान वर्ण बार-बार = अनुप्रास; सा/सी/सम = उपमा; मानो/मनहुँ = उत्प्रेक्षा।",
                       "कर्ता ने, कर्म को, करण से, संप्रदान के लिए, अपादान से (अलग होने में), संबंध का-के-की, अधिकरण में-पर, संबोधन हे! अलंकार: सा-सी = उपमा, मानो-जनु = उत्प्रेक्षा।",
                       "Karta ne, Karm ko, Karan se, Apadan se (alag hona), Adhikaran me/par | Sa/si = Upma, Mano/jano = Utpreksha."),
                    "पेड़ से पत्ता गिरा = अपादान कारक")
            ),
            examples = listOf(
                GrammarExample("'लड़ाकू' और 'अधिकार' में क्रमशः प्रत्यय व उपसर्ग अलग कीजिए।", "लड़ाकू = लड़ + आकू (प्रत्यय); अधिकार = अधि + कार (उपसर्ग)",
                    lt("पीछे जुड़ने वाला 'आकू' प्रत्यय है और आगे जुड़ने वाला 'अधि' उपसर्ग।", "आगे 'अधि' उपसर्ग और पीछे 'आकू' प्रत्यय लगा है।", "Peeche 'aaku' pratyaya aur aage 'adhi' upsarg hai.")),
                GrammarExample("'ईद का चाँद होना' मुहावरे का अर्थ व वाक्य प्रयोग लिखिए।", "अर्थ: बहुत दिनों बाद दिखाई देना। वाक्य: नौकरी लगने के बाद तो तुम ईद का चाँद हो गए हो।",
                    lt("सीधा अर्थ नहीं बल्कि विशेष लाक्षणिक अर्थ (कम दिखना) लिखते हैं।", "मुहावरे का विशेष अर्थ लिखकर सार्थक वाक्य बनाएँ।", "Special meaning likh kar ek simple sentence bana dein."))
            )
        ),
        GrammarTopic(
            id = "gram_hin_patra",
            subjectId = SubjectId.HINDI,
            title = lt("3. Hindi Patra & Nibandh Lekhan", "3. हिन्दी पत्र व निबंध लेखन (RBSE पैटर्न)", "3. Hindi Patra & Nibandh"),
            ruleSummary = lt(
                "औपचारिक पत्र (प्रधानाचार्य / संपादक / अधिकारी को): सेवा में, पद व पता, विषय, महोदय, मुख्य कारण, भवदीय/आज्ञाकारी। निबंध के 4 चरण: प्रस्तावना, विषय-विस्तार (कारण/प्रभाव/उपाय), उपसंहार।",
                "आरबीएसई बोर्ड में पत्र (4 अंक) और निबंध (4-5 अंक) आते हैं। विषय स्पष्ट लिखें और निबंध में संकेत बिंदुओं (प्रस्तावना से उपसंहार तक) का पालन करें।",
                "RBSE Board me Patra aur Nibandh zaroor aate hain! Nibandh me Prastavana, Points aur Upsanhar likhne se poore marks milte hain."
            ),
            kidAnalogy = lt(
                "निबंध एक बर्गर जैसा है: ऊपर बन (प्रस्तावना), बीच में स्वादिष्ट टिक्की (मुख्य बिंदु), और नीचे बन (उपसंहार)!",
                "निबंध सैंडविच जैसा है: शुरुआत में परिचय (प्रस्तावना), बीच में सारी बातें, और अंत में निचोड़ (उपसंहार)!",
                "Nibandh ek sandwich jaisa hai: Start (Prastavana), Middle (Details), End (Upsanhar)!"
            ),
            rules = listOf(
                NotePoint(lt("Formal Letter Format", "औपचारिक पत्र प्रारूप", "Patra Format"),
                    lt("सेवा में,\nश्रीमान प्रधानाचार्य महोदय,\nराजकीय उच्च माध्यमिक विद्यालय, जयपुर\nविषय: शुल्क मुक्ति / अवकाश हेतु प्रार्थना-पत्र।\nमहोदय, ... आपका आज्ञाकारी शिष्य",
                       "सेवा में, पद व पता → विषय → महोदय → निवेदन → सधन्यवाद → प्रार्थी/आज्ञाकारी।",
                       "Seva me → Vishay → Mahoday → Main baat → Sdhanyavaad → Prarthi."),
                    "विषय हमेशा 1 पंक्ति में स्पष्ट लिखें!")
            ),
            examples = listOf(
                GrammarExample("मुख्य बोर्ड निबंध विषय (RBSE)", "1) स्वच्छ भारत अभियान  2) पर्यावरण प्रदूषण व संरक्षण  3) विद्यार्थी जीवन में अनुशासन  4) मोबाइल व इंटरनेट: वरदान या अभिशाप",
                    lt("हर निबंध में कम से कम 4-5 उपशीर्षक बनाकर साफ लिखें।", "उपशीर्षक डालकर लिखने से पूरे अंक मिलते हैं।", "Sub-headings daal kar likhne se full marks milte hain."))
            )
        ),

        // URDU GRAMMAR (URDU QAWAID)
        GrammarTopic(
            id = "gram_urd_ism_fel_harf",
            subjectId = SubjectId.URDU,
            title = lt("1. کلمہ کی اقسام: اسم، فعل، حرف (Ism, Fel, Harf)", "1. उर्दू क़वाइद: इस्म, फ़ेअल, हर्फ़", "1. Urdu Qawaid: Ism, Fel, Harf"),
            ruleSummary = lt(
                "کلمہ (بامعنی لفظ) کی تین قسمیں ہیں: اسم (کسی شخص، جگہ یا چیز کا نام)، فعل (کام کا کرنا یا ہونا، اور اس کے 3 زمانے: ماضی، حال، مستقبل)، اور حرف (وہ لفظ جو اسم اور فعل کو آپس میں جوڑے جیسے: میں، پر، سے، کو)۔",
                "उर्दू व्याकरण में सार्थक शब्द (कलिमा) के 3 भेद हैं: इस्म (संज्ञा — नाम), फ़ेअल (क्रिया — काम व तीन काल: माज़ी/भूत, हाल/वर्तमान, मुस्तक़बिल/भविष्य), और हर्फ़ (संबंधबोधक: में, पर, से, को)।",
                "Urdu Qawaid ke 3 pillars: Ism (Noun/Naam), Fel (Verb/Kaam + 3 Zamaane: Maazi, Haal, Mustaqbil), aur Harf (Jodne wale shabd: me, par, se, ko)."
            ),
            kidAnalogy = lt(
                "اسم = نام (علی، کتاب)؛ فعل = کام (پڑھنا، دوڑنا)؛ حرف = گوند جو جملے کو جوڑتا ہے (میں، پر)!",
                "इस्म = नाम; फ़ेअल = काम; और हर्फ़ = गोंद जो शब्दों को जोड़कर वाक्य बनाता है (जैसे 'मेज़ पर किताब')!",
                "Ism = Naam | Fel = Kaam | Harf = Glue jo words ko jodta hai (par, me, se)!"
            ),
            rules = listOf(
                NotePoint(lt("تین زمانے (3 Tenses in Urdu)", "तीन काल (माज़ी, حال, مستقبل)", "3 Zamaane (Tenses)"),
                    lt("• ماضی (Past): اس نے خط لکھا۔\n• حال (Present): وہ خط لکھتا ہے۔\n• مستقبل (Future): وہ خط لکھے گا۔",
                       "• माज़ी (भूतकाल): लिखा / था\n• हाल (वर्तमान): लिखता है\n• मुस्तक़बिल (भविष्य): लिखेगा",
                       "Maazi = Past (likha) | Haal = Present (likhta hai) | Mustaqbil = Future (likhega)"),
                    "اسم + حرف + فعل = مکمل جملہ")
            ),
            examples = listOf(
                GrammarExample("جملہ 'احمد کتاب پڑھتا ہے' میں اسم، فعل اور حرف/ضرب الگ کریں۔", "احمد، کتاب = اسم | پڑھتا ہے = فعل (زمانۂ حال)",
                    lt("احمد اور کتاب نام ہیں اس لیے اسم ہیں؛ پڑھتا ہے کام ظاہر کرتا ہے اس لیے فعل حال ہے۔", "अहमद व किताब नाम (इस्म) हैं और 'पढ़ता है' वर्तमान काल की क्रिया (फ़ेअल-ए-हाल) है।", "Ahmad aur Kitaab = Ism; Padhta hai = Fel-e-Haal."))
            )
        ),
        GrammarTopic(
            id = "gram_urd_wahid_mutazad",
            subjectId = SubjectId.URDU,
            title = lt("2. واحد جمع، متضاد الفاظ اور مترادف (Singular-Plural, Opposites, Synonyms)", "2. वाहिद-जमा, मुतज़ाद (विलोम) और मुतरादिफ़ (पर्यायवाची)", "2. Wahid-Jama, Mutazad & Mutaradif"),
            ruleSummary = lt(
                "واحد (ایک) سے جمع (زیادہ): کتاب→کتب/کتابیں، قلم→اقلام، خبر→اخبار۔ متضاد (الٹے معنی): دن↔رات، نیکی↔بدی، روشنی↔اندھیرا۔ مترادف (ہم معنی): آفتاب=سورج، چاند=مہتاب۔",
                "वाहिद (एकवचन) से जमा (बहुवचन), मुतज़ाद (विलोम/उल्टे शब्द) और मुतरादिफ़ (समानार्थी शब्द) आरबीएसई उर्दू बोर्ड परीक्षा में नियमित पूछे जाते हैं।",
                "Board exam me zaroor aate hain: Wahid-Jama (Singular-Plural), Mutazad (Opposites) aur Mutaradif (Synonyms)."
            ),
            kidAnalogy = lt(
                "واحد = 1 ٹافی؛ جمع = بہت سی ٹافیاں! متضاد = گرم کا الٹا ٹھنڈا! مترادف = ایک ہی چیز کے دو پیارے نام (چاند اور مہتاب)!",
                "वाहिद = एक; जमा = अनेक; मुतज़ाद = उल्टा अर्थ; मुतरादिफ़ = एक ही चीज़ के दो नाम!",
                "Wahid = 1, Jama = Many | Mutazad = Opposite | Mutaradif = Same meaning!"
            ),
            rules = listOf(
                NotePoint(lt("Board High-Frequency List", "बोर्ड के प्रमुख शब्द", "Board Important List"),
                    lt("واحد/جمع: علم→علوم، شعر→اشعار، ملک→ممالک، حق→حقوق\nمتضاد: آغاز↔انجام، صبح↔شام، خوشی↔غم، دوست↔دشمن\nمترادف: گل=پھول، کوہ=پہاڑ، آب=پانی",
                       "इल्म→उलूम, शेअर→अशआर, मुल्क→ममालिक | आग़ाज़↔अंजाम, दोस्त↔दुश्मन | आब=पानी, कोह=पहाड़",
                       "Ilm→Uloom, Sher→Ashaar, Haq→Huqooq | Aaghaz↔Anjam | Aab=Paani, Koh=Pahad"),
                    "تذکیر و تانیث: مذکر (لڑکا، قلم) اور مؤنث (لڑکی، کتاب)")
            ),
            examples = listOf(
                GrammarExample("مندرجہ ذیل کے جمع اور متضاد لکھیے: (1) علم (2) آغاز", "جمع: علم → علوم | متضاد: آغاز ↔ انجام",
                    lt("علم کی جمع علوم ہے اور آغاز (شروع) کا متضاد انجام (اختتام) ہے۔", "इल्म का बहुवचन उलूम और आग़ाज़ (शुरुआत) का विलोम अंजाम (अंत) है।", "Ilm ka plural Uloom aur Aaghaz ka opposite Anjam hai."))
            )
        ),
        GrammarTopic(
            id = "gram_urd_muhawre_khat",
            subjectId = SubjectId.URDU,
            title = lt("3. محاورے، ضرب الامثال اور خط و درخواست (Idioms & Letters)", "3. मुहावरे, कहावतें और ख़त व दरख़्वास्त", "3. Urdu Muhavare & Khat/Darkhwast"),
            ruleSummary = lt(
                "محاورے (نا پر ختم ہونے والے خاص جملے): آنکھ کا تارا (بہت پیارا)، چار چاند لگانا (خوبصورتی بڑھانا)۔ درخواست برائے رخصت (پرنسپل کو): بخدمت جناب پرنسپل صاحب، عنوان، جناب عالی، التماس ہے، آپ کا فرمانبردار شاگرد۔",
                "उर्दू मुहावरे, कहावतें (ज़र्ब-उल-अमसाल) और प्रधानाचार्य को छुट्टी के लिए दरख़्वास्त (आवेदन पत्र) व दोस्त को ख़त लिखने का सही फ़ॉर्मेट।",
                "Muhavare (Aankh ka tara, Chaar chaand lagana) aur Principal ko Darkhwast (Application) likhne ka board format."
            ),
            kidAnalogy = lt(
                "محاورہ جملے کو مصالحہ لگا کر مزیدار بناتا ہے! اور درخواست ادب سے لکھی گئی چٹھی ہے!",
                "मुहावरा बात को चमकदार बनाता है, और दरख़्वास्त विनम्रता से लिखा गया आवेदन पत्र है!",
                "Muhavara baat ko stylish banata hai, aur Darkhwast tameez se likhi application hai!"
            ),
            rules = listOf(
                NotePoint(lt("درخواست کا فارمیٹ (Application Format)", "दरख़्वास्त का प्रारूप", "Darkhwast Format"),
                    lt("بخدمت جناب پرنسپل صاحب،\nگورنمنٹ سینئر سیکنڈری اسکول، جے پور\nعنوان: دو دن کی رخصت کے لیے درخواست\nجنابِ عالی! مؤدبانہ گزارش ہے کہ...\nآپ کا فرمانبردار شاگرد",
                       "बख़िदमत जनाब प्रिंसिपल साहब → उनवान (विषय) → जनाब-ए-आली → गुज़ारिश → आपका फ़रमाँबरदार शागिर्द।",
                       "Bakhidmat Janab Principal Sahab → Unwan → Janab-e-Aali → Guzarish → Farmanbardar Shagird"),
                    "آنکھوں کا تارا ہونا = بہت پیارا ہونا")
            ),
            examples = listOf(
                GrammarExample("محاورہ 'نو دو گیارہ ہونا' کا مطلب اور جملہ لکھیے۔", "مطلب: بھاگ جانا۔ جملہ: پولیس کو دیکھ کر چور نو دو گیارہ ہو گیا۔",
                    lt("محاورے کو جملے میں استعمال کرنے سے مفہوم صاف ہو جاتا ہے۔", "अर्थ लिखकर सरल वाक्य में प्रयोग करें।", "Matlab: Bhaag jaana. Police ko dekh kar chor nau do gyarah ho gaya."))
            )
        ),

        // SANSKRIT GRAMMAR
        GrammarTopic(
            id = "gram_skt_vyakaran",
            subjectId = SubjectId.SANSKRIT,
            title = lt("1. Sanskrit Sandhi, Samas, Pratyaya & Karak", "1. संस्कृत सन्धि, समास, प्रत्यय व कारक-विभक्ति", "1. Sanskrit Vyakaran (Sandhi, Samas, Pratyaya)"),
            ruleSummary = lt(
                "सन्धि (स्वर, व्यंजन-जश्त्व/अनुस्वार, विसर्ग-उत्व/रुत्व/सत्व), समास (अव्ययीभाव, तत्पुरुष, द्वन्द्व, बहुव्रीहि), प्रत्यय (कत्वा, तुमुन्, ल्यप्, शतृ, शानच्, क्त, क्तवतु, मतुप्, त्व/तल्, टाप्), उपपद विभक्ति (सह→तृतीया, नमः→चतुर्थी, परितः/अभितः→द्वितीया)।",
                "आरबीएसई कक्षा 10 संस्कृत व्याकरण: सन्धि (जश्त्व वागीशः=वाक्+ईशः, सत्व, उत्व), समास, प्रत्यय (क्त्वा/ल्यप्/तुमुन्/टाप्) एवं उपपद विभक्ति (सह तृतीया, नमः चतुर्थी, परितः द्वितीया)।",
                "Sanskrit Board Grammar: Sandhi (Vaak+Ishah=Vaagishah), Samas, Pratyaya (Ktva/Tumun/Lyap/Taap) aur Upapad Vibhakti (Sah=3rd, Namah=4th, Paritah=2nd)."
            ),
            kidAnalogy = lt(
                "उपपद विभक्ति एक मैजिक रूल है—जहाँ 'नमः' दिखे वहाँ 4th विभक्ति (गणेशाय नमः); जहाँ 'सह' दिखे वहाँ 3rd (रामेण सह)!",
                "उपपद विभक्ति जादुई नियम है—'नमः' के साथ हमेशा चतुर्थी (शिवाय नमः) और 'सह' के साथ तृतीया (मित्रेण सह)!",
                "Jaadui rule: 'Namah' dikhe to 4th (Ganeshaya Namah), 'Sah' dikhe to 3rd (Mitrena Sah)!"
            ),
            rules = listOf(
                NotePoint(lt("Upapad Vibhakti & Pratyaya Shortcuts", "उपपद विभक्ति व प्रत्यय शॉर्टकट", "Vibhakti & Pratyaya"),
                    lt("• द्वितीया: अभितः, परितः, उभयतः, प्रति, विना\n• तृतीया: सह, साकम्, अलम् (मत), हीनः\n• चतुर्थी: नमः, स्वस्ति, रुच् (अच्छा लगना), दा\n• प्रत्यय: क्त्वा ('त्वा' शेष, कर के), तुमुन् ('तुम्' शेष, के लिए), टाप् (स्त्रीलिंग 'आ')",
                       "• द्वितीया: परितः, प्रति, विना\n• तृतीया: सह, अलम्\n• चतुर्थी: नमः, स्वस्ति, रुच्\n• क्त्वा = कर के (पठित्वा); तुमुन् = के लिए (पठितुम्)",
                       "2nd: Paritah/Prati | 3rd: Sah/Alam | 4th: Namah/Ruch | Ktva='tva' | Tumun='tum'"),
                    "ग्रामं परितः वृक्षाः सन्ति।")
            ),
            examples = listOf(
                GrammarExample("गणेशः + नमः (उचित विभक्ति लिखिए) तथा पठ् + तुमुन् = ?", "गणेशाय नमः (चतुर्थी) | पठितुम् (पढ़ने के लिए)",
                    lt("'नमः' के योग में चतुर्थी विभक्ति (गणेशाय) और तुमुन् में 'तुम्' जुड़ता है।", "'नमः' के साथ चतुर्थी और तुमुन् से 'पठितुम्' बनता है।", "Namah ke saath 4th (Ganeshaya), aur Path+Tumun = Pathitum."))
            )
        )
    )

    fun topicsForSubject(subjectId: SubjectId): List<GrammarTopic> =
        allTopics.filter { it.subjectId == subjectId }
}
