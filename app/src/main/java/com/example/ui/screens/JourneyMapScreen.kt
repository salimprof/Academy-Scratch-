package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Support
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.local.ConceptMasteryEntity
import com.example.data.local.LessonProgressEntity
import com.example.data.local.MasteryStatus
import com.example.domain.curriculum.CurriculumRepository
import com.example.domain.curriculum.LearningUnit
import com.example.i18n.AppLanguage
import com.example.i18n.lt
import com.example.ui.components.AcademyArtwork
import com.example.ui.components.MasteryBadgePill
import com.example.ui.theme.AcademyBlue
import com.example.ui.theme.AcademyBlueContainer
import com.example.ui.theme.AcademyOutline
import com.example.ui.theme.AcademyPurple
import com.example.ui.theme.AcademyTurquoise
import com.example.ui.theme.AcademyYellow
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.WarningAmber

@Composable
fun JourneyMapScreen(
    language: AppLanguage,
    lessonProgress: List<LessonProgressEntity>,
    conceptMastery: List<ConceptMasteryEntity>,
    teacherUnlockAll: Boolean,
    onOpenLesson: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val progressMap = lessonProgress.associateBy { it.lessonId }
    val conceptMap = conceptMastery.associateBy { it.unitId }
    val units = CurriculumRepository.units
    val totalMasteredLessons = progressMap.values.count { it.status == MasteryStatus.MASTERED.name }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .widthIn(max = 760.dp)
                .fillMaxSize()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                // Header Summary Card with Playground Illustration
                Card(
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, AcademyOutline)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            AcademyArtwork(
                                drawableRes = R.drawable.img_lab_world_1798198883894,
                                contentDescription = "Coding Adventure Map",
                                modifier = Modifier
                                    .size(84.dp)
                                    .clip(RoundedCornerShape(18.dp))
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = lt("خريطة الرحلة البرمجية (12 وحدة)", "Parcours d'apprentissage (12 unités)", "Coding Journey Map (12 Units)").get(language),
                                    style = MaterialTheme.typography.titleLarge,
                                    color = AcademyBlue
                                )
                                Spacer(Modifier.height(4.dp))
                                Text(
                                    text = lt(
                                        "أكملت $totalMasteredLessons من 36 درساً متقناً",
                                        "$totalMasteredLessons / 36 leçons maîtrisées",
                                        "$totalMasteredLessons of 36 lessons mastered"
                                    ).get(language),
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        LinearProgressIndicator(
                            progress = { totalMasteredLessons / 36f },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(10.dp)
                                .clip(RoundedCornerShape(50)),
                            color = AcademyTurquoise,
                            trackColor = AcademyBlueContainer
                        )
                    }
                }
            }

            itemsIndexed(units, key = { _, u -> u.id }) { index, unit ->
                val prevUnit = if (index > 0) units[index - 1] else null
                val prevMasteredCount = prevUnit?.lessons?.count {
                    progressMap[it.id]?.status == MasteryStatus.MASTERED.name
                } ?: 0
                val isUnlocked = index == 0 || teacherUnlockAll || prevMasteredCount >= 2

                val conceptEntity = conceptMap[unit.id]
                val unitStatus = MasteryStatus.entries.firstOrNull { it.name == conceptEntity?.status }
                    ?: MasteryStatus.NOT_STARTED

                UnitJourneyCard(
                    unit = unit,
                    unitStatus = unitStatus,
                    isUnlocked = isUnlocked,
                    progressMap = progressMap,
                    language = language,
                    onOpenLesson = onOpenLesson
                )
            }
        }
    }
}

@Composable
private fun UnitJourneyCard(
    unit: LearningUnit,
    unitStatus: MasteryStatus,
    isUnlocked: Boolean,
    progressMap: Map<String, LessonProgressEntity>,
    language: AppLanguage,
    onOpenLesson: (String) -> Unit
) {
    val accent = when (unit.number % 4) {
        1 -> AcademyBlue
        2 -> AcademyPurple
        3 -> AcademyTurquoise
        else -> AcademyYellow
    }

    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isUnlocked) Color.White else Color(0xFFF3F5FA)
        ),
        border = BorderStroke(1.5.dp, if (isUnlocked) accent.copy(alpha = 0.4f) else AcademyOutline),
        elevation = CardDefaults.cardElevation(defaultElevation = if (isUnlocked) 2.dp else 0.dp),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("unit_card_${unit.number}")
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Surface(
                    shape = CircleShape,
                    color = if (isUnlocked) accent else Color(0xFFB4BED8),
                    modifier = Modifier.size(44.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        if (isUnlocked) {
                            Text(
                                text = "${unit.number}",
                                style = MaterialTheme.typography.titleLarge,
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )
                        } else {
                            Icon(Icons.Filled.Lock, contentDescription = "Locked", tint = Color.White, modifier = Modifier.size(20.dp))
                        }
                    }
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(unit.title.get(language), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text(unit.subtitle.get(language), style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                MasteryBadgePill(status = unitStatus, language = language)
            }

            if (!isUnlocked) {
                Text(
                    text = lt(
                        "أتقن درسين من الوحدة ${unit.number - 1} لفتح هذه الوحدة (أو فعّل وضع المعاينة من فضاء الأستاذ).",
                        "Maîtrise 2 leçons de l'unité ${unit.number - 1} pour débloquer (ou active le mode Enseignant).",
                        "Master 2 lessons in Unit ${unit.number - 1} to unlock (or enable Preview All in Teacher Space)."
                    ).get(language),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    unit.lessons.forEach { lesson ->
                        val prog = progressMap[lesson.id]
                        val status = MasteryStatus.entries.firstOrNull { it.name == prog?.status } ?: MasteryStatus.NOT_STARTED
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = Color(0xFFF7F9FF),
                            border = BorderStroke(1.dp, AcademyOutline)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 12.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                val icon = when (status) {
                                    MasteryStatus.MASTERED -> Icons.Filled.CheckCircle
                                    MasteryStatus.NEEDS_SUPPORT -> Icons.Filled.Support
                                    else -> Icons.Filled.PlayArrow
                                }
                                val iconColor = when (status) {
                                    MasteryStatus.MASTERED -> SuccessGreen
                                    MasteryStatus.NEEDS_SUPPORT -> WarningAmber
                                    else -> accent
                                }
                                Icon(icon, contentDescription = null, tint = iconColor, modifier = Modifier.size(22.dp))
                                Spacer(Modifier.width(10.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "${lesson.orderInUnit}. ${lesson.title.get(language)}",
                                        style = MaterialTheme.typography.labelLarge
                                    )
                                    Text(
                                        text = lt(
                                            "${lesson.durationMinutes} دقيقة",
                                            "${lesson.durationMinutes} min",
                                            "${lesson.durationMinutes} min"
                                        ).get(language),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                if (status == MasteryStatus.MASTERED) {
                                    OutlinedButton(
                                        onClick = { onOpenLesson(lesson.id) },
                                        modifier = Modifier.testTag("open_lesson_${lesson.id}")
                                    ) {
                                        Text(lt("مراجعة", "Revoir", "Review").get(language))
                                    }
                                } else {
                                    Button(
                                        onClick = { onOpenLesson(lesson.id) },
                                        colors = ButtonDefaults.buttonColors(containerColor = accent),
                                        modifier = Modifier.testTag("open_lesson_${lesson.id}")
                                    ) {
                                        Text(lt("ابدأ", "Ouvrir", "Start").get(language))
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
