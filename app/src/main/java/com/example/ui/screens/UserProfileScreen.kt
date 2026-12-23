package com.example.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkRemove
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Mosque
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PhotoCamera
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.data.DuaData
import com.example.data.DuaItem
import com.example.data.QuranData
import com.example.data.Surah
import com.example.ui.MainViewModel
import com.example.ui.components.GlassBadge
import com.example.ui.components.GlassButton
import com.example.ui.components.GlassCard
import com.example.ui.theme.EmeraldBright
import com.example.ui.theme.EmeraldDark
import com.example.ui.theme.EmeraldGlow
import com.example.ui.theme.IslamicGold
import com.example.ui.theme.IslamicGoldSoft
import com.example.ui.theme.StatusCompleted
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextSoftGreen
import com.example.ui.theme.TextWhite
import com.example.util.BrandLogoBadge
import com.example.util.BrandScaffoldBackground
import com.example.util.QiblaCalculator

/**
 * Data representation of a saved favorite verse from the Holy Quran
 */
data class SavedVerseView(
    val surahId: Int,
    val surahName: String,
    val surahArabic: String,
    val ayahNumber: Int,
    val arabic: String,
    val bengali: String
)

/**
 * Comprehensive User Profile Section (ইউজার প্রোফাইল).
 * Allows users to:
 * 1. Input/edit user name and personal Islamic goal
 * 2. Set an optional profile picture (via zero-permission Photo Picker or Islamic avatar presets)
 * 3. Save, browse, and manage favorite Duas (পছন্দের দোয়া) with 1-tap copy
 * 4. Save, browse, and manage favorite Quran verses (পছন্দের কুরআন আয়াত)
 * 5. View prayer stats & personal details in a premium dark glassmorphism layout with 100% Bengali labels.
 */
