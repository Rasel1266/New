package com.example.ui.screens

import android.widget.Toast
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Headphones
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Repeat
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material.icons.filled.SkipPrevious
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material.icons.filled.Vibration
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.DuaData
import com.example.data.DuaItem
import com.example.data.QuranData
import com.example.ui.MainViewModel
import com.example.ui.components.GlassBadge
import com.example.ui.components.GlassButton
import com.example.ui.components.GlassCard
import com.example.ui.theme.EmeraldBright
import com.example.ui.theme.EmeraldDark
import com.example.ui.theme.EmeraldGlow
import com.example.ui.theme.IslamicGold
import com.example.ui.theme.IslamicGoldSoft
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextSoftGreen
import com.example.ui.theme.TextWhite

import com.example.util.BrandLogoBadge
import com.example.util.BrandScaffoldBackground

@Composable
fun MoreScreen(
    viewModel: MainViewModel,
    onNavigateToQibla: () -> Unit = {},
    onNavigateToProfile: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val userSettings by viewModel.userSettings.collectAsState()
    val audioState by viewModel.audioState.collectAsState()
    val selectedCategory by viewModel.selectedDuaCategory.collectAsState()
    val bookmarkedDuas by viewModel.bookmarkedDuas.collectAsState()

    var activeSubSection by remember { mutableIntStateOf(0) } // 0: দোয়া, 1: অডিও কুরআন, 2: সেটিংস
    val subSections = listOf("দোয়া ও জিকির", "অডিও কুরআন", "সেটিংস")

    val filteredDuas = remember(selectedCategory) {
        if (selectedCategory == "সকল দোয়া") DuaData.duas
        else DuaData.duas.filter { it.category == selectedCategory }
    }

    BrandScaffoldBackground(
        modifier = modifier.fillMaxSize(),
        useBlurredAsset = true
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
        ) {
            // Header with Brand Logo Emblem
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    BrandLogoBadge(size = 38.dp)
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = "ইসলামিক জীবনসঙ্গী",
                        color = TextWhite,
                        fontSize = 21.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Text(
                    text = "সংস্করণ ১.০",
                    color = TextSoftGreen,
                    fontSize = 12.sp
                )
            }

            // Quick Access Cards: Qibla Compass & User Profile
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // Qibla Finder Shortcut Card
                GlassCard(
                    modifier = Modifier.weight(1f),
                    backgroundColor = Color(0xD9061F10),
                    borderColor = Color(0x6610B981),
                    onClick = onNavigateToQibla
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape)
                                .background(Color(0x3310B981)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Explore,
                                contentDescription = null,
                                tint = EmeraldBright,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Column {
                            Text(
                                text = "কিবলা কম্পাস",
                                color = TextWhite,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "কাবার দিক নির্ণয় ›",
                                color = EmeraldGlow,
                                fontSize = 10.sp
                            )
                        }
                    }
                }

                // User Profile Shortcut Card
                GlassCard(
                    modifier = Modifier.weight(1f),
                    backgroundColor = Color(0xD9061F10),
                    borderColor = Color(0x66F59E0B),
                    onClick = onNavigateToProfile
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape)
                                .background(Color(0x33F59E0B)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Person,
                                contentDescription = null,
                                tint = IslamicGold,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Column {
                            Text(
                                text = "ইউজার প্রোফাইল",
                                color = TextWhite,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "আমল ও পছন্দের তালিকা ›",
                                color = IslamicGoldSoft,
                                fontSize = 10.sp
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Sub-Section Switcher Tabs
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(Color(0x6608150B))
                    .border(1.dp, Color(0x3334D399), RoundedCornerShape(14.dp))
                    .padding(4.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                subSections.forEachIndexed { index, label ->
                    val isSel = activeSubSection == index
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(10.dp))
                            .background(if (isSel) Color(0x4010B981) else Color.Transparent)
                            .clickable { activeSubSection = index }
                            .padding(vertical = 8.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = label,
                            color = if (isSel) TextWhite else TextMuted,
                            fontSize = 13.sp,
                            fontWeight = if (isSel) FontWeight.Bold else FontWeight.Normal
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            when (activeSubSection) {
                0 -> {
                    // ==================== DUA SECTION ====================
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 16.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        // Horizontal Category Chips
                        item {
                            val catScroll = rememberScrollState()
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .horizontalScroll(catScroll),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                DuaData.categories.forEach { cat ->
                                    val isSel = selectedCategory == cat
                                    Box(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(12.dp))
                                            .background(
                                                if (isSel) Color(0x4010B981) else Color(0x22FFFFFF)
                                            )
                                            .border(
                                                1.dp,
                                                if (isSel) EmeraldBright else Color(0x22FFFFFF),
                                                RoundedCornerShape(12.dp)
                                            )
                                            .clickable { viewModel.setDuaCategory(cat) }
                                            .padding(horizontal = 12.dp, vertical = 6.dp)
                                    ) {
                                        Text(
                                            text = cat,
                                            color = if (isSel) EmeraldGlow else TextMuted,
                                            fontSize = 12.sp,
                                            fontWeight = if (isSel) FontWeight.Bold else FontWeight.Normal
                                        )
                                    }
                                }
                            }
                        }

                        items(filteredDuas) { dua ->
                            val isBookmarked = bookmarkedDuas.contains(dua.id)

                            GlassCard(
                                modifier = Modifier.fillMaxWidth(),
                                backgroundColor = Color(0xCC09160D),
                                borderColor = Color(0x3334D399)
                            ) {
                                Column(modifier = Modifier.fillMaxWidth()) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = dua.title,
                                            color = IslamicGoldSoft,
                                            fontSize = 15.sp,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.weight(1f)
                                        )

                                        Icon(
                                            imageVector = if (isBookmarked) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                                            contentDescription = "Bookmark",
                                            tint = if (isBookmarked) IslamicGold else TextMuted,
                                            modifier = Modifier
                                                .clickable { viewModel.toggleDuaBookmark(dua.id) }
                                                .padding(4.dp)
                                        )
                                    }

                                    Spacer(modifier = Modifier.height(10.dp))

                                    // Arabic
                                    Text(
                                        text = dua.arabic,
                                        color = TextWhite,
                                        fontSize = 18.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        lineHeight = 28.sp,
                                        textAlign = TextAlign.End,
                                        modifier = Modifier.fillMaxWidth()
                                    )

                                    Spacer(modifier = Modifier.height(8.dp))

                                    // Pronunciation
                                    Text(
                                        text = "উচ্চারণ: ${dua.pronunciation}",
                                        color = EmeraldGlow,
                                        fontSize = 13.sp,
                                        lineHeight = 18.sp
                                    )

                                    Spacer(modifier = Modifier.height(6.dp))

                                    // Meaning
                                    Text(
                                        text = "অর্থ: ${dua.meaning}",
                                        color = TextSoftGreen,
                                        fontSize = 13.sp,
                                        lineHeight = 18.sp
                                    )

                                    Spacer(modifier = Modifier.height(8.dp))

                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = "সূত্র: ${dua.reference}",
                                            color = TextMuted,
                                            fontSize = 11.sp
                                        )

                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            modifier = Modifier
                                                .clip(RoundedCornerShape(8.dp))
                                                .background(Color(0x3310B981))
                                                .clickable {
                                                    Toast.makeText(context, "দোয়ার অডিও প্লে হচ্ছে", Toast.LENGTH_SHORT).show()
                                                }
                                                .padding(horizontal = 8.dp, vertical = 4.dp)
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.VolumeUp,
                                                contentDescription = null,
                                                tint = EmeraldBright,
                                                modifier = Modifier.size(14.dp)
                                            )
                                            Spacer(modifier = Modifier.width(4.dp))
                                            Text(
                                                text = "অডিও শুনুন",
                                                color = TextWhite,
                                                fontSize = 11.sp
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        item {
                            Spacer(modifier = Modifier.height(90.dp))
                        }
                    }
                }

                1 -> {
                    // ==================== AUDIO QURAN SECTION ====================
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        // Current Surah Playback Hero Card
                        item {
                            val surah = audioState.currentSurah
                            GlassCard(
                                modifier = Modifier.fillMaxWidth(),
                                backgroundColor = Color(0xE6081B0E),
                                borderColor = EmeraldBright,
                                borderWidth = 1.5.dp
                            ) {
                                Column(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    BrandLogoBadge(
                                        size = 72.dp,
                                        showBorderGlow = true
                                    )
                                    Spacer(modifier = Modifier.height(12.dp))
                                    Text(
                                        text = surah.nameBengali,
                                        color = TextWhite,
                                        fontSize = 22.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = "${surah.nameArabic} • মিশারী রশিদ আল-আফাসী",
                                        color = TextSoftGreen,
                                        fontSize = 13.sp
                                    )

                                    Spacer(modifier = Modifier.height(16.dp))

                                    // Slider & Progress
                                    val progress = if (audioState.totalDurationMs > 0) {
                                        audioState.currentPositionMs.toFloat() / audioState.totalDurationMs.toFloat()
                                    } else 0f

                                    Slider(
                                        value = progress.coerceIn(0f, 1f),
                                        onValueChange = { frac ->
                                            viewModel.audioManager.seekTo((frac * audioState.totalDurationMs).toInt())
                                        },
                                        colors = SliderDefaults.colors(
                                            thumbColor = EmeraldBright,
                                            activeTrackColor = EmeraldBright,
                                            inactiveTrackColor = Color(0x33FFFFFF)
                                        ),
                                        modifier = Modifier.fillMaxWidth()
                                    )

                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Text(
                                            text = formatMillis(audioState.currentPositionMs),
                                            color = TextMuted,
                                            fontSize = 11.sp
                                        )
                                        Text(
                                            text = formatMillis(audioState.totalDurationMs),
                                            color = TextMuted,
                                            fontSize = 11.sp
                                        )
                                    }

                                    Spacer(modifier = Modifier.height(14.dp))

                                    // Audio Playback Controls
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceEvenly,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        // Speed button
                                        Box(
                                            modifier = Modifier
                                                .clip(RoundedCornerShape(10.dp))
                                                .background(Color(0x26FFFFFF))
                                                .clickable {
                                                    val nextSpeed = when (audioState.playbackSpeed) {
                                                        1.0f -> 1.25f
                                                        1.25f -> 1.5f
                                                        1.5f -> 0.75f
                                                        else -> 1.0f
                                                    }
                                                    viewModel.audioManager.setPlaybackSpeed(nextSpeed)
                                                }
                                                .padding(horizontal = 8.dp, vertical = 6.dp)
                                        ) {
                                            Text(
                                                text = "${audioState.playbackSpeed}x",
                                                color = EmeraldGlow,
                                                fontSize = 12.sp,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }

                                        Icon(
                                            imageVector = Icons.Default.SkipPrevious,
                                            contentDescription = "Previous",
                                            tint = TextWhite,
                                            modifier = Modifier
                                                .size(32.dp)
                                                .clickable { viewModel.audioManager.playPrevious() }
                                        )

                                        Box(
                                            modifier = Modifier
                                                .size(52.dp)
                                                .clip(CircleShape)
                                                .background(EmeraldBright)
                                                .clickable { viewModel.audioManager.togglePlayPause() },
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Icon(
                                                imageVector = if (audioState.isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                                                contentDescription = if (audioState.isPlaying) "Pause" else "Play",
                                                tint = Color.Black,
                                                modifier = Modifier.size(30.dp)
                                            )
                                        }

                                        Icon(
                                            imageVector = Icons.Default.SkipNext,
                                            contentDescription = "Next",
                                            tint = TextWhite,
                                            modifier = Modifier
                                                .size(32.dp)
                                                .clickable { viewModel.audioManager.playNext() }
                                        )

                                        // Repeat toggle
                                        Icon(
                                            imageVector = Icons.Default.Repeat,
                                            contentDescription = "Repeat",
                                            tint = if (audioState.isRepeat) EmeraldBright else TextMuted,
                                            modifier = Modifier
                                                .size(24.dp)
                                                .clickable { viewModel.audioManager.toggleRepeat() }
                                        )
                                    }
                                }
                            }
                        }

                        // Surah Audio Playlist Header
                        item {
                            Text(
                                text = "সূরা অডিও প্লেলিস্ট",
                                color = TextWhite,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        items(QuranData.surahs) { s ->
                            val isCur = audioState.currentSurah.id == s.id
                            GlassCard(
                                modifier = Modifier.fillMaxWidth(),
                                backgroundColor = if (isCur) Color(0xDD092414) else Color(0xCC08140B),
                                borderColor = if (isCur) EmeraldBright else Color(0x2634D399),
                                onClick = { viewModel.audioManager.playSurah(s) }
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(
                                            imageVector = if (isCur && audioState.isPlaying) Icons.Default.VolumeUp else Icons.Default.Headphones,
                                            contentDescription = null,
                                            tint = if (isCur) EmeraldBright else TextMuted,
                                            modifier = Modifier.size(20.dp)
                                        )
                                        Spacer(modifier = Modifier.width(12.dp))
                                        Column {
                                            Text(
                                                text = "${MainViewModel.toBengaliNum(s.id)}. ${s.nameBengali}",
                                                color = if (isCur) EmeraldGlow else TextWhite,
                                                fontSize = 15.sp,
                                                fontWeight = FontWeight.Bold
                                            )
                                            Text(
                                                text = "${s.nameArabic} • ${s.type}",
                                                color = TextMuted,
                                                fontSize = 11.sp
                                            )
                                        }
                                    }

                                    Icon(
                                        imageVector = Icons.Default.Download,
                                        contentDescription = "Offline ready",
                                        tint = EmeraldBright,
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            }
                        }

                        item {
                            Spacer(modifier = Modifier.height(90.dp))
                        }
                    }
                }

                2 -> {
                    // ==================== SETTINGS SECTION ====================
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 16.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        // Section: ব্যবহারকারী প্রোফাইল
                        item {
                            Text(
                                text = "ব্যবহারকারী প্রোফাইল ও অবস্থান",
                                color = EmeraldGlow,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        item {
                            GlassCard(
                                modifier = Modifier.fillMaxWidth(),
                                backgroundColor = Color(0xF2081E10),
                                borderColor = EmeraldBright,
                                onClick = { viewModel.openProfileDialog() }
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .size(46.dp)
                                                .clip(CircleShape)
                                                .background(Color(0x3310B981))
                                                .border(1.2.dp, EmeraldBright, CircleShape),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text(
                                                text = userSettings.userName.firstOrNull()?.toString() ?: "ম",
                                                color = EmeraldBright,
                                                fontSize = 20.sp,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }

                                        Spacer(modifier = Modifier.width(12.dp))

                                        Column {
                                            Text(
                                                text = userSettings.userName,
                                                color = TextWhite,
                                                fontSize = 17.sp,
                                                fontWeight = FontWeight.Bold
                                            )
                                            Text(
                                                text = "${userSettings.userGender} • ${userSettings.location}",
                                                color = TextSoftGreen,
                                                fontSize = 12.sp
                                            )
                                            Text(
                                                text = "লক্ষ্য: ${userSettings.userGoal}",
                                                color = IslamicGold,
                                                fontSize = 11.sp
                                            )
                                        }
                                    }

                                    Box(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(10.dp))
                                            .background(Color(0x3310B981))
                                            .border(1.dp, Color(0x6634D399), RoundedCornerShape(10.dp))
                                            .padding(horizontal = 10.dp, vertical = 6.dp)
                                    ) {
                                        Text(
                                            text = "এডিট ✎",
                                            color = EmeraldGlow,
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }
                        }

                        // Section: নামাজের রিমাইন্ডার সেটিংস
                        item {
                            Text(
                                text = "নামাজ ও রিমাইন্ডার সেটিংস",
                                color = EmeraldGlow,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        // Strict Reminder Mode
                        item {
                            GlassCard(modifier = Modifier.fillMaxWidth()) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = "কঠোর রিমাইন্ডার (Strict Mode)",
                                            color = TextWhite,
                                            fontSize = 15.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            text = "নামাজ আদায় বা মিস রেকর্ড না করা পর্যন্ত তাগিদ সক্রিয় রাখবে",
                                            color = TextMuted,
                                            fontSize = 11.sp
                                        )
                                    }

                                    Switch(
                                        checked = userSettings.strictMode,
                                        onCheckedChange = {
                                            viewModel.updateSettings(userSettings.copy(strictMode = it))
                                        },
                                        colors = SwitchDefaults.colors(
                                            checkedThumbColor = EmeraldBright,
                                            checkedTrackColor = EmeraldDark
                                        )
                                    )
                                }
                            }
                        }

                        // Reminder Delay Selector (10, 15, 30, 45, 60 minutes)
                        item {
                            GlassCard(modifier = Modifier.fillMaxWidth()) {
                                Column(modifier = Modifier.fillMaxWidth()) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Column {
                                            Text(
                                                text = "রিমাইন্ডার বিরতি (Reminder Delay)",
                                                color = TextWhite,
                                                fontSize = 15.sp,
                                                fontWeight = FontWeight.Bold
                                            )
                                            Text(
                                                text = "ওয়াক্ত শুরুর কত মিনিট পর তাগিদ দেওয়া হবে",
                                                color = TextMuted,
                                                fontSize = 11.sp
                                            )
                                        }

                                        GlassBadge(
                                            text = "${MainViewModel.toBengaliNum(userSettings.reminderDelayMinutes)} মিনিট",
                                            color = EmeraldBright
                                        )
                                    }

                                    Spacer(modifier = Modifier.height(12.dp))

                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        listOf(10, 15, 30, 45, 60).forEach { mins ->
                                            val isSel = userSettings.reminderDelayMinutes == mins
                                            Box(
                                                modifier = Modifier
                                                    .clip(RoundedCornerShape(10.dp))
                                                    .background(
                                                        if (isSel) Color(0x4010B981) else Color(0x15FFFFFF)
                                                    )
                                                    .border(
                                                        1.dp,
                                                        if (isSel) EmeraldBright else Color(0x22FFFFFF),
                                                        RoundedCornerShape(10.dp)
                                                    )
                                                    .clickable {
                                                        viewModel.updateSettings(
                                                            userSettings.copy(reminderDelayMinutes = mins)
                                                        )
                                                    }
                                                    .padding(horizontal = 10.dp, vertical = 6.dp)
                                            ) {
                                                Text(
                                                    text = "${MainViewModel.toBengaliNum(mins)}মি",
                                                    color = if (isSel) EmeraldGlow else TextMuted,
                                                    fontSize = 12.sp,
                                                    fontWeight = if (isSel) FontWeight.Bold else FontWeight.Normal
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        // Calculation Method
                        item {
                            var showMethodMenu by remember { mutableStateOf(false) }
                            val methods = listOf(
                                "ইসলামিক ফাউন্ডেশন বাংলাদেশ",
                                "করাচী (হানাফী)",
                                "মুসলিম ওয়ার্ল্ড লীগ",
                                "উম্মুল কুরা (মক্কা)"
                            )

                            GlassCard(
                                modifier = Modifier.fillMaxWidth(),
                                onClick = { showMethodMenu = true }
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column {
                                        Text(
                                            text = "হিসাব পদ্ধতি (Calculation Method)",
                                            color = TextWhite,
                                            fontSize = 15.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            text = userSettings.calculationMethod,
                                            color = TextSoftGreen,
                                            fontSize = 12.sp
                                        )
                                    }

                                    Text(
                                        text = "পরিবর্তন ›",
                                        color = EmeraldBright,
                                        fontSize = 12.sp
                                    )

                                    DropdownMenu(
                                        expanded = showMethodMenu,
                                        onDismissRequest = { showMethodMenu = false }
                                    ) {
                                        methods.forEach { m ->
                                            DropdownMenuItem(
                                                text = { Text(m) },
                                                onClick = {
                                                    viewModel.updateSettings(
                                                        userSettings.copy(calculationMethod = m)
                                                    )
                                                    showMethodMenu = false
                                                }
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        // Vibration & Sound Toggles
                        item {
                            GlassCard(modifier = Modifier.fillMaxWidth()) {
                                Column(modifier = Modifier.fillMaxWidth()) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = "নোটিফিকেশন সাউন্ড",
                                            color = TextWhite,
                                            fontSize = 14.sp
                                        )
                                        Switch(
                                            checked = userSettings.notificationSound,
                                            onCheckedChange = {
                                                viewModel.updateSettings(userSettings.copy(notificationSound = it))
                                            },
                                            colors = SwitchDefaults.colors(checkedThumbColor = EmeraldBright)
                                        )
                                    }

                                    Spacer(modifier = Modifier.height(8.dp))

                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = "ভাইব্রেশন (Vibration)",
                                            color = TextWhite,
                                            fontSize = 14.sp
                                        )
                                        Switch(
                                            checked = userSettings.vibration,
                                            onCheckedChange = {
                                                viewModel.updateSettings(userSettings.copy(vibration = it))
                                            },
                                            colors = SwitchDefaults.colors(checkedThumbColor = EmeraldBright)
                                        )
                                    }
                                }
                            }
                        }

                        // Backup & Restore
                        item {
                            GlassCard(modifier = Modifier.fillMaxWidth()) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column {
                                        Text(
                                            text = "ডাটা ব্যাকআপ ও রিস্টোর",
                                            color = TextWhite,
                                            fontSize = 15.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            text = "আপনার সকল নামাজের রেকর্ড লোকাল ডাটাবেজে সুরক্ষিত",
                                            color = TextMuted,
                                            fontSize = 11.sp
                                        )
                                    }

                                    GlassButton(
                                        text = "ব্যাকআপ",
                                        onClick = {
                                            Toast.makeText(context, "ডাটা সফলভাবে ব্যাকআপ করা হয়েছে", Toast.LENGTH_SHORT).show()
                                        },
                                        isPrimary = false
                                    )
                                }
                            }
                        }

                        // Clear Demo Data & Fresh Start
                        item {
                            GlassCard(modifier = Modifier.fillMaxWidth()) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = "ডেমো ও ক্যাশ ডাটা পরিষ্কার",
                                            color = TextWhite,
                                            fontSize = 15.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            text = "পূর্বের সকল ডেমো রেকর্ড মুছে ফেলে নতুন করে শুরু করুন",
                                            color = TextMuted,
                                            fontSize = 11.sp
                                        )
                                    }

                                    GlassButton(
                                        text = "পরিষ্কার করুন",
                                        onClick = {
                                            viewModel.clearDemoData()
                                        },
                                        isPrimary = false
                                    )
                                }
                            }
                        }

                        // Privacy & About
                        item {
                            GlassCard(modifier = Modifier.fillMaxWidth()) {
                                Column(modifier = Modifier.fillMaxWidth()) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(
                                            imageVector = Icons.Default.Security,
                                            contentDescription = null,
                                            tint = EmeraldBright,
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(
                                            text = "গোপনীয়তা ও ডেটা নিরাপত্তা",
                                            color = TextWhite,
                                            fontSize = 14.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = "আপনার নামাজের হিসাব অত্যন্ত ব্যক্তিগত। সকল তথ্য কেবল আপনার ডিভাইসে সুরক্ষিতভাবে সংরক্ষিত থাকে। কোনো ব্যক্তিগত তথ্য ইন্টারনেটে প্রেরণ করা হয় না।",
                                        color = TextMuted,
                                        fontSize = 12.sp,
                                        lineHeight = 16.sp
                                    )
                                }
                            }
                        }

                        item {
                            Spacer(modifier = Modifier.height(90.dp))
                        }
                    }
                }
            }
        }
    }
}

private fun formatMillis(ms: Int): String {
    val totalSec = ms / 1000
    val min = totalSec / 60
    val sec = totalSec % 60
    return String.format("%02d:%02d", min, sec)
}
