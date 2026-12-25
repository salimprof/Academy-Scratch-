package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class MasteryStatus {
    NOT_STARTED,
    IN_PROGRESS,
    NEEDS_SUPPORT,
    MASTERED
}

@Entity(tableName = "lesson_progress")
data class LessonProgressEntity(
    @PrimaryKey val lessonId: String,
    val unitId: String,
    val status: String, // MasteryStatus.name
    val quizScorePercent: Int,
    val attempts: Int,
    val usedRemediation: Boolean,
    val completedYouDo: Boolean,
    val updatedAt: Long
)

@Entity(tableName = "concept_mastery")
data class ConceptMasteryEntity(
    @PrimaryKey val conceptId: String,
    val unitId: String,
    val status: String, // MasteryStatus.name
    val masteryPercent: Int,
    val supportRecommended: Boolean,
    val updatedAt: Long
)

@Entity(tableName = "user_projects")
data class ProjectEntity(
    @PrimaryKey val id: String,
    val title: String,
    val description: String,
    val stagePreset: String,
    val scriptsJson: String,
    val updatedAt: Long
)

@Entity(tableName = "unlocked_badges")
data class BadgeEntity(
    @PrimaryKey val badgeId: String,
    val unlockedAt: Long
)

@Entity(tableName = "completed_challenges")
data class CompletedChallengeEntity(
    @PrimaryKey val challengeId: String,
    val completedAt: Long
)
