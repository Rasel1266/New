package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.AppDatabase
import com.example.data.DuaData
import com.example.data.DuaItem
import com.example.data.PrayerRecord
import com.example.data.PrayerRepository
import com.example.data.PrayerTiming
import com.example.data.QuranData
import com.example.data.Surah
import com.example.data.UserSettings
import com.example.service.ActiveReminder
import com.example.service.AudioPlayerManager
import com.example.service.AudioState
import com.example.service.CompassSensorManager
import com.example.service.PrayerReminderManager
import com.example.util.IslamicDateUtils
import com.example.util.PrayerTimeCalculator
import com.example.util.QiblaCalculator
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

data class MonthSummary(
    val totalWaqt: Int = 0,
    val completedCount: Int = 0,
    val missedCount: Int = 0,
    val fullDaysCount: Int = 0,
    val missedDaysCount: Int = 0,
    val jamaatWaqtCount: Int = 0,
    val jamaatDaysCount: Int = 0,
    val homeWaqtCount: Int = 0,
    val homeDaysCount: Int = 0,
    val otherWaqtCount: Int = 0,
    val prayerStats: Map<String, SinglePrayerStat> = emptyMap()
)

data class SinglePrayerStat(
    val completed: Int,
    val missed: Int,
    val jamaat: Int,
    val home: Int
)

