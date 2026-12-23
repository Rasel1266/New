package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Assessment
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DeleteSweep
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Mosque
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.PrayerRecord
import com.example.ui.MainViewModel
import com.example.ui.SinglePrayerStat
import com.example.ui.components.GlassBadge
import com.example.ui.components.GlassButton
import com.example.ui.components.GlassCard
import com.example.ui.theme.EmeraldBright
import com.example.ui.theme.EmeraldGlow
import com.example.ui.theme.IslamicGold
import com.example.ui.theme.StatusCompleted
import com.example.ui.theme.StatusMissed
import com.example.ui.theme.StatusPending
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextSoftGreen
import com.example.ui.theme.TextWhite
import com.example.util.BrandLogoBadge
import com.example.util.BrandScaffoldBackground
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

@Composable
fun MonthlyReportScreen(
    viewModel: MainViewModel,
    modifier: Modifier = Modifier
) {
    val allRecords by viewModel.allRecords.collectAsState()
    val todayRecords by viewModel.todayRecords.collectAsState()
    val monthRecords by viewModel.monthRecords.collectAsState()
    val todayDisplayDate by viewModel.todayDisplayDateFlow.collectAsState()
    val todayDateStr = viewModel.todayDateStr

    var selectedTab by remember { mutableStateOf("আজকের") } // "আজকের", "সাপ্তাহিক", "মাসিক", "সকল রেকর্ড"
    var showResetDialog by remember { mutableStateOf(false) }

    // Dynamic filtering based on actual user database records
    val activeRecords = remember(selectedTab, allRecords, todayRecords, monthRecords) {
        when (selectedTab) {
            "আজকের" -> todayRecords
            "সাপ্তাহিক" -> {
                val cal = Calendar.getInstance().apply { add(Calendar.DAY_OF_YEAR, -7) }
                val sevenDaysAgoStr = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(cal.time)
                allRecords.filter { it.date >= sevenDaysAgoStr }
            }
            "মাসিক" -> if (monthRecords.isNotEmpty()) monthRecords else {
                val currentMonth = SimpleDateFormat("yyyy-MM", Locale.US).format(Date())
                allRecords.filter { it.date.startsWith(currentMonth) }
            }
            else -> allRecords
        }
    }

    val summary = remember(activeRecords) { viewModel.computeMonthlySummary(activeRecords) }

    val completionRate = if (summary.totalWaqt > 0) {
        (summary.completedCount.toFloat() / summary.totalWaqt.toFloat()).coerceIn(0f, 1f)
    } else 0f

    val jamaatRate = if (summary.completedCount > 0) {
        (summary.jamaatWaqtCount.toFloat() / summary.completedCount.toFloat()).coerceIn(0f, 1f)
    } else 0f

    // 7-day past history stats for weekly chart
    val last7DaysStats = remember(allRecords) {
        (6 downTo 0).map { dayOffset ->
            val cal = Calendar.getInstance().apply { add(Calendar.DAY_OF_YEAR, -dayOffset) }
            val dateStr = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(cal.time)
            val dayName = SimpleDateFormat("EEE", Locale.US).format(cal.time).let { eng ->
                when (eng) {
                    "Fri" -> "শুক্র"
                    "Sat" -> "শনি"
                    "Sun" -> "রবি"
                    "Mon" -> "সোম"
                    "Tue" -> "মঙ্গল"
                    "Wed" -> "বুধ"
                    else -> "বৃহ"
                }
            }
            val recordsForDay = allRecords.filter { it.date == dateStr }
            val completed = recordsForDay.count { it.status == "COMPLETED" }
            Triple(dayName, dateStr, completed)
        }
    }

    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            title = { Text("ডেমো ও পুরাতন ডেটা পরিষ্কার", color = TextWhite, fontWeight = FontWeight.Bold) },
            text = {
                Text(
                    "আপনি কি নিশ্চিত যে সকল ডেমো ও পুরাতন রেকর্ড মুছে ফেলে ফ্রেশ শুরু করতে চান? আজকের ওয়াক্তগুলো পুনরায় যুক্ত হবে।",
                    color = TextMuted,
                    fontSize = 13.sp
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        viewModel.clearDemoData()
                        showResetDialog = false
                    }
                ) {
                    Text("মুছে ফেলুন", color = StatusMissed, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetDialog = false }) {
                    Text("বাতিল", color = TextWhite)
                }
            },
            containerColor = Color(0xF20B1D12)
        )
    }

    BrandScaffoldBackground(
        modifier = modifier.fillMaxSize(),
        useBlurredAsset = true
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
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
                        BrandLogoBadge(size = 40.dp)
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = "আমল ও নামাজের রিপোর্ট",
                                color = TextWhite,
                                fontSize = 21.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = todayDisplayDate,
                                color = EmeraldGlow,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }

                    // Streak Badge
                    Row(
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color(0x33F59E0B))
                            .border(1.dp, Color(0x66F59E0B), RoundedCornerShape(12.dp))
                            .padding(horizontal = 10.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = null,
                            tint = IslamicGold,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "আদায়: ${MainViewModel.toBengaliNum(summary.completedCount)}",
                            color = IslamicGold,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            // Period Selector Tabs (আজকের, সাপ্তাহিক, মাসিক, সকল রেকর্ড)
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .background(Color(0x6608150B))
                        .border(1.dp, Color(0x3334D399), RoundedCornerShape(14.dp))
                        .padding(4.dp),
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    listOf("আজকের", "সাপ্তাহিক", "মাসিক", "সকল রেকর্ড").forEach { tab ->
                        val isSel = selectedTab == tab
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(10.dp))
                                .background(if (isSel) Color(0x4010B981) else Color.Transparent)
                                .clickable { selectedTab = tab }
                                .padding(vertical = 8.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = tab,
                                color = if (isSel) TextWhite else TextMuted,
                                fontSize = 12.sp,
                                fontWeight = if (isSel) FontWeight.Bold else FontWeight.Normal
                            )
                        }
                    }
                }
            }

            // Main Overview Card with Circular Progress
            item {
                GlassCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("report_overview_card"),
                    backgroundColor = Color(0xF2081A0E),
                    borderColor = EmeraldBright
                ) {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = "$selectedTab নামাজ সমাপ্তির হার",
                                    color = TextSoftGreen,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Medium
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = if (summary.totalWaqt > 0) "${(completionRate * 100).toInt()}% সফল" else "০% হিসাব",
                                    color = TextWhite,
                                    fontSize = 26.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "মোট ওয়াক্ত: ${MainViewModel.toBengaliNum(summary.totalWaqt)} | আদায়: ${MainViewModel.toBengaliNum(summary.completedCount)}",
                                    color = TextMuted,
                                    fontSize = 12.sp
                                )
                            }

                            // Circular Progress
                            Box(contentAlignment = Alignment.Center) {
                                CircularProgressIndicator(
                                    progress = { 1.0f },
                                    modifier = Modifier.size(76.dp),
                                    color = Color(0x22FFFFFF),
                                    strokeWidth = 8.dp,
                                    trackColor = Color.Transparent
                                )
                                CircularProgressIndicator(
                                    progress = { completionRate },
                                    modifier = Modifier.size(76.dp),
                                    color = EmeraldBright,
                                    strokeWidth = 8.dp,
                                    strokeCap = StrokeCap.Round,
                                    trackColor = Color.Transparent
                                )
                                Text(
                                    text = "${summary.completedCount}/${summary.totalWaqt}",
                                    color = TextWhite,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        // Stats Breakdown Row
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            StatBox(
                                title = "আদায়কৃত",
                                count = summary.completedCount,
                                color = StatusCompleted,
                                modifier = Modifier.weight(1f)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            StatBox(
                                title = "মিস",
                                count = summary.missedCount,
                                color = StatusMissed,
                                modifier = Modifier.weight(1f)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            StatBox(
                                title = "জামাতে",
                                count = summary.jamaatWaqtCount,
                                color = IslamicGold,
                                modifier = Modifier.weight(1f)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            StatBox(
                                title = "বাসায়",
                                count = summary.homeWaqtCount,
                                color = EmeraldGlow,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }

            // 7-DAY WEEKLY VISUAL BAR CHART
            item {
                GlassCard(
                    modifier = Modifier.fillMaxWidth(),
                    backgroundColor = Color(0xCC06140A),
                    borderColor = Color(0x4034D399)
                ) {
                    Column {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "গত ৭ দিনের অগ্রগতি চার্ট",
                                color = TextWhite,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "প্রতিদিন ৫ ওয়াক্ত",
                                color = TextSoftGreen,
                                fontSize = 11.sp
                            )
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.Bottom
                        ) {
                            last7DaysStats.forEach { (dayName, dateStr, count) ->
                                val isToday = dateStr == todayDateStr
                                val barHeightFraction = (count / 5f).coerceIn(0.1f, 1f)

                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Text(
                                        text = "${count}",
                                        color = if (count > 0) EmeraldGlow else TextMuted,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Box(
                                        modifier = Modifier
                                            .width(20.dp)
                                            .height(55.dp)
                                            .clip(RoundedCornerShape(6.dp))
                                            .background(Color(0x22FFFFFF)),
                                        contentAlignment = Alignment.BottomCenter
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .height((55 * barHeightFraction).dp)
                                                .clip(RoundedCornerShape(6.dp))
                                                .background(
                                                    if (count >= 5) EmeraldBright
                                                    else if (count >= 3) EmeraldGlow
                                                    else if (count > 0) IslamicGold
                                                    else Color(0x33EF4444)
                                                )
                                        )
                                    }
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(
                                        text = dayName,
                                        color = if (isToday) EmeraldBright else TextWhite,
                                        fontSize = 11.sp,
                                        fontWeight = if (isToday) FontWeight.Bold else FontWeight.Normal
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Jamaat vs Home Ratio Card
            item {
                GlassCard(
                    modifier = Modifier.fillMaxWidth(),
                    backgroundColor = Color(0xE608140B),
                    borderColor = Color(0x3334D399)
                ) {
                    Column {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "জামাতে নামাজের অনুপাত",
                                color = TextWhite,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = if (summary.completedCount > 0) "${(jamaatRate * 100).toInt()}% জামাত" else "০%",
                                color = EmeraldGlow,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        LinearProgressIndicator(
                            progress = { jamaatRate },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(RoundedCornerShape(4.dp)),
                            color = EmeraldBright,
                            trackColor = Color(0x3310B981),
                            strokeCap = StrokeCap.Round
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Mosque, contentDescription = null, tint = EmeraldBright, modifier = Modifier.size(14.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = "মসজিদে জামাত: ${MainViewModel.toBengaliNum(summary.jamaatWaqtCount)} ওয়াক্ত",
                                    color = TextSoftGreen,
                                    fontSize = 12.sp
                                )
                            }

                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Home, contentDescription = null, tint = TextMuted, modifier = Modifier.size(14.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = "বাসায়: ${MainViewModel.toBengaliNum(summary.homeWaqtCount)} ওয়াক্ত",
                                    color = TextMuted,
                                    fontSize = 12.sp
                                )
                            }
                        }
                    }
                }
            }

            // Prayer by Prayer Breakdown (৫ ওয়াক্তের বিবরণ)
            item {
                Text(
                    text = "ওয়াক্ত অনুযায়ী বিশ্লেষণ",
                    color = TextWhite,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            items(listOf("ফজর", "যোহর", "আসর", "মাগরিব", "এশা")) { prayerName ->
                val pStat = summary.prayerStats[prayerName] ?: SinglePrayerStat(0, 0, 0, 0)
                val totalP = pStat.completed + pStat.missed
                val pCompRate = if (totalP > 0) (pStat.completed.toFloat() / totalP.toFloat()) else 0f

                GlassCard(
                    modifier = Modifier.fillMaxWidth(),
                    backgroundColor = Color(0xCC07150B),
                    borderColor = Color(0x2634D399)
                ) {
                    Column {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = prayerName,
                                color = TextWhite,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                GlassBadge(
                                    text = "আদায়: ${MainViewModel.toBengaliNum(pStat.completed)}",
                                    color = StatusCompleted,
                                    backgroundColor = Color(0x2622C55E)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                GlassBadge(
                                    text = "মিস: ${MainViewModel.toBengaliNum(pStat.missed)}",
                                    color = StatusMissed,
                                    backgroundColor = Color(0x26EF4444)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        LinearProgressIndicator(
                            progress = { pCompRate },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(5.dp)
                                .clip(RoundedCornerShape(3.dp)),
                            color = EmeraldBright,
                            trackColor = Color(0x22FFFFFF),
                            strokeCap = StrokeCap.Round
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "জামাতে: ${MainViewModel.toBengaliNum(pStat.jamaat)} ওয়াক্ত",
                                color = TextSoftGreen,
                                fontSize = 11.sp
                            )
                            Text(
                                text = "সফলতার হার: ${(pCompRate * 100).toInt()}%",
                                color = if (pCompRate >= 0.8f) EmeraldGlow else TextMuted,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }
            }

            // INTERACTIVE PRAYER LOG LIST (Tap to toggle status or verify)
            if (activeRecords.isNotEmpty()) {
                item {
                    Text(
                        text = "রেকর্ড তালিকা (${selectedTab})",
                        color = TextWhite,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                items(activeRecords) { record ->
                    GlassCard(
                        modifier = Modifier.fillMaxWidth(),
                        backgroundColor = Color(0xCC06140A),
                        borderColor = when (record.status) {
                            "COMPLETED" -> Color(0x4010B981)
                            "MISSED" -> Color(0x40EF4444)
                            else -> Color(0x22FFFFFF)
                        }
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        text = record.prayer,
                                        color = TextWhite,
                                        fontSize = 16.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = record.date,
                                        color = TextMuted,
                                        fontSize = 11.sp
                                    )
                                }
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = when (record.status) {
                                        "COMPLETED" -> "আদায়: ${record.location ?: "মসজিদ"} ${if (record.jamaat) "(জামাতে)" else "(একাকী)"}"
                                        "MISSED" -> "মিস: ${record.note ?: "অতিক্রান্ত"}"
                                        else -> "ওয়াক্তের অপেক্ষায়"
                                    },
                                    color = when (record.status) {
                                        "COMPLETED" -> TextSoftGreen
                                        "MISSED" -> StatusMissed
                                        else -> TextMuted
                                    },
                                    fontSize = 12.sp
                                )
                            }

                            // Interactive Status Switcher
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(
                                        when (record.status) {
                                            "COMPLETED" -> Color(0x3310B981)
                                            "MISSED" -> Color(0x33EF4444)
                                            else -> Color(0x22FFFFFF)
                                        }
                                    )
                                    .clickable { viewModel.togglePrayerRecordStatus(record) }
                                    .padding(horizontal = 10.dp, vertical = 6.dp)
                            ) {
                                Text(
                                    text = when (record.status) {
                                        "COMPLETED" -> "✓ আদায় হয়েছে"
                                        "MISSED" -> "✗ মিস হয়েছে"
                                        else -> "অপেক্ষমাণ ✎"
                                    },
                                    color = when (record.status) {
                                        "COMPLETED" -> EmeraldBright
                                        "MISSED" -> StatusMissed
                                        else -> TextWhite
                                    },
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }

            // Clean Data & Fresh Start Card
            item {
                GlassCard(
                    modifier = Modifier.fillMaxWidth(),
                    backgroundColor = Color(0xD9140B0B),
                    borderColor = Color(0x40EF4444)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "ডেটা পরিষ্কার ও রিসেট",
                                color = TextWhite,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = "ডেমো রেকর্ড পরিষ্কার করে নতুন করে শুরু করতে পারেন",
                                color = TextMuted,
                                fontSize = 11.sp
                            )
                        }

                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(10.dp))
                                .background(Color(0x33EF4444))
                                .border(1.dp, Color(0x66EF4444), RoundedCornerShape(10.dp))
                                .clickable { showResetDialog = true }
                                .padding(horizontal = 12.dp, vertical = 8.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.DeleteSweep, contentDescription = null, tint = StatusMissed, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("রিসেট", color = StatusMissed, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(80.dp))
            }
        }
    }
}

@Composable
fun StatBox(
    title: String,
    count: Int,
    color: Color,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(Color(0x22FFFFFF))
            .border(1.dp, color.copy(alpha = 0.3f), RoundedCornerShape(12.dp))
            .padding(vertical = 10.dp, horizontal = 6.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = MainViewModel.toBengaliNum(count),
                color = color,
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = title,
                color = TextMuted,
                fontSize = 11.sp
            )
        }
    }
}
