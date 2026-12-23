package com.example

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat
import com.example.ui.MainViewModel
import com.example.ui.components.AppTab
import com.example.ui.components.IslamicBottomBar
import com.example.ui.components.ProfileInputDialog
import com.example.ui.components.WaqtReminderWindow
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.MonthlyReportScreen
import com.example.ui.screens.MoreScreen
import com.example.ui.screens.PrayerConfirmationScreen
import com.example.ui.screens.PrayerTimesScreen
import com.example.ui.screens.QiblaFinderScreen
import com.example.ui.screens.QuranScreen
import com.example.ui.screens.SplashScreen
import com.example.ui.screens.UserProfileScreen
import com.example.ui.theme.MyApplicationTheme

enum class ActiveScreen {
    MAIN_TABS,
    QIBLA_FINDER,
    USER_PROFILE
}

class MainActivity : ComponentActivity() {
    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Handle intent from reminder notification: open Waqt Reminder Window
        val openConfirmation = intent?.getBooleanExtra("OPEN_PRAYER_CONFIRMATION", false) ?: false
        val prayerNameExtra = intent?.getStringExtra("PRAYER_NAME")
        if (openConfirmation && !prayerNameExtra.isNullOrBlank()) {
            viewModel.openWaqtReminderWindow(prayerNameExtra)
        }

        setContent {
            MyApplicationTheme {
                MainAppContent(viewModel = viewModel)
            }
        }
    }

    override fun onResume() {
        super.onResume()
        val reminder = viewModel.pendingReminder.value
        val settings = viewModel.userSettings.value
        if (reminder != null && settings.strictMode) {
            viewModel.openWaqtReminderWindow(reminder.prayerName)
        }
    }
}

