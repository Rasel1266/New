package com.example

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.data.AppDatabase
import com.example.data.PrayerRepository
import com.example.util.QiblaCalculator
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class ExampleRobolectricTest {

    @Test
    fun `read string from context`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("ইসলামিক জীবনসঙ্গী", appName)
    }

    @Test
    fun `qibla calculator computes accurate direction and distance for Dhaka`() {
        val (lat, lng) = QiblaCalculator.getCoordinatesForDistrict("ঢাকা, বাংলাদেশ")
        val bearing = QiblaCalculator.calculateQiblaBearing(lat, lng)
        val distance = QiblaCalculator.calculateDistanceToKaabaKm(lat, lng)

        // Dhaka Qibla angle is roughly ~277.5° (West-Northwest)
        assertTrue("Qibla bearing should be around 277 degrees", bearing in 270.0..285.0)
        assertTrue("Distance to Kaaba should be around 4950 km", distance in 4500.0..5500.0)

        val bnDigits = QiblaCalculator.toBengaliDigits(278)
        assertEquals("২৭৮", bnDigits)
    }

    @Test
    fun `user settings persists profile name and favorites in repository`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val db = Room.inMemoryDatabaseBuilder(context, AppDatabase::class.java).allowMainThreadQueries().build()
        val repo = PrayerRepository(db.prayerDao(), context)

        val initial = repo.userSettings.value
        assertNotNull(initial.userName)

        // Update profile
        val updated = initial.copy(
            userName = "আব্দুল্লাহ",
            userDistrict = "সিলেট",
            profilePictureUri = "content://media/photo/123",
            avatarPreset = "sister_1"
        )
        repo.updateSettings(updated)

        val loaded = repo.userSettings.value
        assertEquals("আব্দুল্লাহ", loaded.userName)
        assertEquals("সিলেট", loaded.userDistrict)
        assertEquals("content://media/photo/123", loaded.profilePictureUri)
        assertEquals("sister_1", loaded.avatarPreset)

        // Save favorite duas & verses
        repo.saveBookmarkedDuas(setOf(1, 2, 5))
        val savedDuas = repo.getBookmarkedDuas()
        assertTrue(savedDuas.contains(1))
        assertTrue(savedDuas.contains(5))

        repo.saveBookmarkedAyahs(setOf("2:255", "36:58"))
        val savedAyahs = repo.getBookmarkedAyahs()
        assertTrue(savedAyahs.contains("2:255"))

        db.close()
    }
}