@Composable
fun UserProfileScreen(
    viewModel: MainViewModel,
    onBack: () -> Unit,
    onOpenQuranSurah: ((Surah) -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val userSettings by viewModel.userSettings.collectAsState()
    val bookmarkedDuas by viewModel.bookmarkedDuas.collectAsState()
    val bookmarkedSurahs by viewModel.bookmarkedSurahs.collectAsState()
    val bookmarkedAyahs by viewModel.bookmarkedAyahs.collectAsState()
    val todayRecords by viewModel.todayRecords.collectAsState()

    // 0: পছন্দের দোয়া, 1: পছন্দের আয়াত, 2: প্রোফাইল বিবরণ
    var selectedSectionTab by remember { mutableIntStateOf(0) }
    val sectionTabs = listOf("পছন্দের দোয়া", "পছন্দের আয়াত", "প্রোফাইল বিবরণ")

    // Dialog states
    var showEditNameDialog by remember { mutableStateOf(false) }
    var showAvatarPickerSheet by remember { mutableStateOf(false) }

    // Android Zero-Permission Photo Picker for optional custom avatar
    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri: Uri? ->
        if (uri != null) {
            viewModel.updateProfilePicture(uri.toString(), preset = "custom")
            Toast.makeText(context, "প্রোফাইল ছবি সফলভাবে যুক্ত হয়েছে!", Toast.LENGTH_SHORT).show()
        }
    }

    BackHandler {
        onBack()
    }

    // Resolve bookmarked Duas
    val favoriteDuas = remember(bookmarkedDuas) {
        DuaData.duas.filter { bookmarkedDuas.contains(it.id) }
    }

    // Resolve bookmarked Ayahs
    val favoriteVerses = remember(bookmarkedAyahs) {
        val list = mutableListOf<SavedVerseView>()
        bookmarkedAyahs.forEach { key ->
            val parts = key.split(":")
            if (parts.size == 2) {
                val sId = parts[0].toIntOrNull() ?: 0
                val aNum = parts[1].toIntOrNull() ?: 0
                val surah = QuranData.surahs.find { it.id == sId }
                if (surah != null) {
                    val ayah = surah.ayahs.find { it.number == aNum }
                    if (ayah != null) {
                        list.add(
                            SavedVerseView(
                                surahId = surah.id,
                                surahName = surah.nameBengali,
                                surahArabic = surah.nameArabic,
                                ayahNumber = ayah.number,
                                arabic = ayah.arabic,
                                bengali = ayah.bengali
                            )
                        )
                    }
                }
            }
        }
        list
    }

    val completedPrayersCount = todayRecords.count { it.status == "COMPLETED" }

    BrandScaffoldBackground(
        modifier = modifier.fillMaxSize(),
        useBlurredAsset = true,
        overlayAlpha = 0.86f
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
        ) {
            // ==================== TOP NAVIGATION BAR ====================
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color(0xF005140A))
                    .border(1.dp, Color(0x4034D399), RoundedCornerShape(20.dp))
                    .padding(horizontal = 12.dp, vertical = 8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(CircleShape)
                                .background(Color(0x3310B981))
                                .border(1.dp, Color(0x6634D399), CircleShape)
                                .clickable { onBack() },
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Back",
                                tint = TextWhite,
                                modifier = Modifier.size(20.dp)
                            )
                        }

                        Spacer(modifier = Modifier.width(12.dp))

                        Column {
                            Text(
                                text = "ইউজার প্রোফাইল",
                                color = TextWhite,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "ব্যক্তিগত আমল ও সংরক্ষিত তালিকা",
                                color = TextSoftGreen,
                                fontSize = 11.sp
                            )
                        }
                    }

                    // Edit Profile Dialog Trigger
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color(0x3310B981))
                            .border(1.dp, Color(0x6634D399), RoundedCornerShape(12.dp))
                            .clickable { showEditNameDialog = true }
                            .padding(horizontal = 10.dp, vertical = 6.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.Edit,
                                contentDescription = null,
                                tint = EmeraldGlow,
                                modifier = Modifier.size(13.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "সম্পাদনা",
                                color = EmeraldGlow,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }
            }

            // ==================== PROFILE HEADER CARD ====================
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 6.dp)
                    .shadow(16.dp, RoundedCornerShape(24.dp), spotColor = EmeraldBright)
                    .clip(RoundedCornerShape(24.dp))
                    .background(
                        Brush.verticalGradient(
                            listOf(
                                Color(0xF2072613),
                                Color(0xF8031208)
                            )
                        )
                    )
                    .border(
                        1.2.dp,
                        Brush.horizontalGradient(
                            listOf(Color(0x4034D399), Color(0x9910B981), Color(0x4034D399))
                        ),
                        RoundedCornerShape(24.dp)
                    )
                    .padding(16.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Profile Picture with glowing halo and photo change button
                    Box(
                        contentAlignment = Alignment.BottomEnd,
                        modifier = Modifier.size(92.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(92.dp)
                                .clip(CircleShape)
                                .background(Color(0x33064E3B))
                                .border(2.5.dp, EmeraldBright, CircleShape)
                                .shadow(8.dp, CircleShape, spotColor = EmeraldBright),
                            contentAlignment = Alignment.Center
                        ) {
                            if (!userSettings.profilePictureUri.isNullOrBlank()) {
                                AsyncImage(
                                    model = userSettings.profilePictureUri,
                                    contentDescription = "Profile Picture",
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .clip(CircleShape),
                                    contentScale = ContentScale.Crop
                                )
                            } else {
                                // Default Artistic Islamic Avatar Preset
                                IslamicPresetAvatarBadge(
                                    preset = userSettings.avatarPreset,
                                    size = 88.dp
                                )
                            }
                        }

                        // Camera / Edit overlay badge
                        Box(
                            modifier = Modifier
                                .size(28.dp)
                                .clip(CircleShape)
                                .background(IslamicGold)
                                .border(1.5.dp, Color.Black, CircleShape)
                                .clickable { showAvatarPickerSheet = true },
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.PhotoCamera,
                                contentDescription = "Change Picture",
                                tint = Color.Black,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // User Name
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.clickable { showEditNameDialog = true }
                    ) {
                        Text(
                            text = userSettings.userName,
                            color = TextWhite,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(
                            imageVector = Icons.Default.Edit,
                            contentDescription = null,
                            tint = EmeraldGlow,
                            modifier = Modifier.size(14.dp)
                        )
                    }

                    // User Gender & Location Chip
                    Spacer(modifier = Modifier.height(4.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        GlassBadge(
                            text = userSettings.userGender,
                            color = TextSoftGreen,
                            backgroundColor = Color(0x3310B981)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.LocationOn,
                                contentDescription = null,
                                tint = IslamicGold,
                                modifier = Modifier.size(12.dp)
                            )
                            Spacer(modifier = Modifier.width(3.dp))
                            Text(
                                text = userSettings.userDistrict,
                                color = IslamicGoldSoft,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }

                    // Personal Goal Motto
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "লক্ষ্য: ${userSettings.userGoal}",
                        color = Color(0xCC94A3B8),
                        fontSize = 11.sp,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    // STATS ROW (আজকের নামাজ, প্রিয় দোয়া, প্রিয় আয়াত)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceAround
                    ) {
                        ProfileStatItem(
                            count = "${QiblaCalculator.toBengaliDigits(completedPrayersCount)}/৫",
                            label = "আজকের সালাত",
                            color = StatusCompleted
                        )
                        ProfileStatItem(
                            count = "${QiblaCalculator.toBengaliDigits(favoriteDuas.size)}",
                            label = "প্রিয় দোয়া",
                            color = IslamicGold
                        )
                        ProfileStatItem(
                            count = "${QiblaCalculator.toBengaliDigits(favoriteVerses.size)}",
                            label = "সংরক্ষিত আয়াত",
                            color = EmeraldBright
                        )
                    }
                }
            }

            // ==================== SECTION TABS ====================
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 6.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(Color(0xDD041409))
                    .border(1.dp, Color(0x3334D399), RoundedCornerShape(14.dp))
                    .padding(4.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    sectionTabs.forEachIndexed { index, tabTitle ->
                        val isSelected = selectedSectionTab == index
                        val tabBg by animateColorAsState(
                            targetValue = if (isSelected) Color(0x4010B981) else Color.Transparent,
                            label = "tabBg"
                        )
                        val textColor by animateColorAsState(
                            targetValue = if (isSelected) EmeraldGlow else TextMuted,
                            label = "tabText"
                        )

                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(10.dp))
                                .background(tabBg)
                                .border(
                                    width = if (isSelected) 1.dp else 0.dp,
                                    color = if (isSelected) EmeraldBright.copy(alpha = 0.6f) else Color.Transparent,
                                    shape = RoundedCornerShape(10.dp)
                                )
                                .clickable { selectedSectionTab = index }
                                .padding(vertical = 8.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = tabTitle,
                                color = textColor,
                                fontSize = 12.sp,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                            )
                        }
                    }
                }
            }

            // ==================== SECTION CONTENT ====================
            when (selectedSectionTab) {
                0 -> {
                    // TAB 0: FAVORITE DUAS
                    FavoriteDuasTabContent(
                        duas = favoriteDuas,
                        onCopyDua = { dua ->
                            copyTextToClipboard(
                                context,
                                "${dua.title}\n${dua.arabic}\n${dua.pronunciation}\nঅর্থ: ${dua.meaning}\nসূত্র: ${dua.reference}"
                            )
                            Toast.makeText(context, "দোয়া ক্লিপবোর্ডে কপি করা হয়েছে!", Toast.LENGTH_SHORT).show()
                        },
                        onRemoveBookmark = { duaId ->
                            viewModel.toggleDuaBookmark(duaId)
                            Toast.makeText(context, "প্রিয় তালিকা থেকে অপসারণ করা হয়েছে", Toast.LENGTH_SHORT).show()
                        }
                    )
                }
                1 -> {
                    // TAB 1: FAVORITE QURAN VERSES
                    FavoriteVersesTabContent(
                        verses = favoriteVerses,
                        onCopyVerse = { v ->
                            copyTextToClipboard(
                                context,
                                "সূরা ${v.surahName} (আয়াত ${v.ayahNumber}):\n${v.arabic}\n${v.bengali}"
                            )
                            Toast.makeText(context, "আয়াত কপি করা হয়েছে!", Toast.LENGTH_SHORT).show()
                        },
                        onRemoveBookmark = { sId, aNum ->
                            viewModel.toggleAyahBookmark(sId, aNum)
                            Toast.makeText(context, "সংরক্ষিত আয়াত তালিকা থেকে সরানো হয়েছে", Toast.LENGTH_SHORT).show()
                        },
                        onAddPresetVerse = { sId, aNum ->
                            viewModel.toggleAyahBookmark(sId, aNum)
                            Toast.makeText(context, "আয়াত সফলভাবে সংরক্ষণ করা হয়েছে!", Toast.LENGTH_SHORT).show()
                        }
                    )
                }
                2 -> {
                    // TAB 2: PROFILE DETAILS & SETTINGS
                    ProfileDetailsTabContent(
                        userSettings = userSettings,
                        onEditProfile = { showEditNameDialog = true },
                        onChangePicture = { showAvatarPickerSheet = true }
                    )
                }
            }
        }
    }

    // ==================== EDIT NAME & GOAL DIALOG ====================
    if (showEditNameDialog) {
        var tempName by remember { mutableStateOf(userSettings.userName) }
        var tempGoal by remember { mutableStateOf(userSettings.userGoal) }

        AlertDialog(
            onDismissRequest = { showEditNameDialog = false },
            title = {
                Text(
                    text = "প্রোফাইল তথ্য পরিবর্তন",
                    color = TextWhite,
                    fontWeight = FontWeight.Bold,
                    fontSize = 17.sp
                )
            },
            text = {
                Column {
                    Text(
                        text = "আপনার নাম লিখুন:",
                        color = TextSoftGreen,
                        fontSize = 12.sp
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    OutlinedTextField(
                        value = tempName,
                        onValueChange = { tempName = it },
                        modifier = Modifier.fillMaxWidth(),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = TextWhite,
                            unfocusedTextColor = TextWhite,
                            focusedBorderColor = EmeraldBright,
                            unfocusedBorderColor = Color(0x6634D399)
                        ),
                        singleLine = true
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "আপনার আমলি লক্ষ্য:",
                        color = TextSoftGreen,
                        fontSize = 12.sp
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    OutlinedTextField(
                        value = tempGoal,
                        onValueChange = { tempGoal = it },
                        modifier = Modifier.fillMaxWidth(),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = TextWhite,
                            unfocusedTextColor = TextWhite,
                            focusedBorderColor = EmeraldBright,
                            unfocusedBorderColor = Color(0x6634D399)
                        ),
                        singleLine = true
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        viewModel.updateProfile(
                            name = tempName,
                            district = userSettings.userDistrict,
                            gender = userSettings.userGender,
                            goal = tempGoal,
                            method = userSettings.calculationMethod
                        )
                        showEditNameDialog = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = EmeraldBright)
                ) {
                    Text("সংরক্ষণ করুন", color = Color.Black, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showEditNameDialog = false }) {
                    Text("বাতিল", color = TextMuted)
                }
            },
            containerColor = Color(0xF80A1F12),
            shape = RoundedCornerShape(20.dp)
        )
    }

    // ==================== AVATAR & PHOTO PICKER DIALOG ====================
    if (showAvatarPickerSheet) {
        AvatarSelectionDialog(
            currentPreset = userSettings.avatarPreset,
            hasCustomPhoto = !userSettings.profilePictureUri.isNullOrBlank(),
            onSelectPreset = { preset ->
                viewModel.updateProfilePicture(null, preset = preset)
                showAvatarPickerSheet = false
                Toast.makeText(context, "অবতার সফলভাবে পরিবর্তন করা হয়েছে!", Toast.LENGTH_SHORT).show()
            },
            onPickFromGallery = {
                showAvatarPickerSheet = false
                photoPickerLauncher.launch(
                    PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                )
            },
            onRemovePhoto = {
                viewModel.updateProfilePicture(null, preset = "brother_1")
                showAvatarPickerSheet = false
                Toast.makeText(context, "প্রোফাইল ছবি সরানো হয়েছে", Toast.LENGTH_SHORT).show()
            },
            onDismiss = { showAvatarPickerSheet = false }
        )
    }
}

