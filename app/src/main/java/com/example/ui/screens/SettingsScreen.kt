package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.SupervisorAccount
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.local.AcademyRepository
import com.example.data.local.UserSettings
import com.example.i18n.AppLanguage
import com.example.i18n.AppStrings
import com.example.i18n.lt
import com.example.ui.components.LanguageSelectorRow
import com.example.ui.theme.AcademyBlue
import com.example.ui.theme.AcademyOutline
import com.example.ui.theme.AcademyTurquoise
import kotlinx.coroutines.launch

@Composable
fun SettingsScreen(
    repository: AcademyRepository,
    settings: UserSettings,
    onBack: () -> Unit,
    onOpenParentSpace: () -> Unit,
    modifier: Modifier = Modifier
) {
    val lang = settings.language
    val scope = rememberCoroutineScope()

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        Column(
            modifier = Modifier
                .widthIn(max = 680.dp)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onBack, modifier = Modifier.testTag("settings_back_button")) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = AppStrings.prevStep.get(lang))
                }
                Text(AppStrings.settingsTitle.get(lang), style = MaterialTheme.typography.headlineSmall, color = AcademyBlue)
            }

            // Language Switch
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, AcademyOutline)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(AppStrings.languageSection.get(lang), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    LanguageSelectorRow(
                        selected = lang,
                        onSelect = { newLang -> scope.launch { repository.setLanguage(newLang) } }
                    )
                }
            }

            // Lab Preferences
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, AcademyOutline)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                        Text(AppStrings.soundEffectsLabel.get(lang), modifier = Modifier.weight(1f), style = MaterialTheme.typography.bodyLarge)
                        Switch(
                            checked = settings.soundEnabled,
                            onCheckedChange = { scope.launch { repository.setSoundEnabled(it) } },
                            modifier = Modifier.testTag("settings_sound_switch")
                        )
                    }
                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                        Text(AppStrings.defaultGridLabel.get(lang), modifier = Modifier.weight(1f), style = MaterialTheme.typography.bodyLarge)
                        Switch(
                            checked = settings.showGridByDefault,
                            onCheckedChange = { scope.launch { repository.setShowGrid(it) } },
                            modifier = Modifier.testTag("settings_grid_switch")
                        )
                    }
                    Text(AppStrings.executionSpeedLabel.get(lang), style = MaterialTheme.typography.bodyLarge)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf(
                            220L to lt("سريع", "Rapide", "Fast").get(lang),
                            450L to lt("متوسط", "Normal", "Normal").get(lang),
                            750L to lt("بطيء", "Lent", "Slow").get(lang)
                        ).forEach { (ms, label) ->
                            FilterChip(
                                selected = settings.stepDelayMs == ms,
                                onClick = { scope.launch { repository.setStepDelayMs(ms) } },
                                label = { Text(label) }
                            )
                        }
                    }
                }
            }

            // Parent / Teacher Space Shortcut
            Button(
                onClick = onOpenParentSpace,
                colors = ButtonDefaults.buttonColors(containerColor = AcademyTurquoise),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("settings_parent_button")
            ) {
                Icon(Icons.Filled.SupervisorAccount, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text(AppStrings.parentSpaceTitle.get(lang))
            }

            // Privacy, Creator & Disclaimer Card
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, AcademyOutline)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Filled.Shield, contentDescription = null, tint = AcademyTurquoise)
                        Spacer(Modifier.width(8.dp))
                        Text(AppStrings.offlineReadyBadge.get(lang), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    }
                    Text(AppStrings.privacyPromise.get(lang), style = MaterialTheme.typography.bodyMedium)
                    Text(AppStrings.creatorCredit.get(lang), style = MaterialTheme.typography.titleMedium, color = AcademyBlue, fontWeight = FontWeight.Bold)
                    Text(AppStrings.independentNotice.get(lang), style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
    }
}
