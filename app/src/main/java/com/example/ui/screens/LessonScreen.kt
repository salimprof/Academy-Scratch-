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
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.local.AcademyRepository
import com.example.domain.curriculum.CurriculumRepository
import com.example.domain.curriculum.GuidedActivityType
import com.example.domain.curriculum.Lesson
import com.example.domain.curriculum.QuizQuestion
import com.example.domain.engine.BlockEngine
import com.example.domain.engine.StagePresets
import com.example.domain.engine.TriggerEvent
import com.example.i18n.AppLanguage
import com.example.i18n.AppStrings
import com.example.i18n.BlockLocalization
import com.example.i18n.lt
import com.example.ui.components.InteractiveStageCard
import com.example.ui.components.blockCategoryColor
import com.example.ui.lab.LabEditorView
import com.example.ui.lab.LabViewModel
import com.example.ui.theme.AcademyBlue
import com.example.ui.theme.AcademyBlueContainer
import com.example.ui.theme.AcademyOutline
import com.example.ui.theme.AcademyPurple
import com.example.ui.theme.AcademyTurquoise
import com.example.ui.theme.AcademyYellowContainer
import com.example.ui.theme.ErrorCoral
import com.example.ui.theme.ErrorCoralContainer
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SuccessGreenContainer
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

private enum class LessonPhase {
    RECALL,
    GOAL,
    I_DO,
    WE_DO,
    YOU_DO,
    QUIZ,
    REMEDIATION
}

