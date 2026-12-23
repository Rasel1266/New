package com.example.util

import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.sin
import kotlin.math.sqrt

/**
 * High-precision Qibla Direction & Geodetic Calculator.
 * Calculates exact great-circle spherical bearing and distance from any user location to the Holy Kaaba in Makkah.
 */
object QiblaCalculator {

    // Coordinates of Al-Masjid Al-Haram (The Holy Kaaba, Makkah Al-Mukarramah)
    const val KAABA_LATITUDE = 21.422487
    const val KAABA_LONGITUDE = 39.826206

    data class LocationPoint(
        val name: String,
        val latitude: Double,
        val longitude: Double
    )

    // Comprehensive list of Bangladesh districts and major cities
    val DISTRICT_COORDINATES = mapOf(
        "ঢাকা, বাংলাদেশ" to LocationPoint("ঢাকা", 23.8103, 90.4125),
        "ঢাকা" to LocationPoint("ঢাকা", 23.8103, 90.4125),
        "চট্টগ্রাম" to LocationPoint("চট্টগ্রাম", 22.3569, 91.7832),
        "সিলেট" to LocationPoint("সিলেট", 24.8949, 91.8687),
        "রাজশাহী" to LocationPoint("রাজশাহী", 24.3636, 88.6241),
        "খুলনা" to LocationPoint("খুলনা", 22.8456, 89.5403),
        "বরিশাল" to LocationPoint("বরিশাল", 22.7010, 90.3535),
        "রংপুর" to LocationPoint("রংপুর", 25.7439, 89.2752),
        "ময়মনসিংহ" to LocationPoint("ময়মনসিংহ", 24.7471, 90.4203),
        "কুমিল্লা" to LocationPoint("কুমিল্লা", 23.4607, 91.1809),
        "কক্সবাজার" to LocationPoint("কক্সবাজার", 21.4272, 92.0058),
        "বগুড়া" to LocationPoint("বগুড়া", 24.8465, 89.3777),
        "নোয়াখালী" to LocationPoint("নোয়াখালী", 22.8696, 91.0994),
        "গাজীপুর" to LocationPoint("গাজীপুর", 23.9999, 90.4203),
        "ফরিদপুর" to LocationPoint("ফরিদপুর", 23.6071, 89.8429),
        "যশোর" to LocationPoint("যশোর", 23.1664, 89.2081),
        "দিনাজপুর" to LocationPoint("দিনাজপুর", 25.6279, 88.6332),
        "পাবনা" to LocationPoint("পাবনা", 24.0129, 89.2467),
        "কুষ্টিয়া" to LocationPoint("কুষ্টিয়া", 23.9013, 89.1205),
        "টাঙ্গাইল" to LocationPoint("টাঙ্গাইল", 24.2513, 89.9167),
        "কিশোরগঞ্জ" to LocationPoint("কিশোরগঞ্জ", 24.4449, 90.7766),
        "ব্রাহ্মণবাড়িয়া" to LocationPoint("ব্রাহ্মণবাড়িয়া", 23.9608, 91.1115),
        "চাঁদপুর" to LocationPoint("চাঁদপুর", 23.2321, 90.6631),
        "ফেনী" to LocationPoint("ফেনী", 23.0186, 91.3966)
    )

    /**
     * Calculates the great-circle forward azimuth bearing to the Holy Kaaba.
     * Returns direction in degrees (0.0° - 359.9° relative to True North).
     */
    fun calculateQiblaBearing(userLat: Double, userLng: Double): Double {
        val kaabaLatRad = Math.toRadians(KAABA_LATITUDE)
        val kaabaLngRad = Math.toRadians(KAABA_LONGITUDE)
        val userLatRad = Math.toRadians(userLat)
        val userLngRad = Math.toRadians(userLng)

        val deltaLng = kaabaLngRad - userLngRad
        val y = sin(deltaLng) * cos(kaabaLatRad)
        val x = cos(userLatRad) * sin(kaabaLatRad) - sin(userLatRad) * cos(kaabaLatRad) * cos(deltaLng)

        val bearingRad = atan2(y, x)
        val bearingDeg = Math.toDegrees(bearingRad)
        return (bearingDeg + 360.0) % 360.0
    }

    /**
     * Calculates the surface distance to Makkah in kilometers using the Haversine formula.
     */
    fun calculateDistanceToKaabaKm(userLat: Double, userLng: Double): Double {
        val earthRadiusKm = 6371.0
        val dLat = Math.toRadians(KAABA_LATITUDE - userLat)
        val dLng = Math.toRadians(KAABA_LONGITUDE - userLng)
        val a = sin(dLat / 2) * sin(dLat / 2) +
                cos(Math.toRadians(userLat)) * cos(Math.toRadians(KAABA_LATITUDE)) *
                sin(dLng / 2) * sin(dLng / 2)
        val c = 2 * atan2(sqrt(a), sqrt(1 - a))
        return earthRadiusKm * c
    }

    /**
     * Resolves coordinates for a district name or falls back to Dhaka.
     */
    fun getCoordinatesForDistrict(districtName: String): Pair<Double, Double> {
        val cleanName = districtName.trim()
        val found = DISTRICT_COORDINATES[cleanName]
            ?: DISTRICT_COORDINATES.entries.find { cleanName.contains(it.key) || it.key.contains(cleanName) }?.value
        return if (found != null) {
            Pair(found.latitude, found.longitude)
        } else {
            Pair(23.8103, 90.4125) // Default to Dhaka
        }
    }

    /**
     * Converts English numbers to Bengali numerals.
     */
    fun toBengaliDigits(number: Any): String {
        val bnDigits = charArrayOf('০', '১', '২', '৩', '৪', '৫', '৬', '৭', '৮', '৯')
        val str = number.toString()
        val sb = StringBuilder()
        for (ch in str) {
            if (ch in '0'..'9') {
                sb.append(bnDigits[ch - '0'])
            } else {
                sb.append(ch)
            }
        }
        return sb.toString()
    }

    /**
     * Formats compass degree into Bengali cardinal or intermediate direction.
     */
    fun getBengaliDirectionName(degrees: Double): String {
        val deg = (degrees % 360.0 + 360.0) % 360.0
        return when {
            deg >= 337.5 || deg < 22.5 -> "উত্তর (North)"
            deg >= 22.5 && deg < 67.5 -> "উত্তর-পূর্ব (NE)"
            deg >= 67.5 && deg < 112.5 -> "পূর্ব (East)"
            deg >= 112.5 && deg < 157.5 -> "দক্ষিণ-পূর্ব (SE)"
            deg >= 157.5 && deg < 202.5 -> "দক্ষিণ (South)"
            deg >= 202.5 && deg < 247.5 -> "দক্ষিণ-পশ্চিম (SW)"
            deg >= 247.5 && deg < 292.5 -> "পশ্চিম (West)"
            else -> "পশ্চিম-উত্তর (NW)"
        }
    }
}
