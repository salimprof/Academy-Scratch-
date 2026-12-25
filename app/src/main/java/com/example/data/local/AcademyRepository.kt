package com.example.data.local

import com.example.domain.curriculum.CurriculumRepository
import com.example.domain.engine.ProjectJsonSerializer
import com.example.domain.engine.SpriteScript
import com.example.domain.engine.StagePreset
import com.example.i18n.AppLanguage
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import java.util.UUID

class AcademyRepository(
    private val dao: AcademyDao,
    private val settingsStore: SettingsDataStore
) {
    val settings: Flow<UserSettings> = settingsStore.settingsFlow
    val lessonProgress: Flow<List<LessonProgressEntity>> = dao.observeLessonProgress()
    val conceptMastery: Flow<List<ConceptMasteryEntity>> = dao.observeConceptMastery()
    val userProjects: Flow<List<ProjectEntity>> = dao.observeProjects()
    val unlockedBadges: Flow<List<BadgeEntity>> = dao.observeBadges()
    val completedChallenges: Flow<List<CompletedChallengeEntity>> = dao.observeCompletedChallenges()

    suspend fun setLanguage(language: AppLanguage) = settingsStore.setLanguage(language)
    suspend fun setSoundEnabled(enabled: Boolean) = settingsStore.setSoundEnabled(enabled)
    suspend fun setShowGrid(show: Boolean) = settingsStore.setShowGrid(show)
    suspend fun setStepDelayMs(delayMs: Long) = settingsStore.setStepDelayMs(delayMs)
    suspend fun setTeacherUnlockAll(unlock: Boolean) = settingsStore.setTeacherUnlockAll(unlock)
    suspend fun markWelcomeSeen() = settingsStore.setHasSeenWelcome(true)

    suspend fun recordLessonResult(
        lessonId: String,
        unitId: String,
        passedQuiz: Boolean,
        usedRemediation: Boolean,
        completedYouDo: Boolean,
        scorePercent: Int
    ) {
        val now = System.currentTimeMillis()
        val prev = dao.getLessonProgress(lessonId)
        val attempts = (prev?.attempts ?: 0) + 1
        val status = when {
            passedQuiz && completedYouDo -> MasteryStatus.MASTERED
            usedRemediation && !passedQuiz -> MasteryStatus.NEEDS_SUPPORT
            else -> MasteryStatus.IN_PROGRESS
        }
        dao.upsertLessonProgress(
            LessonProgressEntity(
                lessonId = lessonId,
                unitId = unitId,
                status = status.name,
                quizScorePercent = maxOf(prev?.quizScorePercent ?: 0, scorePercent),
                attempts = attempts,
                usedRemediation = (prev?.usedRemediation == true) || usedRemediation,
                completedYouDo = (prev?.completedYouDo == true) || completedYouDo,
                updatedAt = now
            )
        )

        // Recompute concept mastery for the unit
        val unit = CurriculumRepository.findUnit(unitId) ?: return
        val allProgress = dao.observeLessonProgress().first().associateBy { it.lessonId }
        val unitLessons = unit.lessons
        val masteredCount = unitLessons.count { allProgress[it.id]?.status == MasteryStatus.MASTERED.name }
        val needsSupport = unitLessons.any {
            val p = allProgress[it.id]
            p?.status == MasteryStatus.NEEDS_SUPPORT.name || (p?.usedRemediation == true && p.status != MasteryStatus.MASTERED.name)
        }
        val conceptStatus = when {
            masteredCount == unitLessons.size -> MasteryStatus.MASTERED
            needsSupport -> MasteryStatus.NEEDS_SUPPORT
            masteredCount > 0 || unitLessons.any { allProgress.containsKey(it.id) } -> MasteryStatus.IN_PROGRESS
            else -> MasteryStatus.NOT_STARTED
        }
        val masteryPct = (masteredCount * 100) / unitLessons.size.coerceAtLeast(1)
        dao.upsertConceptMastery(
            ConceptMasteryEntity(
                conceptId = unit.conceptId,
                unitId = unit.id,
                status = conceptStatus.name,
                masteryPercent = masteryPct,
                supportRecommended = needsSupport,
                updatedAt = now
            )
        )

        evaluateBadges(now)
    }

    suspend fun markChallengeCompleted(challengeId: String) {
        dao.insertCompletedChallenge(
            CompletedChallengeEntity(challengeId = challengeId, completedAt = System.currentTimeMillis())
        )
    }

    suspend fun saveUserProject(
        id: String?,
        title: String,
        description: String,
        stagePreset: StagePreset,
        scripts: List<SpriteScript>
    ): String {
        val finalId = id ?: UUID.randomUUID().toString()
        val now = System.currentTimeMillis()
        dao.upsertProject(
            ProjectEntity(
                id = finalId,
                title = title.ifBlank { "My Project" },
                description = description,
                stagePreset = stagePreset.name,
                scriptsJson = ProjectJsonSerializer.scriptsToJsonString(scripts),
                updatedAt = now
            )
        )
        dao.insertBadge(BadgeEntity("badge_creator", now))
        return finalId
    }

    suspend fun getUserProject(id: String): ProjectEntity? = dao.getProjectById(id)

    suspend fun deleteUserProject(id: String) = dao.deleteProjectById(id)

    suspend fun resetAllLearningProgress() {
        dao.clearLessonProgress()
        dao.clearConceptMastery()
        dao.clearBadges()
        dao.clearChallenges()
    }

    private suspend fun evaluateBadges(now: Long) {
        val progress = dao.observeLessonProgress().first()
        val concepts = dao.observeConceptMastery().first().associateBy { it.unitId }
        if (progress.any { it.status == MasteryStatus.MASTERED.name }) {
            dao.insertBadge(BadgeEntity("badge_first_lesson", now))
        }
        if (concepts["unit_04"]?.status == MasteryStatus.MASTERED.name) {
            dao.insertBadge(BadgeEntity("badge_navigator", now))
        }
        if (concepts["unit_07"]?.status == MasteryStatus.MASTERED.name) {
            dao.insertBadge(BadgeEntity("badge_loop_master", now))
        }
        if (concepts["unit_09"]?.status == MasteryStatus.MASTERED.name) {
            dao.insertBadge(BadgeEntity("badge_logic_builder", now))
        }
        if (CurriculumRepository.units.all { concepts[it.id]?.status == MasteryStatus.MASTERED.name }) {
            dao.insertBadge(BadgeEntity("badge_graduate", now))
        }
    }
}
