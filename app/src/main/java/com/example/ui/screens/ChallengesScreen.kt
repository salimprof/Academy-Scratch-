package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.BugReport
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Extension
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Route
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.local.AcademyRepository
import com.example.data.local.CompletedChallengeEntity
import com.example.domain.curriculum.ChallengeMode
import com.example.domain.curriculum.CurriculumRepository
import com.example.domain.curriculum.StandaloneChallenge
import com.example.i18n.AppLanguage
import com.example.i18n.AppStrings
import com.example.i18n.lt
import com.example.ui.lab.LabEditorView
import com.example.ui.lab.LabViewModel
import com.example.ui.theme.AcademyBlue
import com.example.ui.theme.AcademyOutline
import com.example.ui.theme.AcademyPurple
import com.example.ui.theme.AcademyTurquoise
import com.example.ui.theme.AcademyYellow
import com.example.ui.theme.AcademyYellowContainer
import com.example.ui.theme.SuccessGreen
import kotlinx.coroutines.launch

@Composable
fun ChallengesScreen(
    repository: AcademyRepository,
    completedChallenges: List<CompletedChallengeEntity>,
    language: AppLanguage,
    soundEnabled: Boolean,
    showGrid: Boolean,
    stepDelayMs: Long,
    modifier: Modifier = Modifier
) {
    var activeChallenge by remember { mutableStateOf<StandaloneChallenge?>(null) }
    val completedIds = completedChallenges.map { it.challengeId }.toSet()
    val scope = rememberCoroutineScope()

    activeChallenge?.let { ch ->
        BackHandler { activeChallenge = null }
        val labVm = remember(ch.id) { LabViewModel() }
        LaunchedEffect(ch.id, soundEnabled, showGrid, stepDelayMs) {
            labVm.soundEnabled = soundEnabled
            labVm.stepDelayMs = stepDelayMs
            labVm.loadWorkspace(
                title = ch.title.get(language),
                preset = ch.labSpec.stagePreset,
                initialScripts = ch.labSpec.starterScripts,
                allowedBlocks = ch.labSpec.allowedBlocks,
                showGrid = showGrid
            )
        }
        val state by labVm.uiState.collectAsStateWithLifecycle()
        var hintOpen by remember(ch.id) { mutableStateOf(false) }

        Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
            Column(
                modifier = Modifier
                    .widthIn(max = 780.dp)
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = { activeChallenge = null }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = AppStrings.prevStep.get(language))
                    }
                    Text(ch.title.get(language), style = MaterialTheme.typography.titleLarge, color = AcademyBlue)
                }
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, AcademyOutline)
                ) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(ch.labSpec.prompt.get(language), style = MaterialTheme.typography.bodyLarge)
                        OutlinedButton(onClick = { hintOpen = !hintOpen }) {
                            Icon(Icons.Filled.Lightbulb, contentDescription = null)
                            Spacer(Modifier.width(6.dp))
                            Text(AppStrings.showHint.get(language))
                        }
                        if (hintOpen) {
                            Surface(shape = RoundedCornerShape(10.dp), color = AcademyYellowContainer) {
                                Text(ch.labSpec.hint.get(language), modifier = Modifier.padding(10.dp))
                            }
                        }
                    }
                }
                LabEditorView(
                    state = state,
                    language = language,
                    onSelectTab = labVm::selectTab,
                    onToggleSplit = labVm::toggleSplitView,
                    onToggleGrid = labVm::toggleGrid,
                    onSelectSprite = labVm::selectSprite,
                    onSelectTarget = labVm::selectTarget,
                    onAddBlock = labVm::addBlock,
                    onUpdateBlock = labVm::updateBlock,
                    onMoveUp = labVm::moveBlockUp,
                    onMoveDown = labVm::moveBlockDown,
                    onDeleteBlock = labVm::deleteBlock,
                    onClearScript = labVm::clearActiveScript,
                    onUndo = labVm::undo,
                    onRun = labVm::runGreenFlag,
                    onStep = labVm::stepOnce,
                    onStop = labVm::stopExecution,
                    onReset = labVm::resetStage,
                    onSpriteTapped = labVm::triggerSpriteTapped,
                    onDirectionKey = labVm::triggerDirectionKey,
                    verifyButtonText = AppStrings.verifySolution.get(language),
                    onVerifyClick = {
                        val res = labVm.verifyBehavior(ch.labSpec.rules)
                        if (res.passed) {
                            scope.launch { repository.markChallengeCompleted(ch.id) }
                        }
                    }
                )
            }
        }
        return
    }

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier
                .widthIn(max = 760.dp)
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text(
                    text = AppStrings.navChallenges.get(language),
                    style = MaterialTheme.typography.headlineSmall,
                    color = AcademyBlue
                )
                Text(
                    text = lt(
                        "تحديات تفاعلية لتطبيق الفهم وتصحيح الأخطاء البرمجية",
                        "Défis pratiques de logique, débogage et labyrinthes",
                        "Hands-on debugging, completion, and maze challenges"
                    ).get(language),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            items(CurriculumRepository.challenges, key = { it.id }) { ch ->
                val done = completedIds.contains(ch.id)
                val (icon, accent) = when (ch.mode) {
                    ChallengeMode.CREATIVE_MAZE -> Icons.Filled.Route to AcademyTurquoise
                    ChallengeMode.DEBUG -> Icons.Filled.BugReport to AcademyPurple
                    ChallengeMode.COMPLETE_CODE -> Icons.Filled.Extension to AcademyBlue
                    ChallengeMode.PREDICT -> Icons.Filled.Psychology to AcademyYellow
                }
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, if (done) SuccessGreen else AcademyOutline),
                    modifier = Modifier.testTag("challenge_card_${ch.id}")
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(icon, contentDescription = null, tint = accent, modifier = Modifier.size(28.dp))
                            Spacer(Modifier.width(10.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(ch.title.get(language), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                Text(
                                    text = "★".repeat(ch.difficulty),
                                    color = AcademyYellow,
                                    style = MaterialTheme.typography.labelMedium
                                )
                            }
                            if (done) {
                                Icon(Icons.Filled.CheckCircle, contentDescription = "Done", tint = SuccessGreen)
                            }
                        }
                        Text(ch.description.get(language), style = MaterialTheme.typography.bodyMedium)
                        Button(
                            onClick = { activeChallenge = ch },
                            colors = ButtonDefaults.buttonColors(containerColor = accent),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                if (done) lt("أعد التحدي", "Rejouer le défi", "Replay Challenge").get(language)
                                else lt("ابدأ التحدي", "Relever le défi", "Start Challenge").get(language)
                            )
                        }
                    }
                }
            }
        }
    }
}
