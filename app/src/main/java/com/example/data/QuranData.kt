package com.example.data

data class Ayah(
    val number: Int,
    val arabic: String,
    val bengali: String
)

data class Surah(
    val id: Int,
    val nameArabic: String,
    val nameBengali: String,
    val meaningBengali: String,
    val totalAyahs: Int,
    val type: String, // "মাক্কী" / "মাদানী"
    val audioUrl: String,
    val ayahs: List<Ayah>
)

object QuranData {
    val surahs: List<Surah> = listOf(
        Surah(
            id = 1,
            nameArabic = "الفَاتِحة",
            nameBengali = "আল-ফাতিহা",
            meaningBengali = "সূচনা",
            totalAyahs = 7,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/001.mp3",
            ayahs = listOf(
                Ayah(1, "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ", "পরম করুণাময় অসীম দয়ালু আল্লাহর নামে (শুরু করছি)।"),
                Ayah(2, "الْحَمْدُ لِلَّهِ رَبِّ الْعَالَمِينَ", "সকল প্রশংসা মহাবিশ্বের প্রতিপালক আল্লাহরই জন্য,"),
                Ayah(3, "الرَّحْمَٰنِ الرَّحِيمِ", "যিনি পরম করুণাময়, অসীম দয়ালু,"),
                Ayah(4, "مَالِكِ يَوْمِ الدِّينِ", "যিনি বিচার দিবসের অধিপতি।"),
                Ayah(5, "إِيَّاكَ نَعْبُدُ وَإِيَّاكَ نَسْتَعِينُ", "আমরা কেবল তোমারই ইবাদত করি এবং কেবল তোমারই সাহায্য প্রার্থনা করি।"),
                Ayah(6, "اهْدِنَا الصِّرَاطَ الْمُسْتَقِيمَ", "আমাদের সরল সঠিক পথ প্রদর্শন করুন,"),
                Ayah(7, "صِرَاطَ الَّذِينَ أَنْعَمْتَ عَلَيْهِمْ غَيْرِ الْمَغْضُوبِ عَلَيْهِمْ وَلَا الضَّالِّينَ", "তাদের পথ, যাদের আপনি অনুগ্রহ দান করেছেন; তাদের পথ নয় যারা ক্রোধের শিকার এবং পথভ্রষ্টও নয়।")
            )
        ),
        Surah(
            id = 2,
            nameArabic = "البَقَرَة",
            nameBengali = "আল-বাকারা",
            meaningBengali = "গাভী",
            totalAyahs = 286,
            type = "মাদানী",
            audioUrl = "https://server8.mp3quran.net/afs/002.mp3",
            ayahs = listOf(
                Ayah(1, "الم", "আলিফ-লাম-মীম।"),
                Ayah(2, "ذَٰلِكَ الْكِتَابُ لَا رَيْبَ ۛ فِيهِ ۛ هُدًى لِّلْمُتَّقِينَ", "এ সেই কিতাব, যাতে কোনো সন্দেহ নেই; এটি মুত্তাকীদের জন্য পথপ্রদর্শক।"),
                Ayah(3, "الَّذِينَ يُؤْمِنُونَ بِالْغَيْبِ وَيُقِيمُونَ الصَّلَاةَ وَمِمَّا رَزَقْنَاهُمْ يُنفِقُونَ", "যারা অদৃশ্যে বিশ্বাস করে, সালাত কায়েম করে এবং আমি যা রিযিক দিয়েছি তা থেকে ব্যয় করে।"),
                Ayah(255, "اللَّهُ لَا إِلَٰهَ إِلَّا هُوَ الْحَيُّ الْقَيُّومُ ۚ لَا تَأْخُذُهُ سِنَةٌ وَلَا نَوْمٌ", "আল্লাহ, তিনি ছাড়া কোনো সত্য উপাস্য নেই, তিনি চিরঞ্জীব, সর্বসত্তার ধারক। তন্দ্রা বা নিদ্রা তাঁকে স্পর্শ করে না।")
            )
        ),
        Surah(
            id = 3,
            nameArabic = "آل عِمْرَان",
            nameBengali = "আলে ইমরান",
            meaningBengali = "ইমরানের পরিবার",
            totalAyahs = 200,
            type = "মাদানী",
            audioUrl = "https://server8.mp3quran.net/afs/003.mp3",
            ayahs = listOf(
                Ayah(1, "الم", "আলিফ-লাম-মীম।"),
                Ayah(2, "اللَّهُ لَا إِلَٰهَ إِلَّا هُوَ الْحَيُّ الْقَيُّومُ", "আল্লাহ, তিনি ছাড়া কোনো উপাস্য নেই, তিনি চিরঞ্জীব, চিরস্থায়ী।"),
                Ayah(3, "نَزَّلَ عَلَيْكَ الْكِتَابَ بِالْحَقِّ مُصَدِّقًا لِّمَا بَيْنَ يَدَيْهِ", "তিনি সত্যসহ আপনার প্রতি কিতাব নাজিল করেছেন, যা পূর্ববর্তী কিতাবসমূহের সত্যায়নকারী।")
            )
        ),
        Surah(
            id = 4,
            nameArabic = "النِّسَاء",
            nameBengali = "আন-নিসা",
            meaningBengali = "নারী",
            totalAyahs = 176,
            type = "মাদানী",
            audioUrl = "https://server8.mp3quran.net/afs/004.mp3",
            ayahs = listOf(
                Ayah(1, "يَا أَيُّهَا النَّاسُ اتَّقُوا رَبَّكُمُ الَّذِي خَلَقَكُم مِّن نَّفْسٍ وَاحِدَةٍ", "হে মানবজাতি! তোমরা তোমাদের প্রতিপালককে ভয় কর, যিনি তোমাদের এক ব্যক্তি হতে সৃষ্টি করেছেন।"),
                Ayah(103, "إِنَّ الصَّلَاةَ كَانَتْ عَلَى الْمُؤْمِنِينَ كِتَابًا مَّوْقُوتًا", "নিশ্চয় সালাত মুমিনদের ওপর নির্দিষ্ট সময়ে ফরজ করা হয়েছে।")
            )
        ),
        Surah(
            id = 5,
            nameArabic = "المَائِدَة",
            nameBengali = "আল-মায়িদাহ",
            meaningBengali = "খাদ্য পরিবেশিত টেবিল",
            totalAyahs = 120,
            type = "মাদানী",
            audioUrl = "https://server8.mp3quran.net/afs/005.mp3",
            ayahs = listOf(
                Ayah(1, "يَا أَيُّهَا الَّذِينَ آمَنُوا أَوْفُوا بِالْعُقُودِ", "হে মুমিনগণ! তোমরা প্রতিশ্রুতিসমূহ পূর্ণ কর।"),
                Ayah(3, "الْيَوْمَ أَكْمَلْتُ لَكُمْ دِينَكُمْ وَأَتْمَمْتُ عَلَيْكُمْ نِعْمَتِي", "আজ আমি তোমাদের জন্য তোমাদের দ্বীনকে পূর্ণাঙ্গ করলাম এবং তোমাদের ওপর আমার নেয়ামত সম্পূর্ণ করলাম।")
            )
        ),
        Surah(
            id = 6,
            nameArabic = "الأَنْعَام",
            nameBengali = "আল-আনআম",
            meaningBengali = "গৃহপালিত পশু",
            totalAyahs = 165,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/006.mp3",
            ayahs = listOf(
                Ayah(1, "الْحَمْدُ لِلَّهِ الَّذِي خَلَقَ السَّمَاوَاتِ وَالْأَرْضَ وَجَعَلَ الظُّلُمَاتِ وَالنُّورَ", "সকল প্রশংসা আল্লাহর, যিনি নভোমণ্ডল ও ভূমণ্ডল সৃষ্টি করেছেন এবং অন্ধকার ও আলোকের উৎপত্তি করেছেন।")
            )
        ),
        Surah(
            id = 7,
            nameArabic = "الأَعْرَاف",
            nameBengali = "আল-আরাফ",
            meaningBengali = "সর্বোচ্চ স্থান",
            totalAyahs = 206,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/007.mp3",
            ayahs = listOf(
                Ayah(1, "المص", "আলিফ-লাম-মীম-সাদ।"),
                Ayah(2, "كِتَابٌ أُنزِلَ إِلَيْكَ فَلَا يَكُن فِي صَدْرِكَ حَرَجٌ مِّنْهُ", "এটি এক কিতাব, যা আপনার প্রতি অবতীর্ণ হয়েছে, সুতরাং এ নিয়ে আপনার মনে কোনো দ্বিধা থাকা উচিত নয়।")
            )
        ),
        Surah(
            id = 8,
            nameArabic = "الأَنْفَال",
            nameBengali = "আল-আনফাল",
            meaningBengali = "যুদ্ধলব্ধ সম্পদ",
            totalAyahs = 75,
            type = "মাদানী",
            audioUrl = "https://server8.mp3quran.net/afs/008.mp3",
            ayahs = listOf(
                Ayah(1, "يَسْأَلُونَكَ عَنِ الْأَنفَالِ ۖ قُلِ الْأَنفَالُ لِلَّهِ وَالرَّسُولِ", "তারা আপনাকে যুদ্ধলব্ধ সম্পদ সম্পর্কে জিজ্ঞেস করে; বলুন, যুদ্ধলব্ধ সম্পদ আল্লাহ ও তাঁর রাসূলের।")
            )
        ),
        Surah(
            id = 9,
            nameArabic = "التَّوْبَة",
            nameBengali = "আত-তাওবাহ",
            meaningBengali = "অনুশোচনা",
            totalAyahs = 129,
            type = "মাদানী",
            audioUrl = "https://server8.mp3quran.net/afs/009.mp3",
            ayahs = listOf(
                Ayah(1, "بَرَاءَةٌ مِّنَ اللَّهِ وَرَسُولِهِ إِلَى الَّذِينَ عَاهَدتُّم مِّنَ الْمُشْرِكِينَ", "আল্লাহ ও তাঁর রাসূলের পক্ষ থেকে সম্পর্কচ্ছেদের ঘোষণা ঐ মুশরিকদের প্রতি, যাদের সাথে তোমরা চুক্তিতে আবদ্ধ হয়েছিলে।")
            )
        ),
        Surah(
            id = 10,
            nameArabic = "يُونُس",
            nameBengali = "ইউনুস",
            meaningBengali = "ইউনুস (আ.)",
            totalAyahs = 109,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/010.mp3",
            ayahs = listOf(
                Ayah(1, "الر ۚ تِلْكَ آيَاتُ الْكِتَابِ الْحَكِيمِ", "আলিফ-লাম-রা; এগুলো প্রজ্ঞাময় কিতাবের আয়াত।")
            )
        ),
        Surah(
            id = 11,
            nameArabic = "هُود",
            nameBengali = "হুদ",
            meaningBengali = "হুদ (আ.)",
            totalAyahs = 123,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/011.mp3",
            ayahs = listOf(
                Ayah(1, "الر ۚ كِتَابٌ أُحْكِمَتْ آيَاتُهُ ثُمَّ فُصِّلَتْ مِن لَّدُنْ حَكِيمٍ خَبِيرٍ", "আলিফ-লাম-রা; এটি এমন কিতাব, যার আয়াতসমূহ সুপ্রতিষ্ঠিত, অতঃপর প্রজ্ঞাময় সর্বজ্ঞ সত্তার পক্ষ থেকে বিশদভাবে বর্ণিত।")
            )
        ),
        Surah(
            id = 12,
            nameArabic = "يُوسُف",
            nameBengali = "ইউসুফ",
            meaningBengali = "ইউসুফ (আ.)",
            totalAyahs = 111,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/012.mp3",
            ayahs = listOf(
                Ayah(1, "الر ۚ تِلْكَ آيَاتُ الْكِتَابِ الْمُبِينِ", "আলিফ-লাম-রা; এগুলো সুস্পষ্ট কিতাবের আয়াত।"),
                Ayah(3, "نَحْنُ نَقُصُّ عَلَيْكَ أَحْسَنَ الْقَصَصِ", "আমরা আপনার কাছে সর্বোত্তম কাহিনী বর্ণনা করছি।")
            )
        ),
        Surah(
            id = 13,
            nameArabic = "الرَّعْد",
            nameBengali = "আর-রাদ",
            meaningBengali = "বজ্রনাদ",
            totalAyahs = 43,
            type = "মাদানী",
            audioUrl = "https://server8.mp3quran.net/afs/013.mp3",
            ayahs = listOf(
                Ayah(1, "المر ۚ تِلْكَ آيَاتُ الْكِتَابِ", "আলিফ-লাম-মীম-রা; এগুলো কিতাবের আয়াত।"),
                Ayah(28, "أَلَا بِذِكْرِ اللَّهِ تَطْمَئِنُّ الْقُلُوبُ", "জেনে রাখো, আল্লাহর স্মরণের মাধ্যমেই অন্তরসমূহ প্রশান্ত হয়।")
            )
        ),
        Surah(
            id = 14,
            nameArabic = "إِبْرَاهِيم",
            nameBengali = "ইবরাহীম",
            meaningBengali = "ইবরাহীম (আ.)",
            totalAyahs = 52,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/014.mp3",
            ayahs = listOf(
                Ayah(1, "الر ۚ كِتَابٌ أَنزَلْنَاهُ إِلَيْكَ لِتُخْرِجَ النَّاسَ مِنَ الظُّلُمَاتِ إِلَى النُّورِ", "আলিফ-লাম-রা; এ কিতাব আপনার প্রতি অবতীর্ণ করেছি, যাতে মানুষকে অন্ধকার হতে আলোর পথে বের করে আনেন।")
            )
        ),
        Surah(
            id = 15,
            nameArabic = "الحِجْر",
            nameBengali = "আল-হিজর",
            meaningBengali = "পাথুরে পাহাড়",
            totalAyahs = 99,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/015.mp3",
            ayahs = listOf(
                Ayah(1, "الر ۚ تِلْكَ آيَاتُ الْكِتَابِ وَقُرْآنٍ مُّبِينٍ", "আলিফ-লাম-রা; এগুলো কিতাবের ও সুস্পষ্ট কুরআনের আয়াত।"),
                Ayah(9, "إِنَّا نَحْنُ نَزَّلْنَا الذِّكْرَ وَإِنَّا لَهُ لَحَافِظُونَ", "নিশ্চয় আমিই এ উপদেশগ্রন্থ (কুরআন) অবতীর্ণ করেছি এবং আমিই এর সংরক্ষক।")
            )
        ),
        Surah(
            id = 16,
            nameArabic = "النَّحْل",
            nameBengali = "আন-নাহল",
            meaningBengali = "মৌমাছি",
            totalAyahs = 128,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/016.mp3",
            ayahs = listOf(
                Ayah(1, "أَتَىٰ أَمْرُ اللَّهِ فَلَا تَسْتَعْجِلُوهُ", "আল্লাহর নির্দেশ এসে গেছে, কাজেই এর জন্য তাড়াহুড়া করো না।")
            )
        ),
        Surah(
            id = 17,
            nameArabic = "الإِسْرَاء",
            nameBengali = "আল-ইসরা",
            meaningBengali = "নৈশ ভ্রমণ",
            totalAyahs = 111,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/017.mp3",
            ayahs = listOf(
                Ayah(1, "سُبْحَانَ الَّذِي أَسْرَىٰ بِعَبْدِهِ لَيْلًا مِّنَ الْمَسْجِدِ الْحَرَامِ إِلَى الْمَسْجِدِ الْأَقْصَى", "পবিত্র ও মহিমাময় সত্তা তিনি, যিনি স্বীয় বান্দাকে রাতে ভ্রমণ করিয়েছিলেন মসজিদুল হারাম থেকে মসজিদুল আকসা পর্যন্ত।")
            )
        ),
        Surah(
            id = 18,
            nameArabic = "الكَهْف",
            nameBengali = "আল-কাহফ",
            meaningBengali = "গুহা",
            totalAyahs = 110,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/018.mp3",
            ayahs = listOf(
                Ayah(1, "الْحَمْدُ لِلَّهِ الَّذِي أَنزَلَ عَلَىٰ عَبْدِهِ الْكِتَابَ وَلَمْ يَجْعَل لَّهُ عِوَجًا", "সকল প্রশংসা আল্লাহর, যিনি তাঁর বান্দার প্রতি কিতাব অবতীর্ণ করেছেন এবং তাতে কোনো বক্রতা রাখেননি।"),
                Ayah(10, "إِذْ أَوَى الْفِتْيَةُ إِلَى الْكَهْفِ فَقَالُوا رَبَّنَا آتِنَا مِن لَّدُنكَ رَحْمَةً", "যখন যুবকেরা গুহায় আশ্রয় নিল, তখন তারা বলল: হে আমাদের প্রতিপালক! আপনার নিকট হতে আমাদের অনুগ্রহ দান করুন।")
            )
        ),
        Surah(
            id = 19,
            nameArabic = "مَرْيَم",
            nameBengali = "মারইয়াম",
            meaningBengali = "মারইয়াম (আ.)",
            totalAyahs = 98,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/019.mp3",
            ayahs = listOf(
                Ayah(1, "كهيعص", "কাফ-হা-ইয়া-আইন-সোয়াদ।"),
                Ayah(2, "ذِكْرُ رَحْمَتِ رَبِّكَ عَبْدَهُ زَكَرِيَّا", "এটি আপনার প্রতিপালকের অনুগ্রহের বিবরণ তাঁর বান্দা যাকারিয়ার প্রতি।")
            )
        ),
        Surah(
            id = 20,
            nameArabic = "طه",
            nameBengali = "ত্ব-হা",
            meaningBengali = "ত্বাহা",
            totalAyahs = 135,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/020.mp3",
            ayahs = listOf(
                Ayah(1, "طه", "ত্বা-হা।"),
                Ayah(2, "مَا أَنزَلْنَا عَلَيْكَ الْقُرْآنَ لِتَشْقَىٰ", "আপনাকে কষ্ট দেওয়ার জন্য আমি আপনার ওপর কুরআন অবতীর্ণ করিনি।")
            )
        ),
        Surah(
            id = 21,
            nameArabic = "الأَنْبِيَاء",
            nameBengali = "আল-আম্বিয়া",
            meaningBengali = "নবীগণ",
            totalAyahs = 112,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/021.mp3",
            ayahs = listOf(
                Ayah(1, "اقْتَرَبَ لِلنَّاسِ حِسَابُهُمْ وَهُمْ فِي غَفْلَةٍ مُّعْرِضُونَ", "মানুষের হিসাব-নিকাশের সময় সন্নিকট, অথচ তারা উদাসীনতায় মুখ ফিরিয়ে আছে।")
            )
        ),
        Surah(
            id = 22,
            nameArabic = "الحَجّ",
            nameBengali = "আল-হাজ্জ",
            meaningBengali = "তীর্থযাত্রা",
            totalAyahs = 78,
            type = "মাদানী",
            audioUrl = "https://server8.mp3quran.net/afs/022.mp3",
            ayahs = listOf(
                Ayah(1, "يَا أَيُّهَا النَّاسُ اتَّقُوا رَبَّكُمْ ۚ إِنَّ زَلْزَلَةَ السَّاعَةِ شَيْءٌ عَظِيمٌ", "হে মানবজাতি! তোমরা তোমাদের প্রতিপালককে ভয় কর; নিশ্চয় কিয়ামতের প্রকম্পন এক ভয়াবহ ব্যাপার।")
            )
        ),
        Surah(
            id = 23,
            nameArabic = "المُؤْمِنُون",
            nameBengali = "আল-মুমিনুন",
            meaningBengali = "বিশ্বাসীগণ",
            totalAyahs = 118,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/023.mp3",
            ayahs = listOf(
                Ayah(1, "قَدْ أَفْلَحَ الْمُؤْمِنُونَ", "নিশ্চয় মুমিনগণ সফলকাম হয়েছে,"),
                Ayah(2, "الَّذِينَ هُمْ فِي صَلَاتِهِمْ خَاشِعُونَ", "যারা নিজেদের সালাতে বিনম্র ও একাগ্র।")
            )
        ),
        Surah(
            id = 24,
            nameArabic = "النُّور",
            nameBengali = "আন-নূর",
            meaningBengali = "জ্যোতি",
            totalAyahs = 64,
            type = "মাদানী",
            audioUrl = "https://server8.mp3quran.net/afs/024.mp3",
            ayahs = listOf(
                Ayah(35, "اللَّهُ نُورُ السَّمَاوَاتِ وَالْأَرْضِ", "আল্লাহ আসমান ও জমিনের জ্যোতি।")
            )
        ),
        Surah(
            id = 25,
            nameArabic = "الفُرْقَان",
            nameBengali = "আল-ফুরকান",
            meaningBengali = "মানদণ্ড",
            totalAyahs = 77,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/025.mp3",
            ayahs = listOf(
                Ayah(1, "تَبَارَكَ الَّذِي نَزَّلَ الْفُرْقَانَ عَلَىٰ عَبْدِهِ لِيَكُونَ لِلْعَالَمِينَ نَذِيرًا", "বরকতময় তিনি, যিনি তাঁর বান্দার ওপর ফুরকান অবতীর্ণ করেছেন, যাতে তিনি বিশ্বজগতের জন্য সতর্ককারী হতে পারেন।")
            )
        ),
        Surah(
            id = 26,
            nameArabic = "الشُّعَرَاء",
            nameBengali = "আশ-শুআরা",
            meaningBengali = "কবিগণ",
            totalAyahs = 227,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/026.mp3",
            ayahs = listOf(
                Ayah(1, "طسم", "ত্বা-সীন-মীম।")
            )
        ),
        Surah(
            id = 27,
            nameArabic = "النَّمْل",
            nameBengali = "আন-নামল",
            meaningBengali = "পিঁপড়া",
            totalAyahs = 93,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/027.mp3",
            ayahs = listOf(
                Ayah(1, "طس ۚ تِلْكَ آيَاتُ الْقُرْآنِ وَكِتَابٍ مُّبِينٍ", "ত্বা-সীন; এগুলো কুরআন এবং সুস্পষ্ট কিতাবের আয়াত।")
            )
        ),
        Surah(
            id = 28,
            nameArabic = "القَصَص",
            nameBengali = "আল-কাসাস",
            meaningBengali = "কাহিনী",
            totalAyahs = 88,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/028.mp3",
            ayahs = listOf(
                Ayah(1, "طسم", "ত্বা-সীন-মীম।")
            )
        ),
        Surah(
            id = 29,
            nameArabic = "العَنْكَبُوت",
            nameBengali = "আল-আনকাবুত",
            meaningBengali = "মাকড়সা",
            totalAyahs = 69,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/029.mp3",
            ayahs = listOf(
                Ayah(1, "الم", "আলিফ-লাম-মীম।"),
                Ayah(45, "إِنَّ الصَّلَاةَ تَنْهَىٰ عَنِ الْفَحْشَاءِ وَالْمُنكَرِ", "নিশ্চয় সালাত অশ্লীল ও গর্হিত কাজ থেকে বিরত রাখে।")
            )
        ),
        Surah(
            id = 30,
            nameArabic = "الرُّوم",
            nameBengali = "আর-রূম",
            meaningBengali = "রোমান জাতি",
            totalAyahs = 60,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/030.mp3",
            ayahs = listOf(
                Ayah(1, "الم", "আলিফ-লাম-মীম।"),
                Ayah(2, "غُلِبَتِ الرُّومُ", "রোমানরা পরাজিত হয়েছে।")
            )
        ),
        Surah(
            id = 31,
            nameArabic = "لُقْمَان",
            nameBengali = "লুকমান",
            meaningBengali = "লুকমান (আ.)",
            totalAyahs = 34,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/031.mp3",
            ayahs = listOf(
                Ayah(1, "الم", "আলিফ-লাম-মীম।")
            )
        ),
        Surah(
            id = 32,
            nameArabic = "السَّجْدَة",
            nameBengali = "আস-সাজদাহ",
            meaningBengali = "সিজদা",
            totalAyahs = 30,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/032.mp3",
            ayahs = listOf(
                Ayah(1, "الم", "আলিফ-লাম-মীম।"),
                Ayah(2, "تَنزِيلُ الْكِتَابِ لَا رَيْبَ فِيهِ مِن رَّبِّ الْعَالَمِينَ", "এ কিতাব বিশ্বজগতের প্রতিপালকের পক্ষ থেকে অবতীর্ণ, এতে কোনো সন্দেহ নেই।")
            )
        ),
        Surah(
            id = 33,
            nameArabic = "الأَحْزَاب",
            nameBengali = "আল-আহযাব",
            meaningBengali = "সম্মিলিত বাহিনী",
            totalAyahs = 73,
            type = "মাদানী",
            audioUrl = "https://server8.mp3quran.net/afs/033.mp3",
            ayahs = listOf(
                Ayah(56, "إِنَّ اللَّهَ وَمَلَائِكَتَهُ يُصَلُّونَ عَلَى النَّبِيِّ", "নিশ্চয় আল্লাহ ও তাঁর ফেরেশতাগণ নবীর প্রতি দরূদ প্রেরণ করেন।")
            )
        ),
        Surah(
            id = 34,
            nameArabic = "سَبَأ",
            nameBengali = "সাবা",
            meaningBengali = "সাবা জাতি",
            totalAyahs = 54,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/034.mp3",
            ayahs = listOf(
                Ayah(1, "الْحَمْدُ لِلَّهِ الَّذِي لَهُ مَا فِي السَّمَاوَاتِ وَمَا فِي الْأَرْضِ", "সকল প্রশংসা আল্লাহরই, আসমান ও জমিনে যা কিছু আছে সবই তাঁর।")
            )
        ),
        Surah(
            id = 35,
            nameArabic = "فَاطِر",
            nameBengali = "ফাতির",
            meaningBengali = "স্রষ্টা",
            totalAyahs = 45,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/035.mp3",
            ayahs = listOf(
                Ayah(1, "الْحَمْدُ لِلَّهِ فَاطِرِ السَّمَاوَاتِ وَالْأَرْضِ", "সকল প্রশংসা আল্লাহর, যিনি আসমান ও জমিনের আদি স্রষ্টা।")
            )
        ),
        Surah(
            id = 36,
            nameArabic = "يس",
            nameBengali = "ইয়াসীন",
            meaningBengali = "কুরআনের হৃৎপিণ্ড",
            totalAyahs = 83,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/036.mp3",
            ayahs = listOf(
                Ayah(1, "يس", "ইয়া-সীন।"),
                Ayah(2, "وَالْقُرْآنِ الْحَكِيمِ", "প্রজ্ঞাময় কুরআনের শপথ,"),
                Ayah(3, "إِنَّكَ لَمِنَ الْمُرْسَلِينَ", "নিশ্চয় আপনি রাসূলদের অন্তর্ভুক্ত,"),
                Ayah(4, "عَلَىٰ صِرَاطٍ مُّسْتَقِيمٍ", "সরল সঠিক পথের ওপর প্রতিষ্ঠিত।"),
                Ayah(5, "تَنزِيلَ الْعَزِيزِ الرَّحِيمِ", "এ কুরআন পরাক্রমশালী, পরম দয়ালু আল্লাহর পক্ষ থেকে অবতীর্ণ।")
            )
        ),
        Surah(
            id = 37,
            nameArabic = "الصَّافَّات",
            nameBengali = "আস-সাফফাত",
            meaningBengali = "সারিবদ্ধ দল",
            totalAyahs = 182,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/037.mp3",
            ayahs = listOf(
                Ayah(1, "وَالصَّافَّاتِ صَفًّا", "শপথ সারিবদ্ধ হয়ে দাঁড়ানো ফেরেশতাদের,")
            )
        ),
        Surah(
            id = 38,
            nameArabic = "ص",
            nameBengali = "সোয়াদ",
            meaningBengali = "সোয়াদ",
            totalAyahs = 88,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/038.mp3",
            ayahs = listOf(
                Ayah(1, "ص ۚ وَالْقُرْآنِ ذِي الذِّكْرِ", "সোয়াদ; উপদেশপূর্ণ কুরআনের শপথ।")
            )
        ),
        Surah(
            id = 39,
            nameArabic = "الزُّمَر",
            nameBengali = "আজ-যুমার",
            meaningBengali = "দলবদ্ধ মানবমণ্ডলী",
            totalAyahs = 75,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/039.mp3",
            ayahs = listOf(
                Ayah(53, "قُلْ يَا عِبَادِيَ الَّذِينَ أَسْرَفُوا عَلَىٰ أَنفُسِهِمْ لَا تَقْنَطُوا مِن رَّحْمَةِ اللَّهِ", "বলুন: হে আমার বান্দাগণ! যারা নিজেদের ওপর অবিচার করেছ, তোমরা আল্লাহর রহমত থেকে নিরাশ হয়ো না।")
            )
        ),
        Surah(
            id = 40,
            nameArabic = "غَافِر",
            nameBengali = "গাফির",
            meaningBengali = "ক্ষমাকারী",
            totalAyahs = 85,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/040.mp3",
            ayahs = listOf(
                Ayah(1, "حم", "হা-মীম।"),
                Ayah(2, "تَنزِيلُ الْكِتَابِ مِنَ اللَّهِ الْعَزِيزِ الْعَلِيمِ", "এ কিতাব অবতীর্ণ পরাক্রমশালী, সর্বজ্ঞ আল্লাহর পক্ষ থেকে।")
            )
        ),
        Surah(
            id = 41,
            nameArabic = "فُصِّلَت",
            nameBengali = "ফুসসিলাত",
            meaningBengali = "বিশদ বিবরণ",
            totalAyahs = 54,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/041.mp3",
            ayahs = listOf(
                Ayah(1, "حم", "হা-মীম।")
            )
        ),
        Surah(
            id = 42,
            nameArabic = "الشُّورَى",
            nameBengali = "আশ-শূরা",
            meaningBengali = "পরামর্শ",
            totalAyahs = 53,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/042.mp3",
            ayahs = listOf(
                Ayah(1, "حم", "হা-মীম।")
            )
        ),
        Surah(
            id = 43,
            nameArabic = "الزُّخْرُف",
            nameBengali = "আজ-যুখরুফ",
            meaningBengali = "স্বর্ণালঙ্কার",
            totalAyahs = 89,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/043.mp3",
            ayahs = listOf(
                Ayah(1, "حم", "হা-মীম।")
            )
        ),
        Surah(
            id = 44,
            nameArabic = "الدُّخَان",
            nameBengali = "আদ-দুখান",
            meaningBengali = "ধোঁয়া",
            totalAyahs = 59,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/044.mp3",
            ayahs = listOf(
                Ayah(1, "حم", "হা-মীম।")
            )
        ),
        Surah(
            id = 45,
            nameArabic = "الجَاثِيَة",
            nameBengali = "আল-জাছিয়াহ",
            meaningBengali = "নতজানু",
            totalAyahs = 37,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/045.mp3",
            ayahs = listOf(
                Ayah(1, "حم", "হা-মীম।")
            )
        ),
        Surah(
            id = 46,
            nameArabic = "الأَحْقَاف",
            nameBengali = "আল-আহকাফ",
            meaningBengali = "বালির পাহাড়",
            totalAyahs = 35,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/046.mp3",
            ayahs = listOf(
                Ayah(1, "حم", "হা-মীম।")
            )
        ),
        Surah(
            id = 47,
            nameArabic = "مُحَمَّد",
            nameBengali = "মুহাম্মাদ",
            meaningBengali = "মুহাম্মাদ (সা.)",
            totalAyahs = 38,
            type = "মাদানী",
            audioUrl = "https://server8.mp3quran.net/afs/047.mp3",
            ayahs = listOf(
                Ayah(1, "الَّذِينَ كَفَرُوا وَصَدُّوا عَن سَبِيلِ اللَّهِ أَضَلَّ أَعْمَالَهُمْ", "যারা কুফরি করেছে এবং আল্লাহর পথ থেকে নিবৃত্ত করেছে, তিনি তাদের কর্ম ব্যর্থ করে দিয়েছেন।")
            )
        ),
        Surah(
            id = 48,
            nameArabic = "الفَتْح",
            nameBengali = "আল-ফাতহ",
            meaningBengali = "মহাবিজয়",
            totalAyahs = 29,
            type = "মাদানী",
            audioUrl = "https://server8.mp3quran.net/afs/048.mp3",
            ayahs = listOf(
                Ayah(1, "إِنَّا فَتَحْنَا لَكَ فَتْحًا مُّبِينًا", "নিশ্চয় আমি আপনাকে সুস্পষ্ট বিজয় দান করেছি।")
            )
        ),
        Surah(
            id = 49,
            nameArabic = "الحُجُرَات",
            nameBengali = "আল-হুজুরাত",
            meaningBengali = "বাসস্থানসমূহ",
            totalAyahs = 18,
            type = "মাদানী",
            audioUrl = "https://server8.mp3quran.net/afs/049.mp3",
            ayahs = listOf(
                Ayah(13, "يَا أَيُّهَا النَّاسُ إِنَّا خَلَقْنَاكُم مِّن ذَكَرٍ وَأُنثَىٰ", "হে মানবজাতি! নিশ্চয় আমি তোমাদের এক পুরুষ ও এক নারী হতে সৃষ্টি করেছি।")
            )
        ),
        Surah(
            id = 50,
            nameArabic = "ق",
            nameBengali = "ক্বাফ",
            meaningBengali = "ক্বাফ",
            totalAyahs = 45,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/050.mp3",
            ayahs = listOf(
                Ayah(1, "ق ۚ وَالْقُرْآنِ الْمَجِيدِ", "ক্বাফ; মহিমান্বিত কুরআনের শপথ।")
            )
        ),
        Surah(
            id = 51,
            nameArabic = "الذَّارِيَات",
            nameBengali = "আজ-যারিয়াত",
            meaningBengali = "ধূলিঝড় সৃষ্টিকারী বায়ু",
            totalAyahs = 60,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/051.mp3",
            ayahs = listOf(
                Ayah(56, "وَمَا خَلَقْتُ الْجِنَّ وَالإِنسَ إِلَّا لِيَعْبُدُونِ", "আমি জিন এবং মানুষকে কেবল আমার ইবাদতের জন্যই সৃষ্টি করেছি।")
            )
        ),
        Surah(
            id = 52,
            nameArabic = "الطُّور",
            nameBengali = "আত-তূর",
            meaningBengali = "পর্বত",
            totalAyahs = 49,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/052.mp3",
            ayahs = listOf(
                Ayah(1, "وَالطُّورِ", "তূর পর্বতের শপথ,")
            )
        ),
        Surah(
            id = 53,
            nameArabic = "النَّجْم",
            nameBengali = "আন-নাজম",
            meaningBengali = "তারকা",
            totalAyahs = 62,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/053.mp3",
            ayahs = listOf(
                Ayah(1, "وَالنَّجْمِ إِذَا هَوَىٰ", "নক্ষত্রের শপথ যখন তা অস্তমিত হয়,")
            )
        ),
        Surah(
            id = 54,
            nameArabic = "القَمَر",
            nameBengali = "আল-কামার",
            meaningBengali = "চাঁদ",
            totalAyahs = 55,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/054.mp3",
            ayahs = listOf(
                Ayah(1, "اقْتَرَبَتِ السَّاعَةُ وَانشَقَّ الْقَمَرُ", "কিয়ামত সন্নিকট এবং চাঁদ বিদীর্ণ হয়েছে।")
            )
        ),
        Surah(
            id = 55,
            nameArabic = "الرَّحْمَٰن",
            nameBengali = "আর-রহমান",
            meaningBengali = "পরম করুণাময়",
            totalAyahs = 78,
            type = "মাদানী",
            audioUrl = "https://server8.mp3quran.net/afs/055.mp3",
            ayahs = listOf(
                Ayah(1, "الرَّحْمَٰنُ", "পরম করুণাময় আল্লাহ,"),
                Ayah(2, "عَلَّمَ الْقُرْآنَ", "তিনিই শিক্ষা দিয়েছেন কুরআন,"),
                Ayah(13, "فَبِأَيِّ آلَاءِ رَبِّكُمَا تُكَذِّبَانِ", "অতএব তোমরা উভয়ে তোমাদের প্রতিপালকের কোন অনুগ্রহ অস্বীকার করবে?")
            )
        ),
        Surah(
            id = 56,
            nameArabic = "الوَاقِعَة",
            nameBengali = "আল-ওয়াকিয়াহ",
            meaningBengali = "নিশ্চিত ঘটনা",
            totalAyahs = 96,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/056.mp3",
            ayahs = listOf(
                Ayah(1, "إِذَا وَقَعَتِ الْوَاقِعَةُ", "যখন সংঘটিত হবে নিশ্চিত ঘটনা,")
            )
        ),
        Surah(
            id = 57,
            nameArabic = "الحَدِيد",
            nameBengali = "আল-হাদীদ",
            meaningBengali = "লোহা",
            totalAyahs = 29,
            type = "মাদানী",
            audioUrl = "https://server8.mp3quran.net/afs/057.mp3",
            ayahs = listOf(
                Ayah(1, "سَبَّحَ لِلَّهِ مَا فِي السَّمَاوَاتِ وَالْأَرْضِ", "আসমান ও জমিনে যা কিছু আছে সবই আল্লাহর মহিমা ঘোষণা করে।")
            )
        ),
        Surah(
            id = 58,
            nameArabic = "المُجَادَلَة",
            nameBengali = "আল-মুজাদালাহ",
            meaningBengali = "তর্ককারিণী",
            totalAyahs = 22,
            type = "মাদানী",
            audioUrl = "https://server8.mp3quran.net/afs/058.mp3",
            ayahs = listOf(
                Ayah(1, "قَدْ سَمِعَ اللَّهُ قَوْلَ الَّتِي تُجَادِلُكَ", "আল্লাহ শুনেছেন সেই নারীর কথা যে আপনার সাথে তর্ক করছিল।")
            )
        ),
        Surah(
            id = 59,
            nameArabic = "الحَشْر",
            nameBengali = "আল-হাশর",
            meaningBengali = "নির্বাসন",
            totalAyahs = 24,
            type = "মাদানী",
            audioUrl = "https://server8.mp3quran.net/afs/059.mp3",
            ayahs = listOf(
                Ayah(23, "هُوَ اللَّهُ الَّذِي لَا إِلَٰهَ إِلَّا هُوَ الْمَلِكُ الْقُدُّوسُ", "তিনিই আল্লাহ, যিনি ছাড়া কোনো উপাস্য নেই; তিনি অধিপতি, পরম পবিত্র।")
            )
        ),
        Surah(
            id = 60,
            nameArabic = "المُمْتَحَنَة",
            nameBengali = "আল-মুমতাহিনাহ",
            meaningBengali = "পরীক্ষিতা নারী",
            totalAyahs = 13,
            type = "মাদানী",
            audioUrl = "https://server8.mp3quran.net/afs/060.mp3",
            ayahs = listOf(
                Ayah(1, "يَا أَيُّهَا الَّذِينَ آمَنُوا لَا تَتَّخِذُوا عَدُوِّي وَعَدُوَّكُمْ أَوْلِيَاءَ", "হে মুমিনগণ! তোমরা আমার শত্রু ও তোমাদের শত্রুকে বন্ধুরূপে গ্রহণ করো না।")
            )
        ),
        Surah(
            id = 61,
            nameArabic = "الصَّفّ",
            nameBengali = "আস-সাফ",
            meaningBengali = "সারিবদ্ধ সৈন্যদল",
            totalAyahs = 14,
            type = "মাদানী",
            audioUrl = "https://server8.mp3quran.net/afs/061.mp3",
            ayahs = listOf(
                Ayah(1, "سَبَّحَ لِلَّهِ مَا فِي السَّمَاوَاتِ وَمَا فِي الْأَرْضِ", "আসমান ও জমিনে যা কিছু আছে সবই আল্লাহর পবিত্রতা বর্ণনা করে।")
            )
        ),
        Surah(
            id = 62,
            nameArabic = "الجُمُعَة",
            nameBengali = "আল-জুমুআহ",
            meaningBengali = "শুক্রবার",
            totalAyahs = 11,
            type = "মাদানী",
            audioUrl = "https://server8.mp3quran.net/afs/062.mp3",
            ayahs = listOf(
                Ayah(9, "يَا أَيُّهَا الَّذِينَ آمَنُوا إِذَا نُودِيَ لِلصَّلَاةِ مِن يَوْمِ الْجُمُعَةِ فَاسْعَوْا إِلَىٰ ذِكْرِ اللَّهِ", "হে মুমিনগণ! যখন জুমার দিনে সালাতের জন্য আহ্বান করা হয়, তখন তোমরা আল্লাহর স্মরণের দিকে ধাবিত হও।")
            )
        ),
        Surah(
            id = 63,
            nameArabic = "المُنَافِقُون",
            nameBengali = "আল-মুনাফিকুন",
            meaningBengali = "ভণ্ড বিশ্বাসী",
            totalAyahs = 11,
            type = "মাদানী",
            audioUrl = "https://server8.mp3quran.net/afs/063.mp3",
            ayahs = listOf(
                Ayah(1, "إِذَا جَاءَكَ الْمُنَافِقُونَ قَالُوا نَشْهَدُ إِنَّكَ لَرَسُولُ اللَّهِ", "যখন মুনাফিকরা আপনার কাছে আসে, তখন তারা বলে: আমরা সাক্ষ্য দিচ্ছি আপনি আল্লাহর রাসূল।")
            )
        ),
        Surah(
            id = 64,
            nameArabic = "التَّغَابُن",
            nameBengali = "আত-তাগাবুন",
            meaningBengali = "লাভ-ক্ষতি",
            totalAyahs = 18,
            type = "মাদানী",
            audioUrl = "https://server8.mp3quran.net/afs/064.mp3",
            ayahs = listOf(
                Ayah(1, "يُسَبِّحُ لِلَّهِ مَا فِي السَّمَاوَاتِ وَمَا فِي الْأَرْضِ", "আসমান ও জমিনে যা কিছু আছে সবই আল্লাহর মহিমা ঘোষণা করে।")
            )
        ),
        Surah(
            id = 65,
            nameArabic = "الطَّلَاق",
            nameBengali = "আত-ত্বালাক",
            meaningBengali = "বিবাহবিচ্ছেদ",
            totalAyahs = 12,
            type = "মাদানী",
            audioUrl = "https://server8.mp3quran.net/afs/065.mp3",
            ayahs = listOf(
                Ayah(2, "وَمَن يَتَّقِ اللَّهَ يَجْعَل لَّهُ مَخْرَجًا", "আর যে আল্লাহকে ভয় করে, তিনি তার জন্য উত্তরণের পথ তৈরি করে দেন।")
            )
        ),
        Surah(
            id = 66,
            nameArabic = "التَّحْرِيم",
            nameBengali = "আত-তাহরীম",
            meaningBengali = "নিষিদ্ধকরণ",
            totalAyahs = 12,
            type = "মাদানী",
            audioUrl = "https://server8.mp3quran.net/afs/066.mp3",
            ayahs = listOf(
                Ayah(6, "يَا أَيُّهَا الَّذِينَ آمَنُوا قُوا أَنفُسَكُمْ وَأَهْلِيكُمْ نَارًا", "হে মুমিনগণ! তোমরা নিজেদের এবং তোমাদের পরিবার-পরিজনকে জাহান্নামের আগুন থেকে রক্ষা কর।")
            )
        ),
        Surah(
            id = 67,
            nameArabic = "المُلْك",
            nameBengali = "আল-মুলক",
            meaningBengali = "সার্বভৌমত্ব",
            totalAyahs = 30,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/067.mp3",
            ayahs = listOf(
                Ayah(1, "تَبَارَكَ الَّذِي بِيَدِهِ الْمُلْكُ وَهُوَ عَلَىٰ كُلِّ شَيْءٍ قَدِيرٌ", "বরকতময় তিনি, যাঁর হাতে রাজত্ব এবং তিনি সর্ববিষয়ে সর্বশক্তিমান।"),
                Ayah(2, "الَّذِي خَلَقَ الْمَوْتَ وَالْحَيَاةَ لِيَبْلُوَكُمْ أَيُّكُمْ أَحْسَنُ عَمَلًا", "যিনি সৃষ্টি করেছেন মৃত্যু ও জীবন, তোমাদের পরীক্ষা করার জন্য যে কে কর্মে উত্তম?"),
                Ayah(3, "الَّذِي خَلَقَ سَبْعَ سَمَاوَاتٍ طِبَاقًا", "যিনি সাত আকাশ স্তরে স্তরে সৃষ্টি করেছেন।"),
                Ayah(4, "ثُمَّ ارْجِعِ الْبَصَرَ كَرَّتَيْنِ يَنقَلِبْ إِلَيْكَ الْبَصَرُ خَاسِئًا", "অতঃপর তুমি বারবার দৃষ্টি ফেরাও, দৃষ্টি ক্লান্ত হয়ে ফিরে আসবে।"),
                Ayah(5, "وَلَقَدْ زَيَّنَّا السَّمَاءَ الدُّنْيَا بِمَصَابِيحَ", "আমি নিকটবর্তী আসমানকে প্রদীপমালা দিয়ে সুশোভিত করেছি।")
            )
        ),
        Surah(
            id = 68,
            nameArabic = "القَلَم",
            nameBengali = "আল-কলম",
            meaningBengali = "কলম",
            totalAyahs = 52,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/068.mp3",
            ayahs = listOf(
                Ayah(1, "ن ۚ وَالْقَلَمِ وَمَا يَسْطُرُونَ", "নূন; শপথ কলমের এবং যা তারা লিপিবদ্ধ করে।")
            )
        ),
        Surah(
            id = 69,
            nameArabic = "الحَاقَّة",
            nameBengali = "আল-হাক্কাহ",
            meaningBengali = "নিশ্চিত সত্য",
            totalAyahs = 52,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/069.mp3",
            ayahs = listOf(
                Ayah(1, "الْحَاقَّةُ", "নিশ্চিত সত্য ঘটনা,")
            )
        ),
        Surah(
            id = 70,
            nameArabic = "المَعَارِج",
            nameBengali = "আল-মাআরিজ",
            meaningBengali = "আরোহণের সোপান",
            totalAyahs = 44,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/070.mp3",
            ayahs = listOf(
                Ayah(1, "سَأَلَ سَائِلٌ بِعَذَابٍ وَاقِعٍ", "এক প্রার্থনাকারী চাইল এক সংঘটিতব্য শাস্তি,")
            )
        ),
        Surah(
            id = 71,
            nameArabic = "নূহ",
            nameBengali = "নূহ",
            meaningBengali = "নূহ (আ.)",
            totalAyahs = 28,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/071.mp3",
            ayahs = listOf(
                Ayah(1, "إِنَّا أَرْسَلْنَا نُوحًا إِلَىٰ قَوْمِهِ", "নিশ্চয় আমি নূহকে তাঁর সম্প্রদায়ের প্রতি প্রেরণ করেছিলাম।")
            )
        ),
        Surah(
            id = 72,
            nameArabic = "الجِنّ",
            nameBengali = "আল-জিন",
            meaningBengali = "জিন জাতি",
            totalAyahs = 28,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/072.mp3",
            ayahs = listOf(
                Ayah(1, "قُلْ أُوحِيَ إِلَيَّ أَنَّهُ اسْتَمَعَ نَفَرٌ مِّنَ الْجِنِّ", "বলুন: আমার প্রতি ওহী অবতীর্ণ হয়েছে যে, জিনদের একটি দল মনোযোগ দিয়ে কুরআন শুনেছে।")
            )
        ),
        Surah(
            id = 73,
            nameArabic = "المُزَّمِّل",
            nameBengali = "আল-মুযযাম্মিল",
            meaningBengali = "বস্ত্রাবৃত",
            totalAyahs = 20,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/073.mp3",
            ayahs = listOf(
                Ayah(1, "يَا أَيُّهَا الْمُزَّمِّلُ", "হে বস্ত্রাবৃত ব্যক্তি!"),
                Ayah(2, "قُمِ اللَّيْلَ إِلَّا قَلِيلًا", "রাত্রিতে জাগরণ করুন কিছু অংশ ছাড়া,")
            )
        ),
        Surah(
            id = 74,
            nameArabic = "المُدَّثِّر",
            nameBengali = "আল-মুদ্দাসসির",
            meaningBengali = "কম্বলাবৃত",
            totalAyahs = 56,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/074.mp3",
            ayahs = listOf(
                Ayah(1, "يَا أَيُّهَا الْمُدَّثِّرُ", "হে কম্বলাবৃত ব্যক্তি!"),
                Ayah(2, "قُمْ فَأَنذِرْ", "উঠুন এবং সতর্ক করুন।")
            )
        ),
        Surah(
            id = 75,
            nameArabic = "القِيَامَة",
            nameBengali = "আল-ক্বিয়ামাহ",
            meaningBengali = "পুনরুত্থান দিবস",
            totalAyahs = 40,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/075.mp3",
            ayahs = listOf(
                Ayah(1, "لَا أُقْسِمُ بِيَوْمِ الْقِيَامَةِ", "আমি শপথ করছি কিয়ামত দিবসের,")
            )
        ),
        Surah(
            id = 76,
            nameArabic = "الإِنْسَان",
            nameBengali = "আল-ইনসান",
            meaningBengali = "মানুষ",
            totalAyahs = 31,
            type = "মাদানী",
            audioUrl = "https://server8.mp3quran.net/afs/076.mp3",
            ayahs = listOf(
                Ayah(1, "هَلْ أَتَىٰ عَلَى الْإِنسَانِ حِينٌ مِّنَ الدَّهْرِ", "মানুষের ওপর কালের এমন একটি সময় কি অতিক্রান্ত হয়নি যখন সে উল্লেখযোগ্য কিছুই ছিল না?")
            )
        ),
        Surah(
            id = 77,
            nameArabic = "المُرْسَلَات",
            nameBengali = "আল-মুরসালাত",
            meaningBengali = "প্রেরিত বাতাস",
            totalAyahs = 50,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/077.mp3",
            ayahs = listOf(
                Ayah(1, "وَالْمُرْسَلَاتِ عُرْفًا", "শপথ একের পর এক প্রেরিত বায়ুর,")
            )
        ),
        Surah(
            id = 78,
            nameArabic = "النَّبَأ",
            nameBengali = "আন-নাবা",
            meaningBengali = "মহাসংবাদ",
            totalAyahs = 40,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/078.mp3",
            ayahs = listOf(
                Ayah(1, "عَمَّ يَتَسَاءَلُونَ", "তারা পরস্পরে কী বিষয়ে জিজ্ঞাসাবাদ করছে?"),
                Ayah(2, "عَنِ النَّبَإِ الْعَظِيمِ", "সেই মহাসংবাদ সম্পর্কে,")
            )
        ),
        Surah(
            id = 79,
            nameArabic = "النَّازِعَات",
            nameBengali = "আন-নাযিয়াত",
            meaningBengali = "ডুব দিয়ে টেনে আনয়নকারী",
            totalAyahs = 46,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/079.mp3",
            ayahs = listOf(
                Ayah(1, "وَالنَّازِعَاتِ غَرْقًا", "শপথ সেই ফেরেশতাদের, যারা ডুব দিয়ে শক্তভাবে টেনে বের করে,")
            )
        ),
        Surah(
            id = 80,
            nameArabic = "عَبَس",
            nameBengali = "আবাসা",
            meaningBengali = "তিনি ভ্রুকুটি করলেন",
            totalAyahs = 42,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/080.mp3",
            ayahs = listOf(
                Ayah(1, "عَبَسَ وَتَوَلَّىٰ", "তিনি ভ্রুকুটি করলেন এবং মুখ ফিরিয়ে নিলেন,")
            )
        ),
        Surah(
            id = 81,
            nameArabic = "التَّكْوِير",
            nameBengali = "আত-তাকভীর",
            meaningBengali = "অন্ধকারাচ্ছন্ন হওয়া",
            totalAyahs = 29,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/081.mp3",
            ayahs = listOf(
                Ayah(1, "إِذَا الشَّمْسُ كُوِّرَتْ", "যখন সূর্য তার আলো হারাবে,")
            )
        ),
        Surah(
            id = 82,
            nameArabic = "الانْفِطَار",
            nameBengali = "আল-ইনফিতার",
            meaningBengali = "বিদীর্ণ হওয়া",
            totalAyahs = 19,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/082.mp3",
            ayahs = listOf(
                Ayah(1, "إِذَا السَّمَاءُ انفَطَرَتْ", "যখন আকাশ বিদীর্ণ হবে,")
            )
        ),
        Surah(
            id = 83,
            nameArabic = "المُطَفِّفِين",
            nameBengali = "আল-মুতাফফিফীন",
            meaningBengali = "মাপে কম দেওয়া",
            totalAyahs = 36,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/083.mp3",
            ayahs = listOf(
                Ayah(1, "وَيْلٌ لِّلْمُطَفِّفِينَ", "ধ্বংস তাদের জন্য, যারা মাপে কম দেয়,")
            )
        ),
        Surah(
            id = 84,
            nameArabic = "الانْشِقَاق",
            nameBengali = "আল-ইনশিকাক",
            meaningBengali = "ফেটে যাওয়া",
            totalAyahs = 25,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/084.mp3",
            ayahs = listOf(
                Ayah(1, "إِذَا السَّمَاءُ انشَقَّتْ", "যখন আকাশ ফেটে চৌচির হয়ে যাবে,")
            )
        ),
        Surah(
            id = 85,
            nameArabic = "البُرُوج",
            nameBengali = "আল-বুরূজ",
            meaningBengali = "নক্ষত্রপুঞ্জ",
            totalAyahs = 22,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/085.mp3",
            ayahs = listOf(
                Ayah(1, "وَالسَّمَاءِ ذَاتِ الْبُرُوجِ", "শপথ নক্ষত্রপুঞ্জমণ্ডিত আকাশের,")
            )
        ),
        Surah(
            id = 86,
            nameArabic = "الطَّارِق",
            nameBengali = "আত-তারিক",
            meaningBengali = "নৈশ আগমনকারী",
            totalAyahs = 17,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/086.mp3",
            ayahs = listOf(
                Ayah(1, "وَالسَّمَاءِ وَالطَّارِقِ", "শপথ আকাশের এবং রাতে আগমনকারীর,")
            )
        ),
        Surah(
            id = 87,
            nameArabic = "الأَعْلَى",
            nameBengali = "আল-আলা",
            meaningBengali = "সর্বোচ্চ",
            totalAyahs = 19,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/087.mp3",
            ayahs = listOf(
                Ayah(1, "سَبِّحِ اسْمَ رَبِّكَ الْأَعْلَى", "আপনার পরাৎপর প্রতিপালকের নামের পবিত্রতা ঘোষণা করুন,")
            )
        ),
        Surah(
            id = 88,
            nameArabic = "الغَاشِيَة",
            nameBengali = "আল-গাশিয়াহ",
            meaningBengali = "সর্বগ্রাসী বিপর্যয়",
            totalAyahs = 26,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/088.mp3",
            ayahs = listOf(
                Ayah(1, "هَلْ أَتَاكَ حَدِيثُ الْغَاشِيَةِ", "আপনার কাছে কি সর্বগ্রাসী কিয়ামতের সংবাদ পৌঁছেছে?")
            )
        ),
        Surah(
            id = 89,
            nameArabic = "الفَجْر",
            nameBengali = "আল-ফজর",
            meaningBengali = "ভোর",
            totalAyahs = 30,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/089.mp3",
            ayahs = listOf(
                Ayah(1, "وَالْفَجْرِ", "শপথ উষার,"),
                Ayah(2, "وَلَيَالٍ عَشْرٍ", "শপথ দশ রাতের,")
            )
        ),
        Surah(
            id = 90,
            nameArabic = "البَلَد",
            nameBengali = "আল-বালাদ",
            meaningBengali = "নগর",
            totalAyahs = 20,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/090.mp3",
            ayahs = listOf(
                Ayah(1, "لَا أُقْسِمُ بِهَٰذَا الْبَلَدِ", "আমি এ নগরীর শপথ করছি,")
            )
        ),
        Surah(
            id = 91,
            nameArabic = "الشَّمْس",
            nameBengali = "আশ-শামস",
            meaningBengali = "সূর্য",
            totalAyahs = 15,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/091.mp3",
            ayahs = listOf(
                Ayah(1, "وَالشَّمْسِ وَضُحَاهَا", "শপথ সূর্যের ও তার রোদের,")
            )
        ),
        Surah(
            id = 92,
            nameArabic = "اللَّيْل",
            nameBengali = "আল-লাইল",
            meaningBengali = "রাত",
            totalAyahs = 21,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/092.mp3",
            ayahs = listOf(
                Ayah(1, "وَاللَّيْلِ إِذَا يَغْشَىٰ", "শপথ রাত্রির যখন তা সমাচ্ছন্ন করে,")
            )
        ),
        Surah(
            id = 93,
            nameArabic = "الضُّحَى",
            nameBengali = "আদ-দুহা",
            meaningBengali = "পূর্বাহ্ণ",
            totalAyahs = 11,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/093.mp3",
            ayahs = listOf(
                Ayah(1, "وَالضُّحَىٰ", "শপথ পূর্বাহ্ণের রৌদ্রোজ্জ্বল আলোর,"),
                Ayah(3, "مَا وَدَّعَكَ رَبُّكَ وَمَا قَلَىٰ", "আপনার প্রতিপালক আপনাকে পরিত্যাগ করেননি এবং অপ্রিয়ও করেননি।")
            )
        ),
        Surah(
            id = 94,
            nameArabic = "الشَّرْح",
            nameBengali = "আশ-শারহ",
            meaningBengali = "বক্ষ প্রশস্তকরণ",
            totalAyahs = 8,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/094.mp3",
            ayahs = listOf(
                Ayah(1, "أَلَمْ نَشْرَحْ لَكَ صَدْرَكَ", "আমি কি আপনার বক্ষকে প্রশস্ত করে দেইনি?"),
                Ayah(5, "فَإِنَّ مَعَ الْعُسْرِ يُسْرًا", "নিশ্চয় কষ্টের সাথেই স্বস্তি রয়েছে।")
            )
        ),
        Surah(
            id = 95,
            nameArabic = "التِّين",
            nameBengali = "আত-তীন",
            meaningBengali = "ডুমুর",
            totalAyahs = 8,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/095.mp3",
            ayahs = listOf(
                Ayah(1, "وَالتِّينِ وَالزَّيْتُونِ", "শপথ ডুমুর ও জলপাইয়ের,")
            )
        ),
        Surah(
            id = 96,
            nameArabic = "العَلَق",
            nameBengali = "আল-আলাক",
            meaningBengali = "রক্তপিণ্ড",
            totalAyahs = 19,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/096.mp3",
            ayahs = listOf(
                Ayah(1, "اقْرَأْ بِاسْمِ رَبِّكَ الَّذِي خَلَقَ", "পাঠ করুন আপনার প্রতিপালকের নামে, যিনি সৃষ্টি করেছেন।")
            )
        ),
        Surah(
            id = 97,
            nameArabic = "القَدْر",
            nameBengali = "আল-কদর",
            meaningBengali = "মহিমান্বিত রাত",
            totalAyahs = 5,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/097.mp3",
            ayahs = listOf(
                Ayah(1, "إِنَّا أَنزَلْنَاهُ فِي لَيْلَةِ الْقَدْرِ", "নিশ্চয় আমি এ কুরআন নাজিল করেছি লাইলাতুল কদরে।"),
                Ayah(3, "لَيْلَةُ الْقَدْرِ خَيْرٌ مِّنْ أَلْفِ شَهْرٍ", "লাইলাতুল কদর হাজার মাস অপেক্ষাও উত্তম।")
            )
        ),
        Surah(
            id = 98,
            nameArabic = "البَيِّنَة",
            nameBengali = "আল-বাইয়্যিনাহ",
            meaningBengali = "সুস্পষ্ট প্রমাণ",
            totalAyahs = 8,
            type = "মাদানী",
            audioUrl = "https://server8.mp3quran.net/afs/098.mp3",
            ayahs = listOf(
                Ayah(1, "لَمْ يَكُنِ الَّذِينَ كَفَرُوا مِنْ أَهْلِ الْكِتَابِ", "আহলে কিতাব ও মুশরিকদের মধ্যে যারা কাফের ছিল তারা বিরত হওয়ার ছিল না, যতক্ষণ না তাদের কাছে সুস্পষ্ট প্রমাণ আসে।")
            )
        ),
        Surah(
            id = 99,
            nameArabic = "الزَّلْزَلَة",
            nameBengali = "আজ-যিলযাল",
            meaningBengali = "ভূমিকম্প",
            totalAyahs = 8,
            type = "মাদানী",
            audioUrl = "https://server8.mp3quran.net/afs/099.mp3",
            ayahs = listOf(
                Ayah(1, "إِذَا زُلْزِلَتِ الْأَرْضُ زِلْزَالَهَا", "যখন পৃথিবী তার প্রবল প্রকম্পনে প্রকম্পিত হবে,")
            )
        ),
        Surah(
            id = 100,
            nameArabic = "العَادِيَات",
            nameBengali = "আল-আদিয়াত",
            meaningBengali = "অভিযানকারী অশ্ব",
            totalAyahs = 11,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/100.mp3",
            ayahs = listOf(
                Ayah(1, "وَالعَادِيَاتِ ضَبْحًا", "শপথ ঊর্ধ্বশ্বাসে ধাবমান অশ্বরাজির,")
            )
        ),
        Surah(
            id = 101,
            nameArabic = "القَارِعَة",
            nameBengali = "আল-কারিআহ",
            meaningBengali = "মহাবিপদ",
            totalAyahs = 11,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/101.mp3",
            ayahs = listOf(
                Ayah(1, "الْقَارِعَةُ", "মহাবিপদ!")
            )
        ),
        Surah(
            id = 102,
            nameArabic = "التَّكَاثُر",
            nameBengali = "আত-তাকাসুর",
            meaningBengali = "প্রাচুর্যের প্রতিযোগিতা",
            totalAyahs = 8,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/102.mp3",
            ayahs = listOf(
                Ayah(1, "أَلْهَاكُمُ التَّكَاثُرُ", "প্রাচুর্যের প্রতিযোগিতা তোমাদেরকে উদাসীন করে রেখেছে।")
            )
        ),
        Surah(
            id = 103,
            nameArabic = "العَصْر",
            nameBengali = "আল-আসর",
            meaningBengali = "মহাকাল",
            totalAyahs = 3,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/103.mp3",
            ayahs = listOf(
                Ayah(1, "وَالْعَصْرِ", "কালের শপথ,"),
                Ayah(2, "إِنَّ الْإِنسَانَ لَفِي خُسْرٍ", "নিশ্চয় মানুষ চরম ক্ষতির মধ্যে নিমজ্জিত,"),
                Ayah(3, "إِلَّا الَّذِينَ آمَنُوا وَعَمِلُوا الصَّالِحَاتِ", "তারা ছাড়া যারা ঈমান এনেছে এবং সৎকাজ করেছে।")
            )
        ),
        Surah(
            id = 104,
            nameArabic = "الهُمَزَة",
            nameBengali = "আল-হুমাযাহ",
            meaningBengali = "পরনিন্দাকারী",
            totalAyahs = 9,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/104.mp3",
            ayahs = listOf(
                Ayah(1, "وَيْلٌ لِّكُلِّ هُمَزَةٍ لُّمَزَةٍ", "ধ্বংস প্রত্যেক এমন ব্যক্তির জন্য, যে সামনাসামনি কটূক্তি করে ও পেছনে পরনিন্দা করে।")
            )
        ),
        Surah(
            id = 105,
            nameArabic = "الفِيل",
            nameBengali = "আল-ফীল",
            meaningBengali = "হাতি",
            totalAyahs = 5,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/105.mp3",
            ayahs = listOf(
                Ayah(1, "أَلَمْ تَرَ كَيْفَ فَعَلَ رَبُّكَ بِأَصْحَابِ الْفِيلِ", "আপনি কি দেখেননি আপনার প্রতিপালক হস্তীবাহিনীর সাথে কিরূপ আচরণ করেছিলেন?")
            )
        ),
        Surah(
            id = 106,
            nameArabic = "قُرَيْش",
            nameBengali = "কুরাইশ",
            meaningBengali = "কুরাইশ গোত্র",
            totalAyahs = 4,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/106.mp3",
            ayahs = listOf(
                Ayah(1, "لِإِيلَافِ قُرَيْشٍ", "কুরাইশদের আসক্তির কারণে,")
            )
        ),
        Surah(
            id = 107,
            nameArabic = "المَاعُون",
            nameBengali = "আল-মাউন",
            meaningBengali = "নিত্যব্যবহার্য সাহায্য",
            totalAyahs = 7,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/107.mp3",
            ayahs = listOf(
                Ayah(1, "أَرَأَيْتَ الَّذِي يُكَذِّبُ بِالدِّينِ", "আপনি কি দেখেছেন তাকে, যে বিচার দিবসকে অস্বীকার করে?")
            )
        ),
        Surah(
            id = 108,
            nameArabic = "الكَوْثَر",
            nameBengali = "আল-কাউসার",
            meaningBengali = "প্রাচুর্য",
            totalAyahs = 3,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/108.mp3",
            ayahs = listOf(
                Ayah(1, "إِنَّا أَعْطَيْنَاكَ الْكَوْثَرَ", "নিশ্চয় আমি আপনাকে কাউসার দান করেছি।"),
                Ayah(2, "فَصَلِّ لِرَبِّكَ وَانْحَرْ", "অতএব আপনার প্রতিপালকের জন্য সালাত আদায় করুন ও কোরবানি করুন।"),
                Ayah(3, "إِنَّ شَانِئَكَ هُوَ الْأَبْتَرُ", "নিশ্চয় আপনার শত্রুই নির্বংশ।")
            )
        ),
        Surah(
            id = 109,
            nameArabic = "الكَافِرُون",
            nameBengali = "আল-কাফিরুন",
            meaningBengali = "অবিশ্বাসীগণ",
            totalAyahs = 6,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/109.mp3",
            ayahs = listOf(
                Ayah(1, "قُلْ يَا أَيُّهَا الْكَافِرُونَ", "বলুন: হে অবিশ্বাসী কাফের সম্প্রদায়!"),
                Ayah(6, "لَكُمْ دِينُكُمْ وَلِيَ دِينِ", "তোমাদের দ্বীন তোমাদের জন্য, আর আমার দ্বীন আমার জন্য।")
            )
        ),
        Surah(
            id = 110,
            nameArabic = "النَّصْر",
            nameBengali = "আন-নাসর",
            meaningBengali = "বিজয়",
            totalAyahs = 3,
            type = "মাদানী",
            audioUrl = "https://server8.mp3quran.net/afs/110.mp3",
            ayahs = listOf(
                Ayah(1, "إِذَا جَاءَ نَصْرُ اللَّهِ وَالْفَتْحُ", "যখন আল্লাহর সাহায্য ও বিজয় আসবে,")
            )
        ),
        Surah(
            id = 111,
            nameArabic = "المَسَد",
            nameBengali = "আল-লাহাব",
            meaningBengali = "প্রজ্বলিত শিখা",
            totalAyahs = 5,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/111.mp3",
            ayahs = listOf(
                Ayah(1, "تَبَّتْ يَدَا أَبِي لَهَبٍ وَتَبَّ", "আবু লাহাবের উভয় হাত ধ্বংস হোক এবং সে নিজেও ধ্বংস হোক।")
            )
        ),
        Surah(
            id = 112,
            nameArabic = "الإِخْلَاص",
            nameBengali = "আল-ইখলাস",
            meaningBengali = "একনিষ্ঠতা",
            totalAyahs = 4,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/112.mp3",
            ayahs = listOf(
                Ayah(1, "قُلْ هُوَ اللَّهُ أَحَدٌ", "বলুন: তিনিই আল্লাহ, একক-অদ্বিতীয়,"),
                Ayah(2, "اللَّهُ الصَّمَدُ", "আল্লাহ অমুখাপেক্ষী, সবাই তাঁর মুখাপেক্ষী,"),
                Ayah(3, "لَمْ يَلِدْ وَلَمْ يُولَدْ", "তিনি কাউকে জন্ম দেননি এবং তাঁকেও জন্ম দেওয়া হয়নি,"),
                Ayah(4, "وَلَمْ يَكُن لَّهُ كُفُوًا أَحَدٌ", "এবং তাঁর সমকক্ষ কেউই নেই।")
            )
        ),
        Surah(
            id = 113,
            nameArabic = "الفَلَق",
            nameBengali = "আল-ফালাক",
            meaningBengali = "উষা / প্রভাত",
            totalAyahs = 5,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/113.mp3",
            ayahs = listOf(
                Ayah(1, "قُلْ أَعُوذُ بِرَبِّ الْفَلَقِ", "বলুন: আমি আশ্রয় চাই উষার প্রতিপালকের,"),
                Ayah(2, "مِن شَرِّ مَا خَلَقَ", "তিনি যা সৃষ্টি করেছেন তার অনিষ্ট হতে,"),
                Ayah(3, "وَمِن شَرِّ غَاسِقٍ إِذَا وَقَبَ", "এবং অন্ধকারের অনিষ্ট হতে যখন তা সমাগত হয়,"),
                Ayah(4, "وَمِن شَرِّ النَّفَّاثَاتِ فِي الْعُقَدِ", "এবং গ্রন্থিতে ফুঁৎকারকারিণীদের অনিষ্ট হতে,"),
                Ayah(5, "وَمِن شَرِّ حَاسِدٍ إِذَا حَسَدَ", "এবং হিংসুকের অনিষ্ট হতে যখন সে হিংসা করে।")
            )
        ),
        Surah(
            id = 114,
            nameArabic = "النَّاس",
            nameBengali = "আন-নাস",
            meaningBengali = "মানবজাতি",
            totalAyahs = 6,
            type = "মাক্কী",
            audioUrl = "https://server8.mp3quran.net/afs/114.mp3",
            ayahs = listOf(
                Ayah(1, "قُلْ أَعُوذُ بِرَبِّ النَّاسِ", "বলুন: আমি আশ্রয় চাই মানুষের প্রতিপালকের,"),
                Ayah(2, "مَلِكِ النَّاسِ", "মানুষের অধিপতির,"),
                Ayah(3, "إِلَٰهِ النَّاسِ", "মানুষের সত্য উপাস্যের,"),
                Ayah(4, "مِن شَرِّ الْوَسْوَاسِ الْخَنَّاسِ", "আত্মগোপনকারী কুমন্ত্রণাদাতার অনিষ্ট থেকে,"),
                Ayah(5, "الَّذِي يُوَسْوِسُ فِي صُدُورِ النَّاسِ", "যে মানুষের অন্তরে কুমন্ত্রণা দেয়,"),
                Ayah(6, "مِنَ الْجِنَّةِ وَالنَّاسِ", "জিন এবং মানুষের মধ্য হতে।")
            )
        )
    )
}

