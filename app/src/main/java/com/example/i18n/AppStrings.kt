package com.example.i18n

object AppStrings {
    val appTitle = lt("SamPro Scratch Academy", "SamPro Scratch Academy", "SamPro Scratch Academy")
    val independentNotice = lt(
        "تطبيق تعليمي مستقل لتعليم البرمجة باللبنات للأطفال، وليس إصداراً رسمياً من Scratch.",
        "Produit éducatif indépendant de programmation par blocs, non affilié officiellement à Scratch.",
        "Independent educational block-coding academy for kids, not an official Scratch release."
    )
    val creatorCredit = lt(
        "إعداد وتصميم: Salim El Mokhtar",
        "Conçu et réalisé par : Salim El Mokhtar",
        "Designed & developed by: Salim El Mokhtar"
    )
    val offlineReadyBadge = lt(
        "يعمل 100% دون إنترنت • بدون إعلانات",
        "100% hors ligne • Sans publicité",
        "100% Offline • Ad-Free & Child-Safe"
    )
    val startJourney = lt("ابدأ رحلة التعلم", "Commencer le parcours", "Start Learning Journey")
    val openLab = lt("افتح مختبر البرمجة", "Ouvrir le laboratoire", "Open Coding Lab")
    val navJourney = lt("الرحلة", "Parcours", "Journey")
    val navLab = lt("المختبر", "Labo", "Lab")
    val navChallenges = lt("التحديات", "Défis", "Challenges")
    val navProjects = lt("مشاريعي", "Projets", "Projects")
    val navProgress = lt("تقدمي", "Progrès", "Progress")

    // Top bar & Secondary routes
    val settingsTitle = lt("الإعدادات", "Paramètres", "Settings")
    val parentSpaceTitle = lt("فضاء الولي والأستاذ", "Espace Parent / Enseignant", "Parent & Teacher Space")
    val welcomeBack = lt("مرحباً يا مبرمج المستقبل!", "Bienvenue jeune codeur !", "Welcome, Future Coder!")
    val welcomeSubtitle = lt(
        "من الصفر إلى بناء ألعابك وقصصك التفاعلية خطوة بخطوة مع الروبوت سام.",
        "De zéro jusqu'à créer tes propres jeux et histoires interactives avec le robot Sam.",
        "Go from zero to building your own interactive games and stories step by step with SamBot."
    )

    // Explicit Instruction Lesson Stages
    val stageRecall = lt("1. استرجاع قبلي", "1. Rappel", "1. Warm-up Recall")
    val stageGoal = lt("2. هدف الدرس", "2. Objectif", "2. Learning Goal")
    val stageIDo = lt("3. أنا أشرح (النمذجة)", "3. Je montre (Modélisation)", "3. I Do (Modeling)")
    val stageWeDo = lt("4. نطبّق معاً", "4. Nous pratiquons", "4. We Do (Guided)")
    val stageYouDo = lt("5. دورك المستقل", "5. À toi de jouer", "5. You Do (Independent)")
    val stageQuiz = lt("6. تحقق من الفهم", "6. Mini-Quiz", "6. Quick Check")
    val stageRemediation = lt("نشاط دعم وتثبيت", "Activité de soutien", "Support & Retry Activity")

    val goalPrefix = lt("سأتمكن من:", "Je serai capable de :", "I will be able to:")
    val nextStep = lt("التالي", "Suivant", "Next")
    val prevStep = lt("السابق", "Précédent", "Back")
    val checkAnswer = lt("تحقق من الإجابة", "Vérifier", "Check Answer")
    val showHint = lt("تلميح تدريجي", "Indice progressif", "Progressive Hint")
    val runCode = lt("تشغيل", "Exécuter", "Run")
    val stepCode = lt("خطوة", "Pas à pas", "Step")
    val stopCode = lt("إيقاف", "Arrêter", "Stop")
    val resetStage = lt("إعادة ضبط", "Réinitialiser", "Reset")
    val undoAction = lt("تراجع", "Annuler", "Undo")
    val clearAll = lt("مسح الكل", "Tout effacer", "Clear")
    val verifySolution = lt("تحقق من برنامجي", "Tester ma solution", "Verify Solution")
    val finishLesson = lt("إنهاء الدرس وتسجيل الإتقان", "Terminer et valider la maîtrise", "Complete & Record Mastery")

