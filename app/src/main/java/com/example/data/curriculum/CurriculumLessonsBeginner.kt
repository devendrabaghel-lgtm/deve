package com.example.data.curriculum

import com.example.data.model.DailyLesson
import com.example.data.model.DailySentence
import com.example.data.model.GrammarExample
import com.example.data.model.GrammarLesson
import com.example.data.model.LearningLevel
import com.example.data.model.VocabWord

object CurriculumLessonsBeginner {

    val featuredBeginnerDays: Map<Int, DailyLesson> = mapOf(
        1 to DailyLesson(
            dayNumber = 1,
            level = LearningLevel.BEGINNER,
            titleEn = "Greetings & First Words",
            titleHi = "अभिवादन और पहले ज़रूरी शब्द",
            focusArea = "Basic Greetings & Pronouns",
            words = listOf(
                VocabWord("Hello", "हे-लो", "Greeting", "नमस्ते", "Hello, how are you today?", "नमस्ते, आज आप कैसे हैं?"),
                VocabWord("Morning", "मॉर-निंग", "Noun", "सुबह", "Good morning, everyone!", "सभी को सुप्रभात!"),
                VocabWord("Name", "नेम", "Noun", "नाम", "My name is Aarav.", "मेरा नाम आरव है।"),
                VocabWord("Friend", "फ्रेंड", "Noun", "दोस्त / मित्र", "She is my good friend.", "वह मेरी अच्छी दोस्त है।"),
                VocabWord("Happy", "हैप्पी", "Adjective", "खुश", "I am very happy to meet you.", "आपसे मिलकर मुझे बहुत खुशी हुई।"),
                VocabWord("Please", "प्लीज़", "Adverb", "कृपया", "Please sit down.", "कृपया बैठ जाइए।"),
                VocabWord("Thank you", "थैंक यू", "Phrase", "धन्यवाद", "Thank you for your help.", "आपकी मदद के लिए धन्यवाद।"),
                VocabWord("Sorry", "सॉरी", "Adjective", "माफ़ कीजिए", "I am sorry for being late.", "देरी से आने के लिए मुझे माफ़ करें।"),
                VocabWord("Water", "वॉ-टर", "Noun", "पानी", "Can I have some water, please?", "क्या मुझे थोड़ा पानी मिल सकता है?"),
                VocabWord("Learn", "लर्न", "Verb", "सीखना", "I want to learn English.", "मैं अंग्रेजी सीखना चाहता हूँ।")
            ),
            dailySentences = listOf(
                DailySentence("Good morning! How are you?", "सुप्रभात! आप कैसे हैं?", "गुड मॉर्निंग! हाउ आर यू?", "सुबह मिलने पर सबसे विनम्र शुरुआत।"),
                DailySentence("I am fine, thank you.", "मैं ठीक हूँ, धन्यवाद।", "आय एम फाइन, थैंक यू।", "जब कोई आपका हाल पूछे तो यह बोलें।"),
                DailySentence("Nice to meet you.", "आपसे मिलकर अच्छा लगा।", "नाइस टू मीट यू।", "पहली बार किसी से मिलने पर।"),
                DailySentence("Could you please repeat that?", "क्या आप कृपया इसे दोहरा सकते हैं?", "कुड यू प्लीज़ रिपीट दैट?", "अगर सामने वाले की बात समझ न आए।")
            ),
            grammar = GrammarLesson(
                category = "Sentence Formation",
                titleEn = "I, You, We, They + Am / Are",
                titleHi = "सरल वाक्य बनाना (Subject + Be Verb)",
                explanationHi = "अंग्रेजी में छोटे वाक्य बनाना बहुत आसान है। जब आप अपने बारे में बात करें तो 'I' के साथ हमेशा 'am' लगाएँ। 'You', 'We', या 'They' के साथ 'are' का प्रयोग करें, और 'He/She/It' के साथ 'is' लगाएँ।",
                formula = "Subject + am / is / are + Noun / Adjective",
                examples = listOf(
                    GrammarExample("I am a student.", "मैं एक छात्र हूँ।"),
                    GrammarExample("You are very kind.", "आप बहुत दयालु हैं।"),
                    GrammarExample("She is my sister.", "वह मेरी बहन है।")
                )
            ),
            practiceSentences = listOf(
                DailySentence("Hello, my name is Priya.", "नमस्ते, मेरा नाम प्रिया है।"),
                DailySentence("I am happy to learn English.", "मैं अंग्रेजी सीखकर खुश हूँ।"),
                DailySentence("Please give me a glass of water.", "कृपया मुझे एक गिलास पानी दें।"),
                DailySentence("Thank you so much, my friend.", "बहुत-बहुत धन्यवाद, मेरे दोस्त।"),
                DailySentence("I am sorry, I did not understand.", "माफ़ कीजिए, मैं समझ नहीं पाया।")
            )
        ),
        2 to DailyLesson(
            dayNumber = 2,
            level = LearningLevel.BEGINNER,
            titleEn = "Articles: A, An, The",
            titleHi = "Articles का सही उपयोग (A, An, The)",
            focusArea = "Articles & Everyday Objects",
            words = listOf(
                VocabWord("Book", "बुक", "Noun", "किताब", "This is an interesting book.", "यह एक दिलचस्प किताब है।"),
                VocabWord("Apple", "ऐ-पल", "Noun", "सेब", "I eat an apple every morning.", "मैं हर सुबह एक सेब खाता हूँ।"),
                VocabWord("Table", "टे-बल", "Noun", "मेज़", "The phone is on the table.", "फ़ोन मेज़ पर है।"),
                VocabWord("Umbrella", "अम-ब्रे-ला", "Noun", "छाता", "Take an umbrella, it is raining.", "छाता ले लो, बारिश हो रही है।"),
                VocabWord("House", "हाउस", "Noun", "घर", "We live in a small house.", "हम एक छोटे घर में रहते हैं।"),
                VocabWord("Hour", "आ-वर", "Noun", "घंटा", "I will be back in an hour.", "मैं एक घंटे में वापस आ जाऊँगा।"),
                VocabWord("Sun", "सन", "Noun", "सूरज", "The sun rises in the east.", "सूरज पूर्व से उगता है।"),
                VocabWord("Pen", "पेन", "Noun", "कलम", "Do you have a blue pen?", "क्या आपके पास नीला पेन है?"),
                VocabWord("Idea", "आइ-डि-या", "Noun", "विचार", "That is a great idea!", "यह एक बहुत अच्छा विचार है!"),
                VocabWord("Door", "डोर", "Noun", "दरवाज़ा", "Please close the door.", "कृपया दरवाज़ा बंद कर दें।")
            ),
            dailySentences = listOf(
                DailySentence("This is a good book.", "यह एक अच्छी किताब है।", "दिस इज़ अ गुड बुक।"),
                DailySentence("She has an umbrella.", "उसके पास एक छाता है।", "शी हैज़ ऐन अम्ब्रेला।"),
                DailySentence("Please open the door.", "कृपया दरवाज़ा खोलें।", "प्लीज़ ओपन द डोर।"),
                DailySentence("Wait for an hour.", "एक घंटे इंतज़ार करें।", "वेट फॉर ऐन आवर।")
            ),
            grammar = GrammarLesson(
                category = "Articles",
                titleEn = "Using A, An, and The",
                titleHi = "A, An और The कब लगाएँ?",
                explanationHi = "जब किसी एक (singular) चीज़ की बात हो और शब्द की आवाज़ व्यंजन (क, ख, ग...) से शुरू हो तो 'a' लगाएँ (जैसे a book)। जब आवाज़ स्वर (अ, आ, इ, ए, ओ...) से शुरू हो तो 'an' लगाएँ (जैसे an apple, an hour — यहाँ 'h' साइलेंट है, आवाज़ 'आ' से है!)। किसी खास या निश्चित चीज़ के लिए 'the' लगाएँ (जैसे the sun, the door)।",
                formula = "a + Consonant Sound | an + Vowel Sound (अ/आ/इ/ए/ओ) | the + Specific Noun",
                examples = listOf(
                    GrammarExample("I saw a dog outside.", "मैंने बाहर एक कुत्ता देखा।"),
                    GrammarExample("He is an honest man.", "वह एक ईमानदार आदमी है।"),
                    GrammarExample("The book on the table is mine.", "मेज़ पर रखी किताब मेरी है।")
                )
            ),
            practiceSentences = listOf(
                DailySentence("I need a pen to write.", "मुझे लिखने के लिए एक पेन चाहिए।"),
                DailySentence("She eats an orange daily.", "वह रोज़ एक संतरा खाती है।"),
                DailySentence("The sky looks blue today.", "आज आसमान नीला दिख रहा है।"),
                DailySentence("He waited for an hour.", "उसने एक घंटे इंतज़ार किया।"),
                DailySentence("We have a meeting today.", "आज हमारी एक मीटिंग है।")
            )
        ),
        3 to DailyLesson(
            dayNumber = 3,
            level = LearningLevel.BEGINNER,
            titleEn = "Daily Routine & Present Simple",
            titleHi = "दैनिक दिनचर्या (Present Simple Tense)",
            focusArea = "Tenses • Present Simple",
            words = listOf(
                VocabWord("Wake up", "वेक अप", "Verb", "जागना", "I wake up at 6 AM.", "मैं सुबह 6 बजे उठता हूँ।"),
                VocabWord("Breakfast", "ब्रेक-फ़स्ट", "Noun", "सुबह का नाश्ता", "I eat healthy breakfast.", "मैं स्वस्थ नाश्ता करता हूँ।"),
                VocabWord("Work", "वर्क", "Verb", "काम करना", "He works in an office.", "वह एक ऑफिस में काम करता है।"),
                VocabWord("Walk", "वॉक", "Verb", "टहलना / चलना", "We walk in the park.", "हम पार्क में टहलते हैं।"),
                VocabWord("Read", "रीड", "Verb", "पढ़ना", "She reads the newspaper.", "वह अख़बार पढ़ती है।"),
                VocabWord("Cook", "कुक", "Verb", "खाना पकाना", "My mother cooks delicious food.", "मेरी माँ स्वादिष्ट खाना बनाती हैं।"),
                VocabWord("Sleep", "स्लीप", "Verb", "सोना", "They sleep at 10 PM.", "वे रात 10 बजे सोते हैं।"),
                VocabWord("Always", "ऑल-वेज़", "Adverb", "हमेशा", "Always speak politely.", "हमेशा विनम्रता से बोलें।"),
                VocabWord("Every day", "एव-री डे", "Phrase", "हर दिन", "I practice English every day.", "मैं हर दिन अंग्रेजी का अभ्यास करता हूँ।"),
                VocabWord("Tired", "टायर्ड", "Adjective", "थका हुआ", "I feel tired after work.", "काम के बाद मुझे थकान महसूस होती है।")
            ),
            dailySentences = listOf(
                DailySentence("I wake up early every morning.", "मैं हर सुबह जल्दी उठता हूँ।"),
                DailySentence("She goes to the office by bus.", "वह बस से ऑफिस जाती है।"),
                DailySentence("Do you drink tea or coffee?", "क्या आप चाय पीते हैं या कॉफ़ी?"),
                DailySentence("I do not watch TV at night.", "मैं रात को टीवी नहीं देखता।")
            ),
            grammar = GrammarLesson(
                category = "Tenses",
                titleEn = "Present Simple Tense (Habits & Facts)",
                titleHi = "Present Simple Tense — आदतें और रोज़ के काम",
                explanationHi = "जब हम उन कामों की बात करते हैं जो हम रोज़ करते हैं ('करता हूँ / करती है / करते हैं'), तो Present Simple Tense का उपयोग होता है। नियम बहुत सरल है: I, You, We, They के साथ Verb का पहला रूप (V1) लगता है। लेकिन He, She, It या किसी एक नाम के साथ Verb में 's' या 'es' जुड़ जाता है (जैसे He works, She goes)।",
                formula = "I/You/We/They + V1 | He/She/It + V1(s/es)",
                examples = listOf(
                    GrammarExample("I speak Hindi and English.", "मैं हिंदी और अंग्रेजी बोलता हूँ।"),
                    GrammarExample("He speaks very clearly.", "वह बहुत साफ़ बोलता है।"),
                    GrammarExample("Does she live in Delhi?", "क्या वह दिल्ली में रहती है?")
                )
            ),
            practiceSentences = listOf(
                DailySentence("I wake up at six o'clock.", "मैं छह बजे उठता हूँ।"),
                DailySentence("She drinks warm water every morning.", "वह हर सुबह गुनगुना पानी पीती है।"),
                DailySentence("We study English together.", "हम साथ में अंग्रेजी पढ़ते हैं।"),
                DailySentence("He walks for thirty minutes daily.", "वह रोज़ तीस मिनट पैदल चलता है।"),
                DailySentence("Do you work on Sundays?", "क्या आप रविवार को काम करते हैं?")
            )
        ),
        4 to DailyLesson(
            dayNumber = 4,
            level = LearningLevel.BEGINNER,
            titleEn = "Prepositions of Place: In, On, At",
            titleHi = "स्थान के Prepositions (In, On, At)",
            focusArea = "Prepositions",
            words = listOf(
                VocabWord("Inside", "इन-साइड", "Preposition", "अंदर", "The keys are inside the bag.", "चाबियाँ बैग के अंदर हैं।"),
                VocabWord("Desk", "डेस्क", "Noun", "मेज़ / डेस्क", "Keep the laptop on the desk.", "लैपटॉप डेस्क पर रखें।"),
                VocabWord("Station", "स्टे-शन", "Noun", "स्टेशन", "Meet me at the metro station.", "मुझसे मेट्रो स्टेशन पर मिलें।"),
                VocabWord("City", "सि-टी", "Noun", "शहर", "I live in a big city.", "मैं एक बड़े शहर में रहता हूँ।"),
                VocabWord("Wall", "वॉल", "Noun", "दीवार", "The clock is on the wall.", "घड़ी दीवार पर है।"),
                VocabWord("Pocket", "पॉ-केट", "Noun", "जेब", "My wallet is in my pocket.", "मेरा बटुआ मेरी जेब में है।"),
                VocabWord("Corner", "कॉर-नर", "Noun", "कोना", "The shop is at the corner.", "दुकान कोने पर है।"),
                VocabWord("Floor", "फ़्लोर", "Noun", "फर्श / मंज़िल", "Our flat is on the third floor.", "हमारा फ्लैट तीसरी मंज़िल पर है।"),
                VocabWord("Near", "नि-यर", "Preposition", "पास में", "Is there a bank near here?", "क्या यहाँ पास में कोई बैंक है?"),
                VocabWord("Between", "बिट-वीन", "Preposition", "के बीच में", "The café is between two shops.", "कैफ़े दो दुकानों के बीच में है।")
            ),
            dailySentences = listOf(
                DailySentence("I am at the bus stop.", "मैं बस स्टॉप पर हूँ।"),
                DailySentence("The file is on the table.", "फ़ाइल मेज़ पर है।"),
                DailySentence("She lives in Jaipur.", "वह जयपुर में रहती है।"),
                DailySentence("I will meet you at 5 PM.", "मैं आपसे शाम 5 बजे मिलूँगा।")
            ),
            grammar = GrammarLesson(
                category = "Prepositions",
                titleEn = "In vs On vs At",
                titleHi = "In, On और At में क्या अंतर है?",
                explanationHi = "1) 'In' का उपयोग किसी बंद जगह, शहर, देश या बड़े समय (महीने/साल) के लिए होता है — जैसे in the room, in India, in July।\n2) 'On' का उपयोग किसी सतह (surface), दिन या तारीख के लिए होता है — जैसे on the table, on Monday।\n3) 'At' का उपयोग किसी सटीक बिंदु/स्थान या घड़ी के समय के लिए होता है — जैसे at the door, at 7 AM।",
                formula = "IN (अंदर / शहर / महीना) • ON (ऊपर सतह / दिन) • AT (सटीक जगह / समय)",
                examples = listOf(
                    GrammarExample("The milk is in the fridge.", "दूध फ्रिज के अंदर है।"),
                    GrammarExample("The cup is on the plate.", "कप प्लेट के ऊपर है।"),
                    GrammarExample("I am waiting at the gate.", "मैं गेट पर इंतज़ार कर रहा हूँ।")
                )
            ),
            practiceSentences = listOf(
                DailySentence("My phone is in my pocket.", "मेरा फ़ोन मेरी जेब में है।"),
                DailySentence("The painting is on the wall.", "पेंटिंग दीवार पर है।"),
                DailySentence("She is waiting at the entrance.", "वह प्रवेश द्वार पर इंतज़ार कर रही है।"),
                DailySentence("We have a class on Monday.", "सोमवार को हमारी क्लास है।"),
                DailySentence("They live in Mumbai.", "वे मुंबई में रहते हैं।")
            )
        ),
        5 to DailyLesson(
            dayNumber = 5,
            level = LearningLevel.BEGINNER,
            titleEn = "Asking Questions (Wh- Words)",
            titleHi = "सवाल पूछना सीखें (What, Where, Why, How)",
            focusArea = "Sentence Formation",
            words = listOf(
                VocabWord("What", "वॉट", "Pronoun", "क्या", "What do you do?", "आप क्या करते हैं?"),
                VocabWord("Where", "वेयर", "Adverb", "कहाँ", "Where do you live?", "आप कहाँ रहते हैं?"),
                VocabWord("When", "वेन", "Adverb", "कब", "When does the train arrive?", "ट्रेन कब आती है?"),
                VocabWord("Why", "वाय", "Adverb", "क्यों", "Why are you smiling?", "आप क्यों मुस्कुरा रहे हैं?"),
                VocabWord("Who", "हू", "Pronoun", "कौन", "Who is at the door?", "दरवाज़े पर कौन है?"),
                VocabWord("How", "हाउ", "Adverb", "कैसे", "How do I reach the market?", "मैं बाज़ार कैसे पहुँचूँ?"),
                VocabWord("Which", "विच", "Pronoun", "कौन-सा", "Which colour do you like?", "आपको कौन-सा रंग पसंद है?"),
                VocabWord("Answer", "आन-सर", "Noun", "जवाब", "Please tell me the answer.", "कृपया मुझे जवाब बताइए।"),
                VocabWord("Question", "क्वेश-चन", "Noun", "सवाल", "I have a quick question.", "मेरा एक छोटा-सा सवाल है।"),
                VocabWord("Help", "हेल्प", "Verb", "मदद करना", "How can I help you?", "मैं आपकी कैसे मदद कर सकता हूँ?")
            ),
            dailySentences = listOf(
                DailySentence("What is your favourite food?", "आपका पसंदीदा खाना क्या है?"),
                DailySentence("Where are you going now?", "अभी आप कहाँ जा रहे हैं?"),
                DailySentence("How much does this cost?", "इसकी कीमत कितनी है?"),
                DailySentence("Why is the shop closed today?", "आज दुकान क्यों बंद है?")
            ),
            grammar = GrammarLesson(
                category = "Sentence Formation",
                titleEn = "Forming Wh- Questions",
                titleHi = "सवाल बनाने का सही क्रम",
                explanationHi = "हिंदी में हम सवाल के शब्द वाक्य के बीच में रखते हैं ('आप कहाँ जा रहे हैं?'), लेकिन अंग्रेजी में सवाल पूछने वाला शब्द (What, Where, Why, How) हमेशा वाक्य की शुरुआत में आता है, और उसके तुरंत बाद helping verb (is/are/do/does/can) आती है!",
                formula = "Wh-Word + Helping Verb (do/does/is/are) + Subject + Main Verb?",
                examples = listOf(
                    GrammarExample("Where do you work?", "आप कहाँ काम करते हैं?"),
                    GrammarExample("What is she doing?", "वह क्या कर रही है?"),
                    GrammarExample("When will you come?", "आप कब आएँगे?")
                )
            ),
            practiceSentences = listOf(
                DailySentence("What time is it right now?", "अभी कितने बजे हैं?"),
                DailySentence("Where did you buy this shirt?", "आपने यह शर्ट कहाँ से खरीदी?"),
                DailySentence("How can I improve my English?", "मैं अपनी अंग्रेजी कैसे सुधार सकता हूँ?"),
                DailySentence("Who is your English teacher?", "आपके अंग्रेजी शिक्षक कौन हैं?"),
                DailySentence("Why are you late today?", "आज आप देर से क्यों आए?")
            )
        )
    )