@Composable
fun LessonScreen(
    lessonId: String,
    repository: AcademyRepository,
    language: AppLanguage,
    soundEnabled: Boolean,
    showGrid: Boolean,
    stepDelayMs: Long,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val lesson: Lesson = remember(lessonId) {
        CurriculumRepository.findLesson(lessonId) ?: CurriculumRepository.allLessons.first()
    }
    var phase by remember(lessonId) { mutableStateOf(LessonPhase.RECALL) }
    var usedRemediation by remember(lessonId) { mutableStateOf(false) }
    var completedYouDo by remember(lessonId) { mutableStateOf(false) }
    var quizPassed by remember(lessonId) { mutableStateOf(false) }
    val scope = rememberCoroutineScope()

    val labVm = remember(lessonId) { LabViewModel() }
    LaunchedEffect(lessonId, soundEnabled, stepDelayMs, showGrid) {
        labVm.soundEnabled = soundEnabled
        labVm.stepDelayMs = stepDelayMs
        labVm.loadWorkspace(
            title = lesson.youDoChallenge.title.get(language),
            preset = lesson.youDoChallenge.stagePreset,
            initialScripts = lesson.youDoChallenge.starterScripts,
            allowedBlocks = lesson.youDoChallenge.allowedBlocks,
            showGrid = showGrid
        )
    }

    BackHandler {
        val prev = when (phase) {
            LessonPhase.RECALL -> null
            LessonPhase.GOAL -> LessonPhase.RECALL
            LessonPhase.I_DO -> LessonPhase.GOAL
            LessonPhase.WE_DO -> LessonPhase.I_DO
            LessonPhase.YOU_DO -> LessonPhase.WE_DO
            LessonPhase.QUIZ -> LessonPhase.YOU_DO
            LessonPhase.REMEDIATION -> LessonPhase.QUIZ
        }
        if (prev != null) phase = prev else onBack()
    }

    val stepNum = when (phase) {
        LessonPhase.RECALL -> 1
        LessonPhase.GOAL -> 2
        LessonPhase.I_DO -> 3
        LessonPhase.WE_DO -> 4
        LessonPhase.YOU_DO -> 5
        LessonPhase.QUIZ, LessonPhase.REMEDIATION -> 6
    }

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        Column(
            modifier = Modifier
                .widthIn(max = 780.dp)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Top bar
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                IconButton(onClick = onBack, modifier = Modifier.testTag("lesson_back_button")) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = AppStrings.prevStep.get(language))
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(lesson.title.get(language), style = MaterialTheme.typography.titleLarge, color = AcademyBlue)
                    Text(
                        text = when (phase) {
                            LessonPhase.RECALL -> AppStrings.stageRecall.get(language)
                            LessonPhase.GOAL -> AppStrings.stageGoal.get(language)
                            LessonPhase.I_DO -> AppStrings.stageIDo.get(language)
                            LessonPhase.WE_DO -> AppStrings.stageWeDo.get(language)
                            LessonPhase.YOU_DO -> AppStrings.stageYouDo.get(language)
                            LessonPhase.QUIZ -> AppStrings.stageQuiz.get(language)
                            LessonPhase.REMEDIATION -> AppStrings.stageRemediation.get(language)
                        },
                        style = MaterialTheme.typography.labelLarge,
                        color = AcademyPurple
                    )
                }
                Text("$stepNum / 6", style = MaterialTheme.typography.labelLarge, color = AcademyBlue)
            }

            LinearProgressIndicator(
                progress = { stepNum / 6f },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(RoundedCornerShape(50)),
                color = AcademyTurquoise,
                trackColor = AcademyBlueContainer
            )

            when (phase) {
                LessonPhase.RECALL -> {
                    QuizPhaseCard(
                        question = lesson.recallQuestion,
                        language = language,
                        onAnsweredCorrectly = { phase = LessonPhase.GOAL },
                        onWrongAllowContinue = true,
                        continueLabel = AppStrings.nextStep.get(language),
                        onContinue = { phase = LessonPhase.GOAL }
                    )
                }

                LessonPhase.GOAL -> {
                    Card(
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        border = BorderStroke(1.5.dp, AcademyBlue.copy(alpha = 0.35f))
                    ) {
                        Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Filled.School, contentDescription = null, tint = AcademyBlue, modifier = Modifier.size(28.dp))
                                Spacer(Modifier.width(10.dp))
                                Text(AppStrings.goalPrefix.get(language), style = MaterialTheme.typography.titleMedium, color = AcademyBlue)
                            }
                            Surface(
                                shape = RoundedCornerShape(16.dp),
                                color = AcademyBlueContainer.copy(alpha = 0.55f)
                            ) {
                                Text(
                                    text = lesson.goalStatement.get(language),
                                    style = MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(16.dp)
                                )
                            }
                            Text(lesson.conceptSummary.get(language), style = MaterialTheme.typography.bodyLarge)
                            Button(
                                onClick = { phase = LessonPhase.I_DO },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("lesson_to_ido"),
                                colors = ButtonDefaults.buttonColors(containerColor = AcademyBlue)
                            ) {
                                Text(AppStrings.nextStep.get(language))
                            }
                        }
                    }
                }

                LessonPhase.I_DO -> {
                    IDoAnimatedModelingCard(
                        lesson = lesson,
                        language = language,
                        showGrid = showGrid,
                        stepDelayMs = stepDelayMs,
                        onNext = { phase = LessonPhase.WE_DO }
                    )
                }

                LessonPhase.WE_DO -> {
                    WeDoGuidedCard(
                        lesson = lesson,
                        language = language,
                        onCompleted = { phase = LessonPhase.YOU_DO }
                    )
                }

                LessonPhase.YOU_DO -> {
                    val labState by labVm.uiState.collectAsStateWithLifecycle()
                    Card(
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        border = BorderStroke(1.dp, AcademyOutline)
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(lesson.youDoChallenge.title.get(language), style = MaterialTheme.typography.titleMedium, color = AcademyBlue)
                            Text(lesson.youDoChallenge.prompt.get(language), style = MaterialTheme.typography.bodyLarge)
                            var showHint by remember { mutableStateOf(false) }
                            OutlinedButton(onClick = { showHint = !showHint }) {
                                Icon(Icons.Filled.Lightbulb, contentDescription = null)
                                Spacer(Modifier.width(6.dp))
                                Text(AppStrings.showHint.get(language))
                            }
                            if (showHint) {
                                Surface(shape = RoundedCornerShape(12.dp), color = AcademyYellowContainer) {
                                    Text(
                                        text = lesson.youDoChallenge.hint.get(language),
                                        style = MaterialTheme.typography.bodyMedium,
                                        modifier = Modifier.padding(10.dp)
                                    )
                                }
                            }
                        }
                    }

                    LabEditorView(
                        state = labState,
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
                            val outcome = labVm.verifyBehavior(lesson.youDoChallenge.rules)
                            if (outcome.passed) {
                                completedYouDo = true
                            }
                        }
                    )

                    if (completedYouDo) {
                        Button(
                            onClick = { phase = LessonPhase.QUIZ },
                            colors = ButtonDefaults.buttonColors(containerColor = SuccessGreen),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("lesson_to_quiz")
                        ) {
                            Text(AppStrings.nextStep.get(language))
                        }
                    }
                }

                LessonPhase.QUIZ -> {
                    QuizPhaseCard(
                        question = lesson.exitQuiz,
                        language = language,
                        onAnsweredCorrectly = {
                            quizPassed = true
                            scope.launch {
                                repository.recordLessonResult(
                                    lessonId = lesson.id,
                                    unitId = lesson.unitId,
                                    passedQuiz = true,
                                    usedRemediation = usedRemediation,
                                    completedYouDo = completedYouDo,
                                    scorePercent = 100
                                )
                                onBack()
                            }
                        },
                        onWrongOfferRemediation = {
                            usedRemediation = true
                            phase = LessonPhase.REMEDIATION
                        },
                        continueLabel = AppStrings.finishLesson.get(language)
                    )
                }

                LessonPhase.REMEDIATION -> {
                    RemediationPhaseCard(
                        lesson = lesson,
                        language = language,
                        onComplete = { altPassed ->
                            scope.launch {
                                repository.recordLessonResult(
                                    lessonId = lesson.id,
                                    unitId = lesson.unitId,
                                    passedQuiz = altPassed,
                                    usedRemediation = true,
                                    completedYouDo = completedYouDo,
                                    scorePercent = if (altPassed) 85 else 50
                                )
                                onBack()
                            }
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun IDoAnimatedModelingCard(
    lesson: Lesson,
    language: AppLanguage,
    showGrid: Boolean,
    stepDelayMs: Long,
    onNext: () -> Unit
) {
    val engine = remember { BlockEngine() }
    var stageState by remember(lesson.id) { mutableStateOf(StagePresets.create(lesson.iDoPreset)) }
    var activeBlockId by remember(lesson.id) { mutableStateOf<String?>(null) }
    var isPlaying by remember(lesson.id) { mutableStateOf(false) }
    val scope = rememberCoroutineScope()

    val flatBlocks = remember(lesson.iDoScripts) {
        lesson.iDoScripts.flatMap { it.blocks }
    }

    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, AcademyOutline)
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(lesson.iDoDemoTitle.get(language), style = MaterialTheme.typography.titleMedium, color = AcademyPurple)
            Text(lesson.iDoNarration.get(language), style = MaterialTheme.typography.bodyMedium)

            // Block sequence display with live highlighting
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                flatBlocks.forEach { block ->
                    val active = block.id == activeBlockId
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = if (active) Color(0xFFFFB800) else blockCategoryColor(block.type.category),
                        border = if (active) BorderStroke(2.5.dp, Color(0xFF17203A)) else null
                    ) {
                        Text(
                            text = BlockLocalization.formatBlock(block, language),
                            style = MaterialTheme.typography.labelLarge,
                            color = if (active) Color(0xFF17203A) else Color.White,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 8.dp)
                        )
                    }
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(
                    onClick = {
                        if (isPlaying) return@Button
                        scope.launch {
                            isPlaying = true
                            val initial = StagePresets.create(lesson.iDoPreset)
                            stageState = initial
                            val session = engine.createSession(initial, lesson.iDoScripts)
                            session.enqueueScriptsForTrigger(TriggerEvent.GREEN_FLAG)
                            while (session.hasPendingSteps()) {
                                val step = session.step() ?: break
                                stageState = session.state
                                activeBlockId = step.blockId
                                delay(stepDelayMs)
                            }
                            activeBlockId = null
                            isPlaying = false
                        }
                    },
                    modifier = Modifier.testTag("ido_play_demo")
                ) {
                    Icon(Icons.Filled.PlayArrow, contentDescription = null)
                    Spacer(Modifier.width(4.dp))
                    Text(AppStrings.runCode.get(language))
                }
                OutlinedButton(onClick = {
                    stageState = StagePresets.create(lesson.iDoPreset)
                    activeBlockId = null
                }) {
                    Icon(Icons.Filled.Refresh, contentDescription = null)
                    Spacer(Modifier.width(4.dp))
                    Text(AppStrings.resetStage.get(language))
                }
            }

            InteractiveStageCard(
                stage = stageState,
                showGrid = showGrid,
                showDPad = false,
                language = language,
                onSpriteTapped = {},
                onDirectionKey = {}
            )

            Button(
                onClick = onNext,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("lesson_to_wedo"),
                colors = ButtonDefaults.buttonColors(containerColor = AcademyBlue)
            ) {
                Text(AppStrings.nextStep.get(language))
            }
        }
    }
}