@Composable
private fun ProfileStatItem(
    count: String,
    label: String,
    color: Color
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = count,
            color = color,
            fontSize = 17.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = label,
            color = TextMuted,
            fontSize = 10.sp
        )
    }
}

/**
 * Tab 0: Favorite Duas List
 */
@Composable
private fun FavoriteDuasTabContent(
    duas: List<DuaItem>,
    onCopyDua: (DuaItem) -> Unit,
    onRemoveBookmark: (Int) -> Unit
) {
    if (duas.isEmpty()) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Box(
                    modifier = Modifier
                        .size(60.dp)
                        .clip(CircleShape)
                        .background(Color(0x3310B981)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Bookmark,
                        contentDescription = null,
                        tint = EmeraldBright,
                        modifier = Modifier.size(30.dp)
                    )
                }
                Spacer(modifier = Modifier.height(14.dp))
                Text(
                    text = "কোনো পছন্দের দোয়া সংরক্ষিত নেই",
                    color = TextWhite,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "'আরও' ট্যাবের দোয়া তালিকা থেকে যেকোনো দোয়ার স্টার বা বুকমার্কে চাপ দিয়ে এখানে দ্রুত অ্যাক্সেস করতে পারেন।",
                    color = TextMuted,
                    fontSize = 12.sp,
                    textAlign = TextAlign.Center,
                    lineHeight = 16.sp
                )
            }
        }
    } else {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(duas, key = { it.id }) { dua ->
                GlassCard(
                    modifier = Modifier.fillMaxWidth(),
                    backgroundColor = Color(0xF2071F10),
                    borderColor = Color(0x5534D399)
                ) {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            GlassBadge(
                                text = dua.category,
                                color = IslamicGold,
                                backgroundColor = Color(0x33F59E0B)
                            )
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                // Copy action
                                Box(
                                    modifier = Modifier
                                        .size(32.dp)
                                        .clip(CircleShape)
                                        .background(Color(0x2610B981))
                                        .clickable { onCopyDua(dua) },
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.ContentCopy,
                                        contentDescription = "Copy",
                                        tint = EmeraldGlow,
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.width(6.dp))
                                // Remove Bookmark action
                                Box(
                                    modifier = Modifier
                                        .size(32.dp)
                                        .clip(CircleShape)
                                        .background(Color(0x26EF4444))
                                        .clickable { onRemoveBookmark(dua.id) },
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.BookmarkRemove,
                                        contentDescription = "Remove",
                                        tint = Color(0xFFEF4444),
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = dua.title,
                            color = TextWhite,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        // Arabic Script
                        Text(
                            text = dua.arabic,
                            color = TextWhite,
                            fontSize = 17.sp,
                            fontWeight = FontWeight.SemiBold,
                            textAlign = TextAlign.Right,
                            modifier = Modifier.fillMaxWidth(),
                            lineHeight = 24.sp
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "উচ্চারণ: ${dua.pronunciation}",
                            color = TextSoftGreen,
                            fontSize = 12.sp,
                            lineHeight = 16.sp
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = "অর্থ: “${dua.meaning}”",
                            color = Color(0xEEFFFFFF),
                            fontSize = 12.sp,
                            lineHeight = 16.sp
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = "সূত্র: ${dua.reference}",
                            color = IslamicGoldSoft,
                            fontSize = 11.sp
                        )
                    }
                }
            }
            item {
                Spacer(modifier = Modifier.height(40.dp))
            }
        }
    }
}