    private val beginnerTopics = listOf(
        "Family & Relationships" to "परिवार और रिश्ते",
        "Numbers, Time & Days" to "संख्याएँ, समय और दिन",
        "Food, Kitchen & Dining" to "भोजन और रसोई के शब्द",
        "Past Simple Basics" to "बीता हुआ समय (Past Simple)",
        "Future Plans (Will & Going to)" to "भविष्य की योजनाएँ",
        "Shopping & Money" to "खरीदारी और पैसे की बातचीत",
        "Health & Body" to "स्वास्थ्य और शरीर",
        "Weather & Nature" to "मौसम और प्रकृति",
        "Travel & Directions" to "यात्रा और रास्ते पूछना",
        "Polite Requests (Can / Could)" to "विनम्र निवेदन करना",
        "Describing People & Places" to "विशेषण (Adjectives)",
        "House & Furniture" to "घर और घरेलू सामान",
        "Clothes & Appearance" to "कपड़े और पहनावा",
        "Hobbies & Free Time" to "शौक और खाली समय",
        "Emotions & Feelings" to "भावनाएँ व्यक्त करना",
        "Prepositions of Time" to "समय के Prepositions (Since/For)",
        "Countable & Uncountable Nouns" to "Some, Any, Much, Many",
        "Comparing Things" to "तुलना करना (Better, Best)",
        "At the Doctor / Pharmacy" to "डॉक्टर और दवाई की दुकान पर",
        "Phone Etiquette Basics" to "फ़ोन पर बुनियादी बातचीत",
        "Giving Simple Instructions" to "आदेश और सुझाव देना",
        "Adverbs of Frequency" to "Always, Often, Sometimes, Never",
        "Connecting Sentences" to "And, But, Because, So का उपयोग",
        "Common Mistakes Hindi Speakers Make" to "आम गलतियाँ और सुधार",
        "Beginner Milestone Review" to "पहले 30 दिनों का पूरा दोहराव"
    )

