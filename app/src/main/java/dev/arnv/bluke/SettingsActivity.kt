package dev.arnv.bluke

import androidx.compose.ui.res.stringResource
import android.content.Intent
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.HelpOutline
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import dev.arnv.bluke.i18n.LanguagePreferences
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.compose.ui.unit.dp
import dev.arnv.bluke.ui.SettingsCardGroup
import dev.arnv.bluke.ui.SettingsItemData
import dev.arnv.bluke.ui.theme.MyApplicationTheme

class SettingsActivity : BlukeActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        setContent {
            val resourceContext = androidx.compose.ui.platform.LocalContext.current
            MyApplicationTheme {
                val sharedPrefs = getSharedPreferences("app_prefs", MODE_PRIVATE)
                val lifecycleOwner = LocalLifecycleOwner.current
                var isDevMode by remember { mutableStateOf(sharedPrefs.getBoolean("is_developer_mode", false)) }

                DisposableEffect(lifecycleOwner) {
                    val observer = LifecycleEventObserver { _, event ->
                        if (event == Lifecycle.Event.ON_RESUME) {
                            isDevMode = sharedPrefs.getBoolean("is_developer_mode", false)
                        }
                    }
                    lifecycleOwner.lifecycle.addObserver(observer)
                    onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
                }
                
                val scrollBehavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior(rememberTopAppBarState())

                var showResetDialog by remember { mutableStateOf(false) }

                if (showResetDialog) {
                    AlertDialog(
                        onDismissRequest = { showResetDialog = false },
                        icon = { Icon(Icons.Default.DeleteForever, null, tint = MaterialTheme.colorScheme.error) },
                        title = { Text("Reset all settings?") },
                        text = { Text("This clears every preference: theme, accent color, keyboard layout, sound packs, cycle selections, and connection history. You will be returned to onboarding.") },
                        confirmButton = {
                            TextButton(onClick = {
                                showResetDialog = false
                                sharedPrefs.edit().clear().apply()
                                getSharedPreferences("keyboard_customization", MODE_PRIVATE).edit().clear().apply()
                                val intent = Intent(this@SettingsActivity, OnboardingActivity::class.java)
                                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                                startActivity(intent)
                                finish()
                            }) { Text("Reset", color = MaterialTheme.colorScheme.error) }
                        },
                        dismissButton = {
                            TextButton(onClick = { showResetDialog = false }) { Text("Cancel") }
                        }
                    )
                }

                Scaffold(
                    modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
                    topBar = {
                        LargeTopAppBar(
                            title = { Text(stringResource(R.string.ui_settings)) },
                            navigationIcon = {
                                IconButton(onClick = { finish() }) {
                                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = resourceContext.getString(R.string.ui_back))
                                }
                            },
                            colors = TopAppBarDefaults.largeTopAppBarColors(
                                containerColor = MaterialTheme.colorScheme.surface,
                                titleContentColor = MaterialTheme.colorScheme.onSurface
                            ),
                            scrollBehavior = scrollBehavior
                        )
                    }
                ) { innerPadding ->
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                            .verticalScroll(rememberScrollState()),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Spacer(Modifier.height(8.dp))
                        SettingsCardGroup(
                            title = resourceContext.getString(R.string.ui_personalization),
                            items = listOf(
                                SettingsItemData(
                                    title = resourceContext.getString(R.string.ui_look_feel),
                                    subtitle = resourceContext.getString(R.string.ui_app_colors_dark_theme_haptics_and_key_sounds),
                                    icon = { Icon(Icons.Default.ColorLens, null, tint = MaterialTheme.colorScheme.primary) },
                                    onClick = { 
                                        startActivity(Intent(this@SettingsActivity, LookAndFeelActivity::class.java))
                                    }
                                ),
                                SettingsItemData(
                                    title = resourceContext.getString(R.string.ui_keyboard),
                                    subtitle = resourceContext.getString(R.string.ui_typing_behavior_layouts_themes_and_key_sounds),
                                    icon = { Icon(Icons.Default.Keyboard, null, tint = MaterialTheme.colorScheme.primary) },
                                    onClick = {
                                        startActivity(Intent(this@SettingsActivity, KeyboardSettingsActivity::class.java))
                                    }
                                ),
                                SettingsItemData(
                                    title = resourceContext.getString(R.string.ui_controller),
                                    subtitle = resourceContext.getString(R.string.ui_gamepad_behavior_and_compatibility),
                                    icon = { Icon(Icons.Default.Gamepad, null, tint = MaterialTheme.colorScheme.primary) },
                                    onClick = {
                                        startActivity(Intent(this@SettingsActivity, ControllerSettingsActivity::class.java))
                                    }
                                ),
                            )
                        )
                        SettingsCardGroup(
                            title = resourceContext.getString(R.string.ui_controls_connection),
                            items = listOf(
                                SettingsItemData(
                                    title = resourceContext.getString(R.string.ui_behavior),
                                    subtitle = resourceContext.getString(R.string.ui_bluetooth_discovery_reconnect_and_remote_controls),
                                    icon = { Icon(Icons.Default.Settings, null, tint = MaterialTheme.colorScheme.primary) },
                                    onClick = { 
                                        startActivity(Intent(this@SettingsActivity, BehaviorActivity::class.java))
                                    }
                                ),
                            )
                        )
                        if (isDevMode) {
                            SettingsCardGroup(
                                title = "Developer",
                                items = listOf(
                                    SettingsItemData(
                                        title = resourceContext.getString(R.string.ui_developer_options),
                                        subtitle = resourceContext.getString(R.string.ui_testing_and_debugging_controls),
                                        icon = { Icon(Icons.Default.Code, null, tint = MaterialTheme.colorScheme.primary) },
                                        onClick = { startActivity(Intent(this@SettingsActivity, DeveloperOptionsActivity::class.java)) }
                                    )
                                )
                            )
                        }
                        if (isDevMode) {
                            SettingsCardGroup(
                                title = "Developer",
                                items = listOf(
                                    SettingsItemData(
                                        title = resourceContext.getString(R.string.ui_developer_options),
                                        subtitle = resourceContext.getString(R.string.ui_testing_and_debugging_controls),
                                        icon = { Icon(Icons.Default.Code, null, tint = MaterialTheme.colorScheme.primary) },
                                        onClick = { startActivity(Intent(this@SettingsActivity, DeveloperOptionsActivity::class.java)) }
                                    )
                                )
                            )
                        }
                        if (isDevMode) {
                            SettingsCardGroup(
                                title = "Developer",
                                items = listOf(
                                    SettingsItemData(
                                        title = resourceContext.getString(R.string.ui_developer_options),
                                        subtitle = resourceContext.getString(R.string.ui_testing_and_debugging_controls),
                                        icon = { Icon(Icons.Default.Code, null, tint = MaterialTheme.colorScheme.primary) },
                                        onClick = { startActivity(Intent(this@SettingsActivity, DeveloperOptionsActivity::class.java)) }
                                    )
                                )
                            )
                        }
                        Spacer(Modifier.height(32.dp))
                    }
                }
            }
        }
    }
}






