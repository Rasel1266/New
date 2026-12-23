package com.example.util

import java.util.Calendar
import java.util.Date
import kotlin.math.*

/**
 * Real-time Astronomical Prayer Times Calculator based on solar coordinates.
 * Adheres to Islamic Foundation Bangladesh & University of Islamic Sciences, Karachi standards.
 */
object PrayerTimeCalculator {

    data class CalculatedTimings(
        val fajr: TimeOfDay,
        val sunrise: TimeOfDay,
        val dhuhr: TimeOfDay,
        val asr: TimeOfDay,
        val maghrib: TimeOfDay,
        val isha: TimeOfDay,
        val sehriEnd: TimeOfDay
    )

    data class TimeOfDay(val hour: Int, val minute: Int) {
        val totalMinutes: Int get() = hour * 60 + minute

        fun format12Hour(): String {
            val ampm = if (hour >= 12) "PM" else "AM"
            val h12 = if (hour == 0) 12 else if (hour > 12) hour - 12 else hour
            return String.format(java.util.Locale.US, "%02d:%02d %s", h12, minute, ampm)
        }

        fun formatBengali(): String {
            val ampm = if (hour < 12) "ভোর" else if (hour < 16) "দুপুর" else if (hour < 18) "বিকাল" else if (hour < 20) "সন্ধ্যা" else "রাত"
            val h12 = if (hour == 0) 12 else if (hour > 12) hour - 12 else hour
            return "${toBengaliNum(h12)}:${toBengaliNum(String.format(java.util.Locale.US, "%02d", minute))} $ampm"
        }
    }

    data class CityCoordinates(val name: String, val lat: Double, val lng: Double)

    val BANGLADESH_CITIES = listOf(
        CityCoordinates("ঢাকা, বাংলাদেশ", 23.8103, 90.4125),
        CityCoordinates("চট্টগ্রাম", 22.3569, 91.7832),
        CityCoordinates("সিলেট", 24.8949, 91.8687),
        CityCoordinates("রাজশাহী", 24.3745, 88.6042),
        CityCoordinates("খুলনা", 22.8456, 89.5403),
        CityCoordinates("বরিশাল", 22.7010, 90.3535),
        CityCoordinates("রংপুর", 25.7439, 89.2752),
        CityCoordinates("ময়মনসিংহ", 24.7471, 90.4203),
        CityCoordinates("কুমিল্লা", 23.4682, 91.1788),
        CityCoordinates("কক্সবাজার", 21.4272, 92.0058),
        CityCoordinates("বগুড়া", 24.8465, 89.3777),
        CityCoordinates("নোয়াখালী", 22.8696, 91.0993),
        CityCoordinates("গাজীপুর", 23.9999, 90.4203),
        CityCoordinates("নারায়ণগঞ্জ", 23.6238, 90.5000),
        CityCoordinates("দিনাজপুর", 25.6217, 88.6354),
        CityCoordinates("পাবনা", 24.0064, 89.2372)
    )

    fun getCoordinatesForLocation(location: String): CityCoordinates {
        return BANGLADESH_CITIES.find { location.contains(it.name.split(",")[0]) }
            ?: BANGLADESH_CITIES[0]
    }

