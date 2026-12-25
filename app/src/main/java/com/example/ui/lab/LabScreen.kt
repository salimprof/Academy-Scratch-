package com.example.ui.lab

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Landscape
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.local.AcademyRepository
import com.example.domain.engine.ProjectJsonSerializer
import com.example.domain.engine.StagePreset
import com.example.i18n.AppLanguage
import com.example.i18n.AppStrings
import com.example.i18n.lt
import kotlinx.coroutines.launch

@Composable
fun LabScreen(
    labViewModel: LabViewModel,
    repository: AcademyRepository,
    language: AppLanguage,
    snackbarHostState: SnackbarHostState,
    modifier: Modifier = Modifier
) {
    val state by labViewModel.uiState.collectAsStateWithLifecycle()
    val scope = rememberCoroutineScope()
    var presetMenuOpen by remember { mutableStateOf(false) }
    var saveDialogOpen by remember { mutableStateOf(false) }
    var exportedJson by remember { mutableStateOf<String?>(null) }
    val clipboard = LocalClipboardManager.current

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // Header: Title + World Preset + Save + Export JSON
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = state.title,
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.weight(1f)
            )
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                Box {
                    OutlinedButton(onClick = { presetMenuOpen = true }, modifier = Modifier.testTag("lab_preset_button")) {
                        Icon(Icons.Filled.Landscape, contentDescription = null)
                        Spacer(Modifier.width(4.dp))
                        Text(presetLabel(state.preset, language), style = MaterialTheme.typography.labelMedium)
                    }
                    DropdownMenu(expanded = presetMenuOpen, onDismissRequest = { presetMenuOpen = false }) {
                        StagePreset.entries.forEach { preset ->
                            DropdownMenuItem(
                                text = { Text(presetLabel(preset, language)) },
                                onClick = {
                                    labViewModel.switchPreset(preset)
                                    presetMenuOpen = false
                                }
                            )
                        }
                    }
                }
                OutlinedButton(
                    onClick = {
                        exportedJson = ProjectJsonSerializer.exportToJson(
                            title = state.title,
                            description = "SamPro Scratch Academy project",
                            stagePreset = state.preset,
                            scripts = state.scripts
                        )
                    },
                    modifier = Modifier.testTag("lab_export_json_button")
                ) {
                    Icon(Icons.Filled.Code, contentDescription = AppStrings.exportJson.get(language))
                }
                Button(onClick = { saveDialogOpen = true }, modifier = Modifier.testTag("lab_save_button")) {
                    Icon(Icons.Filled.Save, contentDescription = null)
                    Spacer(Modifier.width(4.dp))
                    Text(AppStrings.saveProject.get(language))
                }
            }
        }

        LabEditorView(
            state = state,
            language = language,
            onSelectTab = labViewModel::selectTab,
            onToggleSplit = labViewModel::toggleSplitView,
            onToggleGrid = labViewModel::toggleGrid,
            onSelectSprite = labViewModel::selectSprite,
            onSelectTarget = labViewModel::selectTarget,
            onAddBlock = labViewModel::addBlock,
            onUpdateBlock = labViewModel::updateBlock,
            onMoveUp = labViewModel::moveBlockUp,
            onMoveDown = labViewModel::moveBlockDown,
            onDeleteBlock = labViewModel::deleteBlock,
            onClearScript = labViewModel::clearActiveScript,
            onUndo = labViewModel::undo,
            onRun = labViewModel::runGreenFlag,
            onStep = labViewModel::stepOnce,
            onStop = labViewModel::stopExecution,
            onReset = labViewModel::resetStage,
            onSpriteTapped = labViewModel::triggerSpriteTapped,
            onDirectionKey = labViewModel::triggerDirectionKey
        )
    }

    if (saveDialogOpen) {
        var titleInput by remember(state.title) { mutableStateOf(state.title) }
        var descInput by remember { mutableStateOf("") }
        AlertDialog(
            onDismissRequest = { saveDialogOpen = false },
            title = { Text(AppStrings.saveProject.get(language)) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = titleInput,
                        onValueChange = { titleInput = it },
                        label = { Text(lt("اسم المشروع", "Nom du projet", "Project title").get(language)) },
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = descInput,
                        onValueChange = { descInput = it },
                        label = { Text(lt("وصف قصير", "Description", "Short description").get(language)) }
                    )
                }
            },
            confirmButton = {
                Button(onClick = {
                    val savedTitle = titleInput.ifBlank { "My SamPro Project" }
                    labViewModel.updateTitle(savedTitle)
                    scope.launch {
                        repository.saveUserProject(
                            id = state.projectId,
                            title = savedTitle,
                            description = descInput,
                            stagePreset = state.preset,
                            scripts = state.scripts
                        )
                        snackbarHostState.showSnackbar(
                            lt("تم حفظ المشروع محلياً!", "Projet enregistré localement !", "Project saved locally!").get(language)
                        )
                    }
                    saveDialogOpen = false
                }) {
                    Text(AppStrings.saveProject.get(language))
                }
            },
            dismissButton = {
                TextButton(onClick = { saveDialogOpen = false }) {
                    Text(lt("إلغاء", "Annuler", "Cancel").get(language))
                }
            }
        )
    }

    exportedJson?.let { json ->
        AlertDialog(
            onDismissRequest = { exportedJson = null },
            title = { Text(AppStrings.exportJson.get(language)) },
            text = {
                OutlinedTextField(
                    value = json,
                    onValueChange = {},
                    readOnly = true,
                    maxLines = 10,
                    modifier = Modifier.fillMaxWidth()
                )
            },
            confirmButton = {
                Button(onClick = {
                    clipboard.setText(AnnotatedString(json))
                    scope.launch {
                        snackbarHostState.showSnackbar(
                            lt("تم نسخ JSON إلى الحافظة!", "JSON copié !", "JSON copied to clipboard!").get(language)
                        )
                    }
                    exportedJson = null
                }) {
                    Text(lt("نسخ JSON", "Copier JSON", "Copy JSON").get(language))
                }
            },
            dismissButton = {
                TextButton(onClick = { exportedJson = null }) {
                    Text(lt("إغلاق", "Fermer", "Close").get(language))
                }
            }
        )
    }
}

fun presetLabel(preset: StagePreset, lang: AppLanguage): String = when (preset) {
    StagePreset.OPEN_STUDIO -> lt("مسرح حر", "Studio libre", "Open Studio").get(lang)
    StagePreset.MAZE_BASIC -> lt("ممر مستقيم", "Couloir", "Corridor").get(lang)
    StagePreset.MAZE_TURNS -> lt("متاهة الزوايا", "Labyrinthe", "Corner Maze").get(lang)
    StagePreset.STAR_COLLECTOR -> lt("ساحة النجوم", "Étoiles", "Star Arena").get(lang)
    StagePreset.TWO_SPRITES_DIALOGUE -> lt("شخصيتان", "2 Lutins", "Two Sprites").get(lang)
    StagePreset.TRAFFIC_SIM -> lt("إشارة مرور", "Feu tricolore", "Traffic Light").get(lang)
    StagePreset.SCIENCE_LAMP -> lt("مختبر المصباح", "Lampe sciences", "Science Lamp").get(lang)
    StagePreset.INTERACTIVE_STORY -> lt("قصة تفاعلية", "Histoire", "Story Stage").get(lang)
    StagePreset.FREE_CAPSTONE -> lt("عالم التخرج", "Monde final", "Capstone World").get(lang)
}
