package com.example.data

import android.content.Context
import android.content.SharedPreferences
import com.example.util.PrayerTimeCalculator
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

data class UserSettings(
    val location: String = "ঢাকা, বাংলাদেশ",
    val userDistrict: String = "ঢাকা, বাংলাদেশ",
    val userGender: String = "ভাই (পুরুষ)",
    val language: String = "bn",
    val reminderDelayMinutes: Int = 30,
    val calculationMethod: String = "ইসলামিক ফাউন্ডেশন বাংলাদেশ",
    val strictMode: Boolean = true,
    val notificationSound: Boolean = true,
    val vibration: Boolean = true,
    val quranFontSize: Float = 20f,
    val userName: String = "মুহাম্মাদ",
    val userGoal: String = "৫ ওয়াক্ত জামাতে নামাজ আদায়",
    val profilePictureUri: String? = null,
    val avatarPreset: String = "brother_1"
)

data class PrayerTiming(
    val name: String,
    val startHour: Int,
    val startMinute: Int,
    val endHour: Int,
    val endMinute: Int,
    val arabicName: String = "",
    val isCurrentWaqt: Boolean = false
) {
    val formattedStart: String
        get() = formatTime(startHour, startMinute)

    val formattedEnd: String
        get() = formatTime(endHour, endMinute)

    private fun formatTime(hour: Int, minute: Int): String {
        val ampm = if (hour >= 12) "PM" else "AM"
        val h12 = if (hour == 0) 12 else if (hour > 12) hour - 12 else hour
        return String.format(Locale.US, "%02d:%02d %s", h12, minute, ampm)
    }
}

