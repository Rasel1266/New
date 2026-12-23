package com.example.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material.icons.filled.SkipPrevious
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.Ayah
import com.example.data.QuranData
import com.example.data.Surah
import com.example.ui.MainViewModel
import com.example.ui.components.GlassBadge
import com.example.ui.components.GlassCard
import com.example.ui.theme.EmeraldBright
import com.example.ui.theme.EmeraldGlow
import com.example.ui.theme.IslamicGold
import com.example.ui.theme.IslamicGoldSoft
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextSoftGreen
import com.example.ui.theme.TextWhite
import com.example.util.BrandLogoBadge
import com.example.util.BrandScaffoldBackground

@Composable
fun QuranScreen(
    viewModel: MainViewModel,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val selectedSurah by viewModel.selectedSurah.collectAsState()
    val searchQuery by viewModel.quranSearchQuery.collectAsState()
    val bookmarkedSurahs by viewModel.bookmarkedSurahs.collectAsState()
    val bookmarkedAyahs by viewModel.bookmarkedAyahs.collectAsState()
    val audioState by viewModel.audioState.collectAsState()

    var isReadingMode by remember { mutableStateOf(false) }
    var fontSizeSp by remember { mutableFloatStateOf(22f) }
    var showTranslation by remember { mutableStateOf(true) }
    var selectedFilterTab by remember { mutableStateOf("সকল") } // "সকল", "মাক্কী", "মাদানী", "বুকমার্ক"

    // Intercept back button when inside reading mode to return to Surah list
    BackHandler(enabled = isReadingMode) {
        isReadingMode = false
    }

    val filteredSurahs = remember(searchQuery, selectedFilterTab, bookmarkedSurahs) {
        QuranData.surahs.filter { surah ->
            val matchesSearch = if (searchQuery.isBlank()) true else {
                val q = searchQuery.trim()
                val bengaliId = MainViewModel.toBengaliNum(surah.id)
                surah.nameBengali.contains(q, ignoreCase = true) ||
                surah.nameArabic.contains(q, ignoreCase = true) ||
                surah.meaningBengali.contains(q, ignoreCase = true) ||
                surah.id.toString() == q ||
                bengaliId == q
            }

            val matchesFilter = when (selectedFilterTab) {
                "মাক্কী (৮৬)", "মাক্কী" -> surah.type == "মাক্কী"
                "মাদানী (২৮)", "মাদানী" -> surah.type == "মাদানী"
                "বুকমার্ক" -> bookmarkedSurahs.contains(surah.id)
                else -> true
            }

            matchesSearch && matchesFilter
        }
    }

    BrandScaffoldBackground(
        modifier = modifier.fillMaxSize(),
        useBlurredAsset = true
    ) {
        if (isReadingMode) {
            // ==================== QURAN READER VIEW ====================
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .statusBarsPadding()
            ) {
                // Top Bar with Back, Title, Font Controls, and Settings
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .background(Color(0xEE05140A))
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
                                    .size(36.dp)
                                    .clip(CircleShape)
                                    .background(Color(0x3310B981))
                                    .border(1.dp, Color(0x6634D399), CircleShape)
                                    .clickable { isReadingMode = false },
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                    contentDescription = "Back",
                                    tint = TextWhite,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text(
                                    text = "সূরা ${selectedSurah.nameBengali}",
                                    color = TextWhite,
                                    fontSize = 17.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "${selectedSurah.nameArabic} • ${selectedSurah.totalAyahs} আয়াত • ${selectedSurah.type}",
                                    color = TextSoftGreen,
                                    fontSize = 11.sp
                                )
                            }
                        }

                        // Reader Font Controls (A- / A+) & Translation Toggle
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            // Font Size Controls
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(Color(0x2610B981))
                                    .clickable { if (fontSizeSp > 16f) fontSizeSp -= 2f }
                                    .padding(horizontal = 7.dp, vertical = 4.dp)
                            ) {
                                Text("A-", color = EmeraldGlow, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            }
                            Spacer(modifier = Modifier.width(4.dp))
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(Color(0x2610B981))
                                    .clickable { if (fontSizeSp < 36f) fontSizeSp += 2f }
                                    .padding(horizontal = 7.dp, vertical = 4.dp)
                            ) {
                                Text("A+", color = EmeraldGlow, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            }
                            Spacer(modifier = Modifier.width(6.dp))

                            // Translation Toggle Pill
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(if (showTranslation) Color(0x3310B981) else Color(0x22FFFFFF))
                                    .border(1.dp, if (showTranslation) EmeraldBright else Color(0x22FFFFFF), RoundedCornerShape(8.dp))
                                    .clickable { showTranslation = !showTranslation }
                                    .padding(horizontal = 8.dp, vertical = 4.dp)
                            ) {
                                Text(
                                    text = if (showTranslation) "অর্থ অন" else "অর্থ অফ",
                                    color = if (showTranslation) EmeraldBright else TextMuted,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                            Spacer(modifier = Modifier.width(6.dp))

                            // Bookmark Toggle
                            val isBookmarked = bookmarkedSurahs.contains(selectedSurah.id)
                            Icon(
                                imageVector = if (isBookmarked) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                                contentDescription = "Bookmark",
                                tint = if (isBookmarked) IslamicGold else TextMuted,
                                modifier = Modifier
                                    .size(22.dp)
                                    .clickable { viewModel.toggleSurahBookmark(selectedSurah.id) }
                            )
                        }
                    }
                }

                // Ayahs Lazy Column with Clean Typography
                LazyColumn(
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp),
                    contentPadding = PaddingValues(top = 8.dp, bottom = 80.dp)
                ) {
                    // Bismillah Banner (Except Surah At-Tawbah if added)
                    item {
                        GlassCard(
                            modifier = Modifier.fillMaxWidth(),
                            backgroundColor = Color(0xF0071C0F),
                            borderColor = Color(0x6634D399),
                            borderWidth = 1.2.dp
                        ) {
                            Column(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ",
                                    color = IslamicGoldSoft,
                                    fontSize = 24.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    textAlign = TextAlign.Center
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "পরম করুণাময় অসীম দয়ালু আল্লাহর নামে (শুরু করছি)",
                                    color = TextSoftGreen,
                                    fontSize = 12.sp,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }

                    // Verses
                    items(selectedSurah.ayahs) { ayah ->
                        GlassCard(
                            modifier = Modifier.fillMaxWidth(),
                            backgroundColor = Color(0xE606160B),
                            borderColor = Color(0x3834D399),
                            borderWidth = 1.dp
                        ) {
                            Column(modifier = Modifier.fillMaxWidth()) {
                                // Verse Header: Ayah Number Badge & Actions (Copy, Play)
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    // Islamic Star Ayah Number Badge
                                    Box(
                                        modifier = Modifier
                                            .size(32.dp)
                                            .clip(CircleShape)
                                            .background(Color(0x3310B981))
                                            .border(1.2.dp, EmeraldBright, CircleShape),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = MainViewModel.toBengaliNum(ayah.number),
                                            color = EmeraldGlow,
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }

                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        val isAyahSaved = bookmarkedAyahs.contains("${selectedSurah.id}:${ayah.number}")
                                        // Bookmark / Favorite Ayah
                                        Icon(
                                            imageVector = if (isAyahSaved) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                                            contentDescription = "Save Ayah",
                                            tint = if (isAyahSaved) IslamicGold else TextMuted,
                                            modifier = Modifier
                                                .size(19.dp)
                                                .clickable {
                                                    viewModel.toggleAyahBookmark(selectedSurah.id, ayah.number)
                                                    val msg = if (isAyahSaved) "আয়াত বুকমার্ক থেকে সরানো হয়েছে" else "আয়াত প্রিয় তালিকায় সংরক্ষণ করা হয়েছে"
                                                    Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
                                                }
                                        )

                                        Spacer(modifier = Modifier.width(10.dp))

                                        // Copy Ayah
                                        Icon(
                                            imageVector = Icons.Default.ContentCopy,
                                            contentDescription = "Copy Ayah",
                                            tint = TextMuted,
                                            modifier = Modifier
                                                .size(18.dp)
                                                .clickable {
                                                    val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                                                    val clip = ClipData.newPlainText(
                                                        "Ayah",
                                                        "${ayah.arabic}\n${ayah.bengali}\n[সূরা ${selectedSurah.nameBengali}: আয়াত ${ayah.number}]"
                                                    )
                                                    clipboard.setPrimaryClip(clip)
                                                    Toast.makeText(context, "আয়াত কপি করা হয়েছে", Toast.LENGTH_SHORT).show()
                                                }
                                        )

                                        Spacer(modifier = Modifier.width(10.dp))

                                        // Audio recitation
                                        Icon(
                                            imageVector = Icons.Default.VolumeUp,
                                            contentDescription = "Play Verse",
                                            tint = EmeraldBright,
                                            modifier = Modifier
                                                .size(20.dp)
                                                .clickable {
                                                    viewModel.audioManager.playSurah(selectedSurah)
                                                }
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.height(14.dp))

                                // Arabic Ayah Text with High-Legibility Typography
                                Text(
                                    text = ayah.arabic,
                                    color = TextWhite,
                                    fontSize = fontSizeSp.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    lineHeight = (fontSizeSp * 1.7).sp,
                                    textAlign = TextAlign.End,
                                    modifier = Modifier.fillMaxWidth()
                                )

                                // Bengali Translation
                                if (showTranslation) {
                                    Spacer(modifier = Modifier.height(12.dp))
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(1.dp)
                                            .background(Color(0x1A34D399))
                                    )
                                    Spacer(modifier = Modifier.height(10.dp))
                                    Text(
                                        text = ayah.bengali,
                                        color = TextSoftGreen,
                                        fontSize = 14.sp,
                                        lineHeight = 22.sp
                                    )
                                }
                            }
                        }
                    }
                }

                // Compact Bottom Audio Player when playing
                if (audioState.isPlaying || audioState.currentPositionMs > 0) {
                    CompactAudioPlayer(
                        viewModel = viewModel,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        } else {
            // ==================== SURAH BROWSER VIEW ====================
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .statusBarsPadding()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                item {
                    Spacer(modifier = Modifier.height(8.dp))
                    // Header with Brand Emblem
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            BrandLogoBadge(size = 42.dp)
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text(
                                    text = "আল-কুরআনুল কারীম",
                                    color = TextWhite,
                                    fontSize = 22.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "বিশুদ্ধ আরবি ও সহজ বাংলা অনুবাদসহ",
                                    color = TextSoftGreen,
                                    fontSize = 12.sp
                                )
                            }
                        }

                        GlassBadge(
                            text = "পূর্ণাঙ্গ ১১৪টি সূরা",
                            color = EmeraldBright,
                            backgroundColor = Color(0x3310B981)
                        )
                    }
                }

                // Search Bar with Clean Glass Styling
                item {
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { viewModel.setQuranSearchQuery(it) },
                        placeholder = { Text("সূরার নাম, অর্থ বা নম্বর খুঁজুন (১-১১৪)...", color = TextMuted, fontSize = 14.sp) },
                        leadingIcon = {
                            Icon(imageVector = Icons.Default.Search, contentDescription = null, tint = EmeraldBright)
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .background(Color(0xDD07150B))
                            .testTag("quran_search_field"),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = EmeraldBright,
                            unfocusedBorderColor = Color(0x4034D399),
                            focusedTextColor = TextWhite,
                            unfocusedTextColor = TextWhite,
                            cursorColor = EmeraldBright
                        ),
                        shape = RoundedCornerShape(16.dp),
                        singleLine = true
                    )
                }

                // Filter Chips Row (সকল ১১৪টি, মাক্কী, মাদানী, বুকমার্ক)
                item {
                    val filterChips = listOf("সকল ১১৪টি", "মাক্কী (৮৬)", "মাদানী (২৮)", "বুকমার্ক")
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        items(filterChips) { chip ->
                            val isSelected = selectedFilterTab == chip
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(14.dp))
                                    .background(if (isSelected) Color(0x4D10B981) else Color(0x220A1E11))
                                    .border(
                                        1.dp,
                                        if (isSelected) EmeraldBright else Color(0x2634D399),
                                        RoundedCornerShape(14.dp)
                                    )
                                    .clickable { selectedFilterTab = chip }
                                    .padding(horizontal = 14.dp, vertical = 6.dp)
                            ) {
                                Text(
                                    text = chip,
                                    color = if (isSelected) EmeraldGlow else TextMuted,
                                    fontSize = 13.sp,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                                )
                            }
                        }
                    }
                }

                // Continue Reading Card
                item {
                    GlassCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("continue_reading_card"),
                        backgroundColor = Color(0xF0081C0F),
                        borderColor = EmeraldBright,
                        borderWidth = 1.2.dp,
                        onClick = {
                            viewModel.selectSurah(QuranData.surahs[0])
                            isReadingMode = true
                        }
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = "সর্বশেষ পঠিত",
                                    color = IslamicGold,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = "সূরা আল-ফাতিহা",
                                    color = TextWhite,
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "আয়াত নং ১ • মাক্কী",
                                    color = TextSoftGreen,
                                    fontSize = 12.sp
                                )
                            }

                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(Color(0x4010B981))
                                    .border(1.dp, EmeraldGlow, RoundedCornerShape(12.dp))
                                    .padding(horizontal = 14.dp, vertical = 8.dp)
                            ) {
                                Text(
                                    text = "পড়া চালিয়ে যান ›",
                                    color = EmeraldGlow,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }

                // Surah Items List
                items(filteredSurahs) { surah ->
                    val isBookmarked = bookmarkedSurahs.contains(surah.id)

                    GlassCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("surah_item_${surah.id}"),
                        backgroundColor = Color(0xDD07150B),
                        borderColor = Color(0x3334D399),
                        onClick = {
                            viewModel.selectSurah(surah)
                            isReadingMode = true
                        }
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            // Left: Number & Bengali Name
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .size(38.dp)
                                        .clip(CircleShape)
                                        .background(Color(0x2610B981))
                                        .border(1.dp, Color(0x4034D399), CircleShape),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = MainViewModel.toBengaliNum(surah.id),
                                        color = EmeraldGlow,
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }

                                Spacer(modifier = Modifier.width(12.dp))

                                Column {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Text(
                                            text = "সূরা ${surah.nameBengali}",
                                            color = TextWhite,
                                            fontSize = 16.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                        if (isBookmarked) {
                                            Spacer(modifier = Modifier.width(6.dp))
                                            Icon(
                                                imageVector = Icons.Default.Bookmark,
                                                contentDescription = "Bookmarked",
                                                tint = IslamicGold,
                                                modifier = Modifier.size(14.dp)
                                            )
                                        }
                                    }

                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text(
                                        text = "${surah.meaningBengali} • ${surah.totalAyahs} আয়াত",
                                        color = TextSoftGreen,
                                        fontSize = 12.sp
                                    )
                                }
                            }

                            // Right: Arabic Calligraphy & Type Badge
                            Column(horizontalAlignment = Alignment.End) {
                                Text(
                                    text = surah.nameArabic,
                                    color = TextWhite,
                                    fontSize = 19.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                GlassBadge(
                                    text = surah.type,
                                    color = if (surah.type == "মাক্কী") EmeraldBright else IslamicGold,
                                    backgroundColor = if (surah.type == "মাক্কী") Color(0x2610B981) else Color(0x26F59E0B)
                                )
                            }
                        }
                    }
                }

                item {
                    Spacer(modifier = Modifier.height(90.dp))
                }
            }

            // Compact Audio Player Bar when audio is active
            if (audioState.isPlaying || audioState.currentPositionMs > 0) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(bottom = 75.dp),
                    contentAlignment = Alignment.BottomCenter
                ) {
                    CompactAudioPlayer(
                        viewModel = viewModel,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }
    }
}

