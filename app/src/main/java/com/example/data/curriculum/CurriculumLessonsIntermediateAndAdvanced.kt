package com.example.data.curriculum

import com.example.data.model.DailyLesson
import com.example.data.model.DailySentence
import com.example.data.model.GrammarExample
import com.example.data.model.GrammarLesson
import com.example.data.model.LearningLevel
import com.example.data.model.VocabWord

object CurriculumLessonsIntermediateAndAdvanced {

    val featuredHigherDays: Map<Int, DailyLesson> = mapOf(
        31 to DailyLesson(
            dayNumber = 31,
            level = LearningLevel.INTERMEDIATE,
            titleEn = "Present Continuous & Live Actions",
            titleHi = "चल रहे काम बताना (Present Continuous)",
            focusArea = "Tenses • Present Continuous",
            words = listOf(
                VocabWord("Improve", "इम-प्रूव", "Verb", "सुधारना", "I am improving my English daily.", "मैं रोज़ अपनी अंग्रेजी सुधार रहा हूँ।"),
                VocabWord("Prepare", "प्रि-पेयर", "Verb", "तैयारी करना", "She is preparing for an interview.", "वह एक इंटरव्यू की तैयारी कर रही है।"),
                VocabWord("Explain", "एक्स-प्लेन", "Verb", "समझाना", "The teacher is explaining the rule.", "शिक्षक नियम समझा रहे हैं।"),
                VocabWord("Currently", "करंट-ली", "Adverb", "वर्तमान में / अभी", "I am currently working in Noida.", "मैं अभी नोएडा में काम कर रहा हूँ।"),
                VocabWord("Project", "प्रॉ-जेक्ट", "Noun", "प्रोजेक्ट / कार्य", "We are finishing a new project.", "हम एक नया प्रोजेक्ट पूरा कर रहे हैं।"),
                VocabWord("Discuss", "डिस-कस", "Verb", "चर्चा करना", "Let us discuss this politely.", "आइए इस पर विनम्रता से चर्चा करें।"),
                VocabWord("Schedule", "स्के-ड्यूल", "Noun", "समय-सारणी", "I am checking my schedule.", "मैं अपना शेड्यूल देख रहा हूँ।"),
                VocabWord("Travel", "ट्रै-वल", "Verb", "यात्रा करना", "They are travelling to Goa.", "वे गोवा की यात्रा कर रहे हैं।"),
                VocabWord("Concentrate", "कॉन-सन-ट्रेट", "Verb", "ध्यान लगाना", "Please try to concentrate.", "कृपया ध्यान लगाने की कोशिश करें।"),
                VocabWord("Progress", "प्रॉ-ग्रेस", "Noun", "प्रगति", "You are making great progress!", "आप बहुत अच्छी प्रगति कर रहे हैं!")
            ),
            dailySentences = listOf(
                DailySentence("I am learning to speak fluently.", "मैं धाराप्रवाह बोलना सीख रहा हूँ।"),
                DailySentence("What are you working on right now?", "अभी आप किस चीज़ पर काम कर रहे हैं?"),
                DailySentence("He is attending an online meeting.", "वह एक ऑनलाइन मीटिंग में शामिल हो रहा है।"),
                DailySentence("Are they coming to the office today?", "क्या वे आज ऑफिस आ रहे हैं?")
            ),
            grammar = GrammarLesson(
                category = "Tenses",
                titleEn = "Present Continuous (is/am/are + V-ing)",
                titleHi = "रहा है / रही है / रहे हैं — Present Continuous",
                explanationHi = "जब कोई काम ठीक अभी बोलते समय हो रहा हो या इन दिनों चल रहा हो, तो Subject के बाद is/am/are और Verb में '-ing' लगाते हैं। जैसे: 'I am speaking' (मैं बोल रहा हूँ)। ध्यान दें कि 'know', 'like', 'want' जैसे शब्दों के साथ आमतौर पर -ing नहीं लगता।",
                formula = "Subject + is / am / are + Verb-ing + Object",
                examples = listOf(
                    GrammarExample("I am reading a useful article.", "मैं एक उपयोगी लेख पढ़ रहा हूँ।"),
                    GrammarExample("She is not feeling well today.", "आज उसकी तबीयत ठीक नहीं लग रही है।"),
                    GrammarExample("Are you listening to me?", "क्या आप मेरी बात सुन रहे हैं?")
                )
            ),
            practiceSentences = listOf(
                DailySentence("I am practicing pronunciation right now.", "मैं अभी उच्चारण का अभ्यास कर रहा हूँ।"),
                DailySentence("My friend is waiting outside.", "मेरा दोस्त बाहर इंतज़ार कर रहा है।"),
                DailySentence("We are planning a family trip.", "हम एक पारिवारिक यात्रा की योजना बना रहे हैं।"),
                DailySentence("She is writing an email to the client.", "वह क्लाइंट को एक ईमेल लिख रही है।"),
                DailySentence("You are getting better every day.", "आप हर दिन बेहतर होते जा रहे हैं।")
            )
        ),
        61 to DailyLesson(
            dayNumber = 61,
            level = LearningLevel.ADVANCED,
            titleEn = "Professional & Executive Communication",
            titleHi = "प्रोफेशनल और प्रभावशाली संवाद",
            focusArea = "Professional Communication",
            words = listOf(
                VocabWord("Collaborate", "को-लै-बो-रेट", "Verb", "मिलकर काम करना", "We collaborate with global teams.", "हम ग्लोबल टीमों के साथ मिलकर काम करते हैं।"),
                VocabWord("Clarify", "क्लै-रि-फ़ाय", "Verb", "स्पष्ट करना", "Could you please clarify this point?", "क्या आप कृपया यह बात स्पष्ट कर सकते हैं?"),
                VocabWord("Prioritize", "प्राय-ऑ-रि-टाइज़", "Verb", "प्राथमिकता देना", "Let us prioritize urgent tasks first.", "आइए पहले ज़रूरी कामों को प्राथमिकता दें।"),
                VocabWord("Perspective", "पर-स्पेक-टिव", "Noun", "दृष्टिकोण / नज़रिया", "I appreciate your perspective on this.", "मैं इस विषय पर आपके नज़रिये की सराहना करता हूँ।"),
                VocabWord("Feasible", "फ़ी-ज़ि-बल", "Adjective", "व्यावहारिक / संभव", "Is this timeline feasible for your team?", "क्या यह समय-सीमा आपकी टीम के लिए संभव है?"),
                VocabWord("Articulate", "आर-टिक-यु-लेट", "Verb", "स्पष्ट रूप से व्यक्त करना", "She articulated her vision clearly.", "उसने अपना दृष्टिकोण स्पष्ट रूप से रखा।"),
                VocabWord("Follow up", "फ़ॉ-लो अप", "Phrasal Verb", "आगे जानकारी लेना", "I am writing to follow up on my application.", "मैं अपने आवेदन पर अपडेट लेने के लिए लिख रहा हूँ।"),
                VocabWord("Consensus", "कन-सेन-सस", "Noun", "आम सहमति", "We reached a consensus after the meeting.", "मीटिंग के बाद हम एक आम सहमति पर पहुँचे।"),
                VocabWord("Acknowledge", "एक-नॉ-लेज", "Verb", "स्वीकार करना / आभार जताना", "Thank you for acknowledging our request.", "हमारे अनुरोध को स्वीकार करने के लिए धन्यवाद।"),
                VocabWord("Confident", "कॉन-फ़ि-डेंट", "Adjective", "आत्मविश्वासी", "I feel confident during presentations now.", "अब मैं प्रेज़ेंटेशन के दौरान आत्मविश्वास महसूस करता हूँ।")
            ),
            dailySentences = listOf(
                DailySentence("I would like to share a quick update regarding the project.", "मैं प्रोजेक्ट के बारे में एक छोटा-सा अपडेट साझा करना चाहूँगा।"),
                DailySentence("Could we align on the next steps before ending the call?", "क्या कॉल समाप्त करने से पहले हम अगले कदम तय कर सकते हैं?"),
                DailySentence("From my perspective, this approach saves both time and cost.", "मेरे नज़रिये से यह तरीका समय और लागत दोनों बचाता है।"),
                DailySentence("Thank you for your patience while we resolve this issue.", "इस समस्या को हल करने के दौरान आपके धैर्य के लिए धन्यवाद।")
            ),
            grammar = GrammarLesson(
                category = "Polite Conditionals & Modals",
                titleEn = "Softening Requests with Would, Could & Might",
                titleHi = "प्रोफेशनल इंग्लिश में विनम्र और प्रभावशाली वाक्य",
                explanationHi = "ऑफिस या क्लाइंट मीटिंग में सीधे 'Give me' या 'Tell me' कहने के बजाय 'Would you mind...', 'Could we...', या 'I would appreciate it if...' का प्रयोग करने से आपकी अंग्रेजी तुरंत प्रोफेशनल और सम्मानजनक लगती है।",
                formula = "Would / Could + Subject + Base Verb (V1) ... ?",
                examples = listOf(
                    GrammarExample("Could you walk me through this report?", "क्या आप मुझे यह रिपोर्ट समझा सकते हैं?"),
                    GrammarExample("I would prefer to reschedule to Friday.", "मैं इसे शुक्रवार को रीशेड्यूल करना पसंद करूँगा।"),
                    GrammarExample("It might be helpful to double-check the numbers.", "आंकड़ों को दोबारा जांचना मददगार हो सकता है।")
                )
            ),
            practiceSentences = listOf(
                DailySentence("Let me clarify what I meant earlier.", "मुझे स्पष्ट करने दें कि मेरा पहले क्या मतलब था।"),
                DailySentence("We need to prioritize customer satisfaction.", "हमें ग्राहक संतुष्टि को प्राथमिकता देनी होगी।"),
                DailySentence("Could we schedule a brief follow-up tomorrow?", "क्या हम कल एक संक्षिप्त फॉलो-अप तय कर सकते हैं?"),
                DailySentence("I really appreciate your constructive feedback.", "मैं आपकी रचनात्मक प्रतिक्रिया की वास्तव में सराहना करता हूँ।"),
                DailySentence("That sounds like a feasible plan for Q3.", "तीसरी तिमाही के लिए यह एक व्यावहारिक योजना लगती है।")
            )
        )
    )