class PrayerRepository(
    private val prayerDao: PrayerDao,
    context: Context
) {
    private val prefs: SharedPreferences =
        context.getSharedPreferences("islamic_settings", Context.MODE_PRIVATE)

    private val _userSettings = MutableStateFlow(loadSettings())
    val userSettings: StateFlow<UserSettings> = _userSettings.asStateFlow()

    private fun loadSettings(): UserSettings {
        return UserSettings(
            location = prefs.getString("location", "ঢাকা, বাংলাদেশ") ?: "ঢাকা, বাংলাদেশ",
            userDistrict = prefs.getString("userDistrict", "ঢাকা, বাংলাদেশ") ?: "ঢাকা, বাংলাদেশ",
            userGender = prefs.getString("userGender", "ভাই (পুরুষ)") ?: "ভাই (পুরুষ)",
            language = prefs.getString("language", "bn") ?: "bn",
            reminderDelayMinutes = prefs.getInt("reminderDelayMinutes", 30),
            calculationMethod = prefs.getString("calculationMethod", "ইসলামিক ফাউন্ডেশন বাংলাদেশ") ?: "ইসলামিক ফাউন্ডেশন বাংলাদেশ",
            strictMode = prefs.getBoolean("strictMode", true),
            notificationSound = prefs.getBoolean("notificationSound", true),
            vibration = prefs.getBoolean("vibration", true),
            quranFontSize = prefs.getFloat("quranFontSize", 20f),
            userName = prefs.getString("userName", "মুহাম্মাদ") ?: "মুহাম্মাদ",
            userGoal = prefs.getString("userGoal", "৫ ওয়াক্ত জামাতে নামাজ আদায়") ?: "৫ ওয়াক্ত জামাতে নামাজ আদায়",
            profilePictureUri = prefs.getString("profilePictureUri", null),
            avatarPreset = prefs.getString("avatarPreset", "brother_1") ?: "brother_1"
        )
    }

    fun updateSettings(newSettings: UserSettings) {
        prefs.edit()
            .putString("location", newSettings.location)
            .putString("userDistrict", newSettings.userDistrict)
            .putString("userGender", newSettings.userGender)
            .putString("language", newSettings.language)
            .putInt("reminderDelayMinutes", newSettings.reminderDelayMinutes)
            .putString("calculationMethod", newSettings.calculationMethod)
            .putBoolean("strictMode", newSettings.strictMode)
            .putBoolean("notificationSound", newSettings.notificationSound)
            .putBoolean("vibration", newSettings.vibration)
            .putFloat("quranFontSize", newSettings.quranFontSize)
            .putString("userName", newSettings.userName)
            .putString("userGoal", newSettings.userGoal)
            .putString("profilePictureUri", newSettings.profilePictureUri)
            .putString("avatarPreset", newSettings.avatarPreset)
            .apply()
        _userSettings.value = newSettings
    }

    fun getBookmarkedDuas(): Set<Int> {
        val raw = prefs.getStringSet("bookmarked_duas", setOf("1", "2", "10")) ?: setOf("1", "2", "10")
        return raw.mapNotNull { it.toIntOrNull() }.toSet()
    }

    fun saveBookmarkedDuas(duas: Set<Int>) {
        prefs.edit().putStringSet("bookmarked_duas", duas.map { it.toString() }.toSet()).apply()
    }

    fun getBookmarkedSurahs(): Set<Int> {
        val raw = prefs.getStringSet("bookmarked_surahs", setOf("1", "36", "67", "112")) ?: setOf("1", "36", "67", "112")
        return raw.mapNotNull { it.toIntOrNull() }.toSet()
    }

    fun saveBookmarkedSurahs(surahs: Set<Int>) {
        prefs.edit().putStringSet("bookmarked_surahs", surahs.map { it.toString() }.toSet()).apply()
    }

    fun getBookmarkedAyahs(): Set<String> {
        return prefs.getStringSet("bookmarked_ayahs", setOf("1:1", "2:255", "3:18", "59:22")) ?: setOf("1:1", "2:255", "3:18", "59:22")
    }

    fun saveBookmarkedAyahs(ayahs: Set<String>) {
        prefs.edit().putStringSet("bookmarked_ayahs", ayahs).apply()
    }

    fun getRecordsForDate(date: String): Flow<List<PrayerRecord>> =
        prayerDao.getRecordsForDate(date)

    fun getRecordsForMonth(monthPrefix: String): Flow<List<PrayerRecord>> =
        prayerDao.getRecordsForMonth(monthPrefix)

    fun getAllRecords(): Flow<List<PrayerRecord>> =
        prayerDao.getAllRecords()

    suspend fun recordPrayer(
        date: String,
        prayerName: String,
        status: String,
        location: String?,
        jamaat: Boolean,
        completedAt: String?,
        note: String? = null
    ) {
        val timings = getPrayerTimingsForToday()
        val timing = timings.find { it.name == prayerName }
        val startTime = timing?.formattedStart ?: "00:00"
        val endTime = timing?.formattedEnd ?: "00:00"

        val existing = prayerDao.getRecord(date, prayerName)
        if (existing != null) {
            prayerDao.updateRecord(
                existing.copy(
                    status = status,
                    location = location,
                    jamaat = jamaat,
                    completedAt = completedAt,
                    note = note
                )
            )
        } else {
            prayerDao.insertRecord(
                PrayerRecord(
                    date = date,
                    prayer = prayerName,
                    prayerStartTime = startTime,
                    prayerEndTime = endTime,
                    status = status,
                    completedAt = completedAt,
                    location = location,
                    jamaat = jamaat,
                    note = note
                )
            )
        }
    }

    suspend fun checkAndSeedDatabase() {
        val today = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())
        // Clean any stale uncompleted pending records from previous days so reports are not polluted
        prayerDao.deleteOldPendingRecords(today)
        ensureTodayRecordsExist(today)
    }

    suspend fun clearAllRecords() {
        prayerDao.deleteAllRecords()
        val today = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())
        ensureTodayRecordsExist(today)
    }

    suspend fun ensureTodayRecordsExist(date: String) {
        val timings = getPrayerTimingsForToday()
        for (timing in timings) {
            val existing = prayerDao.getRecord(date, timing.name)
            if (existing == null) {
                prayerDao.insertRecord(
                    PrayerRecord(
                        date = date,
                        prayer = timing.name,
                        prayerStartTime = timing.formattedStart,
                        prayerEndTime = timing.formattedEnd,
                        status = "PENDING",
                        completedAt = null,
                        location = null,
                        jamaat = false,
                        note = null
                    )
                )
            }
        }
    }

    // Dynamic prayer time calculation based on location and date
    fun getPrayerTimingsForToday(date: Date = Date()): List<PrayerTiming> {
        val location = _userSettings.value.location
        val coords = PrayerTimeCalculator.getCoordinatesForLocation(location)
        val method = _userSettings.value.calculationMethod
        val isHanafi = !method.contains("শাফেয়ী")
        val calculated = PrayerTimeCalculator.calculate(
            date = date,
            lat = coords.lat,
            lng = coords.lng,
            isHanafiAsr = isHanafi
        )

        return listOf(
            PrayerTiming("ফজর", calculated.fajr.hour, calculated.fajr.minute, calculated.sunrise.hour, calculated.sunrise.minute, "الفجر"),
            PrayerTiming("যোহর", calculated.dhuhr.hour, calculated.dhuhr.minute, calculated.asr.hour, calculated.asr.minute, "الظهر"),
            PrayerTiming("আসর", calculated.asr.hour, calculated.asr.minute, calculated.maghrib.hour, calculated.maghrib.minute, "العصر"),
            PrayerTiming("মাগরিব", calculated.maghrib.hour, calculated.maghrib.minute, calculated.isha.hour, calculated.isha.minute, "المغرب"),
            PrayerTiming("এশা", calculated.isha.hour, calculated.isha.minute, 23, 59, "العشاء")
        )
    }

    fun getSunriseAndSunset(date: Date = Date()): Pair<String, String> {
        val location = _userSettings.value.location
        val coords = PrayerTimeCalculator.getCoordinatesForLocation(location)
        val calculated = PrayerTimeCalculator.calculate(date = date, lat = coords.lat, lng = coords.lng)
        return Pair(calculated.sunrise.format12Hour(), calculated.maghrib.format12Hour())
    }

    fun getSehriAndIftar(date: Date = Date()): Pair<String, String> {
        val location = _userSettings.value.location
        val coords = PrayerTimeCalculator.getCoordinatesForLocation(location)
        val calculated = PrayerTimeCalculator.calculate(date = date, lat = coords.lat, lng = coords.lng)
        return Pair(calculated.sehriEnd.format12Hour(), calculated.maghrib.format12Hour())
    }

    fun getCurrentAndNextPrayer(): Pair<PrayerTiming, PrayerTiming> {
        val timings = getPrayerTimingsForToday()
        val now = Calendar.getInstance()
        val currentMinutes = now.get(Calendar.HOUR_OF_DAY) * 60 + now.get(Calendar.MINUTE)

        var current = timings.last()
        var next = timings.first()

        for (i in timings.indices) {
            val t = timings[i]
            val startM = t.startHour * 60 + t.startMinute
            val endM = t.endHour * 60 + t.endMinute

            if (currentMinutes in startM..endM) {
                current = t
                next = if (i + 1 < timings.size) timings[i + 1] else timings[0]
                return Pair(current, next)
            }
        }

        // If between prayers (e.g. between sunrise and Dhuhr)
        for (i in timings.indices) {
            val t = timings[i]
            val startM = t.startHour * 60 + t.startMinute
            if (currentMinutes < startM) {
                next = t
                current = if (i > 0) timings[i - 1] else timings.last()
                return Pair(current, next)
            }
        }

        return Pair(current, next)
    }

    fun getSecondsUntilNextPrayer(nextPrayer: PrayerTiming): Long {
        val now = Calendar.getInstance()
        val currentSeconds = (now.get(Calendar.HOUR_OF_DAY) * 3600) + (now.get(Calendar.MINUTE) * 60) + now.get(Calendar.SECOND)
        val targetSeconds = (nextPrayer.startHour * 3600) + (nextPrayer.startMinute * 60)
        var diff = targetSeconds - currentSeconds
        if (diff < 0) {
            diff += (24 * 3600)
        }
        return diff.toLong()
    }

    fun getMinutesUntilNextPrayer(nextPrayer: PrayerTiming): Int {
        return (getSecondsUntilNextPrayer(nextPrayer) / 60).toInt()
    }
}