@Composable
fun MainAppContent(viewModel: MainViewModel) {
    val context = LocalContext.current
    var showSplash by remember { mutableStateOf(true) }
    var currentTab by remember { mutableStateOf(AppTab.HOME) }
    var activeScreen by remember { mutableStateOf(ActiveScreen.MAIN_TABS) }

    val showConfirmation by viewModel.showPrayerConfirmation.collectAsState()
    val activePrayerName by viewModel.activeConfirmingPrayer.collectAsState()
    val pendingReminder by viewModel.pendingReminder.collectAsState()
    val showProfileDialog by viewModel.showProfileDialog.collectAsState()
    val userSettings by viewModel.userSettings.collectAsState()
    val confirmationMsg by viewModel.confirmationSuccessMsg.collectAsState()

    // Show toast for confirmation feedback
    LaunchedEffect(confirmationMsg) {
        confirmationMsg?.let {
            Toast.makeText(context, it, Toast.LENGTH_SHORT).show()
            viewModel.clearConfirmationMsg()
        }
    }

    // Notification Permission for Android 13+
    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { _ -> }

    LaunchedEffect(Unit) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            permissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
        }
    }

    // Back handling
    BackHandler(enabled = showConfirmation) {
        viewModel.closePrayerConfirmation()
    }

    BackHandler(enabled = showProfileDialog) {
        viewModel.closeProfileDialog()
    }

    BackHandler(enabled = activeScreen != ActiveScreen.MAIN_TABS) {
        activeScreen = ActiveScreen.MAIN_TABS
    }

    BackHandler(enabled = !showConfirmation && !showProfileDialog && activeScreen == ActiveScreen.MAIN_TABS && currentTab != AppTab.HOME && !showSplash) {
        currentTab = AppTab.HOME
    }

    Box(modifier = Modifier.fillMaxSize()) {
        if (showSplash) {
            SplashScreen(
                onGetStarted = { showSplash = false },
                modifier = Modifier.fillMaxSize()
            )
        } else {
            Crossfade(targetState = activeScreen, label = "screen_crossfade") { screen ->
                when (screen) {
                    ActiveScreen.QIBLA_FINDER -> {
                        QiblaFinderScreen(
                            viewModel = viewModel,
                            onBack = { activeScreen = ActiveScreen.MAIN_TABS },
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                    ActiveScreen.USER_PROFILE -> {
                        UserProfileScreen(
                            viewModel = viewModel,
                            onBack = { activeScreen = ActiveScreen.MAIN_TABS },
                            onOpenQuranSurah = { surah ->
                                viewModel.selectSurah(surah)
                                currentTab = AppTab.QURAN
                                activeScreen = ActiveScreen.MAIN_TABS
                            },
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                    ActiveScreen.MAIN_TABS -> {
                        Scaffold(
                            modifier = Modifier.fillMaxSize(),
                            containerColor = Color.Black,
                            bottomBar = {
                                if (!showConfirmation && pendingReminder == null) {
                                    IslamicBottomBar(
                                        currentTab = currentTab,
                                        onTabSelected = { currentTab = it }
                                    )
                                }
                            }
                        ) { _ ->
                            Crossfade(targetState = currentTab, label = "tab_fade") { tab ->
                                when (tab) {
                                    AppTab.HOME -> HomeScreen(
                                        viewModel = viewModel,
                                        onNavigateToPrayerConfirmation = { pName ->
                                            viewModel.openPrayerConfirmation(pName)
                                        },
                                        onNavigateToQibla = { activeScreen = ActiveScreen.QIBLA_FINDER },
                                        onNavigateToProfile = { activeScreen = ActiveScreen.USER_PROFILE },
                                        modifier = Modifier.fillMaxSize()
                                    )
                                    AppTab.QURAN -> QuranScreen(
                                        viewModel = viewModel,
                                        modifier = Modifier.fillMaxSize()
                                    )
                                    AppTab.PRAYER -> PrayerTimesScreen(
                                        viewModel = viewModel,
                                        onNavigateToPrayerConfirmation = { pName ->
                                            viewModel.openPrayerConfirmation(pName)
                                        },
                                        modifier = Modifier.fillMaxSize()
                                    )
                                    AppTab.REPORT -> MonthlyReportScreen(
                                        viewModel = viewModel,
                                        modifier = Modifier.fillMaxSize()
                                    )
                                    AppTab.MORE -> MoreScreen(
                                        viewModel = viewModel,
                                        onNavigateToQibla = { activeScreen = ActiveScreen.QIBLA_FINDER },
                                        onNavigateToProfile = { activeScreen = ActiveScreen.USER_PROFILE },
                                        modifier = Modifier.fillMaxSize()
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Full-screen Prayer Confirmation Overlay (when manually chosen from cards)
            if (showConfirmation) {
                PrayerConfirmationScreen(
                    prayerName = activePrayerName,
                    viewModel = viewModel,
                    onClose = { viewModel.closePrayerConfirmation() },
                    modifier = Modifier.fillMaxSize()
                )
            }

            // Profile Input Dialog
            if (showProfileDialog) {
                ProfileInputDialog(
                    currentSettings = userSettings,
                    onSave = { name, dist, gender, goal, method ->
                        viewModel.updateProfile(name, dist, gender, goal, method)
                    },
                    onDismiss = { viewModel.closeProfileDialog() }
                )
            }

            // High-Priority Waqt Reminder Window (Core App Feature)
            pendingReminder?.let { reminder ->
                WaqtReminderWindow(
                    prayerName = reminder.prayerName,
                    startTime = reminder.prayerStartTime,
                    delayMinutes = userSettings.reminderDelayMinutes,
                    onConfirmJamaat = {
                        viewModel.recordCompleted(reminder.prayerName, "মসজিদ", true)
                        viewModel.dismissReminder()
                    },
                    onConfirmHome = {
                        viewModel.recordCompleted(reminder.prayerName, "বাসায়", false)
                        viewModel.dismissReminder()
                    },
                    onSnooze = {
                        viewModel.snoozeReminder(10)
                    },
                    onMissed = {
                        viewModel.recordMissed(reminder.prayerName)
                        viewModel.dismissReminder()
                    },
                    onDismiss = {
                        viewModel.dismissReminder()
                    }
                )
            }
        }
    }
}