@Composable
fun CompactAudioPlayer(
    viewModel: MainViewModel,
    modifier: Modifier = Modifier
) {
    val audioState by viewModel.audioState.collectAsState()
    val surah = audioState.currentSurah

    Box(
        modifier = modifier
            .padding(horizontal = 12.dp, vertical = 6.dp)
            .shadow(12.dp, RoundedCornerShape(20.dp), spotColor = EmeraldBright)
            .clip(RoundedCornerShape(20.dp))
            .background(Color(0xF5081C0F))
            .border(1.2.dp, Color(0x6634D399), RoundedCornerShape(20.dp))
            .padding(horizontal = 14.dp, vertical = 8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                modifier = Modifier.weight(1f),
                verticalAlignment = Alignment.CenterVertically
            ) {
                BrandLogoBadge(size = 36.dp, showBorderGlow = false)
                Spacer(modifier = Modifier.width(10.dp))
                Column {
                    Text(
                        text = "তেলাওয়াত: ${surah.nameBengali}",
                        color = TextWhite,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "${surah.nameArabic} • মিশারী রশিদ আল-আফাসী",
                        color = TextSoftGreen,
                        fontSize = 11.sp
                    )
                }
            }

            // Controls
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.SkipPrevious,
                    contentDescription = "Previous",
                    tint = TextWhite,
                    modifier = Modifier
                        .size(24.dp)
                        .clickable { viewModel.audioManager.playPrevious() }
                )

                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(EmeraldBright)
                        .clickable { viewModel.audioManager.togglePlayPause() },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = if (audioState.isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                        contentDescription = if (audioState.isPlaying) "Pause" else "Play",
                        tint = Color.Black,
                        modifier = Modifier.size(22.dp)
                    )
                }

                Icon(
                    imageVector = Icons.Default.SkipNext,
                    contentDescription = "Next",
                    tint = TextWhite,
                    modifier = Modifier
                        .size(24.dp)
                        .clickable { viewModel.audioManager.playNext() }
                )
            }
        }
    }
}