    // Lab Tabs & Controls
    val tabBlocks = lt("اللبنات", "Blocs", "Blocks")
    val tabProgram = lt("البرنامج", "Programme", "Program")
    val tabStage = lt("المسرح", "Scène", "Stage")
    val splitViewLabel = lt("عرض مشترك", "Vue divisée", "Split View")
    val gridToggle = lt("شبكة الإحداثيات", "Grille XY", "XY Grid")
    val activeSpriteLabel = lt("الكائن النشط:", "Lutin actif :", "Active sprite:")
    val addBlockHint = lt("انقر على أي لبنة لإضافتها إلى برنامجك", "Touchez un bloc pour l'ajouter", "Tap any block to add it to your script")
    val emptyScriptHint = lt("مساحة البرمجة فارغة! انتقل إلى تبويب اللبنات وأضف أول لبنة.", "Espace vide ! Ajoutez un bloc depuis l'onglet Blocs.", "Workspace empty! Add a block from the Blocks tab.")

    // Projects & JSON
    val mySavedProjects = lt("مشاريعي المحفوظة", "Mes projets enregistrés", "My Saved Projects")
    val starterTemplates = lt("قوالب مشاريع متدرجة", "Modèles de projets guidés", "Progressive Project Templates")
    val newBlankProject = lt("مشروع جديد", "Nouveau projet", "New Project")
    val importJson = lt("استيراد JSON", "Importer JSON", "Import JSON")
    val exportJson = lt("تصدير JSON", "Exporter JSON", "Export JSON")
    val openInLab = lt("فتح في المختبر", "Ouvrir dans le labo", "Open in Lab")
    val saveProject = lt("حفظ المشروع", "Enregistrer", "Save Project")

    // Progress & Parent Space
    val masteredLabel = lt("متقَن", "Maîtrisé", "Mastered")
    val needsSupportLabel = lt("يحتاج إلى دعم", "À renforcer", "Needs Support")
    val inProgressLabel = lt("قيد التعلّم", "En cours", "In Progress")
    val notStartedLabel = lt("لم يبدأ", "Non commencé", "Not Started")
    val badgesTitle = lt("شارات الإنجاز", "Badges de réussite", "Achievement Badges")
    val parentGateTitle = lt("بوابة الكبار", "Accès Adulte", "Adult Verification")
    val parentGateSubtitle = lt(
        "أجب عن السؤال البسيط لفتح تقرير الولي والأستاذ:",
        "Répondez à cette question simple pour ouvrir le rapport :",
        "Solve this quick check to open the Parent & Teacher Report:"
    )

    // Settings
    val languageSection = lt("لغة الواجهة والبرمجة", "Langue de l'interface", "Interface & Block Language")
    val soundEffectsLabel = lt("المؤثرات الصوتية في المسرح", "Effets sonores de la scène", "Stage Sound Effects")
    val defaultGridLabel = lt("إظهار شبكة الإحداثيات تلقائياً", "Afficher la grille XY par défaut", "Show XY Grid by Default")
    val executionSpeedLabel = lt("سرعة تنفيذ الخطوات", "Vitesse d'exécution", "Step Execution Speed")
    val privacyPromise = lt(
        "الخصوصية والأمان: لا يتم جمع أي بيانات شخصية، ولا توجد إعلانات أو روابط خارجية.",
        "Confidentialité : aucune donnée personnelle collectée, sans pub ni liens externes.",
        "Privacy & Safety: Zero personal data collected, no ads, and no external links."
    )
}