    private val intermediateTopics = listOf(
        "Past Continuous & Storytelling" to "पुरानी घटनाएँ सुनाना (Was/Were + ing)",
        "Present Perfect (Have / Has + V3)" to "काम पूरा हो चुका है (Present Perfect)",
        "Modals: Can, Could, Should, Must" to "सलाह और क्षमता बताना",
        "Office & Workplace Vocabulary" to "ऑफिस और कार्यस्थल की शब्दावली",
        "Writing Clear Emails" to "स्पष्ट और सुंदर ईमेल लिखना",
        "Making Polite Disagreements" to "विनम्रता से असहमति जताना",
        "Phrasal Verbs for Daily Use" to "रोज़मर्रा के Phrasal Verbs",
        "Prepositions: Between, Among, Across" to "उन्नत Prepositions का उपयोग",
        "Expressing Opinions Naturally" to "अपनी राय आत्मविश्वास से रखना",
        "Giving & Receiving Feedback" to "फीडबैक देना और लेना"
    )

    private val advancedTopics = listOf(
        "Conditional Sentences (If / Would)" to "काल्पनिक और शर्त वाले वाक्य",
        "Active vs Passive Voice" to "औपचारिक लेखन (Passive Voice)",
        "Job Interview Mastery" to "जॉब इंटरव्यू के कठिन सवाल",
        "Client Negotiation & Persuasion" to "क्लाइंट से मोलभाव और मनाना",
        "Public Speaking & Presentations" to "प्रेज़ेंटेशन और पब्लिक स्पीकिंग",
        "Natural Idioms & Expressions" to "अंग्रेजी के प्रसिद्ध मुहावरे",
        "Handling Conflict Professionally" to "मतभेद को प्रोफेशनल तरीके से संभालना",
        "Reported Speech" to "किसी की बात आगे बताना",
        "Nuanced Connectors (However, Moreover)" to "भाषण को जोड़ने वाले शब्द",
        "90-Day Fluency Graduation" to "90 दिन पूर्ण: आत्मविश्वासी वक्ता!"
    )