@Composable
private fun WeDoGuidedCard(
    lesson: Lesson,
    language: AppLanguage,
    onCompleted: () -> Unit
) {
    val activity = lesson.weDoActivity
    var hintsRevealed by remember(lesson.id) { mutableIntStateOf(0) }
    var selectedIdx by remember(lesson.id) { mutableIntStateOf(-1) }
    var currentOrder by remember(lesson.id) {
        mutableStateOf(
            if (activity.type == GuidedActivityType.ORDER_STEPS) {
                activity.items.indices.toList().reversed()
            } else {
                activity.items.indices.toList()
            }
        )
    }
    var checked by remember(lesson.id) { mutableStateOf(false) }
    var isCorrect by remember(lesson.id) { mutableStateOf(false) }

    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, AcademyOutline)
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(activity.prompt.get(language), style = MaterialTheme.typography.titleMedium)

            if (activity.type == GuidedActivityType.ORDER_STEPS) {
                currentOrder.forEachIndexed { pos, itemIdx ->
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = Color(0xFFF3F7FF),
                        border = BorderStroke(1.dp, AcademyOutline)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(activity.items[itemIdx].get(language), modifier = Modifier.weight(1f), style = MaterialTheme.typography.bodyLarge)
                            if (pos > 0) {
                                IconButton(onClick = {
                                    val copy = currentOrder.toMutableList()
                                    val tmp = copy[pos - 1]
                                    copy[pos - 1] = copy[pos]
                                    copy[pos] = tmp
                                    currentOrder = copy
                                    checked = false
                                }) { Icon(Icons.Filled.ArrowUpward, contentDescription = "Move Up") }
                            }
                            if (pos < currentOrder.lastIndex) {
                                IconButton(onClick = {
                                    val copy = currentOrder.toMutableList()
                                    val tmp = copy[pos + 1]
                                    copy[pos + 1] = copy[pos]
                                    copy[pos] = tmp
                                    currentOrder = copy
                                    checked = false
                                }) { Icon(Icons.Filled.ArrowDownward, contentDescription = "Move Down") }
                            }
                        }
                    }
                }
            } else {
                activity.items.forEachIndexed { idx, opt ->
                    val chosen = idx == selectedIdx
                    Surface(
                        onClick = {
                            selectedIdx = idx
                            checked = false
                        },
                        shape = RoundedCornerShape(14.dp),
                        color = if (chosen) AcademyBlueContainer else Color(0xFFF7F9FF),
                        border = BorderStroke(1.5.dp, if (chosen) AcademyBlue else AcademyOutline),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("wedo_option_$idx")
                    ) {
                        Text(
                            text = opt.get(language),
                            style = MaterialTheme.typography.bodyLarge,
                            modifier = Modifier.padding(14.dp)
                        )
                    }
                }
            }

            // Progressive Hints
            OutlinedButton(
                onClick = {
                    if (hintsRevealed < activity.hints.size) hintsRevealed += 1
                },
                modifier = Modifier.testTag("wedo_hint_button")
            ) {
                Icon(Icons.Filled.Lightbulb, contentDescription = null)
                Spacer(Modifier.width(6.dp))
                Text("${AppStrings.showHint.get(language)} ($hintsRevealed/${activity.hints.size})")
            }

            for (h in 0 until hintsRevealed) {
                Surface(shape = RoundedCornerShape(12.dp), color = AcademyYellowContainer) {
                    Text(activity.hints[h].get(language), style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(10.dp))
                }
            }

            if (checked) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = if (isCorrect) SuccessGreenContainer else ErrorCoralContainer
                ) {
                    Text(
                        text = if (isCorrect) {
                            lt("أحسنت! هيا إلى التطبيق المستقل.", "Bravo ! Passe à la pratique autonome.", "Great job! On to independent coding.").get(language)
                        } else {
                            lt("جرّب مرة أخرى أو افتح تلميحاً إضافياً!", "Réessaie ou ouvre un indice !", "Try again or reveal another hint!").get(language)
                        },
                        modifier = Modifier.padding(12.dp),
                        color = Color(0xFF17203A)
                    )
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                Button(
                    onClick = {
                        checked = true
                        isCorrect = if (activity.type == GuidedActivityType.ORDER_STEPS) {
                            currentOrder == activity.correctOrderIndices
                        } else {
                            selectedIdx == activity.correctOptionIndex
                        }
                    },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("wedo_check_button")
                ) {
                    Text(AppStrings.checkAnswer.get(language))
                }
                if (isCorrect) {
                    Button(
                        onClick = onCompleted,
                        colors = ButtonDefaults.buttonColors(containerColor = SuccessGreen),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("lesson_to_youdo")
                    ) {
                        Text(AppStrings.nextStep.get(language))
                    }
                }
            }
        }
    }
}

