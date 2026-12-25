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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.local.AcademyRepository
import com.example.data.local.ProjectEntity
import com.example.domain.curriculum.CurriculumRepository
import com.example.domain.engine.ProjectJsonSerializer
import com.example.domain.engine.SpriteScript
import com.example.domain.engine.StagePreset
import com.example.i18n.AppLanguage
import com.example.i18n.AppStrings
import com.example.i18n.lt
import com.example.ui.theme.AcademyBlue
import com.example.ui.theme.AcademyOutline
import com.example.ui.theme.AcademyPurple
import com.example.ui.theme.AcademyTurquoise
import com.example.ui.theme.AcademyYellow
import com.example.ui.theme.ErrorCoral
import kotlinx.coroutines.launch

@Composable
fun ProjectsScreen(
    repository: AcademyRepository,
    userProjects: List<ProjectEntity>,
    language: AppLanguage,
    snackbarHostState: SnackbarHostState,
    onOpenInLab: (projectId: String?, title: String, preset: StagePreset, scripts: List<SpriteScript>) -> Unit,
    modifier: Modifier = Modifier
) {
    var importDialogOpen by remember { mutableStateOf(false) }
    var exportedJson by remember { mutableStateOf<String?>(null) }
    val scope = rememberCoroutineScope()
    val clipboard = LocalClipboardManager.current

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier
                .widthIn(max = 760.dp)
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = {
                            onOpenInLab(
                                null,
                                lt("مشروعي الجديد", "Mon nouveau projet", "My New Project").get(language),
                                StagePreset.OPEN_STUDIO,
                                emptyList()
                            )
                        },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("projects_new_button"),
                        colors = ButtonDefaults.buttonColors(containerColor = AcademyBlue)
                    ) {
                        Icon(Icons.Filled.Add, contentDescription = null)
                        Spacer(Modifier.width(6.dp))
                        Text(AppStrings.newBlankProject.get(language))
                    }
                    OutlinedButton(
                        onClick = { importDialogOpen = true },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("projects_import_json_button")
                    ) {
                        Icon(Icons.Filled.Download, contentDescription = null)
                        Spacer(Modifier.width(6.dp))
                        Text(AppStrings.importJson.get(language))
                    }
                }
            }

            item {
                Text(
                    text = AppStrings.mySavedProjects.get(language),
                    style = MaterialTheme.typography.titleLarge,
                    color = AcademyBlue
                )
            }

            if (userProjects.isEmpty()) {
                item {
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = Color.White,
                        border = BorderStroke(1.dp, AcademyOutline),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = lt(
                                "لم تحفظ مشاريع بعد. افتح أي قالب أو أنشئ مشروعاً جديداً في المختبر ثم اضغط حفظ!",
                                "Aucun projet sauvegardé. Ouvre un modèle ou crée un projet dans le Labo !",
                                "No saved projects yet. Open a template or create a project in the Lab and tap Save!"
                            ).get(language),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                }
            } else {
                items(userProjects, key = { it.id }) { proj ->
                    val preset = StagePreset.entries.firstOrNull { it.name == proj.stagePreset } ?: StagePreset.OPEN_STUDIO
                    val scripts = ProjectJsonSerializer.scriptsFromJsonString(proj.scriptsJson)
                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        border = BorderStroke(1.dp, AcademyOutline),
                        modifier = Modifier.testTag("saved_project_${proj.id}")
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(proj.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                    if (proj.description.isNotBlank()) {
                                        Text(proj.description, style = MaterialTheme.typography.bodyMedium)
                                    }
                                }
                                IconButton(onClick = {
                                    exportedJson = ProjectJsonSerializer.exportToJson(
                                        title = proj.title,
                                        description = proj.description,
                                        stagePreset = preset,
                                        scripts = scripts
                                    )
                                }) {
                                    Icon(Icons.Filled.Code, contentDescription = AppStrings.exportJson.get(language), tint = AcademyPurple)
                                }
                                IconButton(onClick = {
                                    scope.launch { repository.deleteUserProject(proj.id) }
                                }) {
                                    Icon(Icons.Filled.DeleteOutline, contentDescription = "Delete", tint = ErrorCoral)
                                }
                            }
                            Button(
                                onClick = { onOpenInLab(proj.id, proj.title, preset, scripts) },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Icon(Icons.Filled.PlayArrow, contentDescription = null)
                                Spacer(Modifier.width(6.dp))
                                Text(AppStrings.openInLab.get(language))
                            }
                        }
                    }
                }
            }

            item {
                Text(
                    text = AppStrings.starterTemplates.get(language),
                    style = MaterialTheme.typography.titleLarge,
                    color = AcademyPurple,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }

            items(CurriculumRepository.projectTemplates, key = { it.id }) { tpl ->
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, AcademyOutline),
                    modifier = Modifier.testTag("template_card_${tpl.id}")
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(tpl.title.get(language), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                            Text("★".repeat(tpl.difficulty), color = AcademyYellow, style = MaterialTheme.typography.labelLarge)
                        }
                        Text(tpl.description.get(language), style = MaterialTheme.typography.bodyMedium)
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            tpl.conceptsCovered.forEach { tag ->
                                Surface(shape = RoundedCornerShape(50), color = Color(0xFFEEF3FF)) {
                                    Text(
                                        text = tag.get(language),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = AcademyBlue,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                    )
                                }
                            }
                        }
                        Button(
                            onClick = {
                                onOpenInLab(null, tpl.title.get(language), tpl.stagePreset, tpl.scripts)
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = AcademyTurquoise),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("open_template_${tpl.id}")
                        ) {
                            Icon(Icons.Filled.PlayArrow, contentDescription = null)
                            Spacer(Modifier.width(6.dp))
                            Text(AppStrings.openInLab.get(language))
                        }
                    }
                }
            }
        }
    }

    if (importDialogOpen) {
        var jsonInput by remember { mutableStateOf("") }
        var errorText by remember { mutableStateOf<String?>(null) }
        AlertDialog(
            onDismissRequest = { importDialogOpen = false },
            title = { Text(AppStrings.importJson.get(language)) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = lt(
                            "الصق كود JSON بصيغة (${ProjectJsonSerializer.SCHEMA_VERSION}):",
                            "Colle un JSON au format (${ProjectJsonSerializer.SCHEMA_VERSION}) :",
                            "Paste JSON matching schema (${ProjectJsonSerializer.SCHEMA_VERSION}):"
                        ).get(language),
                        style = MaterialTheme.typography.labelMedium
                    )
                    OutlinedTextField(
                        value = jsonInput,
                        onValueChange = {
                            jsonInput = it
                            errorText = null
                        },
                        maxLines = 8,
                        modifier = Modifier.fillMaxWidth()
                    )
                    errorText?.let { Text(it, color = ErrorCoral, style = MaterialTheme.typography.labelMedium) }
                }
            },
            confirmButton = {
                Button(onClick = {
                    val res = ProjectJsonSerializer.importFromJson(jsonInput)
                    res.onSuccess { payload ->
                        scope.launch {
                            val newId = repository.saveUserProject(
                                id = null,
                                title = payload.title,
                                description = payload.description,
                                stagePreset = payload.stagePreset,
                                scripts = payload.scripts
                            )
                            importDialogOpen = false
                            onOpenInLab(newId, payload.title, payload.stagePreset, payload.scripts)
                        }
                    }.onFailure { err ->
                        errorText = err.message ?: "Invalid JSON"
                    }
                }) {
                    Text(AppStrings.importJson.get(language))
                }
            },
            dismissButton = {
                TextButton(onClick = { importDialogOpen = false }) {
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
