package com.example.domain.curriculum

import com.example.i18n.lt

object CurriculumRepository {
    val units: List<LearningUnit> =
        CurriculumUnits1To4.units +
            CurriculumUnits5To8.units +
            CurriculumUnits9To12.units

    val allLessons: List<Lesson> = units.flatMap { it.lessons }

    val challenges: List<StandaloneChallenge> = ChallengesData.challenges

    val projectTemplates: List<ProjectTemplate> = ProjectTemplates.templates

    val badges: List<BadgeDef> = listOf(
        BadgeDef(
            id = "badge_first_lesson",
            title = lt("الخطوة الأولى", "Premier pas", "First Step"),
            description = lt("أكملت أول درس بنجاح!", "Tu as terminé ta première leçon !", "Completed your first lesson!"),
            iconName = "flag"
        ),
        BadgeDef(
            id = "badge_navigator",
            title = lt("مستكشف الإحداثيات", "Explorateur XY", "Coordinate Explorer"),
            description = lt("أتقنت الحركة والزوايا والإحداثيات.", "Maîtrise du mouvement et des coordonnées.", "Mastered motion, turns, and XY coordinates."),
            iconName = "explore"
        ),
        BadgeDef(
            id = "badge_loop_master",
            title = lt("ساحر التكرار", "As des boucles", "Loop Wizard"),
            description = lt("استخدمت الحلقات لاختصار الكود بذكاء.", "Tu utilises les boucles avec brio.", "Used loops to simplify code smartly."),
            iconName = "repeat"
        ),
        BadgeDef(
            id = "badge_logic_builder",
            title = lt("مهندس المنطق", "Architecte logique", "Logic Architect"),
            description = lt("أتقنت الشروط إذا / إذا وإلا والاستشعار.", "Conditions Si/Sinon et capteurs maîtrisés.", "Mastered Sensing and If/If-Else logic."),
            iconName = "bolt"
        ),
        BadgeDef(
            id = "badge_creator",
            title = lt("صانع المشاريع", "Créateur de projets", "Project Creator"),
            description = lt("حفظت مشروعك الأول في مختبر البرمجة.", "Premier projet enregistré dans le studio.", "Saved your own project in the Coding Lab."),
            iconName = "rocket"
        ),
        BadgeDef(
            id = "badge_graduate",
            title = lt("خريج أكاديمية SamPro", "Diplômé SamPro", "SamPro Graduate"),
            description = lt("أتممت جميع الوحدات الـ 12 من الصفر للإبداع!", "Les 12 unités accomplies de zéro à la création !", "Completed all 12 units from zero to creative mastery!"),
            iconName = "trophy"
        )
    )

    fun findUnit(unitId: String): LearningUnit? = units.firstOrNull { it.id == unitId }
    fun findLesson(lessonId: String): Lesson? = allLessons.firstOrNull { it.id == lessonId }
    fun findChallenge(challengeId: String): StandaloneChallenge? = challenges.firstOrNull { it.id == challengeId }
    fun findTemplate(templateId: String): ProjectTemplate? = projectTemplates.firstOrNull { it.id == templateId }
}
