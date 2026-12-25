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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material.icons.filled.Support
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
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.data.local.AcademyRepository
import com.example.data.local.ConceptMasteryEntity
import com.example.data.local.LessonProgressEntity
import com.example.data.local.MasteryStatus
import com.example.domain.curriculum.CurriculumRepository
import com.example.i18n.AppLanguage
import com.example.i18n.AppStrings
import com.example.i18n.lt
import com.example.ui.components.MasteryBadgePill
import com.example.ui.theme.AcademyBlue
import com.example.ui.theme.AcademyOutline
import com.example.ui.theme.ErrorCoral
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SuccessGreenContainer
import com.example.ui.theme.WarningAmber
import com.example.ui.theme.WarningAmberContainer
import kotlinx.coroutines.launch

@Composable
fun ParentTeacherScreen(
    repository: AcademyRepository,
    language: AppLanguage,
    teacherUnlockAll: Boolean,
    lessonProgress: List<LessonProgressEntity>,
    conceptMastery: List<ConceptMasteryEntity>,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    var gatePassed by remember { mutableStateOf(false) }
    var gateAnswer by remember { mutableStateOf("") }
    var gateError by remember { mutableStateOf(false) }
    var resetDialogOpen by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()

    val conceptMap = conceptMastery.associateBy { it.unitId }
    val progressByUnit = lessonProgress.groupBy { it.unitId }
    val masteredUnits = CurriculumRepository.units.filter {
        conceptMap[it.id]?.status == MasteryStatus.MASTERED.name
    }
    val supportUnits = CurriculumRepository.units.filter { unit ->
        val c = conceptMap[unit.id]
        val lessons = progressByUnit[unit.id].orEmpty()
        c?.status == MasteryStatus.NEEDS_SUPPORT.name ||
            c?.supportRecommended == true ||
            lessons.any { it.usedRemediation && it.status != MasteryStatus.MASTERED.name }
    }

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        if (!gatePassed) {
            Column(
                modifier = Modifier
                    .widthIn(max = 480.dp)
                    .fillMaxSize()
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("parent_back_button")) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = AppStrings.prevStep.get(language))
                    }
                    Text(AppStrings.parentSpaceTitle.get(language), style = MaterialTheme.typography.titleLarge, color = AcademyBlue)
                }

                Card(
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, AcademyOutline)
                ) {
                    Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text(AppStrings.parentGateTitle.get(language), style = MaterialTheme.typography.titleLarge, color = AcademyBlue)
                        Text(AppStrings.parentGateSubtitle.get(language), style = MaterialTheme.typography.bodyLarge)
                        Text(
                            text = "7 × 6 = ?",
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold
                        )
                        OutlinedTextField(
                            value = gateAnswer,
                            onValueChange = {
                                gateAnswer = it
                                gateError = false
                            },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            singleLine = true,
                            label = { Text(lt("الإجابة", "Réponse", "Answer").get(language)) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("parent_gate_input")
                        )
                        if (gateError) {
                            Text(
                                text = lt("تحقق من الناتج وحاول مرة أخرى.", "Vérifie le calcul et réessaie.", "Check the answer and try again.").get(language),
                                color = ErrorCoral,
                                style = MaterialTheme.typography.labelMedium
                            )
                        }
                        Button(
                            onClick = {
                                if (gateAnswer.trim() == "42") {
                                    gatePassed = true
                                } else {
                                    gateError = true
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("parent_gate_submit")
                        ) {
                            Icon(Icons.Filled.LockOpen, contentDescription = null)
                            Spacer(Modifier.width(8.dp))
                            Text(lt("دخول التقرير", "Ouvrir le rapport", "Unlock Report").get(language))
                        }
                    }
                }
            }
            return@Box
        }

        LazyColumn(
            modifier = Modifier
                .widthIn(max = 760.dp)
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("parent_back_button")) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = AppStrings.prevStep.get(language))
                    }
                    Text(AppStrings.parentSpaceTitle.get(language), style = MaterialTheme.typography.headlineSmall, color = AcademyBlue)
                }
            }

            // Summary Cards: Mastered vs Needs Support
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = SuccessGreenContainer,
                        border = BorderStroke(1.dp, SuccessGreen.copy(alpha = 0.5f)),
                        modifier = Modifier.weight(1f)
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = SuccessGreen)
                                Spacer(Modifier.width(6.dp))
                                Text(AppStrings.masteredLabel.get(language), style = MaterialTheme.typography.titleMedium, color = SuccessGreen)
                            }
                            Text(
                                text = "${masteredUnits.size} / 12",
                                style = MaterialTheme.typography.headlineMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = WarningAmberContainer,
                        border = BorderStroke(1.dp, WarningAmber.copy(alpha = 0.5f)),
                        modifier = Modifier.weight(1f)
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Filled.Support, contentDescription = null, tint = WarningAmber)
                                Spacer(Modifier.width(6.dp))
                                Text(AppStrings.needsSupportLabel.get(language), style = MaterialTheme.typography.titleMedium, color = WarningAmber)
                            }
                            Text(
                                text = "${supportUnits.size}",
                                style = MaterialTheme.typography.headlineMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            // Teacher Preview Mode + Reset Controls
            item {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, AcademyOutline)
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = lt("وضع الأستاذ: فتح جميع الوحدات الـ 12 للمعاينة", "Mode Enseignant : débloquer les 12 unités", "Teacher Preview: Unlock All 12 Units").get(language),
                                    style = MaterialTheme.typography.titleMedium
                                )
                                Text(
                                    text = lt("يتيح استعراض أي درس دون انتظار إكمال الوحدات السابقة.", "Permet d'explorer toute leçon immédiatement.", "Allows jumping to any lesson right away.").get(language),
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Switch(
                                checked = teacherUnlockAll,
                                onCheckedChange = { scope.launch { repository.setTeacherUnlockAll(it) } },
                                modifier = Modifier.testTag("teacher_unlock_switch")
                            )
                        }

                        OutlinedButton(
                            onClick = { resetDialogOpen = true },
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = ErrorCoral),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(lt("إعادة تصفير سجل التقدم", "Réinitialiser la progression", "Reset Learning Progress").get(language))
                        }
                    }
                }
            }

            // Detailed Concept Mastery Report
            item {
                Text(
                    text = lt("تقرير المفاهيم التفصيلي", "Rapport détaillé par compétence", "Detailed Concept Report").get(language),
                    style = MaterialTheme.typography.titleLarge,
                    color = AcademyBlue
                )
            }

            items(CurriculumRepository.units, key = { it.id }) { unit ->
                val c = conceptMap[unit.id]
                val status = MasteryStatus.entries.firstOrNull { it.name == c?.status } ?: MasteryStatus.NOT_STARTED
                val unitLessons = progressByUnit[unit.id].orEmpty()
                val remediationCount = unitLessons.count { it.usedRemediation }
                val avgScore = if (unitLessons.isNotEmpty()) unitLessons.map { it.quizScorePercent }.average().toInt() else 0

                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, AcademyOutline)
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                            Text(
                                text = "${unit.number}. ${unit.conceptName.get(language)}",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.weight(1f)
                            )
                            MasteryBadgePill(status = status, language = language)
                        }
                        Text(
                            text = lt(
                                "الدروس المكتملة: ${unitLessons.count { it.status == MasteryStatus.MASTERED.name }}/3 • متوسط الفهم: $avgScore% • أنشطة الدعم: $remediationCount",
                                "Leçons maîtrisées : ${unitLessons.count { it.status == MasteryStatus.MASTERED.name }}/3 • Score moyen : $avgScore% • Soutien : $remediationCount",
                                "Lessons mastered: ${unitLessons.count { it.status == MasteryStatus.MASTERED.name }}/3 • Avg check: $avgScore% • Support used: $remediationCount"
                            ).get(language),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }

    if (resetDialogOpen) {
        AlertDialog(
            onDismissRequest = { resetDialogOpen = false },
            title = { Text(lt("تأكيد إعادة الضبط", "Confirmer la réinitialisation", "Confirm Reset").get(language)) },
            text = {
                Text(
                    lt(
                        "سيتم مسح سجل الدروس والشارات فقط مع الإبقاء على مشاريع الطفل المحفوظة.",
                        "Seule la progression des leçons et badges sera effacée (les projets restent sauvegardés).",
                        "Only lesson progress and badges will be cleared; saved projects stay safe."
                    ).get(language)
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        scope.launch { repository.resetAllLearningProgress() }
                        resetDialogOpen = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = ErrorCoral)
                ) {
                    Text(lt("تأكيد", "Confirmer", "Confirm").get(language))
                }
            },
            dismissButton = {
                TextButton(onClick = { resetDialogOpen = false }) {
                    Text(lt("إلغاء", "Annuler", "Cancel").get(language))
                }
            }
        )
    }
}
