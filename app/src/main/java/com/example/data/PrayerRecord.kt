package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "prayer_records")
data class PrayerRecord(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val date: String,             // Format: "YYYY-MM-DD" e.g. "2026-10-02"
    val prayer: String,           // "ফজর", "যোহর", "আসর", "মাগরিব", "এশা"
    val prayerStartTime: String,  // e.g. "04:30 AM"
    val prayerEndTime: String,    // e.g. "05:45 AM"
    val status: String,           // "COMPLETED" (আদায়), "MISSED" (মিস), "PENDING" (অপেক্ষমান)
    val completedAt: String? = null, // e.g. "05:08 AM"
    val location: String? = null,    // "মসজিদ", "বাসা", "অন্য কোথাও"
    val jamaat: Boolean = false,     // true / false
    val note: String? = null
)