@Composable
private fun QuizPhaseCard(
    question: QuizQuestion,
    language: AppLanguage,
    onAnsweredCorrectly: () -> Unit,
    onWrongAllowContinue: Boolean = false,
    onWrongOfferRemediation: (() -> Unit)? = null,
    continueLabel: String,
    onContinue: (() -> Unit)? = null
) {
    var selected by remember(question) { mutableIntStateOf(-1) }
    var submitted by remember(question) { mutableStateOf(false) }
    val isRight = selected == question.correctIndex

    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, AcademyOutline)
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(question.prompt.get(language), style = MaterialTheme.typography.titleMedium)

            question.options.forEachIndexed { idx, opt ->
                val active = idx == selected
                Surface(
                    onClick = {
                        selected = idx
                        submitted = false
                    },
                    shape = RoundedCornerShape(14.dp),
                    color = if (active) AcademyBlueContainer else Color(0xFFF7F9FF),
                    border = BorderStroke(1.5.dp, if (active) AcademyBlue else AcademyOutline),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("quiz_option_$idx")
                ) {
                    Text(opt.get(language), style = MaterialTheme.typography.bodyLarge, modifier = Modifier.padding(14.dp))
                }
            }

            if (submitted) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = if (isRight) SuccessGreenContainer else ErrorCoralContainer
                ) {
                    Text(
                        text = question.explanation.get(language),
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(12.dp),
                        color = Color(0xFF17203A)
                    )
                }
            }

            if (!submitted) {
                Button(
                    onClick = { if (selected >= 0) submitted = true },
                    enabled = selected >= 0,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("quiz_check_button")
                ) {
                    Text(AppStrings.checkAnswer.get(language))
                }
            } else if (isRight) {
                Button(
                    onClick = { onContinue?.invoke() ?: onAnsweredCorrectly() },
                    colors = ButtonDefaults.buttonColors(containerColor = SuccessGreen),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("quiz_continue_button")
                ) {
                    Icon(Icons.Filled.CheckCircle, contentDescription = null)
                    Spacer(Modifier.width(6.dp))
                    Text(continueLabel)
                }
            } else if (onWrongAllowContinue && onContinue != null) {
                Button(onClick = onContinue, modifier = Modifier.fillMaxWidth()) {
                    Text(continueLabel)
                }
            } else if (onWrongOfferRemediation != null) {
                Button(
                    onClick = onWrongOfferRemediation,
                    colors = ButtonDefaults.buttonColors(containerColor = AcademyPurple),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("quiz_remediation_button")
                ) {
                    Text(lt("افتح نشاط الدعم والتدريب البديل", "Ouvrir l'activité de soutien", "Open Support & Alternative Quiz").get(language))
                }
            }
        }
    }
}

