package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.Repeat
import androidx.compose.material.icons.filled.RocketLaunch
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.local.BadgeEntity
import com.example.data.local.ConceptMasteryEntity
import com.example.data.local.LessonProgressEntity
import com.example.data.local.MasteryStatus
import com.example.domain.curriculum.CurriculumRepository
import com.example.i18n.AppLanguage
import com.example.i18n.AppStrings
import com.example.i18n.lt
import com.example.ui.components.AcademyArtwork
import com.example.ui.components.MasteryBadgePill
import com.example.ui.theme.AcademyBlue
import com.example.ui.theme.AcademyBlueContainer
import com.example.ui.theme.AcademyOutline
import com.example.ui.theme.AcademyPurple
import com.example.ui.theme.AcademyTurquoise
import com.example.ui.theme.AcademyYellow
import com.example.ui.theme.AcademyYellowContainer

@Composable
fun ProgressScreen(
    language: AppLanguage,
    lessonProgress: List<LessonProgressEntity>,
    conceptMastery: List<ConceptMasteryEntity>,
    unlockedBadges: List<BadgeEntity>,
    modifier: Modifier = Modifier
) {
    val masteredLessons = lessonProgress.count { it.status == MasteryStatus.MASTERED.name }
    val conceptMap = conceptMastery.associateBy { it.unitId }
    val unlockedBadgeIds = unlockedBadges.map { it.badgeId }.toSet()

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier
                .widthIn(max = 760.dp)
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                AcademyArtwork(
                    drawableRes = R.drawable.img_trophy_banner_1798198886703,
                    contentDescription = "Achievements Banner",
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(16f / 9f)
                        .clip(RoundedCornerShape(22.dp))
                )
            }

            item {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, AcademyOutline)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            text = lt("ملخص إتقان المفاهيم", "Résumé de maîtrise", "Concept Mastery Overview").get(language),
                            style = MaterialTheme.typography.titleLarge,
                            color = AcademyBlue
                        )
                        Text(
                            text = lt(
                                "الدروس المتقنة: $masteredLessons / 36 • الشارات: ${unlockedBadgeIds.size} / ${CurriculumRepository.badges.size}",
                                "Leçons maîtrisées : $masteredLessons / 36 • Badges : ${unlockedBadgeIds.size} / ${CurriculumRepository.badges.size}",
                                "Mastered lessons: $masteredLessons / 36 • Badges: ${unlockedBadgeIds.size} / ${CurriculumRepository.badges.size}"
                            ).get(language),
                            style = MaterialTheme.typography.bodyLarge
                        )
                        LinearProgressIndicator(
                            progress = { masteredLessons / 36f },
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

            item {
                Text(
                    text = AppStrings.badgesTitle.get(language),
                    style = MaterialTheme.typography.titleLarge,
                    color = AcademyPurple
                )
            }

            items(CurriculumRepository.badges, key = { it.id }) { badge ->
                val earned = unlockedBadgeIds.contains(badge.id)
                val icon = when (badge.iconName) {
                    "flag" -> Icons.Filled.Flag
                    "explore" -> Icons.Filled.Explore
                    "repeat" -> Icons.Filled.Repeat
                    "bolt" -> Icons.Filled.Bolt
                    "rocket" -> Icons.Filled.RocketLaunch
                    else -> Icons.Filled.EmojiEvents
                }
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = if (earned) AcademyYellowContainer.copy(alpha = 0.45f) else Color.White),
                    border = BorderStroke(1.dp, if (earned) AcademyYellow else AcademyOutline)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = if (earned) AcademyYellow else Color(0xFFE2E8F0),
                            modifier = Modifier.size(46.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(icon, contentDescription = null, tint = if (earned) Color.White else Color.Gray)
                            }
                        }
                        Spacer(Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(badge.title.get(language), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Text(badge.description.get(language), style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }

            item {
                Text(
                    text = lt("خريطة المهارات الـ 12", "Les 12 compétences", "12 Concept Skills").get(language),
                    style = MaterialTheme.typography.titleLarge,
                    color = AcademyBlue,
                    modifier = Modifier.padding(top = 6.dp)
                )
            }

            items(CurriculumRepository.units, key = { it.id }) { unit ->
                val status = MasteryStatus.entries.firstOrNull { it.name == conceptMap[unit.id]?.status }
                    ?: MasteryStatus.NOT_STARTED
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = Color.White,
                    border = BorderStroke(1.dp, AcademyOutline)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("${unit.number}.", style = MaterialTheme.typography.titleMedium, color = AcademyBlue, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.width(10.dp))
                        Text(unit.conceptName.get(language), style = MaterialTheme.typography.bodyLarge, modifier = Modifier.weight(1f))
                        MasteryBadgePill(status = status, language = language)
                    }
                }
            }
        }
    }
}