/**
 * Tab 1: Favorite Quran Verses List
 */
@Composable
private fun FavoriteVersesTabContent(
    verses: List<SavedVerseView>,
    onCopyVerse: (SavedVerseView) -> Unit,
    onRemoveBookmark: (Int, Int) -> Unit,
    onAddPresetVerse: (Int, Int) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        if (verses.isEmpty()) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 20.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Box(
                            modifier = Modifier
                                .size(60.dp)
                                .clip(CircleShape)
                                .background(Color(0x3310B981)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.MenuBook,
                                contentDescription = null,
                                tint = EmeraldBright,
                                modifier = Modifier.size(30.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(14.dp))
                        Text(
                            text = "কোনো আয়াত সংরক্ষিত নেই",
                            color = TextWhite,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "নিচের গুরুত্বপূর্ণ ফজিলতপূর্ণ আয়াতগুলো এক ক্লিকে সংরক্ষণ করতে পারেন:",
                            color = TextMuted,
                            fontSize = 12.sp,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }

            // Quick Recommendations to save
            item {
                GlassCard(
                    modifier = Modifier.fillMaxWidth(),
                    backgroundColor = Color(0xEE041C0F),
                    borderColor = Color(0x66F59E0B)
                ) {
                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.AutoAwesome,
                                contentDescription = null,
                                tint = IslamicGold,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "প্রস্তাবিত ফজিলতপূর্ণ আয়াতসমূহ",
                                color = IslamicGold,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Spacer(modifier = Modifier.height(10.dp))

                        PresetVerseQuickAddCard(
                            surahName = "সূরা আল-বাকারা",
                            ayahNumber = 255,
                            title = "আয়াতুল কুরসি (সর্বশ্রেষ্ঠ আয়াত)",
                            onAdd = { onAddPresetVerse(2, 255) }
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        PresetVerseQuickAddCard(
                            surahName = "সূরা আল-ফাতিহা",
                            ayahNumber = 1,
                            title = "বিসমিল্লাহির রাহমানির রাহিম",
                            onAdd = { onAddPresetVerse(1, 1) }
                        )
                    }
                }
            }
        } else {
            items(verses, key = { "${it.surahId}:${it.ayahNumber}" }) { v ->
                GlassCard(
                    modifier = Modifier.fillMaxWidth(),
                    backgroundColor = Color(0xF2071F10),
                    borderColor = Color(0x5534D399)
                ) {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                GlassBadge(
                                    text = "সূরা ${v.surahName}",
                                    color = EmeraldBright,
                                    backgroundColor = Color(0x3310B981)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "আয়াত ${QiblaCalculator.toBengaliDigits(v.ayahNumber)}",
                                    color = IslamicGoldSoft,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Medium
                                )
                            }

                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .size(30.dp)
                                        .clip(CircleShape)
                                        .background(Color(0x2610B981))
                                        .clickable { onCopyVerse(v) },
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.ContentCopy,
                                        contentDescription = "Copy",
                                        tint = EmeraldGlow,
                                        modifier = Modifier.size(15.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.width(6.dp))
                                Box(
                                    modifier = Modifier
                                        .size(30.dp)
                                        .clip(CircleShape)
                                        .background(Color(0x26EF4444))
                                        .clickable { onRemoveBookmark(v.surahId, v.ayahNumber) },
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.BookmarkRemove,
                                        contentDescription = "Remove",
                                        tint = Color(0xFFEF4444),
                                        modifier = Modifier.size(15.dp)
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        // Arabic Verse
                        Text(
                            text = v.arabic,
                            color = TextWhite,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.SemiBold,
                            textAlign = TextAlign.Right,
                            modifier = Modifier.fillMaxWidth(),
                            lineHeight = 26.sp
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        // Bengali Translation
                        Text(
                            text = "“${v.bengali}”",
                            color = TextSoftGreen,
                            fontSize = 13.sp,
                            lineHeight = 17.sp
                        )
                    }
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(40.dp))
        }
    }
}

@Composable
private fun PresetVerseQuickAddCard(
    surahName: String,
    ayahNumber: Int,
    title: String,
    onAdd: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(Color(0x2610B981))
            .border(1.dp, Color(0x4034D399), RoundedCornerShape(12.dp))
            .padding(horizontal = 12.dp, vertical = 8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = title,
                    color = TextWhite,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "$surahName • আয়াত $ayahNumber",
                    color = TextSoftGreen,
                    fontSize = 10.sp
                )
            }
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color(0x4010B981))
                    .clickable { onAdd() }
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            ) {
                Text(
                    text = "+ সংরক্ষণ",
                    color = EmeraldGlow,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

/**
 * Tab 2: Profile Details & Preferences
 */
@Composable
private fun ProfileDetailsTabContent(
    userSettings: com.example.data.UserSettings,
    onEditProfile: () -> Unit,
    onChangePicture: () -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item {
            GlassCard(
                modifier = Modifier.fillMaxWidth(),
                backgroundColor = Color(0xF2071F10),
                borderColor = Color(0x5534D399)
            ) {
                Column {
                    Text(
                        text = "ব্যবহারকারীর তথ্য ও সেটিংস",
                        color = IslamicGoldSoft,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    ProfileInfoRow(label = "নাম", value = userSettings.userName)
                    ProfileInfoRow(label = "লিঙ্গ / সম্বোধন", value = userSettings.userGender)
                    ProfileInfoRow(label = "জেলা / এলাকা", value = userSettings.userDistrict)
                    ProfileInfoRow(label = "সালাত পদ্ধতি", value = userSettings.calculationMethod)
                    ProfileInfoRow(label = "রিমাইন্ডার বিলম্ব", value = "${userSettings.reminderDelayMinutes} মিনিট")
                    ProfileInfoRow(label = "স্ট্রিক্ট মোড", value = if (userSettings.strictMode) "সক্রিয় (অন)" else "নিষ্ক্রিয় (অফ)")
                    ProfileInfoRow(label = "নোটিফিকেশন শব্দ", value = if (userSettings.notificationSound) "চালু" else "বন্ধ")
                    ProfileInfoRow(label = "ভাইব্রেশন", value = if (userSettings.vibration) "চালু" else "বন্ধ")
                }
            }
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Button(
                    onClick = onEditProfile,
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0x3310B981)),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("নাম ও লক্ষ্য পরিবর্তন", color = EmeraldGlow, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
                Button(
                    onClick = onChangePicture,
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0x33F59E0B)),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("ছবি পরিবর্তন", color = IslamicGold, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(40.dp))
        }
    }
}

@Composable
private fun ProfileInfoRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = label, color = TextMuted, fontSize = 12.sp)
        Text(text = value, color = TextWhite, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
    }
}