@Composable
private fun RemediationPhaseCard(
    lesson: Lesson,
    language: AppLanguage,
    onComplete: (Boolean) -> Unit
) {
    val rem = lesson.remediation
    var practiceSelected by remember { mutableIntStateOf(-1) }
    var practiceDone by remember { mutableStateOf(false) }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.5.dp, AcademyPurple)
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(AppStrings.stageRemediation.get(language), style = MaterialTheme.typography.titleMedium, color = AcademyPurple)
                Surface(shape = RoundedCornerShape(12.dp), color = AcademyYellowContainer) {
                    Text(rem.supportTip.get(language), style = MaterialTheme.typography.bodyLarge, modifier = Modifier.padding(12.dp))
                }
                Text(rem.practicePrompt.get(language), style = MaterialTheme.typography.titleMedium)
                rem.practiceOptions.forEachIndexed { idx, opt ->
                    Surface(
                        onClick = { practiceSelected = idx },
                        shape = RoundedCornerShape(12.dp),
                        color = if (practiceSelected == idx) AcademyBlueContainer else Color(0xFFF7F9FF),
                        border = BorderStroke(1.dp, if (practiceSelected == idx) AcademyBlue else AcademyOutline),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(opt.get(language), modifier = Modifier.padding(12.dp))
                    }
                }
                Button(
                    onClick = {
                        if (practiceSelected == rem.practiceCorrectIndex) practiceDone = true
                    },
                    enabled = practiceSelected >= 0
                ) {
                    Text(AppStrings.checkAnswer.get(language))
                }
            }
        }

        if (practiceDone) {
            QuizPhaseCard(
                question = rem.alternativeQuiz,
                language = language,
                onAnsweredCorrectly = { onComplete(true) },
                onWrongAllowContinue = true,
                continueLabel = AppStrings.finishLesson.get(language),
                onContinue = { onComplete(false) }
            )
        }
    }
}