    /**
     * Calculates astronomical prayer times for a given date, latitude, and longitude.
     * Uses Karachi / Islamic Foundation Bangladesh method:
     * - Fajr angle: 18.0°
     * - Isha angle: 18.0°
     * - Asr: Hanafi (shadow length = 2 * object length + noon shadow)
     */
    fun calculate(
        date: Date = Date(),
        lat: Double = 23.8103,
        lng: Double = 90.4125,
        timeZoneOffsetHours: Double = 6.0,
        isHanafiAsr: Boolean = true
    ): CalculatedTimings {
        val cal = Calendar.getInstance().apply { time = date }
        val dayOfYear = cal.get(Calendar.DAY_OF_YEAR)

        // Fractional year in radians
        val gamma = 2.0 * PI / 365.0 * (dayOfYear - 1)

        // Equation of time in minutes
        val eqtime = 229.18 * (0.000075 + 0.001868 * cos(gamma) - 0.032077 * sin(gamma) -
                0.014615 * cos(2.0 * gamma) - 0.040849 * sin(2.0 * gamma))

        // Solar declination angle in radians
        val decl = 0.006918 - 0.399912 * cos(gamma) + 0.070257 * sin(gamma) -
                0.006758 * cos(2.0 * gamma) + 0.000907 * sin(2.0 * gamma) -
                0.002697 * cos(3.0 * gamma) + 0.00148 * sin(3.0 * gamma)

        val latRad = Math.toRadians(lat)

        // Solar Noon (Dhuhr) in minutes from midnight
        val timeOffset = eqtime + 4.0 * lng - 60.0 * timeZoneOffsetHours
        val tstNoon = 720.0 - timeOffset
        val dhuhrMinutes = tstNoon + 4.0 // Add 4 minutes safety buffer after true noon

        // Helper to calculate hour angle in minutes for a given sun angle
        fun getHourAngleMinutes(angleDeg: Double): Double {
            val angleRad = Math.toRadians(angleDeg)
            val cosHA = (sin(angleRad) - sin(latRad) * sin(decl)) / (cos(latRad) * cos(decl))
            val clampedCos = cosHA.coerceIn(-1.0, 1.0)
            val haRad = acos(clampedCos)
            return Math.toDegrees(haRad) * 4.0
        }

        // Sunrise & Sunset angle is typically -0.833°
        val sunRiseSetHA = getHourAngleMinutes(-0.833)
        val sunriseMinutes = tstNoon - sunRiseSetHA
        val sunsetMinutes = tstNoon + sunRiseSetHA

        // Fajr (18° below horizon -> angle -18.0°)
        val fajrHA = getHourAngleMinutes(-18.0)
        val fajrMinutes = tstNoon - fajrHA

        // Isha (18° below horizon -> angle -18.0°)
        val ishaHA = getHourAngleMinutes(-18.0)
        val ishaMinutes = tstNoon + ishaHA

        // Asr Calculation (Shadow length factor: Hanafi = 2, Shafi'i = 1)
        val shadowFactor = if (isHanafiAsr) 2.0 else 1.0
        val zenithAngleAtNoon = abs(latRad - decl)
        val asrAltitude = atan(1.0 / (shadowFactor + tan(zenithAngleAtNoon)))
        val asrCosHA = (sin(asrAltitude) - sin(latRad) * sin(decl)) / (cos(latRad) * cos(decl))
        val asrHA = Math.toDegrees(acos(asrCosHA.coerceIn(-1.0, 1.0))) * 4.0
        val asrMinutes = tstNoon + asrHA

        fun Double.toTimeOfDay(): TimeOfDay {
            val totalMins = this.roundToInt().coerceIn(0, 1439)
            return TimeOfDay(totalMins / 60, totalMins % 60)
        }

        val fajrTime = fajrMinutes.toTimeOfDay()
        val sunriseTime = sunriseMinutes.toTimeOfDay()
        val dhuhrTime = dhuhrMinutes.toTimeOfDay()
        val asrTime = asrMinutes.toTimeOfDay()
        val maghribTime = sunsetMinutes.toTimeOfDay()
        val ishaTime = ishaMinutes.toTimeOfDay()
        val sehriEndTime = (fajrMinutes - 5.0).toTimeOfDay() // 5 minutes caution before Fajr

        return CalculatedTimings(
            fajr = fajrTime,
            sunrise = sunriseTime,
            dhuhr = dhuhrTime,
            asr = asrTime,
            maghrib = maghribTime,
            isha = ishaTime,
            sehriEnd = sehriEndTime
        )
    }

    fun toBengaliNum(num: Any): String {
        val bengaliDigits = charArrayOf('০', '১', '২', '৩', '৪', '৫', '৬', '৭', '৮', '৯')
        val str = num.toString()
        val sb = StringBuilder()
        for (ch in str) {
            if (ch in '0'..'9') {
                sb.append(bengaliDigits[ch - '0'])
            } else {
                sb.append(ch)
            }
        }
        return sb.toString()
    }
}