    private val beginnerWordPool = listOf(
        VocabWord("Brother", "ब्र-दर", "Noun", "भाई", "My brother lives in Pune.", "मेरा भाई पुणे में रहता है।"),
        VocabWord("Mother", "म-दर", "Noun", "माँ", "My mother inspires me daily.", "मेरी माँ मुझे रोज़ प्रेरित करती हैं।"),
        VocabWord("Today", "टु-डे", "Adverb", "आज", "Today is a bright day.", "आज का दिन बहुत अच्छा है।"),
        VocabWord("Tomorrow", "टु-मॉ-रो", "Adverb", "कल (आने वाला)", "I will call you tomorrow.", "मैं आपको कल फ़ोन करूँगा।"),
        VocabWord("Yesterday", "येस-टर-डे", "Adverb", "कल (बीता हुआ)", "Yesterday was Sunday.", "कल रविवार था।"),
        VocabWord("Market", "मार-केट", "Noun", "बाज़ार", "I am going to the market.", "मैं बाज़ार जा रहा हूँ।"),
        VocabWord("Fresh", "फ्रेश", "Adjective", "ताज़ा", "Buy fresh vegetables.", "ताज़ा सब्ज़ियाँ खरीदें।"),
        VocabWord("Delicious", "डि-लि-शस", "Adjective", "स्वादिष्ट", "This tea is delicious.", "यह चाय बहुत स्वादिष्ट है।"),
        VocabWord("Price", "प्राइस", "Noun", "कीमत", "What is the price of this bag?", "इस बैग की कीमत क्या है?"),
        VocabWord("Discount", "डिस-काउंट", "Noun", "छूट", "Can you give a small discount?", "क्या आप थोड़ी छूट दे सकते हैं?"),
        VocabWord("Doctor", "डॉक-टर", "Noun", "डॉक्टर", "You should see a doctor.", "आपको डॉक्टर को दिखाना चाहिए।"),
        VocabWord("Medicine", "मे-डि-सिन", "Noun", "दवाई", "Take your medicine on time.", "अपनी दवाई समय पर लें।"),
        VocabWord("Weather", "वे-दर", "Noun", "मौसम", "The weather is pleasant today.", "आज मौसम सुहावना है।"),
        VocabWord("Left", "लेफ्ट", "Adverb", "बाएँ", "Turn left at the signal.", "सिग्नल से बाएँ मुड़ें।"),
        VocabWord("Right", "राइट", "Adverb", "दाएँ", "The bank is on your right.", "बैंक आपके दाईं ओर है।"),
        VocabWord("Straight", "स्ट्रेट", "Adverb", "सीधा", "Walk straight for two minutes.", "दो मिनट सीधा चलें।"),
        VocabWord("Because", "बि-कॉज़", "Conjunction", "क्योंकि", "I stayed home because it rained.", "मैं घर पर रुका क्योंकि बारिश हुई।"),
        VocabWord("Important", "इम-पॉर-टेंट", "Adjective", "महत्वपूर्ण", "Practice is very important.", "अभ्यास बहुत महत्वपूर्ण है।"),
        VocabWord("Remember", "रि-मेम-बर", "Verb", "याद रखना", "Remember to smile when speaking.", "बोलते समय मुस्कुराना याद रखें।"),
        VocabWord("Listen", "लि-सन", "Verb", "सुनना", "Listen carefully to the audio.", "ऑडियो को ध्यान से सुनें।"),
        VocabWord("Speak", "स्पीक", "Verb", "बोलना", "Speak slowly and clearly.", "धीरे और साफ़ बोलें।"),
        VocabWord("Write", "राइट", "Verb", "लिखना", "Write five sentences daily.", "रोज़ पाँच वाक्य लिखें।"),
        VocabWord("Wait", "वेट", "Verb", "इंतज़ार करना", "Please wait for two minutes.", "कृपया दो मिनट इंतज़ार करें।"),
        VocabWord("Clean", "क्लीन", "Adjective", "साफ़", "Keep your room clean.", "अपना कमरा साफ़ रखें।"),
        VocabWord("Fast", "फास्ट", "Adjective", "तेज़", "He learns very fast.", "वह बहुत तेज़ी से सीखता है।"),
        VocabWord("Slowly", "स्लो-ली", "Adverb", "धीरे-धीरे", "Please speak a bit slowly.", "कृपया थोड़ा धीरे बोलें।"),
        VocabWord("Early", "अर-ली", "Adverb", "जल्दी", "I reached the office early.", "मैं ऑफिस जल्दी पहुँच गया।"),
        VocabWord("Late", "लेट", "Adverb", "देर से", "Don't be late for class.", "क्लास के लिए देर न करें।"),
        VocabWord("Together", "टु-गे-दर", "Adverb", "साथ में", "Let us practice together.", "आइए साथ में अभ्यास करें।"),
        VocabWord("Ready", "रे-डी", "Adjective", "तैयार", "Are you ready to speak?", "क्या आप बोलने के लिए तैयार हैं?")
    )

