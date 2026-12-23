package com.example.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface PrayerDao {
    @Query("SELECT * FROM prayer_records WHERE date = :date ORDER BY id ASC")
    fun getRecordsForDate(date: String): Flow<List<PrayerRecord>>

    @Query("SELECT * FROM prayer_records WHERE substr(date, 1, 7) = :monthPrefix ORDER BY date ASC, id ASC")
    fun getRecordsForMonth(monthPrefix: String): Flow<List<PrayerRecord>>

    @Query("SELECT * FROM prayer_records WHERE date >= :startDate ORDER BY date ASC, id ASC")
    fun getRecordsSince(startDate: String): Flow<List<PrayerRecord>>

    @Query("SELECT * FROM prayer_records ORDER BY date DESC, id ASC")
    fun getAllRecords(): Flow<List<PrayerRecord>>

    @Query("SELECT * FROM prayer_records WHERE date = :date AND prayer = :prayer LIMIT 1")
    suspend fun getRecord(date: String, prayer: String): PrayerRecord?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRecord(record: PrayerRecord): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(records: List<PrayerRecord>)

    @Update
    suspend fun updateRecord(record: PrayerRecord)

    @Query("SELECT COUNT(*) FROM prayer_records")
    suspend fun getCount(): Int

    @Query("DELETE FROM prayer_records")
    suspend fun deleteAllRecords()

    @Query("DELETE FROM prayer_records WHERE date < :todayDate AND status = 'PENDING'")
    suspend fun deleteOldPendingRecords(todayDate: String)
}
