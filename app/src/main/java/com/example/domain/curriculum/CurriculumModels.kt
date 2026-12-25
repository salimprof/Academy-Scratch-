package com.example.domain.curriculum

import com.example.domain.engine.BehaviorRule
import com.example.domain.engine.BlockType
import com.example.domain.engine.SpriteScript
import com.example.domain.engine.StagePreset
import com.example.i18n.LocalizedText

data class QuizQuestion(
    val prompt: LocalizedText,
    val codePreview: List<String> = emptyList(),
    val options: List<LocalizedText>,
    val correctIndex: Int,
    val explanation: LocalizedText
)

enum class GuidedActivityType {
    ORDER_STEPS,
    PREDICT_OUTPUT,
    COMPLETE_MISSING,
    FIND_BUG
}

data class GuidedActivity(
    val type: GuidedActivityType,
    val prompt: LocalizedText,
    val items: List<LocalizedText>,
    val correctOrderIndices: List<Int> = emptyList(), // For ORDER_STEPS
    val correctOptionIndex: Int = 0, // For PREDICT_OUTPUT / COMPLETE_MISSING / FIND_BUG
    val hints: List<LocalizedText>
)

data class LabChallengeSpec(
    val id: String,
    val title: LocalizedText,
    val prompt: LocalizedText,
    val stagePreset: StagePreset,
    val starterScripts: List<SpriteScript>,
    val allowedBlocks: List<BlockType>,
    val rules: List<BehaviorRule>,
    val hint: LocalizedText
)

data class RemediationPackage(
    val supportTip: LocalizedText,
    val practicePrompt: LocalizedText,
    val practiceOptions: List<LocalizedText>,
    val practiceCorrectIndex: Int,
    val alternativeQuiz: QuizQuestion
)

data class Lesson(
    val id: String,
    val unitId: String,
    val orderInUnit: Int,
    val durationMinutes: Int,
    val title: LocalizedText,
    val recallQuestion: QuizQuestion,
    val goalStatement: LocalizedText,
    val conceptSummary: LocalizedText,
    val iDoDemoTitle: LocalizedText,
    val iDoPreset: StagePreset,
    val iDoScripts: List<SpriteScript>,
    val iDoNarration: LocalizedText,
    val weDoActivity: GuidedActivity,
    val youDoChallenge: LabChallengeSpec,
    val exitQuiz: QuizQuestion,
    val remediation: RemediationPackage
)

data class LearningUnit(
    val id: String,
    val number: Int,
    val title: LocalizedText,
    val subtitle: LocalizedText,
    val conceptId: String,
    val conceptName: LocalizedText,
    val lessons: List<Lesson>
)

enum class ChallengeMode {
    PREDICT,
    DEBUG,
    COMPLETE_CODE,
    CREATIVE_MAZE
}

data class StandaloneChallenge(
    val id: String,
    val mode: ChallengeMode,
    val difficulty: Int, // 1..3
    val unitNumber: Int,
    val title: LocalizedText,
    val description: LocalizedText,
    val labSpec: LabChallengeSpec
)

data class ProjectTemplate(
    val id: String,
    val difficulty: Int,
    val title: LocalizedText,
    val description: LocalizedText,
    val stagePreset: StagePreset,
    val scripts: List<SpriteScript>,
    val conceptsCovered: List<LocalizedText>
)

data class BadgeDef(
    val id: String,
    val title: LocalizedText,
    val description: LocalizedText,
    val iconName: String
)