    private val higherWordPool = listOf(
        VocabWord("Achieve", "अ-चीव", "Verb", "हासिल करना", "You can achieve fluency with daily practice.", "आप रोज़ के अभ्यास से धाराप्रवाह अंग्रेजी हासिल कर सकते हैं।"),
        VocabWord("Opportunity", "ऑ-पर-च्यु-नि-टी", "Noun", "अवसर", "Learning English opens new opportunities.", "अंग्रेजी सीखना नए अवसर खोलता है।"),
        VocabWord("Experience", "एक्स-पी-रि-यंस", "Noun", "अनुभव", "I have three years of work experience.", "मेरे पास तीन साल का कार्य अनुभव है।"),
        VocabWord("Solution", "सो-ल्यू-शन", "Noun", "समाधान", "Let us focus on finding a solution.", "आइए समाधान खोजने पर ध्यान दें।"),
        VocabWord("Responsibility", "रि-स्पॉन्सि-बि-लि-टी", "Noun", "ज़िम्मेदारी", "I take full responsibility for this task.", "मैं इस काम की पूरी ज़िम्मेदारी लेता हूँ।"),
        VocabWord("Feedback", "फ़ीड-बैक", "Noun", "प्रतिक्रिया / सुझाव", "Your feedback helps us improve.", "आपका सुझाव हमें बेहतर बनने में मदद करता है।"),
        VocabWord("Deadline", "डेड-लाइन", "Noun", "अंतिम समय-सीमा", "We will complete it before the deadline.", "हम इसे समय-सीमा से पहले पूरा कर लेंगे।"),
        VocabWord("Encourage", "एन-क-रेज", "Verb", "प्रोत्साहित करना", "Good mentors always encourage learners.", "अच्छे गुरु हमेशा सीखने वालों को प्रोत्साहित करते हैं।"),
        VocabWord("Recommend", "रे-क-मेंड", "Verb", "सिफ़ारिश करना", "Which course would you recommend?", "आप किस कोर्स की सिफ़ारिश करेंगे?"),
        VocabWord("Convenient", "कन-वी-नि-यंट", "Adjective", "सुविधाजनक", "Please choose a convenient time.", "कृपया एक सुविधाजनक समय चुनें।"),
        VocabWord("Negotiate", "नि-गो-शि-एट", "Verb", "बातचीत से तय करना", "We negotiated a fair price.", "हमने एक उचित कीमत तय की।"),
        VocabWord("Strategy", "स्ट्रै-टे-जी", "Noun", "रणनीति", "Our strategy worked very well.", "हमारी रणनीति बहुत अच्छी काम आई।"),
        VocabWord("Efficient", "ए-फ़ि-शेंट", "Adjective", "कुशल / असरदार", "This is a much more efficient method.", "यह कहीं अधिक कुशल तरीका है।"),
        VocabWord("Reliable", "रि-लाय-बल", "Adjective", "भरोसेमंद", "She is a reliable team member.", "वह टीम की एक भरोसेमंद सदस्य है।"),
        VocabWord("Hesitate", "हे-ज़ि-टेट", "Verb", "झिझकना / हिचकिचाना", "Never hesitate to ask questions.", "सवाल पूछने में कभी न झिझकें।"),
        VocabWord("Fluency", "फ्लू-एन-सी", "Noun", "धाराप्रवाह बोलना", "Fluency comes from speaking aloud.", "धाराप्रवाह बोलना ज़ोर से बोलने से आता है।"),
        VocabWord("Appreciate", "अ-प्री-शि-एट", "Verb", "सराहना करना", "I appreciate your support.", "मैं आपके सहयोग की सराहना करता हूँ।"),
        VocabWord("Confirm", "कन-फ़र्म", "Verb", "पुष्टि करना", "Please confirm your availability.", "कृपया अपनी उपलब्धता की पुष्टि करें।"),
        VocabWord("Suggestion", "स-जेस-चन", "Noun", "सुझाव", "That is a very practical suggestion.", "यह एक बहुत व्यावहारिक सुझाव है।"),
        VocabWord("Milestone", "माइल-स्टोन", "Noun", "मील का पत्थर / पड़ाव", "Completing 90 days is a huge milestone.", "90 दिन पूरे करना एक बड़ा पड़ाव है।")
    )