class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val database = AppDatabase.getDatabase(application)
    val repository = PrayerRepository(database.prayerDao(), application)
    val audioManager = AudioPlayerManager(application)
    val reminderManager = PrayerReminderManager(application)

    // Dynamic current date strings
    private val _todayDateStr = MutableStateFlow(SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date()))
    val todayDateStrFlow: StateFlow<String> = _todayDateStr.asStateFlow()
    val todayDateStr: String get() = _todayDateStr.value

    private val _todayDisplayDate = MutableStateFlow(IslamicDateUtils.getFullDateHeader(Date()))
    val todayDisplayDateFlow: StateFlow<String> = _todayDisplayDate.asStateFlow()
    val todayDisplayDate: String get() = _todayDisplayDate.value

    val userSettings: StateFlow<UserSettings> = repository.userSettings

    // Today's prayer records
    private val _todayRecords = MutableStateFlow<List<PrayerRecord>>(emptyList())
    val todayRecords: StateFlow<List<PrayerRecord>> = _todayRecords.asStateFlow()

    // All prayer records
    val allRecords: StateFlow<List<PrayerRecord>> = repository.getAllRecords()
        .stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

    // Month's prayer records
    val currentMonthStr: String
        get() = SimpleDateFormat("yyyy-MM", Locale.US).format(Date())

    val monthRecords: StateFlow<List<PrayerRecord>> = repository.getRecordsForMonth(currentMonthStr)
        .stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

    // Calendar selected date records
    private val _selectedCalendarDate = MutableStateFlow(SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date()))
    val selectedCalendarDate: StateFlow<String> = _selectedCalendarDate.asStateFlow()

    private val _selectedDateRecords = MutableStateFlow<List<PrayerRecord>>(emptyList())
    val selectedDateRecords: StateFlow<List<PrayerRecord>> = _selectedDateRecords.asStateFlow()

    // Real-Time Live Clock (ticking second-by-second)
    private val _liveClockTime = MutableStateFlow(SimpleDateFormat("hh:mm:ss a", Locale.US).format(Date()))
    val liveClockTime: StateFlow<String> = _liveClockTime.asStateFlow()

    private val _liveClockBengali = MutableStateFlow(formatBengaliClock(Date()))
    val liveClockBengali: StateFlow<String> = _liveClockBengali.asStateFlow()

    // Real-Time Countdown state
    private val _currentPrayerName = MutableStateFlow("আসর")
    val currentPrayerName: StateFlow<String> = _currentPrayerName.asStateFlow()

    private val _nextPrayerName = MutableStateFlow("মাগরিব")
    val nextPrayerName: StateFlow<String> = _nextPrayerName.asStateFlow()

    private val _nextPrayerTime = MutableStateFlow("05:45 PM")
    val nextPrayerTime: StateFlow<String> = _nextPrayerTime.asStateFlow()

    private val _countdownDisplay = MutableStateFlow("০০ ঘণ্টা ০০ মিনিট ০০ সেকেন্ড")
    val countdownDisplay: StateFlow<String> = _countdownDisplay.asStateFlow()

    private val _countdownDigital = MutableStateFlow("০০:০০:০০")
    val countdownDigital: StateFlow<String> = _countdownDigital.asStateFlow()

    private val _countdownSeconds = MutableStateFlow(0L)
    val countdownSeconds: StateFlow<Long> = _countdownSeconds.asStateFlow()

    private val _currentPrayerProgress = MutableStateFlow(0.5f)
    val currentPrayerProgress: StateFlow<Float> = _currentPrayerProgress.asStateFlow()

    // Real-Time Astronomical Timings
    private val _sunriseTime = MutableStateFlow("")
    val sunriseTime: StateFlow<String> = _sunriseTime.asStateFlow()

    private val _sunsetTime = MutableStateFlow("")
    val sunsetTime: StateFlow<String> = _sunsetTime.asStateFlow()

    private val _sehriTime = MutableStateFlow("")
    val sehriTime: StateFlow<String> = _sehriTime.asStateFlow()

    private val _iftarTime = MutableStateFlow("")
    val iftarTime: StateFlow<String> = _iftarTime.asStateFlow()

    // Active prayer confirmation screen visibility
    private val _showPrayerConfirmation = MutableStateFlow(false)
    val showPrayerConfirmation: StateFlow<Boolean> = _showPrayerConfirmation.asStateFlow()

    private val _activeConfirmingPrayer = MutableStateFlow("আসর")
    val activeConfirmingPrayer: StateFlow<String> = _activeConfirmingPrayer.asStateFlow()

    // Profile input dialog visibility
    private val _showProfileDialog = MutableStateFlow(false)
    val showProfileDialog: StateFlow<Boolean> = _showProfileDialog.asStateFlow()

    // Confirmation success toast message
    private val _confirmationSuccessMsg = MutableStateFlow<String?>(null)
    val confirmationSuccessMsg: StateFlow<String?> = _confirmationSuccessMsg.asStateFlow()

    // Track triggered reminders for today's waqts
    private val triggeredRemindersToday = mutableSetOf<String>()

    // Quran State
    private val _selectedSurah = MutableStateFlow(QuranData.surahs[0])
    val selectedSurah: StateFlow<Surah> = _selectedSurah.asStateFlow()

    private val _quranSearchQuery = MutableStateFlow("")
    val quranSearchQuery: StateFlow<String> = _quranSearchQuery.asStateFlow()

    private val _bookmarkedSurahs = MutableStateFlow(repository.getBookmarkedSurahs())
    val bookmarkedSurahs: StateFlow<Set<Int>> = _bookmarkedSurahs.asStateFlow()

    private val _bookmarkedAyahs = MutableStateFlow(repository.getBookmarkedAyahs())
    val bookmarkedAyahs: StateFlow<Set<String>> = _bookmarkedAyahs.asStateFlow()

    // Dua State
    private val _selectedDuaCategory = MutableStateFlow("সকল দোয়া")
    val selectedDuaCategory: StateFlow<String> = _selectedDuaCategory.asStateFlow()

    private val _duaSearchQuery = MutableStateFlow("")
    val duaSearchQuery: StateFlow<String> = _duaSearchQuery.asStateFlow()

    private val _bookmarkedDuas = MutableStateFlow(repository.getBookmarkedDuas())
    val bookmarkedDuas: StateFlow<Set<Int>> = _bookmarkedDuas.asStateFlow()

    // Compass Sensor Manager for Qibla Finder
    val compassSensorManager = CompassSensorManager(application)

    // Audio state
    val audioState: StateFlow<AudioState> = audioManager.audioState

    // Reminders (Waqt Reminder Window)
    val pendingReminder: StateFlow<ActiveReminder?> = reminderManager.pendingReminder

    init {
        // Initial setup and database check
        viewModelScope.launch {
            repository.checkAndSeedDatabase()
            val today = _todayDateStr.value
            repository.ensureTodayRecordsExist(today)
            updateRealTimeClockAndCountdown()
            updateAstronomicalTimings()
        }

        // Real-Time 1-Second Ticker Loop
        viewModelScope.launch {
            while (true) {
                updateRealTimeClockAndCountdown()
                checkAutomatedPrayerReminders()
                delay(1000)
            }
        }

        // Observe today's records dynamically
        viewModelScope.launch {
            _todayDateStr.collect { date ->
                repository.getRecordsForDate(date).collect { list ->
                    _todayRecords.value = list
                }
            }
        }

        // Keep selected date records updated
        viewModelScope.launch {
            _selectedCalendarDate.collect { date ->
                repository.getRecordsForDate(date).collect { list ->
                    _selectedDateRecords.value = list
                }
            }
        }

        // When location or calculation method changes in settings, recalculate
        viewModelScope.launch {
            userSettings.collect {
                updateAstronomicalTimings()
                updateRealTimeClockAndCountdown()
            }
        }
    }

    private fun updateAstronomicalTimings() {
        val sun = repository.getSunriseAndSunset()
        _sunriseTime.value = sun.first
        _sunsetTime.value = sun.second

        val sehriIftar = repository.getSehriAndIftar()
        _sehriTime.value = sehriIftar.first
        _iftarTime.value = sehriIftar.second
    }

    /**
     * Real-time clock and countdown update running every 1000ms.
     */
    private fun updateRealTimeClockAndCountdown() {
        val now = Date()
        val calendar = Calendar.getInstance().apply { time = now }

        // Live Clock
        _liveClockTime.value = SimpleDateFormat("hh:mm:ss a", Locale.US).format(now)
        _liveClockBengali.value = formatBengaliClock(now)

        // Check if date rolled over past midnight
        val currentDateStr = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(now)
        if (currentDateStr != _todayDateStr.value) {
            _todayDateStr.value = currentDateStr
            _todayDisplayDate.value = IslamicDateUtils.getFullDateHeader(now)
            triggeredRemindersToday.clear()
            viewModelScope.launch {
                repository.ensureTodayRecordsExist(currentDateStr)
            }
        }

        // Calculate current and next prayer
        val (current, next) = repository.getCurrentAndNextPrayer()
        _currentPrayerName.value = current.name
        _nextPrayerName.value = next.name
        _nextPrayerTime.value = next.formattedStart

        // Exact countdown in seconds
        val totalSecondsRemaining = repository.getSecondsUntilNextPrayer(next)
        _countdownSeconds.value = totalSecondsRemaining

        val hours = (totalSecondsRemaining / 3600).toInt()
        val mins = ((totalSecondsRemaining % 3600) / 60).toInt()
        val secs = (totalSecondsRemaining % 60).toInt()

        // Display string with seconds
        _countdownDisplay.value = when {
            hours > 0 -> "${toBengaliNum(hours)} ঘণ্টা ${toBengaliNum(mins)} মিনিট ${toBengaliNum(secs)} সেকেন্ড"
            mins > 0 -> "${toBengaliNum(mins)} মিনিট ${toBengaliNum(secs)} সেকেন্ড"
            else -> "${toBengaliNum(secs)} সেকেন্ড"
        }

        // Digital countdown format: HH:MM:SS
        _countdownDigital.value = String.format(
            Locale.US,
            "%02d:%02d:%02d",
            hours,
            mins,
            secs
        ).let { PrayerTimeCalculator.toBengaliNum(it) }

        // Progress calculation of current waqt
        val currentStartSeconds = (current.startHour * 3600) + (current.startMinute * 60)
        val nowSeconds = (calendar.get(Calendar.HOUR_OF_DAY) * 3600) +
                (calendar.get(Calendar.MINUTE) * 60) +
                calendar.get(Calendar.SECOND)

        val nextStartSeconds = (next.startHour * 3600) + (next.startMinute * 60)
        val totalSpan = if (nextStartSeconds > currentStartSeconds) {
            nextStartSeconds - currentStartSeconds
        } else {
            (24 * 3600) - currentStartSeconds + nextStartSeconds
        }

        val elapsed = if (nowSeconds >= currentStartSeconds) {
            nowSeconds - currentStartSeconds
        } else {
            (24 * 3600) - currentStartSeconds + nowSeconds
        }

        if (totalSpan > 0) {
            _currentPrayerProgress.value = (elapsed.toFloat() / totalSpan.toFloat()).coerceIn(0f, 1f)
        }
    }

    /**
     * Real-time automated reminder trigger:
     * When current prayer has elapsed past user's reminder threshold (e.g. 10, 15, 30 min)
     * and is unrecorded/pending, triggers the Waqt Reminder Window dialog and notification!
     */
    private fun checkAutomatedPrayerReminders() {
        val (current, _) = repository.getCurrentAndNextPrayer()
        val now = Calendar.getInstance()
        val nowMinutes = now.get(Calendar.HOUR_OF_DAY) * 60 + now.get(Calendar.MINUTE)
        val currentStartMinutes = current.startHour * 60 + current.startMinute

        val elapsedMinutes = if (nowMinutes >= currentStartMinutes) {
            nowMinutes - currentStartMinutes
        } else {
            (24 * 60) - currentStartMinutes + nowMinutes
        }

        val settings = userSettings.value
        val reminderThreshold = settings.reminderDelayMinutes

        val reminderKey = "${todayDateStr}_${current.name}"
        if (elapsedMinutes >= reminderThreshold && !triggeredRemindersToday.contains(reminderKey)) {
            val records = _todayRecords.value
            val currentRecord = records.find { it.prayer == current.name }
            if (currentRecord == null || currentRecord.status == "PENDING") {
                triggeredRemindersToday.add(reminderKey)
                reminderManager.trigger30MinReminder(
                    prayerName = current.name,
                    startTime = current.formattedStart,
                    settings = settings
                )
            }
        }
    }

    /**
     * Core Feature: Open Waqt Reminder Window directly on demand.
     */
    fun openWaqtReminderWindow(prayerName: String? = null) {
        val (current, _) = repository.getCurrentAndNextPrayer()
        val targetName = prayerName ?: current.name
        val timing = repository.getPrayerTimingsForToday().find { it.name == targetName } ?: current
        reminderManager.trigger30MinReminder(
            prayerName = targetName,
            startTime = timing.formattedStart,
            settings = userSettings.value
        )
    }

    fun openPrayerConfirmation(prayerName: String) {
        _activeConfirmingPrayer.value = prayerName
        _showPrayerConfirmation.value = true
    }

    fun closePrayerConfirmation() {
        _showPrayerConfirmation.value = false
    }

    fun openProfileDialog() {
        _showProfileDialog.value = true
    }

    fun closeProfileDialog() {
        _showProfileDialog.value = false
    }

    fun updateProfile(
        name: String,
        district: String,
        gender: String,
        goal: String,
        method: String,
        profilePicUri: String? = null,
        avatarPreset: String? = null
    ) {
        val current = userSettings.value
        val newSettings = current.copy(
            userName = name.trim().ifBlank { "মুহাম্মাদ" },
            location = district,
            userDistrict = district,
            userGender = gender,
            userGoal = goal,
            calculationMethod = method,
            profilePictureUri = profilePicUri ?: current.profilePictureUri,
            avatarPreset = avatarPreset ?: current.avatarPreset
        )
        repository.updateSettings(newSettings)
        updateAstronomicalTimings()
        updateRealTimeClockAndCountdown()
        closeProfileDialog()
        _confirmationSuccessMsg.value = "প্রোফাইল সফলভাবে আপডেট করা হয়েছে!"
    }

    fun updateProfilePicture(uri: String?, preset: String = "brother_1") {
        val current = userSettings.value
        val newSettings = current.copy(
            profilePictureUri = uri,
            avatarPreset = preset
        )
        repository.updateSettings(newSettings)
        _confirmationSuccessMsg.value = "প্রোফাইল ছবি সফলভাবে পরিবর্তিত হয়েছে!"
    }

    fun getQiblaBearingForUser(): Double {
        val (lat, lng) = QiblaCalculator.getCoordinatesForDistrict(userSettings.value.userDistrict)
        return QiblaCalculator.calculateQiblaBearing(lat, lng)
    }

    fun getQiblaDistanceKmForUser(): Double {
        val (lat, lng) = QiblaCalculator.getCoordinatesForDistrict(userSettings.value.userDistrict)
        return QiblaCalculator.calculateDistanceToKaabaKm(lat, lng)
    }

    fun recordCompleted(
        prayerName: String,
        location: String,
        isJamaat: Boolean,
        completedTime: String? = null
    ) {
        viewModelScope.launch {
            val nowTime = completedTime ?: SimpleDateFormat("hh:mm a", Locale.US).format(Date())
            repository.recordPrayer(
                date = todayDateStr,
                prayerName = prayerName,
                status = "COMPLETED",
                location = location,
                jamaat = isJamaat,
                completedAt = nowTime,
                note = null
            )
            reminderManager.dismissReminder()
            _showPrayerConfirmation.value = false
            _confirmationSuccessMsg.value = "আলহামদুলিল্লাহ! ${prayerName} নামাজের রেকর্ড সংরক্ষণ করা হয়েছে।"
        }
    }

    fun recordMissed(prayerName: String, reason: String? = null) {
        viewModelScope.launch {
            repository.recordPrayer(
                date = todayDateStr,
                prayerName = prayerName,
                status = "MISSED",
                location = null,
                jamaat = false,
                completedAt = null,
                note = reason ?: "ওয়াক্ত অতিক্রান্ত"
            )
            reminderManager.dismissReminder()
            _showPrayerConfirmation.value = false
            _confirmationSuccessMsg.value = "${prayerName} নামাজের মিস রেকর্ড সংরক্ষণ করা হয়েছে।"
        }
    }

    fun togglePrayerRecordStatus(record: PrayerRecord) {
        viewModelScope.launch {
            val nextStatus = when (record.status) {
                "COMPLETED" -> "MISSED"
                "MISSED" -> "PENDING"
                else -> "COMPLETED"
            }
            val location = if (nextStatus == "COMPLETED") "মসজিদ" else null
            val jamaat = nextStatus == "COMPLETED"
            val compTime = if (nextStatus == "COMPLETED") SimpleDateFormat("hh:mm a", Locale.US).format(Date()) else null

            repository.recordPrayer(
                date = record.date,
                prayerName = record.prayer,
                status = nextStatus,
                location = location,
                jamaat = jamaat,
                completedAt = compTime
            )
        }
    }

    fun dismissReminder() {
        reminderManager.dismissReminder()
    }

    fun snoozeReminder(minutes: Int = 10) {
        reminderManager.dismissReminder()
        viewModelScope.launch {
            delay(minutes * 60 * 1000L)
            val (current, _) = repository.getCurrentAndNextPrayer()
            val record = _todayRecords.value.find { it.prayer == current.name }
            if (record == null || record.status == "PENDING") {
                reminderManager.trigger30MinReminder(
                    prayerName = current.name,
                    startTime = current.formattedStart,
                    settings = userSettings.value
                )
            }
        }
    }

    fun clearDemoData() {
        viewModelScope.launch {
            repository.clearAllRecords()
            _confirmationSuccessMsg.value = "সকল ডেমো ডাটা সফলভাবে মুছে ফেলা হয়েছে। নতুন করে ট্র্যাকিং শুরু করুন।"
        }
    }

    fun clearConfirmationMsg() {
        _confirmationSuccessMsg.value = null
    }

    fun selectCalendarDate(date: String) {
        _selectedCalendarDate.value = date
    }

    fun selectSurah(surah: Surah) {
        _selectedSurah.value = surah
    }

    fun setQuranSearchQuery(query: String) {
        _quranSearchQuery.value = query
    }

    fun toggleSurahBookmark(surahId: Int) {
        val current = _bookmarkedSurahs.value.toMutableSet()
        if (current.contains(surahId)) {
            current.remove(surahId)
        } else {
            current.add(surahId)
        }
        _bookmarkedSurahs.value = current
        repository.saveBookmarkedSurahs(current)
    }

    fun toggleAyahBookmark(surahId: Int, ayahNumber: Int) {
        val key = "$surahId:$ayahNumber"
        val current = _bookmarkedAyahs.value.toMutableSet()
        if (current.contains(key)) {
            current.remove(key)
        } else {
            current.add(key)
        }
        _bookmarkedAyahs.value = current
        repository.saveBookmarkedAyahs(current)
    }

    fun isAyahBookmarked(surahId: Int, ayahNumber: Int): Boolean {
        return _bookmarkedAyahs.value.contains("$surahId:$ayahNumber")
    }

    fun selectDuaCategory(category: String) {
        _selectedDuaCategory.value = category
    }

    fun setDuaCategory(category: String) {
        selectDuaCategory(category)
    }

    fun setDuaSearchQuery(query: String) {
        _duaSearchQuery.value = query
    }

    fun toggleDuaBookmark(duaId: Int) {
        val current = _bookmarkedDuas.value.toMutableSet()
        if (current.contains(duaId)) {
            current.remove(duaId)
        } else {
            current.add(duaId)
        }
        _bookmarkedDuas.value = current
        repository.saveBookmarkedDuas(current)
    }

    fun updateSettings(settings: UserSettings) {
        repository.updateSettings(settings)
    }

    // Helper: calculate complete monthly stats
    fun computeMonthlySummary(records: List<PrayerRecord>): MonthSummary {
        if (records.isEmpty()) {
            return MonthSummary()
        }

        var completed = 0
        var missed = 0
        var jamaatWaqt = 0
        var homeWaqt = 0
        var otherWaqt = 0

        val daysGroup = records.groupBy { it.date }
        var fullDays = 0
        var missedDays = 0
        var jamaatDays = 0
        var homeDays = 0

        val prayerMap = mutableMapOf<String, MutableList<PrayerRecord>>()
        listOf("ফজর", "যোহর", "আসর", "মাগরিব", "এশা").forEach {
            prayerMap[it] = mutableListOf()
        }

        for (r in records) {
            prayerMap[r.prayer]?.add(r)
            if (r.status == "COMPLETED") {
                completed++
                if (r.jamaat) jamaatWaqt++
                when (r.location) {
                    "মসজিদ" -> {}
                    "বাসায়" -> homeWaqt++
                    else -> otherWaqt++
                }
            } else if (r.status == "MISSED") {
                missed++
            }
        }

        for ((_, dayList) in daysGroup) {
            val compInDay = dayList.count { it.status == "COMPLETED" }
            val missInDay = dayList.count { it.status == "MISSED" }
            if (compInDay >= 5) fullDays++
            if (missInDay > 0) missedDays++
            if (dayList.any { it.jamaat }) jamaatDays++
            if (dayList.any { it.location == "বাসায়" }) homeDays++
        }

        val prayerStats = prayerMap.mapValues { (_, list) ->
            SinglePrayerStat(
                completed = list.count { it.status == "COMPLETED" },
                missed = list.count { it.status == "MISSED" },
                jamaat = list.count { it.jamaat },
                home = list.count { it.location == "বাসায়" }
            )
        }

        return MonthSummary(
            totalWaqt = records.size,
            completedCount = completed,
            missedCount = missed,
            fullDaysCount = fullDays,
            missedDaysCount = missedDays,
            jamaatWaqtCount = jamaatWaqt,
            jamaatDaysCount = jamaatDays,
            homeWaqtCount = homeWaqt,
            homeDaysCount = homeDays,
            otherWaqtCount = otherWaqt,
            prayerStats = prayerStats
        )
    }

    companion object {
        fun toBengaliNum(num: Any): String {
            return PrayerTimeCalculator.toBengaliNum(num)
        }

        fun formatBengaliClock(date: Date = Date()): String {
            val cal = Calendar.getInstance().apply { time = date }
            val hour24 = cal.get(Calendar.HOUR_OF_DAY)
            val h12 = if (hour24 == 0) 12 else if (hour24 > 12) hour24 - 12 else hour24
            val m = cal.get(Calendar.MINUTE)
            val s = cal.get(Calendar.SECOND)

            val period = when {
                hour24 in 4..5 -> "ভোর"
                hour24 in 6..11 -> "সকাল"
                hour24 in 12..14 -> "দুপুর"
                hour24 in 15..17 -> "বিকাল"
                hour24 in 18..19 -> "সন্ধ্যা"
                else -> "রাত"
            }

            val timeStr = String.format(Locale.US, "%02d:%02d:%02d", h12, m, s)
            return "${PrayerTimeCalculator.toBengaliNum(timeStr)} $period"
        }
    }

    override fun onCleared() {
        super.onCleared()
        audioManager.release()
    }
}
