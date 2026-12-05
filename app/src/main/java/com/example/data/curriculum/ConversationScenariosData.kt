package com.example.data.curriculum

import com.example.data.model.ConversationScenario
import com.example.data.model.DialogueTurn
import com.example.data.model.LearningLevel

object ConversationScenariosData {

    val allScenarios: List<ConversationScenario> = listOf(
        ConversationScenario(
            id = "introducing_yourself",
            titleEn = "Introducing Yourself",
            titleHi = "अपना परिचय देना",
            level = LearningLevel.BEGINNER,
            iconKey = "person",
            descriptionHi = "पहली बार किसी से मिलने पर आत्मविश्वास से अपना नाम, शहर और काम बताना सीखें।",
            turns = listOf(
                DialogueTurn(
                    speaker = "Mentor",
                    isUserTurn = false,
                    english = "Hello! Nice to meet you. What is your name?",
                    hindi = "नमस्ते! आपसे मिलकर अच्छा लगा। आपका नाम क्या है?"
                ),
                DialogueTurn(
                    speaker = "You",
                    isUserTurn = true,
                    english = "Hello! My name is Rahul. Nice to meet you too.",
                    hindi = "नमस्ते! मेरा नाम राहुल है। आपसे मिलकर मुझे भी अच्छा लगा।",
                    hintHi = "'My name is [आपका नाम]' बोलकर शुरुआत करें।",
                    suggestedReplies = listOf(
                        "Hello! My name is Rahul. Nice to meet you too.",
                        "Hi, I am Priya. Very nice to meet you!"
                    )
                ),
                DialogueTurn(
                    speaker = "Mentor",
                    isUserTurn = false,
                    english = "Where are you from, and what do you do?",
                    hindi = "आप कहाँ से हैं, और आप क्या करते हैं?"
                ),
                DialogueTurn(
                    speaker = "You",
                    isUserTurn = true,
                    english = "I am from Lucknow, and I work in a software company.",
                    hindi = "मैं लखनऊ से हूँ, और मैं एक सॉफ्टवेयर कंपनी में काम करता हूँ।",
                    hintHi = "'I am from...' और 'I work / I am a student' बोलें।",
                    suggestedReplies = listOf(
                        "I am from Delhi, and I am a college student.",
                        "I am from Jaipur, and I work in marketing."
                    )
                ),
                DialogueTurn(
                    speaker = "Mentor",
                    isUserTurn = false,
                    english = "That is wonderful! Why are you learning English?",
                    hindi = "बहुत बढ़िया! आप अंग्रेजी क्यों सीख रहे हैं?"
                ),
                DialogueTurn(
                    speaker = "You",
                    isUserTurn = true,
                    english = "I want to speak English confidently for my career.",
                    hindi = "मैं अपने करियर के लिए आत्मविश्वास से अंग्रेजी बोलना चाहता हूँ।",
                    hintHi = "'I want to speak English...' का अभ्यास करें।",
                    suggestedReplies = listOf(
                        "I want to speak English confidently for my career.",
                        "I am learning English to talk easily with everyone."
                    )
                )
            )
        ),
        ConversationScenario(
            id = "talking_to_friends",
            titleEn = "Talking to Friends",
            titleHi = "दोस्तों से बातचीत",
            level = LearningLevel.BEGINNER,
            iconKey = "group",
            descriptionHi = "दोस्तों के साथ हाल-चाल पूछना, वीकेंड प्लान बनाना और आराम से बात करना।",
            turns = listOf(
                DialogueTurn(
                    speaker = "Friend",
                    isUserTurn = false,
                    english = "Hey! Long time no see. How have you been?",
                    hindi = "अरे! बहुत दिनों बाद मिले। कैसे रहे हो तुम?"
                ),
                DialogueTurn(
                    speaker = "You",
                    isUserTurn = true,
                    english = "I have been doing great! How about you?",
                    hindi = "मैं बहुत अच्छा हूँ! तुम बताओ कैसे हो?",
                    hintHi = "हाल-चाल बताकर सामने वाले से भी पूछें ('How about you?')।",
                    suggestedReplies = listOf(
                        "I have been doing great! How about you?",
                        "Everything is going well, thanks for asking!"
                    )
                ),
                DialogueTurn(
                    speaker = "Friend",
                    isUserTurn = false,
                    english = "I am good too! What are your plans for this weekend?",
                    hindi = "मैं भी ठीक हूँ! इस वीकेंड के लिए तुम्हारे क्या प्लान हैं?"
                ),
                DialogueTurn(
                    speaker = "You",
                    isUserTurn = true,
                    english = "I am planning to watch a movie and relax at home.",
                    hindi = "मैं एक फिल्म देखने और घर पर आराम करने की सोच रहा हूँ।",
                    hintHi = "'I am planning to...' बोलकर अपना प्लान बताएँ।",
                    suggestedReplies = listOf(
                        "I am planning to watch a movie and relax at home.",
                        "Nothing special yet. Would you like to meet for coffee?"
                    )
                )
            )
        ),
        ConversationScenario(
            id = "office_conversations",
            titleEn = "Office Conversations",
            titleHi = "ऑफिस में बातचीत",
            level = LearningLevel.INTERMEDIATE,
            iconKey = "work",
            descriptionHi = "सहकर्मियों और मैनेजर से काम का अपडेट साझा करना और मदद मांगना।",
            turns = listOf(
                DialogueTurn(
                    speaker = "Manager",
                    isUserTurn = false,
                    english = "Good morning! Could you give me a quick update on the client report?",
                    hindi = "सुप्रभात! क्या आप मुझे क्लाइंट रिपोर्ट पर एक छोटा अपडेट दे सकते हैं?"
                ),
                DialogueTurn(
                    speaker = "You",
                    isUserTurn = true,
                    english = "Good morning! I have completed the data section and will send the final file by 4 PM.",
                    hindi = "सुप्रभात! मैंने डेटा वाला भाग पूरा कर लिया है और 4 बजे तक फाइनल फ़ाइल भेज दूँगा।",
                    hintHi = "काम की स्थिति और समय स्पष्ट रूप से बताएँ।",
                    suggestedReplies = listOf(
                        "Good morning! I have completed the data section and will send it by 4 PM.",
                        "I am currently reviewing the numbers and will share it shortly."
                    )
                ),
                DialogueTurn(
                    speaker = "Manager",
                    isUserTurn = false,
                    english = "Sounds great. Do you need any support from the design team?",
                    hindi = "बहुत अच्छा। क्या आपको डिज़ाइन टीम से किसी मदद की ज़रूरत है?"
                ),
                DialogueTurn(
                    speaker = "You",
                    isUserTurn = true,
                    english = "Yes, it would be helpful if they could share the updated charts.",
                    hindi = "जी हाँ, अगर वे अपडेटेड चार्ट साझा कर दें तो बहुत मदद मिलेगी।",
                    hintHi = "'It would be helpful if...' एक विनम्र प्रोफेशनल तरीका है।",
                    suggestedReplies = listOf(
                        "Yes, it would be helpful if they could share the updated charts.",
                        "No, thank you. Everything is on track right now."
                    )
                )
            )
        ),
        ConversationScenario(
            id = "interview_preparation",
            titleEn = "Interview Preparation",
            titleHi = "इंटरव्यू की तैयारी",
            level = LearningLevel.ADVANCED,
            iconKey = "badge",
            descriptionHi = "जॉब इंटरव्यू के सबसे ज़रूरी सवालों का आत्मविश्वास के साथ सटीक जवाब देना।",
            turns = listOf(
                DialogueTurn(
                    speaker = "Interviewer",
                    isUserTurn = false,
                    english = "Welcome! Please tell me about yourself and your key strengths.",
                    hindi = "स्वागत है! कृपया मुझे अपने बारे में और अपनी मुख्य ताकतों के बारे में बताएँ।"
                ),
                DialogueTurn(
                    speaker = "You",
                    isUserTurn = true,
                    english = "Thank you for the opportunity. I am a dedicated professional with strong problem-solving and teamwork skills.",
                    hindi = "इस अवसर के लिए धन्यवाद। मैं समस्या-समाधान और टीमवर्क कौशल वाला एक समर्पित प्रोफेशनल हूँ।",
                    hintHi = "'Thank you for the opportunity' से शुरू करें और 2 strengths गिनवाएँ।",
                    suggestedReplies = listOf(
                        "Thank you for the opportunity. I am a dedicated professional with strong problem-solving skills.",
                        "I have two years of experience and I enjoy learning new technologies quickly."
                    )
                ),
                DialogueTurn(
                    speaker = "Interviewer",
                    isUserTurn = false,
                    english = "Why do you want to join our organization?",
                    hindi = "आप हमारी संस्था से क्यों जुड़ना चाहते हैं?"
                ),
                DialogueTurn(
                    speaker = "You",
                    isUserTurn = true,
                    english = "I admire your company's growth culture, and I believe my skills align well with this role.",
                    hindi = "मैं आपकी कंपनी की विकास संस्कृति की सराहना करता हूँ और मेरा कौशल इस भूमिका के अनुकूल है।",
                    hintHi = "कंपनी की तारीफ़ और अपने कौशल का मेल बताएँ।",
                    suggestedReplies = listOf(
                        "I admire your company's growth culture, and my skills align well with this role.",
                        "I want to contribute my experience to impactful projects here."
                    )
                )
            )
        ),
        ConversationScenario(
            id = "talking_to_customers",
            titleEn = "Talking to Customers",
            titleHi = "ग्राहकों से बात करना",
            level = LearningLevel.INTERMEDIATE,
            iconKey = "support",
            descriptionHi = "ग्राहक की समस्या विनम्रता से सुनना, भरोसा दिलाना और समाधान देना।",
            turns = listOf(
                DialogueTurn(
                    speaker = "Customer",
                    isUserTurn = false,
                    english = "Excuse me, my order arrived late and one item seems to be missing.",
                    hindi = "सुनिए, मेरा ऑर्डर देर से आया है और एक सामान गायब लग रहा है।"
                ),
                DialogueTurn(
                    speaker = "You",
                    isUserTurn = true,
                    english = "I sincerely apologize for the inconvenience. Let me check your order details right away.",
                    hindi = "असुविधा के लिए मैं तहे दिल से माफ़ी चाहता हूँ। मैं अभी आपके ऑर्डर की जानकारी देखता हूँ।",
                    hintHi = "पहले विनम्रता से माफ़ी माँगें फिर मदद का भरोसा दें।",
                    suggestedReplies = listOf(
                        "I sincerely apologize for the inconvenience. Let me check your order right away.",
                        "I am very sorry to hear that. Please share your order number so I can help."
                    )
                ),
                DialogueTurn(
                    speaker = "Customer",
                    isUserTurn = false,
                    english = "Thank you. When can I expect the replacement?",
                    hindi = "धन्यवाद। मुझे नया सामान कब तक मिल सकता है?"
                ),
                DialogueTurn(
                    speaker = "You",
                    isUserTurn = true,
                    english = "We will arrange a priority delivery by tomorrow evening at no extra cost.",
                    hindi = "हम बिना किसी अतिरिक्त शुल्क के कल शाम तक प्राथमिकता पर डिलीवरी करा देंगे।",
                    hintHi = "सटीक समय और समाधान बताएँ।",
                    suggestedReplies = listOf(
                        "We will arrange a priority delivery by tomorrow evening at no extra cost.",
                        "Your replacement is confirmed and will arrive within 24 hours."
                    )
                )
            )
        ),
        ConversationScenario(
            id = "shopping_conversations",
            titleEn = "Shopping Conversations",
            titleHi = "शॉपिंग / खरीदारी की बातचीत",
            level = LearningLevel.BEGINNER,
            iconKey = "shopping",
            descriptionHi = "दुकान में साइज, रंग, कीमत और छूट के बारे में सहजता से बात करना।",
            turns = listOf(
                DialogueTurn(
                    speaker = "Shopkeeper",
                    isUserTurn = false,
                    english = "Hello! Welcome to our store. What are you looking for today?",
                    hindi = "नमस्ते! हमारी दुकान में स्वागत है। आज आप क्या देख रहे हैं?"
                ),
                DialogueTurn(
                    speaker = "You",
                    isUserTurn = true,
                    english = "Hello, I am looking for a formal blue shirt in medium size.",
                    hindi = "नमस्ते, मुझे मीडियम साइज़ में एक फॉर्मल नीली शर्ट चाहिए।",
                    hintHi = "'I am looking for...' बोलकर अपनी पसंद बताएँ।",
                    suggestedReplies = listOf(
                        "Hello, I am looking for a formal blue shirt in medium size.",
                        "Hi, could you show me some casual jackets please?"
                    )
                ),
                DialogueTurn(
                    speaker = "Shopkeeper",
                    isUserTurn = false,
                    english = "Sure, here is a great collection. Would you like to try one on?",
                    hindi = "ज़रूर, यह अच्छा कलेक्शन है। क्या आप एक पहनकर देखना चाहेंगे?"
                ),
                DialogueTurn(
                    speaker = "You",
                    isUserTurn = true,
                    english = "Yes, please! Where is the trial room, and how much does this cost?",
                    hindi = "जी हाँ, कृपया! ट्रायल रूम कहाँ है, और इसकी कीमत कितनी है?",
                    hintHi = "कीमत पूछने के लिए 'How much does this cost?' बोलें।",
                    suggestedReplies = listOf(
                        "Yes, please! Where is the trial room, and how much does this cost?",
                        "Yes, this fits well. Can I pay by UPI or card?"
                    )
                )
            )
        ),
        ConversationScenario(
            id = "travelling_conversations",
            titleEn = "Travelling Conversations",
            titleHi = "यात्रा के दौरान बातचीत",
            level = LearningLevel.BEGINNER,
            iconKey = "flight",
            descriptionHi = "एयरपोर्ट, रेलवे स्टेशन, होटल और रास्ते पूछने की व्यावहारिक अंग्रेजी।",
            turns = listOf(
                DialogueTurn(
                    speaker = "Receptionist",
                    isUserTurn = false,
                    english = "Good evening! Welcome to Horizon Hotel. How may I assist you?",
                    hindi = "शुभ संध्या! होराइज़न होटल में स्वागत है। मैं आपकी क्या सहायता कर सकता हूँ?"
                ),
                DialogueTurn(
                    speaker = "You",
                    isUserTurn = true,
                    english = "Good evening! I have a room reservation under the name Sharma.",
                    hindi = "शुभ संध्या! मेरे नाम शर्मा से एक कमरे की बुकिंग है।",
                    hintHi = "'I have a reservation under the name...' बोलें।",
                    suggestedReplies = listOf(
                        "Good evening! I have a room reservation under the name Sharma.",
                        "Hello, do you have a single room available for two nights?"
                    )
                ),
                DialogueTurn(
                    speaker = "Receptionist",
                    isUserTurn = false,
                    english = "Yes, I found your booking! Your room is on the fourth floor. Breakfast starts at 7 AM.",
                    hindi = "जी, आपकी बुकिंग मिल गई! आपका कमरा चौथी मंज़िल पर है। नाश्ता सुबह 7 बजे शुरू होता है।"
                ),
                DialogueTurn(
                    speaker = "You",
                    isUserTurn = true,
                    english = "Thank you! Could you also tell me how to reach the nearest metro station?",
                    hindi = "धन्यवाद! क्या आप यह भी बता सकते हैं कि सबसे नज़दीकी मेट्रो स्टेशन कैसे पहुँचूँ?",
                    hintHi = "रास्ता पूछने के लिए 'Could you tell me how to reach...' का प्रयोग करें।",
                    suggestedReplies = listOf(
                        "Thank you! Could you also tell me how to reach the nearest metro station?",
                        "Thanks! What is the Wi-Fi password for the room?"
                    )
                )
            )
        ),
        ConversationScenario(
            id = "phone_conversations",
            titleEn = "Phone Conversations",
            titleHi = "फ़ोन पर बातचीत",
            level = LearningLevel.INTERMEDIATE,
            iconKey = "phone",
            descriptionHi = "कॉल उठाना, स्पष्ट न सुनाई देने पर दोबारा पूछना और विनम्रता से कॉल समाप्त करना।",
            turns = listOf(
                DialogueTurn(
                    speaker = "Caller",
                    isUserTurn = false,
                    english = "Hello, am I speaking with Ananya? This is Vikram calling from HR.",
                    hindi = "नमस्ते, क्या मेरी बात अनन्या से हो रही है? मैं एचआर से विक्रम बोल रहा हूँ।"
                ),
                DialogueTurn(
                    speaker = "You",
                    isUserTurn = true,
                    english = "Yes, speaking! Hello Vikram, how can I help you today?",
                    hindi = "जी हाँ, मैं ही बोल रही हूँ! नमस्ते विक्रम, आज मैं आपकी क्या मदद कर सकती हूँ?",
                    hintHi = "फ़ोन पर 'Yes, speaking!' सबसे स्वाभाविक जवाब है।",
                    suggestedReplies = listOf(
                        "Yes, speaking! Hello Vikram, how can I help you today?",
                        "Yes, this is Ananya. Sorry, your voice is breaking slightly."
                    )
                ),
                DialogueTurn(
                    speaker = "Caller",
                    isUserTurn = false,
                    english = "I wanted to confirm if you are available for a call tomorrow at 11 AM.",
                    hindi = "मैं पुष्टि करना चाहता था कि क्या आप कल सुबह 11 बजे कॉल के लिए उपलब्ध हैं।"
                ),
                DialogueTurn(
                    speaker = "You",
                    isUserTurn = true,
                    english = "Yes, 11 AM works perfectly for me. Thank you for calling!",
                    hindi = "जी हाँ, सुबह 11 बजे मेरे लिए बिल्कुल ठीक है। कॉल करने के लिए धन्यवाद!",
                    hintHi = "'Works perfectly for me' का अर्थ है 'मेरे लिए बिल्कुल सही समय है'।" ,
                    suggestedReplies = listOf(
                        "Yes, 11 AM works perfectly for me. Thank you for calling!",
                        "Could we reschedule it to 2 PM? I have another meeting at 11."
                    )
                )
            )
        ),
        ConversationScenario(
            id = "professional_communication",
            titleEn = "Professional Communication",
            titleHi = "प्रोफेशनल कम्युनिकेशन",
            level = LearningLevel.ADVANCED,
            iconKey = "business",
            descriptionHi = "मीटिंग में विचार रखना, प्रोजेक्ट की समीक्षा करना और नेतृत्व भरी भाषा बोलना।",
            turns = listOf(
                DialogueTurn(
                    speaker = "Director",
                    isUserTurn = false,
                    english = "Thanks everyone for joining. What are your thoughts on our new launch timeline?",
                    hindi = "सभी का जुड़ने के लिए धन्यवाद। हमारी नई लॉन्च समय-सीमा पर आपके क्या विचार हैं?"
                ),
                DialogueTurn(
                    speaker = "You",
                    isUserTurn = true,
                    english = "From my perspective, the timeline looks ambitious, so I suggest adding a two-day buffer for testing.",
                    hindi = "मेरे नज़रिये से यह समय-सीमा थोड़ी तेज़ है, इसलिए मैं टेस्टिंग के लिए दो दिन का अतिरिक्त समय जोड़ने का सुझाव देता हूँ।",
                    hintHi = "सुझाव देने के लिए 'From my perspective... I suggest...' बोलें।",
                    suggestedReplies = listOf(
                        "From my perspective, I suggest adding a two-day buffer for quality testing.",
                        "I agree with the plan, provided all teams finalize their tasks by Wednesday."
                    )
                ),
                DialogueTurn(
                    speaker = "Director",
                    isUserTurn = false,
                    english = "That is a very valid point. Can you coordinate with QA and share an updated schedule?",
                    hindi = "यह बहुत सही बात है। क्या आप QA टीम के साथ तालमेल करके नया शेड्यूल साझा कर सकते हैं?"
                ),
                DialogueTurn(
                    speaker = "You",
                    isUserTurn = true,
                    english = "Certainly. I will align with them today and circulate the updated plan by end of day.",
                    hindi = "बिल्कुल। मैं आज ही उनसे बात करके दिन के अंत तक अपडेटेड योजना भेज दूँगा।",
                    hintHi = "'Certainly' और 'by end of day' बहुत प्रोफेशनल शब्द हैं।",
                    suggestedReplies = listOf(
                        "Certainly. I will align with them today and share the updated plan by end of day.",
                        "Sure, I will take ownership of this and update everyone tomorrow morning."
                    )
                )
            )
        )
    )
}