    fun buildDay(day: Int): DailyLesson {
        featuredHigherDays[day]?.let { return it }
        val level = LearningLevel.fromDay(day)
        val topics = if (level == LearningLevel.INTERMEDIATE) intermediateTopics else advancedTopics
        val offsetIndex = if (level == LearningLevel.INTERMEDIATE) (day - 31) % topics.size else (day - 61) % topics.size
        val (titleEn, titleHi) = topics[offsetIndex]

        val startIdx = (day * 3) % higherWordPool.size
        val words = (0 until 10).map { i -> higherWordPool[(startIdx + i) % higherWordPool.size] }

        val grammarFormula = if (level == LearningLevel.INTERMEDIATE) {
            "Subject + have/has/modal + Verb + Context"
        } else {
            "If + Condition, Subject + would/could + Result"
        }

        val explanation = if (level == LearningLevel.INTERMEDIATE) {
            "मध्यम स्तर (Intermediate) में आपका लक्ष्य वाक्यों को जोड़कर स्वाभाविक बातचीत करना है। '$titleHi' का अभ्यास करते समय टेंस (समय) और विनम्र शब्दों पर ध्यान दें।"
        } else {
            "उन्नत स्तर (Advanced) में आप प्रोफेशनल और प्रभावशाली अंग्रेजी सीख रहे हैं। '$titleHi' में स्पष्टता, आत्मविश्वास और सही शब्दावली का प्रयोग करें।"
        }

        return DailyLesson(
            dayNumber = day,
            level = level,
            titleEn = titleEn,
            titleHi = titleHi,
            focusArea = if (level == LearningLevel.INTERMEDIATE) "Fluent Conversation & Grammar" else "Executive & Interview Fluency",
            words = words,
            dailySentences = listOf(
                DailySentence(words[0].englishExample, words[0].hindiExample),
                DailySentence(words[1].englishExample, words[1].hindiExample),
                DailySentence(words[2].englishExample, words[2].hindiExample),
                DailySentence(words[3].englishExample, words[3].hindiExample)
            ),
            grammar = GrammarLesson(
                category = titleEn,
                titleEn = "$titleEn — Mastery",
                titleHi = "$titleHi — मुख्य नियम",
                explanationHi = explanation,
                formula = grammarFormula,
                examples = listOf(
                    GrammarExample(words[4].englishExample, words[4].hindiExample),
                    GrammarExample(words[5].englishExample, words[5].hindiExample)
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