/**
 * Islamic Preset Avatar Badge Component
 */
@Composable
fun IslamicPresetAvatarBadge(
    preset: String,
    size: androidx.compose.ui.unit.Dp
) {
    val (symbol, bgGradient) = when (preset) {
        "sister_1" -> Pair("🧕", listOf(Color(0xFF831843), Color(0xFF500724)))
        "mosque_1" -> Pair("🕌", listOf(Color(0xFF065F46), Color(0xFF022C22)))
        "quran_1" -> Pair("📖", listOf(Color(0xFF78350F), Color(0xFF451A03)))
        "crescent_1" -> Pair("🌙", listOf(Color(0xFF1E1B4B), Color(0xFF0F172A)))
        else -> Pair("👳‍♂️", listOf(Color(0xFF064E3B), Color(0xFF022C22))) // brother_1
    }

    Box(
        modifier = Modifier
            .size(size)
            .clip(CircleShape)
            .background(Brush.radialGradient(bgGradient)),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = symbol,
            fontSize = (size.value * 0.45f).sp
        )
    }
}

/**
 * Avatar / Profile Photo Selection Dialog
 */
@Composable
private fun AvatarSelectionDialog(
    currentPreset: String,
    hasCustomPhoto: Boolean,
    onSelectPreset: (String) -> Unit,
    onPickFromGallery: () -> Unit,
    onRemovePhoto: () -> Unit,
    onDismiss: () -> Unit
) {
    val presets = listOf(
        Pair("brother_1", "মুসলিম ভাই 👳‍♂️"),
        Pair("sister_1", "মুসলিমাহ 🧕"),
        Pair("mosque_1", "মসজিদ 🕌"),
        Pair("quran_1", "কুরআন 📖"),
        Pair("crescent_1", "চাঁদ 🌙")
    )

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = "প্রোফাইল ছবি নির্বাচন করুন",
                color = TextWhite,
                fontWeight = FontWeight.Bold,
                fontSize = 17.sp
            )
        },
        text = {
            Column {
                Text(
                    text = "গ্যালারি অথবা ইসলামি অবতার থেকে বেছে নিন:",
                    color = TextSoftGreen,
                    fontSize = 12.sp
                )
                Spacer(modifier = Modifier.height(12.dp))

                // Option 1: Pick from Gallery (Photo Picker)
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color(0x3310B981))
                        .border(1.dp, Color(0x6634D399), RoundedCornerShape(12.dp))
                        .clickable { onPickFromGallery() }
                        .padding(12.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.PhotoCamera,
                            contentDescription = null,
                            tint = EmeraldBright,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = "গ্যালারি থেকে ছবি আপলোড",
                                color = TextWhite,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "ডিভাইসের যেকোনো ছবি নির্বাচন করুন",
                                color = TextSoftGreen,
                                fontSize = 11.sp
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))
                Text(
                    text = "অথবা ইসলামি অবতার সিলেক্ট করুন:",
                    color = IslamicGoldSoft,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.height(8.dp))

                // Presets Grid
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceAround
                ) {
                    presets.forEach { (pKey, label) ->
                        val isSelected = currentPreset == pKey && !hasCustomPhoto
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.clickable { onSelectPreset(pKey) }
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(46.dp)
                                    .clip(CircleShape)
                                    .border(
                                        width = if (isSelected) 2.dp else 1.dp,
                                        color = if (isSelected) EmeraldBright else Color(0x4034D399),
                                        shape = CircleShape
                                    )
                            ) {
                                IslamicPresetAvatarBadge(preset = pKey, size = 46.dp)
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = label.split(" ").firstOrNull() ?: "",
                                color = if (isSelected) EmeraldGlow else TextMuted,
                                fontSize = 10.sp
                            )
                        }
                    }
                }

                if (hasCustomPhoto) {
                    Spacer(modifier = Modifier.height(14.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(10.dp))
                            .background(Color(0x26EF4444))
                            .clickable { onRemovePhoto() }
                            .padding(10.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "বর্তমান ছবি রিমুভ করুন",
                            color = Color(0xFFEF4444),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }
        },
        confirmButton = {},
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("বন্ধ করুন", color = TextMuted)
            }
        },
        containerColor = Color(0xF80A1F12),
        shape = RoundedCornerShape(20.dp)
    )
}

/**
 * Clipboard helper
 */
private fun copyTextToClipboard(context: Context, text: String) {
    val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager
    val clip = ClipData.newPlainText("Islamic Text", text)
    clipboard?.setPrimaryClip(clip)
}
