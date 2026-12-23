package com.example.util

import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

object IslamicDateUtils {

    private val BENGALI_DAYS = arrayOf(
        "রবিবার", "সোমবার", "মঙ্গলবার", "বুধবার", "বৃহস্পতিবার", "শুক্রবার", "শনিবার"
    )

    private val BENGALI_MONTHS = arrayOf(
        "জানুয়ারি", "ফেব্রুয়ারি", "মার্চ", "এপ্রিল", "মে", "জুন",
        "জুলাই", "আগস্ট", "সেপ্টেম্বর", "অক্টোবর", "নভেম্বর", "ডিসেম্বর"
    )

    private val HIJRI_MONTHS_BENGALI = arrayOf(
        "মুহাররম", "সফর", "রবিউল আউয়াল", "রবিউস সানি", "জমাদিউল আউয়াল", "জমাদিউস সানি",
        "রজব", "শাবান", "রমজান", "শাওয়াল", "জিলকদ", "জিলহজ"
    )

    /**
     * Converts a Gregorian date into a dynamic Bengali date string.
     * E.g. "রবিবার, ৪ অক্টোবর ২০২৬"
     */
    fun getBengaliDateString(date: Date = Date()): String {
        val cal = Calendar.getInstance().apply { time = date }
        val dayOfWeekIndex = cal.get(Calendar.DAY_OF_WEEK) - 1
        val dayOfMonth = cal.get(Calendar.DAY_OF_MONTH)
        val monthIndex = cal.get(Calendar.MONTH)
        val year = cal.get(Calendar.YEAR)

        val dayName = BENGALI_DAYS[dayOfWeekIndex.coerceIn(0, 6)]
        val monthName = BENGALI_MONTHS[monthIndex.coerceIn(0, 11)]

        return "$dayName, ${PrayerTimeCalculator.toBengaliNum(dayOfMonth)} $monthName ${PrayerTimeCalculator.toBengaliNum(year)}"
    }

    /**
     * Computes the estimated Hijri date from Gregorian date.
     */
    fun getHijriDateString(date: Date = Date()): String {
        val cal = Calendar.getInstance().apply { time = date }
        val d = cal.get(Calendar.DAY_OF_MONTH)
        val m = cal.get(Calendar.MONTH) + 1
        val y = cal.get(Calendar.YEAR)

        // Julian Day calculation
        val a = (14 - m) / 12
        val yPrime = y + 4800 - a
        val mPrime = m + 12 * a - 3
        val jd = d + (153 * mPrime + 2) / 5 + 365 * yPrime + yPrime / 4 - yPrime / 100 + yPrime / 400 - 32045

        // Approximate Hijri from Julian Day
        val l = jd - 1948440 + 10632
        val n = (l - 1) / 10631
        val lPrime = l - 10631 * n + 354
        val j = ((10985 - lPrime) / 5316) * ((50 * lPrime) / 17719) + (lPrime / 5670) * ((43 * lPrime) / 15238)
        val lDoublePrime = lPrime - ((30 - j) / 15) * ((17719 * j) / 50) - (j / 16) * ((15238 * j) / 43) + 29
        val hijriMonth = (24 * lDoublePrime) / 709
        val hijriDay = lDoublePrime - (709 * hijriMonth) / 24
        val hijriYear = 30 * n + j - 30

        val monthName = HIJRI_MONTHS_BENGALI.getOrElse(hijriMonth - 1) { "রবিউস সানি" }
        return "${PrayerTimeCalculator.toBengaliNum(hijriDay)} $monthName ${PrayerTimeCalculator.toBengaliNum(hijriYear)} হিজরি"
    }

    /**
     * Returns full combined header string:
     * E.g. "রবিবার, ৪ অক্টোবর ২০২৬ • ২৩ রবিউস সানি ১৪৪৮ হিজরি"
     */
    fun getFullDateHeader(date: Date = Date()): String {
        return "${getBengaliDateString(date)} • ${getHijriDateString(date)}"
    }
}