    fun buildDay(day: Int): DailyLesson {
        featuredBeginnerDays[day]?.let { return it }
        val topicIndex = (day - 6).coerceIn(0, beginnerTopics.lastIndex)
        val (titleEn, titleHi) = beginnerTopics[topicIndex]
        val startIdx = ((day - 1) * 5) % beginnerWordPool.size
        val words = (0 until 10).map { offset ->
            beginnerWordPool[(startIdx + offset) % beginnerWordPool.size]
        }
        val leadWord = words.first()
        val secondWord = words[1]
        val thirdWord = words[2]

        return DailyLesson(
            dayNumber = day,
            level = LearningLevel.BEGINNER,
            titleEn = titleEn,
            titleHi = titleHi,
            focusArea = if (day % 2 == 0) "Daily Vocabulary & Grammar" else "Sentence Formation",
            words = words,
            dailySentences = listOf(
                DailySentence(leadWord.englishExample, leadWord.hindiExample, usageNoteHi = "रोज़मर्रा की बातचीत में बहुत उपयोगी वाक्य।"),
                DailySentence(secondWord.englishExample, secondWord.hindiExample),
                DailySentence(thirdWord.englishExample, thirdWord.hindiExample),
                DailySentence("Could you help me understand this?", "क्या आप इसे समझने में मेरी मदद कर सकते हैं?")
            ),
            grammar = GrammarLesson(
                category = titleEn,
                titleEn = "$titleEn — Core Rule",
                titleHi = "$titleHi — सरल नियम",
                explanationHi = "इस पाठ में '$titleHi' से जुड़े छोटे और स्वाभाविक वाक्य बनाना सीखें। हमेशा पहले Subject (कौन), फिर Verb (क्या क्रिया) और फिर Object (क्या/कहाँ) रखें। बोलते समय झिझकें नहीं — छोटे वाक्य ही आत्मविश्वास बढ़ाते हैं।",
                formula = "Subject + Helping Verb + Main Verb + Object",
                examples = listOf(
                    GrammarExample(words[3].englishExample, words[3].hindiExample),
                    GrammarExample(words[4].englishExample, words[4].hindiExample),
                    GrammarExample("I am practicing English every day.", "मैं हर दिन अंग्रेजी का अभ्यास कर रहा हूँ।")
                )
            ),
            practiceSentences = listOf(
                DailySentence(words[5].englishExample, words[5].hindiExample),
                DailySentence(words[6].englishExample, words[6].hindiExample),
                DailySentence(words[7].englishExample, words[7].hindiExample),
                DailySentence(words[8].englishExample, words[8].hindiExample),
                DailySentence(words[9].englishExample, words[9].hindiExample)
            )
        )
    }
}
