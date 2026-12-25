package com.example.domain.curriculum

import com.example.domain.engine.BehaviorRule
import com.example.domain.engine.BlockType
import com.example.domain.engine.StagePreset
import com.example.i18n.lt

object CurriculumUnits1To4 {
    val units: List<LearningUnit> = listOf(
        unit1(),
        unit2(),
        unit3(),
        unit4()
    )

    private fun unit1() = LearningUnit(
        id = "unit_01",
        number = 1,
        title = lt(
            "الفكر الحاسوبي: تفكيك المشكلة والترتيب",
            "Pensée informatique : décomposer et ordonner",
            "Computational Thinking: Decomposition & Order"
        ),
        subtitle = lt(
            "كيف نفكّر مثل المبرمجين قبل لمس أي لبنة؟",
            "Comment penser comme un programmeur avant de coder ?",
            "Think like a programmer before snapping blocks!"
        ),
        conceptId = "decomposition",
        conceptName = lt(
            "تفكيك المشكلة وترتيب الخوارزمية",
            "Décomposition et ordre algorithmique",
            "Problem Decomposition & Algorithm Order"
        ),
        lessons = listOf(
            // U01 L1
            Lesson(
                id = "u01_l1",
                unitId = "unit_01",
                orderInUnit = 1,
                durationMinutes = 10,
                title = lt("ما هي الخوارزمية؟", "Qu'est-ce qu'un algorithme ?", "What is an Algorithm?"),
                recallQuestion = QuizQuestion(
                    prompt = lt(
                        "عندما تحضّر شطيرة في المطبخ، ما الذي تفعله أولاً قبل الأكل؟",
                        "Quand tu prépares un sandwich, que fais-tu en premier ?",
                        "When making a sandwich, what must happen before you eat it?"
                    ),
                    options = listOf(
                        lt("أتبع خطوات مرتبة من البداية للنهاية", "Suivre des étapes dans l'ordre", "Follow steps in order from start to end"),
                        lt("أفعل الخطوات بشكل عشوائي تماماً", "Faire les étapes au hasard", "Do steps in completely random order"),
                        lt("أغسل الصحون قبل فتح الخبز", "Laver la vaisselle avant d'ouvrir le pain", "Wash dishes before opening bread")
                    ),
                    correctIndex = 0,
                    explanation = lt(
                        "الخطوات المرتبة بوضوح تسمى في البرمجة خوارزمية!",
                        "Des étapes claires et ordonnées s'appellent un algorithme !",
                        "Clear, ordered steps are called an algorithm in coding!"
                    )
                ),
                goalStatement = lt(
                    "سأتمكن من ترتيب خطوات واضحة لحل مهمة يومية أو برمجية.",
                    "Je serai capable d'ordonner des étapes précises pour résoudre une tâche.",
                    "I will be able to put clear steps in the right order to solve a task."
                ),
                conceptSummary = lt(
                    "الحاسوب ينفّذ التعليمات بالترتيب الدقيق الذي نعطيه إياه، خطوة بعد خطوة دون تخمين.",
                    "L'ordinateur exécute les instructions dans l'ordre exact, une étape après l'autre.",
                    "Computers follow instructions in the exact order we give them, one step at a time."
                ),
                iDoDemoTitle = lt(
                    "شاهد كيف يعبر سامبوت الممر بالترتيب الصحيح",
                    "Regarde SamBot traverser le couloir dans l'ordre",
                    "Watch SamBot cross the corridor step by step"
                ),
                iDoPreset = StagePreset.MAZE_BASIC,
                iDoScripts = listOf(
                    scriptOf("sam_bot", blk(BlockType.ON_GREEN_FLAG), blk(BlockType.MOVE_STEPS, 40), blk(BlockType.MOVE_STEPS, 40), blk(BlockType.MOVE_STEPS, 40))
                ),
                iDoNarration = lt(
                    "انظر! ثلاث خطوات مرتبة للأمام أوصلت سامبوت إلى البوابة وجمعت النجمتين.",
                    "Regarde ! Trois pas ordonnés mènent SamBot au portail.",
                    "Look! Three ordered forward steps guide SamBot straight to the portal."
                ),
                weDoActivity = GuidedActivity(
                    type = GuidedActivityType.ORDER_STEPS,
                    prompt = lt(
                        "رتّب خطوات الروبوت للوصول إلى النجمة ثم التوقف:",
                        "Ordonne les étapes du robot pour atteindre l'étoile :",
                        "Put the robot's steps in order to reach the star:"
                    ),
                    items = listOf(
                        lt("1) انقر العلم الأخضر للبدء", "1) Cliquer sur le drapeau vert", "1) Click Green Flag to start"),
                        lt("2) تحرّك للأمام نحو النجمة", "2) Avancer vers l'étoile", "2) Move forward toward the star"),
                        lt("3) احتفل عند الوصول", "3) Célébrer à l'arrivée", "3) Celebrate at the goal")
                    ),
                    correctOrderIndices = listOf(0, 1, 2),
                    hints = listOf(
                        lt("تلميح ١: بماذا نبدأ أي برنامج؟", "Indice 1 : Par quoi commence un programme ?", "Hint 1: What starts a program?"),
                        lt("تلميح ٢: الحركة تأتي بعد البدء وقبل الاحتفال.", "Indice 2 : Le mouvement vient après le départ.", "Hint 2: Moving happens after start and before celebrating."),
                        lt("تلميح ٣: الترتيب هو: العلم الأخضر ← تحرّك ← احتفل.", "Indice 3 : Drapeau vert → Avancer → Célébrer.", "Hint 3: Order is Green Flag → Move → Celebrate.")
                    )
                ),
                youDoChallenge = LabChallengeSpec(
                    id = "u01_l1_lab",
                    title = lt("عبور الممر المستقيم", "Traverser le couloir", "Cross the Straight Corridor"),
                    prompt = lt(
                        "أوصل سامبوت من موقعه (-60) إلى بوابة الهدف (+60) باستخدام لبنات الحركة.",
                        "Amène SamBot de (-60) au portail (+60) avec les blocs de mouvement.",
                        "Guide SamBot from (-60) to the goal portal (+60) using motion blocks."
                    ),
                    stagePreset = StagePreset.MAZE_BASIC,
                    starterScripts = listOf(scriptOf("sam_bot", blk(BlockType.ON_GREEN_FLAG))),
                    allowedBlocks = listOf(BlockType.ON_GREEN_FLAG, BlockType.MOVE_STEPS, BlockType.SAY),
                    rules = listOf(BehaviorRule.ReachedGoal, BehaviorRule.NoWallHits),
                    hint = lt(
                        "أضف لبنات «تحرّك» بمجموع 120 خطوة (مثلاً 60 ثم 60، أو 40 ثلاث مرات).",
                        "Ajoute des blocs « Avancer » pour un total de 120 pas.",
                        "Add 'Move' blocks totaling 120 steps (e.g., 60 + 60 or 40 × 3)."
                    )
                ),
                exitQuiz = QuizQuestion(
                    prompt = lt("ما الشرط الأساسي لنجاح أي خوارزمية؟", "Quelle est la clé d'un bon algorithme ?", "What makes an algorithm work properly?"),
                    options = listOf(
                        lt("أن تكون الخطوات واضحة ومرتبة", "Des étapes claires et bien ordonnées", "Clear and properly ordered steps"),
                        lt("أن تحتوي على أكبر عدد ممكن من الألوان", "Avoir le plus de couleurs possible", "Having as many colors as possible"),
                        lt("تغيير الترتيب في كل مرة عشوائياً", "Changer l'ordre au hasard", "Changing order randomly")
                    ),
                    correctIndex = 0,
                    explanation = lt("الوضوح والترتيب هما أساس الخوارزمية الصحيحة.", "Clarté et ordre sont la base de l'algorithme.", "Clarity and order form every working algorithm.")
                ),
                remediation = RemediationPackage(
                    supportTip = lt(
                        "تذكّر: لو ارتديت الحذاء قبل الجورب ستفشل المهمة! الترتيب يغيّر النتيجة.",
                        "Rappel : mettre ses chaussures avant ses chaussettes ne marche pas !",
                        "Remember: putting on shoes before socks fails! Order changes the result."
                    ),
                    practicePrompt = lt("أي ترتيب يوصل الروبوت لباب الغرفة؟", "Quel ordre mène à la porte ?", "Which order gets the robot through a door?"),
                    practiceOptions = listOf(
                        lt("امشِ للباب ← افتح الباب ← اعبر", "Marcher → Ouvrir → Traverser", "Walk to door → Open door → Walk through"),
                        lt("اعبر ← امشِ للباب ← افتح الباب", "Traverser → Marcher → Ouvrir", "Walk through → Walk to door → Open door")
                    ),
                    practiceCorrectIndex = 0,
                    alternativeQuiz = QuizQuestion(
                        prompt = lt("إذا قلبت ترتيب خطوتين متعاقبتين في برنامج، فماذا يحدث غالباً؟", "Si on inverse deux étapes, que se passe-t-il ?", "If you swap two ordered steps, what usually happens?"),
                        options = listOf(
                            lt("قد تتغير النتيجة أو يفشل التنفيذ", "Le résultat peut changer ou échouer", "The outcome may change or fail"),
                            lt("لا يتغير أي شيء أبداً", "Rien ne change jamais", "Nothing ever changes")
                        ),
                        correctIndex = 0,
                        explanation = lt("الترتيب مهم جداً لأن الحاسوب ينفذ من الأعلى للأسفل.", "L'ordre est crucial car l'exécution va de haut en bas.", "Order matters because computers run top to bottom.")
                    )
                )
            ),
            // U01 L2
            Lesson(
                id = "u01_l2",
                unitId = "unit_01",
                orderInUnit = 2,
                durationMinutes = 12,
                title = lt("تفكيك المشكلة الكبيرة", "Décomposer un grand problème", "Decomposing Big Problems"),
                recallQuestion = QuizQuestion(
                    prompt = lt("ما هي الخوارزمية التي تعلمناها في الدرس السابق؟", "Qu'est-ce qu'un algorithme ?", "What is an algorithm from last lesson?"),
                    options = listOf(
                        lt("مجموعة خطوات مرتبة لحل مشكلة", "Une suite d'étapes ordonnées", "An ordered sequence of steps"),
                        lt("اسم شاشة الحاسوب", "Le nom de l'écran", "The name of a computer screen")
                    ),
                    correctIndex = 0,
                    explanation = lt("ممتاز! الخوارزمية هي خطوات مرتبة.", "Exact ! Une suite d'étapes ordonnées.", "Great! An algorithm is ordered steps.")
                ),
                goalStatement = lt(
                    "سأتمكن من تقسيم مسار طويل إلى أجزاء صغيرة سهلة الحل.",
                    "Je serai capable de diviser un long trajet en petites parties simples.",
                    "I will be able to break a big path into smaller easy parts."
                ),
                conceptSummary = lt(
                    "التفكيك (Decomposition) يعني تقسيم مشكلة كبيرة إلى أجزاء صغيرة: الجزء الأول ← الجزء الثاني ← الهدف.",
                    "Décomposer signifie diviser un grand défi en petites étapes faciles.",
                    "Decomposition means splitting a big problem into smaller manageable chunks."
                ),
                iDoDemoTitle = lt("تفكيك مسار على شكل حرف L", "Décomposer un chemin en L", "Decomposing an L-Shaped Path"),
                iDoPreset = StagePreset.MAZE_TURNS,
                iDoScripts = listOf(
                    scriptOf(
                        "sam_bot",
                        blk(BlockType.ON_GREEN_FLAG),
                        blk(BlockType.MOVE_STEPS, 80),
                        blk(BlockType.TURN_LEFT, 90),
                        blk(BlockType.MOVE_STEPS, 110)
                    )
                ),
                iDoNarration = lt(
                    "بدل التفكير في المتاهة كلها مرة واحدة، قسّمناها إلى: ١) امشِ يميناً 80، ٢) استدر للأعلى، ٣) امشِ 110.",
                    "On divise en 3 petits morceaux : avancer 80, tourner vers le haut, avancer 110.",
                    "We split the maze into 3 parts: move right 80, turn up, move 110."
                ),
                weDoActivity = GuidedActivity(
                    type = GuidedActivityType.COMPLETE_MISSING,
                    prompt = lt(
                        "لتحريك الروبوت يميناً ثم صعوداً للأعلى، ما الجزء الناقص في الوسط؟",
                        "Pour aller à droite puis monter, quel bloc manque au milieu ?",
                        "To go right and then up, which middle block is missing?"
                    ),
                    items = listOf(
                        lt("استدر يساراً 90° (ليواجه الأعلى)", "Tourner à gauche 90° (vers le haut)", "Turn left 90° (face Up)"),
                        lt("قل مرحباً فقط", "Dire bonjour seulement", "Just say Hello"),
                        lt("أعد ضبط المؤقت", "Réinitialiser le chrono", "Reset timer")
                    ),
                    correctOptionIndex = 0,
                    hints = listOf(
                        lt("تلميح ١: الروبوت ينظر لليمين (90°) والهدف فوقه.", "Indice 1 : Le robot regarde à droite et l'objectif est en haut.", "Hint 1: Robot faces right, goal is up."),
                        lt("تلميح ٢: من اليمين إلى الأعلى نحتاج استدارة عكس عقارب الساعة.", "Indice 2 : De droite vers le haut, on tourne à gauche.", "Hint 2: From right to up, turn left 90°."),
                        lt("تلميح ٣: اختر «استدر يساراً 90°».", "Indice 3 : Choisis « Tourner à gauche 90° ».", "Hint 3: Pick 'Turn left 90°'.")
                    )
                ),
                youDoChallenge = LabChallengeSpec(
                    id = "u01_l2_lab",
                    title = lt("متاهة الزاوية القائمة", "Le labyrinthe en angle droit", "Right-Angle Maze"),
                    prompt = lt(
                        "قسّم المسار إلى جزأين: تحرك يميناً حتى العمود x=20، ثم استدر للأعلى وتقدم للبوابة.",
                        "Divise le chemin : avance jusqu'à x=20, tourne vers le haut et avance au portail.",
                        "Split the path: move right to x=20, turn up, and move to the goal!"
                    ),
                    stagePreset = StagePreset.MAZE_TURNS,
                    starterScripts = listOf(scriptOf("sam_bot", blk(BlockType.ON_GREEN_FLAG))),
                    allowedBlocks = listOf(BlockType.ON_GREEN_FLAG, BlockType.MOVE_STEPS, BlockType.TURN_LEFT, BlockType.TURN_RIGHT),
                    rules = listOf(BehaviorRule.ReachedGoal, BehaviorRule.NoWallHits),
                    hint = lt(
                        "المسافة من -60 إلى +20 هي 80 خطوة، ثم استدر يساراً 90° وتحرّك 110 خطوة.",
                        "De -60 à +20 il y a 80 pas, puis tourne à gauche 90° et avance de 110 pas.",
                        "From -60 to +20 is 80 steps, then turn left 90° and move 110 steps."
                    )
                ),
                exitQuiz = QuizQuestion(
                    prompt = lt("لماذا نقسّم المشكلة البرمجية الكبيرة إلى أجزاء صغيرة؟", "Pourquoi décomposer un grand problème ?", "Why do coders decompose big problems?"),
                    options = listOf(
                        lt("ليصبح فهمها وحلها واختبارها أسهل", "Pour la comprendre et la résoudre plus facilement", "To make it easier to understand, solve, and test"),
                        lt("لنجعل البرنامج أبطأ", "Pour ralentir le programme", "To make the program slower")
                    ),
                    correctIndex = 0,
                    explanation = lt("التفكيك يجعل أي مشروع ضخم سهلاً!", "La décomposition rend chaque projet accessible !", "Decomposition makes complex projects manageable!")
                ),
                remediation = RemediationPackage(
                    supportTip = lt(
                        "فكّر في بناء بيت من المكعبات: تبني الجدار الأول، ثم الثاني، ثم السقف.",
                        "Pense aux briques : un mur, puis le suivant, puis le toit.",
                        "Think of building with bricks: wall one, wall two, then the roof."
                    ),
                    practicePrompt = lt("كيف تفكك مهمة رسم مربع؟", "Comment décomposer le dessin d'un carré ?", "How do you decompose drawing a square?"),
                    practiceOptions = listOf(
                        lt("رسم ضلع ثم زاوية 90°، 4 مرات", "Tracer un côté puis tourner 90°, 4 fois", "Draw a side then turn 90°, 4 times"),
                        lt("القفز خارج الشاشة", "Sauter hors écran", "Jump off screen")
                    ),
                    practiceCorrectIndex = 0,
                    alternativeQuiz = QuizQuestion(
                        prompt = lt("أول خطوة لتفكيك متاهة صعبة هي:", "La première étape pour décomposer un labyrinthe est :", "First step to decompose a tricky maze is:"),
                        options = listOf(
                            lt("تقسيم المسار إلى مقاطع مستقيمة ومنعطفات", "Couper le trajet en segments droits et virages", "Split path into straight segments and turns"),
                            lt("حذف جميع اللبنات", "Supprimer tous les blocs", "Delete all blocks")
                        ),
                        correctIndex = 0,
                        explanation = lt("ممتاز! تقسيم المسار يسهل حله فوراً.", "Super ! Découper le trajet simplifie tout.", "Nice! Splitting segments simplifies the maze.")
                    )
                )
            ),
            // U01 L3
            Lesson(
                id = "u01_l3",
                unitId = "unit_01",
                orderInUnit = 3,
                durationMinutes = 12,
                title = lt("التنبؤ بنتيجة الخوارزمية", "Prédire le résultat", "Predicting Algorithm Output"),
                recallQuestion = QuizQuestion(
                    prompt = lt("ما فائدة تفكيك المشكلة إلى أجزاء؟", "À quoi sert la décomposition ?", "What does decomposition help with?"),
                    options = listOf(
                        lt("تسهيل الحل وتقليل الأخطاء", "Simplifier la solution et éviter les erreurs", "Making solutions simpler with fewer bugs"),
                        lt("إخفاء الكود", "Cacher le code", "Hiding the code")
                    ),
                    correctIndex = 0,
                    explanation = lt("صحيح! التفكيك يقلل الأخطاء.", "Exact ! Moins d'erreurs.", "Correct! Less errors.")
                ),
                goalStatement = lt(
                    "سأتمكن من قراءة برنامج قصير وتوقع نتيجته قبل الضغط على تشغيل.",
                    "Je serai capable de lire un court programme et prédire son résultat.",
                    "I will be able to trace a short script and predict its output before running."
                ),
                conceptSummary = lt(
                    "المبرمج الماهر يتتبع الكود بعقله خطوة بخطوة ليتأكد من النتيجة قبل التشغيل.",
                    "Un bon codeur suit les blocs mentalement avant de lancer.",
                    "Great coders trace code mentally step by step before hitting Run."
                ),
                iDoDemoTitle = lt("تتبع المسافة الإجمالية", "Calculer la distance totale", "Tracing Total Distance"),
                iDoPreset = StagePreset.MAZE_BASIC,
                iDoScripts = listOf(
                    scriptOf("sam_bot", blk(BlockType.ON_GREEN_FLAG), blk(BlockType.MOVE_STEPS, 40), blk(BlockType.MOVE_STEPS, 40))
                ),
                iDoNarration = lt(
                    "إذا بدأ الروبوت عند -60 وتحرّك 40 ثم 40، فسيصل إلى -60 + 80 = +20!",
                    "En partant de -60, +40 puis +40 donne +20 !",
                    "Starting at -60, +40 then +40 lands at +20!"
                ),
                weDoActivity = GuidedActivity(
                    type = GuidedActivityType.PREDICT_OUTPUT,
                    prompt = lt(
                        "بدأ سامبوت عند x = 0 متجهاً لليمين. نفّذ: تحرك (30)، تحرك (20)، استدر يميناً (90°). أين سيصل؟",
                        "SamBot part de x = 0 vers la droite : Avancer(30), Avancer(20), Tourner droite(90°). Où arrive-t-il ?",
                        "SamBot starts at x = 0 facing right: Move(30), Move(20), Turn Right(90°). Where does it land?"
                    ),
                    items = listOf(
                        lt("عند x = 50 متجهاً للأسفل", "À x = 50 orienté vers le bas", "At x = 50 facing Down"),
                        lt("عند x = 10 متجهاً للأعلى", "À x = 10 orienté vers le haut", "At x = 10 facing Up"),
                        lt("يبقى عند x = 0", "Reste à x = 0", "Stays at x = 0")
                    ),
                    correctOptionIndex = 0,
                    hints = listOf(
                        lt("تلميح ١: اجمع الخطوتين 30 + 20.", "Indice 1 : Additionne 30 + 20.", "Hint 1: Add 30 + 20."),
                        lt("تلميح ٢: من الاتجاه لليمين، الدوران 90° يميناً يشير للأسفل.", "Indice 2 : Depuis la droite, tourner à droite 90° pointe vers le bas.", "Hint 2: From Right, turning right 90° faces Down."),
                        lt("تلميح ٣: الجواب الأول هو الصحيح: x = 50 وللأسفل.", "Indice 3 : Réponse 1 : x = 50 vers le bas.", "Hint 3: First option: x = 50 facing Down.")
                    )
                ),
                youDoChallenge = LabChallengeSpec(
                    id = "u01_l3_lab",
                    title = lt("اجمع النجمتين وتوقف عند البوابة", "Collecter 2 étoiles et s'arrêter", "Collect 2 Stars & Reach Goal"),
                    prompt = lt(
                        "اكتب برنامجاً يجعل سامبوت يتحرك من (-60) ليجمع النجمتين ويصل بدقة عند (+60) مع قول كلمة نجاح.",
                        "Écris un script pour collecter les 2 étoiles, atteindre (+60) et dire un mot.",
                        "Make SamBot move from (-60), grab both stars, stop at (+60), and say a message."
                    ),
                    stagePreset = StagePreset.MAZE_BASIC,
                    starterScripts = listOf(scriptOf("sam_bot", blk(BlockType.ON_GREEN_FLAG))),
                    allowedBlocks = listOf(BlockType.ON_GREEN_FLAG, BlockType.MOVE_STEPS, BlockType.SAY),
                    rules = listOf(
                        BehaviorRule.ReachedGoal,
                        BehaviorRule.MinStarsCollected(2),
                        BehaviorRule.SpriteSpoke("sam_bot", 1)
                    ),
                    hint = lt(
                        "حرّك الروبوت 120 خطوة إجمالاً ثم أضف لبنة «قل».",
                        "Avance de 120 pas au total puis ajoute un bloc « Dire ».",
                        "Move 120 steps total and finish with a 'Say' block."
                    )
                ),
                exitQuiz = QuizQuestion(
                    prompt = lt("إذا تحرك الكائن 25 خطوة ثم 25 خطوة أخرى في نفس الاتجاه، فكم قطع؟", "25 pas puis 25 pas dans la même direction = ?", "25 steps then 25 more steps in the same direction equals?"),
                    options = listOf(
                        lt("50 خطوة", "50 pas", "50 steps"),
                        lt("25 خطوة", "25 pas", "25 steps"),
                        lt("0 خطوة", "0 pas", "0 steps")
                    ),
                    correctIndex = 0,
                    explanation = lt("25 + 25 = 50 خطوة!", "25 + 25 = 50 pas !", "25 + 25 = 50 steps!")
                ),
                remediation = RemediationPackage(
                    supportTip = lt(
                        "تتبّع خطوة بخطوة على خط الأعداد: 0 ← 25 ← 50.",
                        "Suis sur la droite graduée : 0 → 25 → 50.",
                        "Trace on a number line: 0 → 25 → 50."
                    ),
                    practicePrompt = lt("بدأ الروبوت من 0 وتحرّك 10 ثم 30، أين يقف؟", "Départ 0, +10 puis +30. Position ?", "Start at 0, move 10 then 30. Position?"),
                    practiceOptions = listOf(lt("40", "40", "40"), lt("20", "20", "20")),
                    practiceCorrectIndex = 0,
                    alternativeQuiz = QuizQuestion(
                        prompt = lt("ماذا نسمي قراءة الكود وتخمين نتيجته قبل تشغيله؟", "Comment appelle-t-on le fait de deviner la sortie avant d'exécuter ?", "Reading code to anticipate output before running is called:"),
                        options = listOf(
                            lt("التتبع والتنبؤ", "Traçage et prédiction", "Tracing & Predicting"),
                            lt("التخريب", "Sabotage", "Breaking")
                        ),
                        correctIndex = 0,
                        explanation = lt("رائع! التتبع مهارة أساسية للمبرمجين.", "Bravo ! Le traçage est une compétence clé.", "Awesome! Tracing is an essential coder skill.")
                    )
                )
            )
        )
    )

    private fun unit2() = LearningUnit(
        id = "unit_02",
        number = 2,
        title = lt("اكتشاف اللبنات والكائنات والمسرح", "Blocs, Lutins et Scène", "Blocks, Sprites & Stage"),
        subtitle = lt(
            "تعرّف على عناصر المختبر وألوان اللبنات",
            "Découvre les zones du studio et les couleurs des blocs",
            "Explore the coding studio and block color families"
        ),
        conceptId = "blocks_stage",
        conceptName = lt("عناصر البيئة البرمجية (المسرح والكائنات واللبنات)", "Éléments de l'environnement (Scène, Lutins, Blocs)", "Coding Environment (Stage, Sprites & Blocks)"),
        lessons = listOf(
            Lesson(
                id = "u02_l1",
                unitId = "unit_02",
                orderInUnit = 1,
                durationMinutes = 10,
                title = lt("المسرح والكائنات", "La Scène et les Lutins", "The Stage and Sprites"),
                recallQuestion = QuizQuestion(
                    prompt = lt("أين تظهر نتيجة تنفيذ برنامجك؟", "Où voit-on le résultat du programme ?", "Where do you see your program come alive?"),
                    options = listOf(
                        lt("على المسرح التفاعلي", "Sur la Scène interactive", "On the interactive Stage"),
                        lt("في سلة المهملات", "Dans la corbeille", "In the trash bin")
                    ),
                    correctIndex = 0,
                    explanation = lt("المسرح هو المكان الذي تتحرك فيه الكائنات!", "La Scène est là où les lutins agissent !", "The Stage is where sprites perform!")
                ),
                goalStatement = lt(
                    "سأتمكن من التمييز بين المسرح والكائن واللبنات البرمجية.",
                    "Je serai capable de distinguer la Scène, le Lutin et les Blocs.",
                    "I will be able to distinguish the Stage, Sprites, and Code Blocks."
                ),
                conceptSummary = lt(
                    "الكائن (Sprite) هو البطل مثل الروبوت سام، والمسرح (Stage) هو العالم الذي يتحرك فيه، واللبنات هي الأوامر.",
                    "Le Lutin est le héros, la Scène est son monde, et les Blocs sont ses ordres.",
                    "A Sprite is your character, the Stage is its world, and Blocks are its instructions."
                ),
                iDoDemoTitle = lt("حركة الكائن على المسرح المفتوح", "Mouvement du lutin sur la scène", "Sprite moving on the Open Stage"),
                iDoPreset = StagePreset.OPEN_STUDIO,
                iDoScripts = listOf(
                    scriptOf("sam_bot", blk(BlockType.ON_GREEN_FLAG), blk(BlockType.MOVE_STEPS, 40), blk(BlockType.SAY, 2, text = "أهلاً بالمسرح!"))
                ),
                iDoNarration = lt(
                    "الكائن سامبوت نفّذ أمر الحركة ثم أظهر فقاعة حوار فوق المسرح!",
                    "SamBot avance puis affiche une bulle de dialogue sur la scène !",
                    "SamBot moved and displayed a speech bubble on the Stage!"
                ),
                weDoActivity = GuidedActivity(
                    type = GuidedActivityType.PREDICT_OUTPUT,
                    prompt = lt("ما وظيفة «الكائن» (Sprite) في مشاريع البرمجة؟", "Quel est le rôle d'un Lutin (Sprite) ?", "What is a Sprite's role in a project?"),
                    items = listOf(
                        lt("هو الشخصية أو العنصر الذي ينفذ الأوامر على المسرح", "C'est le personnage qui exécute les ordres sur la scène", "The character/object that runs commands on stage"),
                        lt("هو زر إغلاق التطبيق", "C'est le bouton pour quitter", "The close app button"),
                        lt("هو سلك الشاحن", "C'est le câble", "The charging cable")
                    ),
                    correctOptionIndex = 0,
                    hints = listOf(
                        lt("تلميح ١: فكر في البطل الذي يتحرك ويتكلم.", "Indice 1 : Pense au héros qui bouge et parle.", "Hint 1: Think of the character that moves and speaks."),
                        lt("تلميح ٢: سامبوت وقط الفضاء أمثلة على الكائنات.", "Indice 2 : SamBot et AstroCat sont des lutins.", "Hint 2: SamBot and AstroCat are sprites."),
                        lt("تلميح ٣: الخيار الأول هو الصحيح.", "Indice 3 : La première réponse est juste.", "Hint 3: The first option is correct.")
                    )
                ),
                youDoChallenge = LabChallengeSpec(
                    id = "u02_l1_lab",
                    title = lt("أول عرض على المسرح", "Premier spectacle sur scène", "First Stage Show"),
                    prompt = lt("اجعل سامبوت يتحرك 40 خطوة على الأقل ويقول تحية على المسرح.", "Fais avancer SamBot d'au moins 40 pas et dire bonjour.", "Make SamBot move at least 40 steps and say a greeting."),
                    stagePreset = StagePreset.OPEN_STUDIO,
                    starterScripts = listOf(scriptOf("sam_bot", blk(BlockType.ON_GREEN_FLAG))),
                    allowedBlocks = listOf(BlockType.ON_GREEN_FLAG, BlockType.MOVE_STEPS, BlockType.SAY),
                    rules = listOf(BehaviorRule.PrimarySpriteMovedMinDistance(40f), BehaviorRule.SpriteSpoke("sam_bot", 1)),
                    hint = lt("أضف «تحرك 40 خطوة» ثم «قل».", "Ajoute « Avancer 40 » puis « Dire ».", "Add 'Move 40 steps' and 'Say'.")
                ),
                exitQuiz = QuizQuestion(
                    prompt = lt("ما الذي يمثل «الخلفية والعالم» في مختبر البرمجة؟", "Qu'est-ce qui représente le monde où bougent les lutins ?", "Which part is the world where sprites move?"),
                    options = listOf(lt("المسرح (Stage)", "La Scène (Stage)", "The Stage"), lt("زر التراجع", "Le bouton Annuler", "Undo button")),
                    correctIndex = 0,
                    explanation = lt("أحسنت! المسرح هو مساحة العرض.", "Bravo ! C'est la Scène.", "Right! It's the Stage.")
                ),
                remediation = RemediationPackage(
                    supportTip = lt("شبه المسرح بخشبة المسرح الحقيقية والكائن بالممثل!", "La Scène est le théâtre, le Lutin est l'acteur !", "The Stage is a theater stage, and the Sprite is the actor!"),
                    practicePrompt = lt("في المسرحية، من يمثل الدور ويتحرك؟", "Au théâtre, qui joue le rôle ?", "In a play, who acts and moves?"),
                    practiceOptions = listOf(lt("الكائن (الممثل)", "Le Lutin (l'acteur)", "The Sprite (actor)"), lt("الستارة المغلقة", "Le rideau fermé", "Closed curtain")),
                    practiceCorrectIndex = 0,
                    alternativeQuiz = QuizQuestion(
                        prompt = lt("أين نضع اللبنات لبرمجة الكائن؟", "Où assemble-t-on les blocs ?", "Where do we snap blocks together?"),
                        options = listOf(lt("في مساحة البرنامج", "Dans la zone Programme", "In the Program workspace"), lt("في الإعدادات", "Dans les paramètres", "In Settings")),
                        correctIndex = 0,
                        explanation = lt("صحيح! في مساحة البرنامج.", "Exact ! Dans la zone Programme.", "Correct! In the Program area.")
                    )
                )
            ),
            Lesson(
                id = "u02_l2",
                unitId = "unit_02",
                orderInUnit = 2,
                durationMinutes = 11,
                title = lt("ألوان فئات اللبنات", "Les couleurs des blocs", "Block Color Families"),
                recallQuestion = QuizQuestion(
                    prompt = lt("من هو الممثل الذي ينفذ الأوامر على المسرح؟", "Qui exécute les commandes sur la scène ?", "Who performs commands on stage?"),
                    options = listOf(lt("الكائن (Sprite)", "Le Lutin", "The Sprite"), lt("العداد فقط", "Le compteur seul", "Counter only")),
                    correctIndex = 0,
                    explanation = lt("ممتاز!", "Parfait !", "Awesome!")
                ),
                goalStatement = lt(
                    "سأتمكن من التعرف على فئات اللبنات حسب ألوانها (حركة، مظهر، صوت، أحداث).",
                    "Je serai capable de reconnaître les catégories de blocs par couleur.",
                    "I will be able to identify block categories by color (Motion, Looks, Sound, Events)."
                ),
                conceptSummary = lt(
                    "الأزرق للحركة، البنفسجي للمظهر، الوردي للصوت، الأصفر للأحداث، والبرتقالي للتحكم.",
                    "Bleu = Mouvement, Violet = Apparence, Rose = Son, Jaune = Événements, Orange = Contrôle.",
                    "Blue = Motion, Purple = Looks, Pink = Sound, Gold = Events, Orange = Control."
                ),
                iDoDemoTitle = lt("مزج فئات الألوان في برنامج واحد", "Combiner plusieurs couleurs de blocs", "Combining Block Color Families"),
                iDoPreset = StagePreset.OPEN_STUDIO,
                iDoScripts = listOf(
                    scriptOf("sam_bot", blk(BlockType.ON_GREEN_FLAG), blk(BlockType.MOVE_STEPS, 30), blk(BlockType.NEXT_COSTUME), blk(BlockType.PLAY_BEEP, 2))
                ),
                iDoNarration = lt(
                    "أصفر للبدء، أزرق للحركة، بنفسجي لتغيير المظهر، ووردي لتشغيل نغمة!",
                    "Jaune pour démarrer, Bleu pour bouger, Violet pour l'apparence, Rose pour le son !",
                    "Gold to start, Blue to move, Purple for looks, Pink for sound!"
                ),
                weDoActivity = GuidedActivity(
                    type = GuidedActivityType.COMPLETE_MISSING,
                    prompt = lt("تريد أن يصدر الروبوت نغمة. أي لون فئة تختار؟", "Tu veux que le robot joue un son. Quelle couleur ?", "You want the robot to play a tone. Which category?"),
                    items = listOf(
                        lt("فئة الصوت (الوردي)", "Catégorie Son (Rose)", "Sound category (Pink)"),
                        lt("فئة الحركة (الأزرق)", "Catégorie Mouvement (Bleu)", "Motion category (Blue)"),
                        lt("فئة المتغيرات", "Catégorie Variables", "Variables category")
                    ),
                    correctOptionIndex = 0,
                    hints = listOf(
                        lt("تلميح ١: فكر في الأذن والنغمات.", "Indice 1 : Pense à la musique et aux notes.", "Hint 1: Think of audio and notes."),
                        lt("تلميح ٢: اللبنات الوردية خاصة بالصوت.", "Indice 2 : Les blocs roses sont pour le son.", "Hint 2: Pink blocks are for Sound."),
                        lt("تلميح ٣: اختر فئة الصوت.", "Indice 3 : Choisis la catégorie Son.", "Hint 3: Pick Sound.")
                    )
                ),
                youDoChallenge = LabChallengeSpec(
                    id = "u02_l2_lab",
                    title = lt("سلسلة الألوان الأربعة", "Quatuor de couleurs", "Four-Color Combo"),
                    prompt = lt("اجمع لبنة حركة + لبنة مظهر (المظهر التالي أو قل) + لبنة صوت في برنامج واحد.", "Combine mouvement + apparence + son.", "Combine Motion + Looks + Sound blocks in one script!"),
                    stagePreset = StagePreset.OPEN_STUDIO,
                    starterScripts = listOf(scriptOf("sam_bot", blk(BlockType.ON_GREEN_FLAG))),
                    allowedBlocks = listOf(BlockType.ON_GREEN_FLAG, BlockType.MOVE_STEPS, BlockType.NEXT_COSTUME, BlockType.SAY, BlockType.PLAY_BEEP),
                    rules = listOf(
                        BehaviorRule.PrimarySpriteMovedMinDistance(10f),
                        BehaviorRule.PlayedSoundsMin(1),
                        BehaviorRule.CostumeChanged("sam_bot")
                    ),
                    hint = lt("أضف: تحرّك، المظهر التالي، شغّل نغمة.", "Ajoute : Avancer, Costume suivant, Jouer bip.", "Add Move, Next Costume, and Play Beep.")
                ),
                exitQuiz = QuizQuestion(
                    prompt = lt("ما لون لبنات الحركة في مختبرنا؟", "De quelle couleur sont les blocs de Mouvement ?", "What color are Motion blocks?"),
                    options = listOf(lt("أزرق", "Bleu", "Blue"), lt("أحمر داكن", "Rouge foncé", "Dark Red")),
                    correctIndex = 0,
                    explanation = lt("نعم! الأزرق دائماً للحركة.", "Oui ! Bleu pour le mouvement.", "Yes! Blue is always Motion.")
                ),
                remediation = RemediationPackage(
                    supportTip = lt("اربط اللون بالمعنى: السماء الزرقاء = حركة، النوتة الوردية = صوت.", "Ciel bleu = bouger, note rose = son.", "Blue sky = move, pink note = sound."),
                    practicePrompt = lt("أي فئة تغيّر شكل الكائن أو كلامه؟", "Quelle catégorie change l'apparence ?", "Which category changes appearance or speech?"),
                    practiceOptions = listOf(lt("المظهر (البنفسجي)", "Apparence (Violet)", "Looks (Purple)"), lt("الصوت", "Son", "Sound")),
                    practiceCorrectIndex = 0,
                    alternativeQuiz = QuizQuestion(
                        prompt = lt("تبدأ البرامج عادةً بلبنة من فئة:", "Les programmes commencent souvent par :", "Scripts usually start with a block from:"),
                        options = listOf(lt("الأحداث (الأصفر)", "Événements (Jaune)", "Events (Gold)"), lt("المتغيرات", "Variables", "Variables")),
                        correctIndex = 0,
                        explanation = lt("صحيح! لبنات الأحداث الصفراء تبدأ التنفيذ.", "Exact ! Les blocs Événements lancent l'action.", "Correct! Gold Event blocks start execution.")
                    )
                )
            ),
            Lesson(
                id = "u02_l3",
                unitId = "unit_02",
                orderInUnit = 3,
                durationMinutes = 12,
                title = lt("التشغيل خطوة بخطوة والتراجع", "Exécution pas à pas et Annuler", "Step-by-Step & Undo"),
                recallQuestion = QuizQuestion(
                    prompt = lt("أي فئة لونها بنفسجي؟", "Quelle catégorie est violette ?", "Which category is purple?"),
                    options = listOf(lt("المظهر", "Apparence", "Looks"), lt("الحركة", "Mouvement", "Motion")),
                    correctIndex = 0,
                    explanation = lt("ممتاز!", "Bien joué !", "Great!")
                ),
                goalStatement = lt(
                    "سأتمكن من اختبار برنامجي خطوة بخطوة وإصلاح أي تعديل بالتراجع.",
                    "Je serai capable de tester pas à pas et d'utiliser Annuler.",
                    "I will be able to step through blocks one by one and use Undo."
                ),
                conceptSummary = lt(
                    "زر «خطوة» ينفّذ لبنة واحدة في كل ضغطة ويضيء اللبنة النشطة، مما يساعدك على فهم الكود.",
                    "« Pas à pas » exécute un bloc à la fois et le surligne.",
                    "The 'Step' button runs one block at a time and highlights it so you can see exactly what happens."
                ),
                iDoDemoTitle = lt("مراقبة تسليط الضوء على اللبنة", "Observer le bloc surligné", "Watching Active Block Highlight"),
                iDoPreset = StagePreset.OPEN_STUDIO,
                iDoScripts = listOf(
                    scriptOf("sam_bot", blk(BlockType.ON_GREEN_FLAG), blk(BlockType.MOVE_STEPS, 30), blk(BlockType.TURN_RIGHT, 90), blk(BlockType.MOVE_STEPS, 30))
                ),
                iDoNarration = lt(
                    "عند التشغيل خطوة بخطوة، تضيء كل لبنة عند تنفيذها لترى أثرها فوراً.",
                    "Chaque bloc s'illumine au moment précis où il s'exécute.",
                    "Each block lights up as it runs so you see its exact effect immediately."
                ),
                weDoActivity = GuidedActivity(
                    type = GuidedActivityType.ORDER_STEPS,
                    prompt = lt("رتب خطوات اختبار برنامج جديد:", "Ordonne les étapes pour tester un programme :", "Order the steps for testing a new script:"),
                    items = listOf(
                        lt("1) تركيب اللبنات في البرنامج", "1) Assembler les blocs", "1) Snap blocks in workspace"),
                        lt("2) التشغيل ومراقبة المسرح", "2) Exécuter et observer la scène", "2) Run and watch the stage"),
                        lt("3) تعديل الخطوة الخاطئة عند الحاجة", "3) Corriger si besoin", "3) Fix or Undo if needed")
                    ),
                    correctOrderIndices = listOf(0, 1, 2),
                    hints = listOf(
                        lt("تلميح ١: نركب الكود قبل تشغيله.", "Indice 1 : On assemble avant de lancer.", "Hint 1: Assemble before running."),
                        lt("تلميح ٢: التعديل يأتي بعد الملاحظة.", "Indice 2 : On corrige après avoir observé.", "Hint 2: Fix after observing."),
                        lt("تلميح ٣: 1 ← 2 ← 3.", "Indice 3 : 1 → 2 → 3.", "Hint 3: 1 → 2 → 3.")
                    )
                ),
                youDoChallenge = LabChallengeSpec(
                    id = "u02_l3_lab",
                    title = lt("مثلث الحركة", "Trajet en équerre", "Corner Move Challenge"),
                    prompt = lt("حرّك سامبوت للأمام 40، ثم استدر 90° لليسار، ثم تحرك 40.", "Avance de 40, tourne à gauche 90°, avance de 40.", "Move 40, turn left 90°, move 40!"),
                    stagePreset = StagePreset.OPEN_STUDIO,
                    starterScripts = listOf(scriptOf("sam_bot", blk(BlockType.ON_GREEN_FLAG))),
                    allowedBlocks = listOf(BlockType.ON_GREEN_FLAG, BlockType.MOVE_STEPS, BlockType.TURN_LEFT, BlockType.TURN_RIGHT),
                    rules = listOf(BehaviorRule.PrimarySpriteEndedNear(40f, 40f, 15f), BehaviorRule.PrimarySpriteDirection(0f)),
                    hint = lt("تأكد أن الدوران لليسار 90° يجعل الروبوت يتجه للأعلى (0°).", "Tourner à gauche 90° oriente vers le haut (0°).", "Turning left 90° points Up (0°).")
                ),
                exitQuiz = QuizQuestion(
                    prompt = lt("ما فائدة زر «خطوة» (Step)؟", "À quoi sert le bouton « Pas à pas » ?", "What does the 'Step' button do?"),
                    options = listOf(
                        lt("تنفيذ لبنة واحدة فقط لمراقبة السلوك بدقة", "Exécuter un seul bloc pour observer précisément", "Runs one block at a time for careful inspection"),
                        lt("حذف المشروع", "Supprimer le projet", "Deletes the project")
                    ),
                    correctIndex = 0,
                    explanation = lt("ممتاز! التنفيذ خطوة بخطوة هو أفضل صديق للمبرمج.", "Bravo ! Le mode pas à pas est super utile.", "Great! Step-by-step is a coder's best friend.")
                ),
                remediation = RemediationPackage(
                    supportTip = lt("إذا أضفت لبنة بالخطأ، اضغط زر التراجع (Undo) بدلاً من إعادة البناء من الصفر.", "Si tu fais une erreur, utilise Annuler !", "Made a mistake? Tap Undo instead of starting over!"),
                    practicePrompt = lt("متى نستخدم زر «تراجع»؟", "Quand utilise-t-on « Annuler » ?", "When do you use 'Undo'?"),
                    practiceOptions = listOf(
                        lt("للتراجع عن آخر تعديل خطأ", "Pour revenir avant la dernière modification", "To reverse the last edit mistake"),
                        lt("لإغلاق الهاتف", "Pour éteindre le téléphone", "To turn off the phone")
                    ),
                    practiceCorrectIndex = 0,
                    alternativeQuiz = QuizQuestion(
                        prompt = lt("كيف نعيد الروبوت إلى نقطة البداية قبل اختبار جديد؟", "Comment remettre le robot au départ ?", "How do we return the robot to start?"),
                        options = listOf(lt("نضغط زر إعادة الضبط (Reset)", "Cliquer sur Réinitialiser", "Tap Reset"), lt("نطفئ الشاشة", "Éteindre l'écran", "Turn off screen")),
                        correctIndex = 0,
                        explanation = lt("أحسنت! إعادة الضبط تهيئ المسرح من جديد.", "Exact ! Réinitialiser remet la scène à zéro.", "Right! Reset restores the starting stage.")
                    )
                )
            )
        )
    )

    private fun unit3() = LearningUnit(
        id = "unit_03",
        number = 3,
        title = lt("تسلسل الأوامر والحركة", "Séquences et Mouvement", "Sequencing & Motion"),
        subtitle = lt(
            "الحركة بالأمام والدوران بزوايا دقيقة",
            "Avancer et tourner selon des angles précis",
            "Move forward and turn with accurate angles"
        ),
        conceptId = "sequencing",
        conceptName = lt("التسلسل الحركي والزوايا", "Séquencement et angles de rotation", "Motion Sequencing & Turn Angles"),
        lessons = listOf(
            Lesson(
                id = "u03_l1",
                unitId = "unit_03",
                orderInUnit = 1,
                durationMinutes = 11,
                title = lt("تسلسل الحركة يميناً ويساراً", "Séquence droite et gauche", "Left & Right Turn Sequences"),
                recallQuestion = QuizQuestion(
                    prompt = lt("ماذا يفعل الروبوت إذا نفّذ لبنتي: تحرك 20 ثم تحرك 30؟", "Que fait Avancer(20) puis Avancer(30) ?", "What does Move(20) then Move(30) do?"),
                    options = listOf(lt("يتقدم 50 خطوة", "Il avance de 50 pas", "Moves 50 steps total"), lt("يرجع للخلف", "Il recule", "Moves backward")),
                    correctIndex = 0,
                    explanation = lt("20 + 30 = 50 خطوة للأمام.", "20 + 30 = 50 pas en avant.", "20 + 30 = 50 steps forward.")
                ),
                goalStatement = lt(
                    "سأتمكن من دمج المشي والدوران لتكوين مسار منحنٍ بزوايا 90°.",
                    "Je serai capable de combiner avancer et tourner à 90°.",
                    "I will be able to combine moving and 90° turns to navigate corners."
                ),
                conceptSummary = lt(
                    "الروبوت يتحرك دائماً في الاتجاه الذي ينظر إليه. لتغيير مساره استعمل «استدر يميناً» أو «استدر يساراً» قبل «تحرّك».",
                    "Le robot avance toujours là où il regarde. Tourne avant d'avancer !",
                    "The robot always moves where it faces. Turn before moving to change direction!"
                ),
                iDoDemoTitle = lt("مسار درج تصاعدي", "Chemin en escalier", "Staircase Path"),
                iDoPreset = StagePreset.OPEN_STUDIO,
                iDoScripts = listOf(
                    scriptOf("sam_bot", blk(BlockType.ON_GREEN_FLAG), blk(BlockType.MOVE_STEPS, 40), blk(BlockType.TURN_LEFT, 90), blk(BlockType.MOVE_STEPS, 40), blk(BlockType.TURN_RIGHT, 90), blk(BlockType.MOVE_STEPS, 40))
                ),
                iDoNarration = lt(
                    "لاحظ كيف رسم الأثر (الخط) درجة سلّم واضحة: يمين، ثم للأعلى، ثم يمين!",
                    "Observe la trace : droite, puis haut, puis droite en escalier !",
                    "Notice the trail forms a neat staircase: right, up, right!"
                ),
                weDoActivity = GuidedActivity(
                    type = GuidedActivityType.FIND_BUG,
                    prompt = lt("يريد الروبوت الصعود للأعلى لكنه نزل للأسفل. أين الخطأ في هذا التسلسل؟\n[اتجه لليمين 90°] ← [استدر يميناً 90°] ← [تحرك 40]", "Le robot veut monter mais il descend. Où est l'erreur ?\n[Orienter 90°] → [Tourner droite 90°] → [Avancer 40]", "Robot wanted to go Up, but went Down. Where is the bug?\n[Point 90°] → [Turn right 90°] → [Move 40]"),
                    items = listOf(
                        lt("لبنة «استدر يميناً 90°» تجعله ينظر للأسفل بدل اليسار للأعلى", "« Tourner droite 90° » le dirige vers le bas au lieu de gauche vers le haut", "'Turn right 90°' faces Down instead of turning left to face Up"),
                        lt("لبنة «تحرك 40» خاطئة", "« Avancer 40 » est faux", "'Move 40' is wrong"),
                        lt("لا يوجد خطأ", "Pas d'erreur", "No bug")
                    ),
                    correctOptionIndex = 0,
                    hints = listOf(
                        lt("تلميح ١: تخيل أنك تنظر لليمين ثم تدور لليمين: أين تنظر؟", "Indice 1 : Face à droite, tourner à droite pointe vers le bas.", "Hint 1: Facing East, turning right faces South."),
                        lt("تلميح ٢: للنظر للأعلى يجب الدوران يساراً 90°.", "Indice 2 : Pour regarder en haut, tourne à gauche 90°.", "Hint 2: Turn left 90° to face North."),
                        lt("تلميح ٣: الخيار الأول يفسر الخطأ.", "Indice 3 : Le premier choix explique le bug.", "Hint 3: Option 1 identifies the bug.")
                    )
                ),
                youDoChallenge = LabChallengeSpec(
                    id = "u03_l1_lab",
                    title = lt("العودة إلى نقطة البداية", "Demi-tour", "Turn Around & Explore"),
                    prompt = lt("حرّك سامبوت 60 خطوة للأمام، استدر 180° (بأي طريقة)، ثم تحرك 40 خطوة، وواجه اليسار (-90°).", "Avance de 60, fais demi-tour (180°), avance de 40 et regarde à gauche (-90°).", "Move 60 forward, turn around 180°, move 40 back, facing Left (-90°)."),
                    stagePreset = StagePreset.OPEN_STUDIO,
                    starterScripts = listOf(scriptOf("sam_bot", blk(BlockType.ON_GREEN_FLAG))),
                    allowedBlocks = listOf(BlockType.ON_GREEN_FLAG, BlockType.MOVE_STEPS, BlockType.TURN_RIGHT, BlockType.TURN_LEFT),
                    rules = listOf(BehaviorRule.PrimarySpriteEndedNear(20f, 0f, 15f), BehaviorRule.PrimarySpriteDirection(-90f)),
                    hint = lt("دورتان بمقدار 90° = 180°! أو لبنة دوران واحدة بـ 180°.", "Deux rotations de 90° = 180° !", "Two 90° turns = 180°! Or one 180° turn.")
                ),
                exitQuiz = QuizQuestion(
                    prompt = lt("ماذا يحدث إذا أدرنا الروبوت 90° مرتين في نفس الاتجاه؟", "Que fait tourner 90° deux fois dans le même sens ?", "What happens if you turn 90° twice in the same direction?"),
                    options = listOf(lt("يدور 180° (نصف دورة كاملة)", "Il fait un demi-tour (180°)", "Turns 180° (faces opposite way)"), lt("يعود لنفس الاتجاه فوراً", "Reste dans le même sens", "Faces the exact same way")),
                    correctIndex = 0,
                    explanation = lt("90 + 90 = 180° نصف دورة!", "90 + 90 = 180°, un demi-tour !", "90 + 90 = 180° half-turn!")
                ),
                remediation = RemediationPackage(
                    supportTip = lt("قف في غرفتك: انظر للأمام، استدر يميناً 90°، ثم استدر يميناً 90° مرة أخرى. ستجد نفسك تنظر للخلف!", "Fais deux quarts de tour à droite : tu regardes derrière toi !", "Make two 90° right turns in your room—you are facing backwards!"),
                    practicePrompt = lt("كم درجة في نصف الدورة؟", "Combien de degrés pour un demi-tour ?", "How many degrees is a half-turn?"),
                    practiceOptions = listOf(lt("180°", "180°", "180°"), lt("45°", "45°", "45°")),
                    practiceCorrectIndex = 0,
                    alternativeQuiz = QuizQuestion(
                        prompt = lt("إذا أردنا من الروبوت أن يسير في الاتجاه المعاكس، كم زاوية الدوران؟", "Quel angle pour aller dans le sens opposé ?", "What turn angle reverses direction?"),
                        options = listOf(lt("180°", "180°", "180°"), lt("10°", "10°", "10°")),
                        correctIndex = 0,
                        explanation = lt("نعم، 180 درجة تعكس الاتجاه.", "Oui, 180° inverse la direction.", "Yes, 180° reverses direction.")
                    )
                )
            ),
            Lesson(
                id = "u03_l2",
                unitId = "unit_03",
                orderInUnit = 2,
                durationMinutes = 12,
                title = lt("الزوايا الكاملة ورسم مربع", "Tour complet et carré", "Full Circle & Square Path"),
                recallQuestion = QuizQuestion(
                    prompt = lt("كم درجة لنصف دورة كاملة؟", "Combien de degrés pour un demi-tour ?", "How many degrees in a half-turn?"),
                    options = listOf(lt("180°", "180°", "180°"), lt("90°", "90°", "90°")),
                    correctIndex = 0,
                    explanation = lt("180° نصف دورة، و360° دورة كاملة.", "180° demi-tour, 360° tour complet.", "180° half, 360° full turn.")
                ),
                goalStatement = lt(
                    "سأتمكن من برمجة مسار مربع يعود فيه الروبوت إلى نقطة البداية.",
                    "Je serai capable de coder un trajet carré revenant au départ.",
                    "I will be able to code a square path that returns to the start."
                ),
                conceptSummary = lt(
                    "لرسم مربع، يسير الروبوت ضلعاً ثم يدور 90° أربع مرات (4 × 90° = 360°).",
                    "Pour un carré : avancer puis tourner 90°, quatre fois (4 × 90° = 360°).",
                    "To walk a square: move a side then turn 90°, four times (4 × 90° = 360°)."
                ),
                iDoDemoTitle = lt("مسار مربع كامل بالأثر", "Tracer un carré complet", "Tracing a Complete Square"),
                iDoPreset = StagePreset.OPEN_STUDIO,
                iDoScripts = listOf(
                    scriptOf("sam_bot", blk(BlockType.ON_GREEN_FLAG), blk(BlockType.MOVE_STEPS, 40), blk(BlockType.TURN_LEFT, 90), blk(BlockType.MOVE_STEPS, 40), blk(BlockType.TURN_LEFT, 90), blk(BlockType.MOVE_STEPS, 40), blk(BlockType.TURN_LEFT, 90), blk(BlockType.MOVE_STEPS, 40), blk(BlockType.TURN_LEFT, 90))
                ),
                iDoNarration = lt("أربعة أضلاع متساوية وأربع زوايا 90° أعادت سامبوت لنقطة (0, 0)!", "4 côtés égaux et 4 angles de 90° ramènent SamBot à (0, 0) !", "4 equal sides and 4 turns of 90° bring SamBot back to (0, 0)!"),
                weDoActivity = GuidedActivity(
                    type = GuidedActivityType.PREDICT_OUTPUT,
                    prompt = lt("إذا تحرك الروبوت أضلاع المربع الأربعة بالترتيب: 50، 50، 50، 50 مع دوران 90° بعد كل ضلع، أين ينتهي؟", "Si le robot fait un carré de côté 50, où finit-il ?", "If the robot walks a 50-step square with four 90° turns, where does it end?"),
                    items = listOf(
                        lt("في نقطة البداية نفسها", "Exactement au point de départ", "Back at the starting point"),
                        lt("بعيداً بمقدار 200 خطوة", "À 200 pas de distance", "200 steps away"),
                        lt("خارج المسرح", "Hors de la scène", "Off the stage")
                    ),
                    correctOptionIndex = 0,
                    hints = listOf(
                        lt("تلميح ١: المربع شكل مغلق.", "Indice 1 : Un carré est une forme fermée.", "Hint 1: A square is a closed shape."),
                        lt("تلميح ٢: يمين ← أعلى ← يسار ← أسفل يعود للبداية.", "Indice 2 : Droite → Haut → Gauche → Bas revient au départ.", "Hint 2: Right → Up → Left → Down returns home."),
                        lt("تلميح ٣: الجواب الأول.", "Indice 3 : Première option.", "Hint 3: First option.")
                    )
                ),
                youDoChallenge = LabChallengeSpec(
                    id = "u03_l2_lab",
                    title = lt("مربع الإتقان", "Le carré parfait", "The Perfect Square"),
                    prompt = lt("برمج سامبوت ليرسم مربعاً (ضلع 40) ويعود قرب (0, 0) متجهاً لليمين (90°).", "Code un carré de côté 40 et reviens à (0, 0) orienté à 90°.", "Code SamBot to trace a 40-step square back to (0, 0) facing 90°."),
                    stagePreset = StagePreset.OPEN_STUDIO,
                    starterScripts = listOf(scriptOf("sam_bot", blk(BlockType.ON_GREEN_FLAG))),
                    allowedBlocks = listOf(BlockType.ON_GREEN_FLAG, BlockType.MOVE_STEPS, BlockType.TURN_LEFT, BlockType.TURN_RIGHT),
                    rules = listOf(BehaviorRule.PrimarySpriteEndedNear(0f, 0f, 8f), BehaviorRule.PrimarySpriteDirection(90f)),
                    hint = lt("كرر: تحرك 40، استدر 90° (4 مرات).", "Fais : Avancer 40, Tourner 90°, quatre fois.", "Do: Move 40, Turn 90° four times.")
                ),
                exitQuiz = QuizQuestion(
                    prompt = lt("ما مجموع زوايا الدوران عند إكمال دورة كاملة؟", "Somme des angles pour un tour complet ?", "Total degrees in a full turn?"),
                    options = listOf(lt("360°", "360°", "360°"), lt("180°", "180°", "180°")),
                    correctIndex = 0,
                    explanation = lt("360° دورة كاملة!", "360° = tour complet !", "360° is a full circle!")
                ),
                remediation = RemediationPackage(
                    supportTip = lt("المربع له 4 زوايا قائمة: 4 × 90 = 360.", "Un carré a 4 angles droits : 4 × 90 = 360.", "A square has 4 right corners: 4 × 90 = 360."),
                    practicePrompt = lt("كم زاوية قائمة في المربع؟", "Combien d'angles droits dans un carré ?", "How many right angles in a square?"),
                    practiceOptions = listOf(lt("4 زوايا", "4 angles", "4 angles"), lt("2 فقط", "2 seulement", "Only 2")),
                    practiceCorrectIndex = 0,
                    alternativeQuiz = QuizQuestion(
                        prompt = lt("إذا دار الروبوت 90° أربع مرات، فأين ينظر في النهاية؟", "Après 4 rotations de 90°, où regarde le robot ?", "After four 90° turns, where does the robot face?"),
                        options = listOf(lt("في نفس اتجاهه الأصلي", "Dans la même direction qu'au départ", "Same direction as start"), lt("بعكس الاتجاه", "En sens inverse", "Opposite direction")),
                        correctIndex = 0,
                        explanation = lt("رائع! 360° تعيده لنفس الاتجاه.", "Super ! 360° ramène au même sens.", "Great! 360° brings it back to original direction.")
                    )
                )
            ),
            Lesson(
                id = "u03_l3",
                unitId = "unit_03",
                orderInUnit = 3,
                durationMinutes = 13,
                title = lt("تحدي المتاهة بالمنعطفات", "Défi labyrinthe avec virages", "Maze Navigation with Turns"),
                recallQuestion = QuizQuestion(
                    prompt = lt("ما فائدة ترك أثر خلف الروبوت؟", "À quoi sert la trace derrière le robot ?", "Why is the movement trail helpful?"),
                    options = listOf(lt("لرؤية المسار الذي سلكه واكتشاف الأخطاء", "Voir le chemin parcouru et trouver les bugs", "See the path taken and spot bugs"), lt("لا فائدة لها", "Aucune utilité", "No use")),
                    correctIndex = 0,
                    explanation = lt("نعم، الأثر يوضح مسارك بصرياً.", "Oui, la trace montre ton parcours.", "Yes, the trail visualizes your route.")
                ),
                goalStatement = lt(
                    "سأتمكن من اجتياز متاهة تحتوي جدراناً ونجوماً بتسلسل دقيق.",
                    "Je serai capable de traverser un labyrinthe avec murs et étoiles.",
                    "I will be able to navigate a walled maze collecting stars in sequence."
                ),
                conceptSummary = lt(
                    "في المتاهات ذات الجدران، نحسب المسافة الآمنة قبل الجدار ثم نستدير لنفتح الطريق نحو النجوم والبوابة.",
                    "Dans un labyrinthe, mesure la distance avant le mur puis tourne !",
                    "In walled mazes, measure the safe distance before a wall, then turn toward the stars and goal."
                ),
                iDoDemoTitle = lt("تجنب الجدران في المتاهة", "Éviter les murs du labyrinthe", "Avoiding Maze Walls"),
                iDoPreset = StagePreset.MAZE_TURNS,
                iDoScripts = listOf(
                    scriptOf("sam_bot", blk(BlockType.ON_GREEN_FLAG), blk(BlockType.MOVE_STEPS, 80), blk(BlockType.TURN_LEFT, 90), blk(BlockType.MOVE_STEPS, 110))
                ),
                iDoNarration = lt("لاحظ أننا توقفنا عند x=20 قبل الجدار الأيمن، ثم اتجهنا للأعلى!", "On s'arrête à x=20 avant le mur puis on monte !", "We stopped at x=20 before the right wall, then turned up!"),
                weDoActivity = GuidedActivity(
                    type = GuidedActivityType.ORDER_STEPS,
                    prompt = lt("رتب خطوات اجتياز المنعطف دون لمس الجدار:", "Ordonne les étapes pour passer le virage :", "Order the steps to clear the corner without hitting walls:"),
                    items = listOf(
                        lt("1) تقدم 80 خطوة للممر", "1) Avancer de 80 pas", "1) Move 80 steps"),
                        lt("2) استدر يساراً 90°", "2) Tourner à gauche 90°", "2) Turn left 90°"),
                        lt("3) اصعد 110 خطوة للبوابة", "3) Monter de 110 pas au portail", "3) Move 110 steps to goal")
                    ),
                    correctOrderIndices = listOf(0, 1, 2),
                    hints = listOf(
                        lt("تلميح ١: نمشي أفقياً أولاً.", "Indice 1 : On avance horizontalement d'abord.", "Hint 1: Move horizontally first."),
                        lt("تلميح ٢: نستدير قبل الصعود.", "Indice 2 : On tourne avant de monter.", "Hint 2: Turn before going up."),
                        lt("تلميح ٣: 1 ← 2 ← 3.", "Indice 3 : 1 → 2 → 3.", "Hint 3: 1 → 2 → 3.")
                    )
                ),
                youDoChallenge = LabChallengeSpec(
                    id = "u03_l3_lab",
                    title = lt("جامع نجوم المتاهة", "Collecteur d'étoiles du labyrinthe", "Maze Star Collector"),
                    prompt = lt("اجمع النجوم الثلاث في المتاهة واصل للبوابة دون الاصطدام بأي جدار.", "Collecte les 3 étoiles et atteins le portail sans toucher les murs.", "Collect all 3 stars in the maze and reach the goal with zero wall hits!"),
                    stagePreset = StagePreset.MAZE_TURNS,
                    starterScripts = listOf(scriptOf("sam_bot", blk(BlockType.ON_GREEN_FLAG))),
                    allowedBlocks = listOf(BlockType.ON_GREEN_FLAG, BlockType.MOVE_STEPS, BlockType.TURN_LEFT, BlockType.TURN_RIGHT, BlockType.SAY),
                    rules = listOf(BehaviorRule.ReachedGoal, BehaviorRule.MinStarsCollected(3), BehaviorRule.NoWallHits),
                    hint = lt("تحرّك 80 خطوة، استدر يساراً 90°، تحرّك 110 خطوة.", "Avance 80, tourne gauche 90°, avance 110.", "Move 80, turn left 90°, move 110.")
                ),
                exitQuiz = QuizQuestion(
                    prompt = lt("ماذا يفعل المحرك إذا حاول الروبوت عبور جدار في المتاهة؟", "Que se passe-t-il si le robot fonce dans un mur ?", "What happens if the robot moves into a maze wall?"),
                    options = listOf(lt("يمنع الجدار المرور ويسجل اصطداماً", "Le mur bloque le passage et compte un choc", "The wall blocks the robot and logs a hit"), lt("يمسح الجدار", "Efface le mur", "Erases the wall")),
                    correctIndex = 0,
                    explanation = lt("صحيح! يجب تعديل المسافة أو الاتجاه لتجنب الجدار.", "Exact ! Ajuste la distance ou l'angle.", "Right! Adjust distance or turns to avoid walls.")
                ),
                remediation = RemediationPackage(
                    supportTip = lt("تأكد من تفعيل شبكة الإحداثيات (XY Grid) لمعرفة موقع الجدار قبل التحرك.", "Active la grille XY pour mesurer la distance jusqu'au mur !", "Toggle the XY Grid on stage to measure distances before walls!"),
                    practicePrompt = lt("إذا كان الروبوت عند x=-60 والجدار عند x=65، فكم الحد الأقصى للحركة يميناً؟", "De -60 avant un mur à 65, quelle distance sûre ?", "Starting at -60 with a wall at 65, what's a safe forward distance?"),
                    practiceOptions = listOf(lt("80 خطوة (تصل لـ x=20)", "80 pas (arrive à x=20)", "80 steps (lands at x=20)"), lt("200 خطوة", "200 pas", "200 steps")),
                    practiceCorrectIndex = 0,
                    alternativeQuiz = QuizQuestion(
                        prompt = lt("أي أداة على المسرح تساعدك في قياس المسافات؟", "Quel outil t'aide à mesurer les distances sur la scène ?", "Which stage toggle helps measure distances?"),
                        options = listOf(lt("شبكة الإحداثيات XY", "La grille XY", "The XY Grid"), lt("مستوى الصوت", "Le volume", "Volume")),
                        correctIndex = 0,
                        explanation = lt("ممتاز! الشبكة تبين القيم بدقة.", "Parfait ! La grille montre les mesures.", "Great! The grid shows exact values.")
                    )
                )
            )
        )
    )

    private fun unit4() = LearningUnit(
        id = "unit_04",
        number = 4,
        title = lt("الإحداثيات والاتجاهات", "Coordonnées et Directions", "Coordinates & Directions"),
        subtitle = lt(
            "تحكم بموقع الكائن بدقة عبر المحورين X و Y",
            "Maîtrise les axes X et Y et les degrés",
            "Control exact position using X, Y axes & headings"
        ),
        conceptId = "coordinates",
        conceptName = lt("المعلم الديكارتي (س، ص) والاتجاه بالدرجات", "Repère (X, Y) et orientation", "XY Coordinate Plane & Heading"),
        lessons = listOf(
            Lesson(
                id = "u04_l1",
                unitId = "unit_04",
                orderInUnit = 1,
                durationMinutes = 12,
                title = lt("اكتشاف المحورين X و Y", "Découvrir les axes X et Y", "Exploring X and Y Axes"),
                recallQuestion = QuizQuestion(
                    prompt = lt("ما مركز المسرح الذي يبدأ منه سامبوت غالباً؟", "Quel est le centre de la scène ?", "What is the center of the stage?"),
                    options = listOf(lt("(0, 0)", "(0, 0)", "(0, 0)"), lt("(1000, 1000)", "(1000, 1000)", "(1000, 1000)")),
                    correctIndex = 0,
                    explanation = lt("المركز دائماً (0, 0).", "Le centre est toujours (0, 0).", "The center is always (0, 0).")
                ),
                goalStatement = lt(
                    "سأتمكن من وضع الكائن في أي نقطة باستخدام إحداثيات (س، ص).",
                    "Je serai capable de placer un lutin à n'importe quelle coordonnée (x, y).",
                    "I will be able to place a sprite at exact (x, y) coordinates."
                ),
                conceptSummary = lt(
                    "المحور X أفقي (اليمين موجب، اليسار سالب). المحور Y عمودي (الأعلى موجب، الأسفل سالب) من -100 إلى +100.",
                    "L'axe X est horizontal (+ droite, - gauche). L'axe Y est vertical (+ haut, - bas) de -100 à +100.",
                    "X is horizontal (+ right, - left). Y is vertical (+ up, - down) from -100 to +100."
                ),
                iDoDemoTitle = lt("الانتقال الفوري باللبنة «اذهب إلى»", "Téléportation avec Aller à (x, y)", "Jumping with Go To (x, y)"),
                iDoPreset = StagePreset.OPEN_STUDIO,
                iDoScripts = listOf(
                    scriptOf("sam_bot", blk(BlockType.ON_GREEN_FLAG), blk(BlockType.GO_TO_XY, 50, 50), blk(BlockType.SAY, 1, text = "(50, 50)!"), blk(BlockType.GO_TO_XY, -50, -30))
                ),
                iDoNarration = lt("انتقل سامبوت للربع العلوي الأيمن (50, 50) ثم السفلي الأيسر (-50, -30)!", "SamBot saute en haut à droite (50, 50) puis en bas à gauche (-50, -30) !", "SamBot jumped to top-right (50, 50) then bottom-left (-50, -30)!"),
                weDoActivity = GuidedActivity(
                    type = GuidedActivityType.PREDICT_OUTPUT,
                    prompt = lt("أين تقع النقطة (-60, 40) على المسرح؟", "Où se trouve le point (-60, 40) sur la scène ?", "Where is (-60, 40) located on the stage?"),
                    items = listOf(
                        lt("أعلى اليسار (X سالب و Y موجب)", "En haut à gauche (X négatif, Y positif)", "Top-left (X negative, Y positive)"),
                        lt("أسفل اليمين (X موجب و Y سالب)", "En bas à droite (X positif, Y négatif)", "Bottom-right (X positive, Y negative)"),
                        lt("في المركز تماماً", "Au centre exact", "Exact center")
                    ),
                    correctOptionIndex = 0,
                    hints = listOf(
                        lt("تلميح ١: X = -60 تعني نحو اليسار.", "Indice 1 : X = -60 va vers la gauche.", "Hint 1: X = -60 means Left."),
                        lt("تلميح ٢: Y = 40 تعني نحو الأعلى.", "Indice 2 : Y = 40 va vers le haut.", "Hint 2: Y = 40 means Up."),
                        lt("تلميح ٣: يسار وأعلى = أعلى اليسار.", "Indice 3 : Gauche + Haut = En haut à gauche.", "Hint 3: Left + Up = Top-left.")
                    )
                ),
                youDoChallenge = LabChallengeSpec(
                    id = "u04_l1_lab",
                    title = lt("القفز إلى الإحداثيات", "Saut aux coordonnées", "Coordinate Jump"),
                    prompt = lt("اجعل سامبوت ينتقل إلى النقطة (-40, 60) باستخدام لبنات الإحداثيات.", "Envoie SamBot aux coordonnées (-40, 60).", "Move SamBot to exact position (-40, 60)."),
                    stagePreset = StagePreset.OPEN_STUDIO,
                    starterScripts = listOf(scriptOf("sam_bot", blk(BlockType.ON_GREEN_FLAG))),
                    allowedBlocks = listOf(BlockType.ON_GREEN_FLAG, BlockType.GO_TO_XY, BlockType.CHANGE_X, BlockType.CHANGE_Y),
                    rules = listOf(BehaviorRule.PrimarySpriteEndedNear(-40f, 60f, 5f)),
                    hint = lt("استخدم «اذهب إلى س:-40 ص:60» أو لبنات «غيّر س» و«غيّر ص».", "Utilise Aller à (-40, 60) ou Ajouter à x / y.", "Use Go to (-40, 60) or Change x / Change y.")
                ),
                exitQuiz = QuizQuestion(
                    prompt = lt("أي محور يتحكم بالحركة للأعلى وللأسفل؟", "Quel axe contrôle haut et bas ?", "Which axis controls Up and Down?"),
                    options = listOf(lt("المحور ص (Y)", "L'axe Y", "The Y axis"), lt("المحور س (X)", "L'axe X", "The X axis")),
                    correctIndex = 0,
                    explanation = lt("المحور Y عمودي (أعلى/أسفل)، و X أفقي (يمين/يسار).", "Y est vertical, X est horizontal.", "Y is vertical, X is horizontal.")
                ),
                remediation = RemediationPackage(
                    supportTip = lt("تذكر Y مثل عمود طويل يقف عمودياً للأعلى والأسفل!", "Pense au Y comme une flèche vers le haut !", "Remember Y stands tall vertically (Up & Down)!"),
                    practicePrompt = lt("لتحريك الكائن للأعلى نزيد قيمة:", "Pour monter, on augmente :", "To move up, we increase:"),
                    practiceOptions = listOf(lt("Y (ص)", "Y", "Y"), lt("X (س)", "X", "X")),
                    practiceCorrectIndex = 0,
                    alternativeQuiz = QuizQuestion(
                        prompt = lt("قيمة X الموجبة (+50) تحرك الكائن نحو:", "Une valeur X positive (+50) déplace vers :", "A positive X value (+50) moves toward:"),
                        options = listOf(lt("اليمين", "La droite", "Right"), lt("الأسفل", "Le bas", "Down")),
                        correctIndex = 0,
                        explanation = lt("أحسنت! X الموجب نحو اليمين.", "Bravo ! X positif = droite.", "Right! Positive X goes Right.")
                    )
                )
            ),
            Lesson(
                id = "u04_l2",
                unitId = "unit_04",
                orderInUnit = 2,
                durationMinutes = 12,
                title = lt("التغيير التدريجي: غيّر X و غيّر Y", "Ajouter à X et Ajouter à Y", "Changing X and Y Step by Step"),
                recallQuestion = QuizQuestion(
                    prompt = lt("إذا كنا عند (10, 20) ماذا يصبح موقعنا مع «غيّر ص بمقدار 30»؟", "De (10, 20), Ajouter(30) à Y donne ?", "From (10, 20), Change Y by 30 gives?"),
                    options = listOf(lt("(10, 50)", "(10, 50)", "(10, 50)"), lt("(40, 20)", "(40, 20)", "(40, 20)")),
                    correctIndex = 0,
                    explanation = lt("20 + 30 = 50 على المحور Y.", "20 + 30 = 50 sur Y.", "20 + 30 = 50 on Y.")
                ),
                goalStatement = lt(
                    "سأتمكن من تحريك الكائن أفقياً وعمودياً باستخدام «غيّر س» و«غيّر ص» دون تدويره.",
                    "Je serai capable de déplacer un lutin avec Ajouter à x et Ajouter à y.",
                    "I will be able to shift a sprite horizontally and vertically with Change X and Change Y."
                ),
                conceptSummary = lt(
                    "«غيّر س» و«غيّر ص» تحرك الكائن نسبياً من مكانه الحالي دون أن تغير اتجاه وجهه!",
                    "Ajouter à x et y déplacent le lutin sans changer son orientation.",
                    "Change X and Change Y slide the sprite relative to its current spot without rotating it!"
                ),
                iDoDemoTitle = lt("تحريك إضافي على X و Y", "Déplacement relatif X et Y", "Relative X & Y Movement"),
                iDoPreset = StagePreset.OPEN_STUDIO,
                iDoScripts = listOf(
                    scriptOf("sam_bot", blk(BlockType.ON_GREEN_FLAG), blk(BlockType.CHANGE_X, 50), blk(BlockType.CHANGE_Y, 40), blk(BlockType.CHANGE_X, -20))
                ),
                iDoNarration = lt("وصل الروبوت إلى x = 50 - 20 = 30 و y = 40 دون أي استدارة.", "Arrivée à x = 30, y = 40 sans tourner !", "Arrived at x = 30, y = 40 without turning!"),
                weDoActivity = GuidedActivity(
                    type = GuidedActivityType.COMPLETE_MISSING,
                    prompt = lt("الروبوت عند (0, 0). نريد تحريكه 50 خطوة لليسار. ماذا نختار؟", "Le robot est à (0, 0). On veut aller de 50 à gauche :", "Robot is at (0, 0). We want to move 50 left. Choose:"),
                    items = listOf(
                        lt("غيّر س بمقدار (-50)", "Ajouter (-50) à x", "Change x by (-50)"),
                        lt("غيّر ص بمقدار (50)", "Ajouter (50) à y", "Change y by (50)"),
                        lt("غيّر س بمقدار (+50)", "Ajouter (+50) à x", "Change x by (+50)")
                    ),
                    correctOptionIndex = 0,
                    hints = listOf(
                        lt("تلميح ١: اليسار على المحور X يكون سالباً.", "Indice 1 : La gauche sur X est négative.", "Hint 1: Left on X is negative."),
                        lt("تلميح ٢: نحتاج -50 على X.", "Indice 2 : Il faut -50 sur X.", "Hint 2: We need -50 on X."),
                        lt("تلميح ٣: الخيار الأول.", "Indice 3 : Première option.", "Hint 3: First option.")
                    )
                ),
                youDoChallenge = LabChallengeSpec(
                    id = "u04_l2_lab",
                    title = lt("السلّم بالإحداثيات", "Escalier aux coordonnées", "Coordinate Delivery"),
                    prompt = lt("حرك سامبوت ليصل إلى (40, -50) مستخدماً لبنات «غيّر س» و«غيّر ص».", "Amène SamBot à (40, -50) avec Ajouter à x et y.", "Move SamBot to (40, -50) using Change X and Change Y."),
                    stagePreset = StagePreset.OPEN_STUDIO,
                    starterScripts = listOf(scriptOf("sam_bot", blk(BlockType.ON_GREEN_FLAG))),
                    allowedBlocks = listOf(BlockType.ON_GREEN_FLAG, BlockType.CHANGE_X, BlockType.CHANGE_Y),
                    rules = listOf(BehaviorRule.PrimarySpriteEndedNear(40f, -50f, 5f)),
                    hint = lt("غيّر س بمقدار 40، وغيّر ص بمقدار -50.", "Ajouter 40 à x, et -50 à y.", "Change x by 40, and Change y by -50.")
                ),
                exitQuiz = QuizQuestion(
                    prompt = lt("ما الفرق بين «اذهب إلى (10, 20)» و«غيّر س بمقدار 10»؟", "Différence entre Aller à(10, 20) et Ajouter(10) à x ?", "Difference between Go to(10, 20) and Change x by(10)?"),
                    options = listOf(
                        lt("الأولى تضع الكائن في موقع محدد، والثانية تضيف على موقعه الحالي", "Aller à place à un point fixe ; Ajouter modifie la position actuelle", "Go To sets exact spot; Change X shifts from current spot"),
                        lt("هما متطابقتان دائماً", "Elles sont identiques", "They are always identical")
                    ),
                    correctIndex = 0,
                    explanation = lt("ممتاز! الموقع المطلق مقابل التغيير النسبي مفهوم ذهبي.", "Bravo ! Absolu vs relatif.", "Great! Absolute position vs relative shift.")
                ),
                remediation = RemediationPackage(
                    supportTip = lt("إذا كان معك 10 نقاط: «اجعلها 5» يبدلها إلى 5، أما «أضف 5» فيجعلها 15!", "« Mettre à 5 » remplace, « Ajouter 5 » additionne !", "Set makes it 5; Change adds 5 to what you already have!"),
                    practicePrompt = lt("بدأت من x=20 ونفّذت «غيّر س بمقدار 10». أين تصبح؟", "Départ x=20, Ajouter(10) à x. Résultat ?", "Start x=20, Change x by 10. Result?"),
                    practiceOptions = listOf(lt("x = 30", "x = 30", "x = 30"), lt("x = 10", "x = 10", "x = 10")),
                    practiceCorrectIndex = 0,
                    alternativeQuiz = QuizQuestion(
                        prompt = lt("لتحريك كائن للأسفل بدون تغيير قيمته الأفقية X نستعمل:", "Pour descendre sans changer X, on utilise :", "To move down without changing X, use:"),
                        options = listOf(lt("غيّر ص بمقدار سالب", "Ajouter un nombre négatif à y", "Change y by a negative number"), lt("غيّر س بمقدار موجب", "Ajouter un positif à x", "Change x by positive")),
                        correctIndex = 0,
                        explanation = lt("صحيح! سالب على Y يعني للأسفل.", "Exact ! Y négatif descend.", "Right! Negative Y goes down.")
                    )
                )
            ),
            Lesson(
                id = "u04_l3",
                unitId = "unit_04",
                orderInUnit = 3,
                durationMinutes = 12,
                title = lt("الاتجاهات بالدرجات (0°، 90°، 180°، -90°)", "Orientation en degrés", "Heading Degrees (0°, 90°, 180°, -90°)"),
                recallQuestion = QuizQuestion(
                    prompt = lt("في نظام Scratch، ما الاتجاه الافتراضي نحو اليمين؟", "Quelle direction pointe vers la droite ?", "In Scratch style, which heading points Right?"),
                    options = listOf(lt("90°", "90°", "90°"), lt("0°", "0°", "0°")),
                    correctIndex = 0,
                    explanation = lt("0° للأعلى، 90° لليمين، 180° للأسفل، -90° لليسار.", "0° Haut, 90° Droite, 180° Bas, -90° Gauche.", "0° Up, 90° Right, 180° Down, -90° Left.")
                ),
                goalStatement = lt(
                    "سأتمكن من توجيه الكائن نحو أي اتجاه رئيسي باستخدام «اتجه نحو».",
                    "Je serai capable d'orienter le lutin avec « S'orienter à ».",
                    "I will be able to point a sprite in any cardinal direction using Point in Direction."
                ),
                conceptSummary = lt(
                    "تخيل بوصلة: 0° شمال (أعلى)، 90° شرق (يمين)، 180° جنوب (أسفل)، -90° غرب (يسار).",
                    "Boussole : 0° Nord (Haut), 90° Est (Droite), 180° Sud (Bas), -90° Ouest (Gauche).",
                    "Compass: 0° Up, 90° Right, 180° Down, -90° Left."
                ),
                iDoDemoTitle = lt("جولة البوصلة الأربعة", "Tour de la boussole", "Four-Point Compass Tour"),
                iDoPreset = StagePreset.OPEN_STUDIO,
                iDoScripts = listOf(
                    scriptOf("sam_bot", blk(BlockType.ON_GREEN_FLAG), blk(BlockType.POINT_DIRECTION, 0), blk(BlockType.MOVE_STEPS, 40), blk(BlockType.POINT_DIRECTION, -90), blk(BlockType.MOVE_STEPS, 40))
                ),
                iDoNarration = lt("اتجه 0° وصعد للأعلى 40، ثم اتجه -90° ومشى لليسار 40!", "Orientation 0° puis haut, ensuite -90° puis gauche !", "Pointed 0° (Up) moved 40, then -90° (Left) moved 40!"),
                weDoActivity = GuidedActivity(
                    type = GuidedActivityType.PREDICT_OUTPUT,
                    prompt = lt("إذا نفّذ الروبوت: «اتجه نحو 180°» ثم «تحرك 50»، فأين يتحرك؟", "Si le robot fait « S'orienter à 180° » puis « Avancer 50 », où va-t-il ?", "If robot runs 'Point 180°' then 'Move 50', which way does it move?"),
                    items = listOf(
                        lt("نحو الأسفل 50 خطوة", "Vers le bas de 50 pas", "50 steps Down"),
                        lt("نحو الأعلى 50 خطوة", "Vers le haut de 50 pas", "50 steps Up"),
                        lt("نحو اليمين 50 خطوة", "Vers la droite de 50 pas", "50 steps Right")
                    ),
                    correctOptionIndex = 0,
                    hints = listOf(
                        lt("تلميح ١: 0° للأعلى و180° عكسه تماماً.", "Indice 1 : 0° est en haut, 180° est l'opposé.", "Hint 1: 0° is Up; 180° is opposite."),
                        lt("تلميح ٢: عكس الأعلى هو الأسفل.", "Indice 2 : L'opposé du haut est le bas.", "Hint 2: Opposite of Up is Down."),
                        lt("تلميح ٣: نحو الأسفل.", "Indice 3 : Vers le bas.", "Hint 3: Down.")
                    )
                ),
                youDoChallenge = LabChallengeSpec(
                    id = "u04_l3_lab",
                    title = lt("بوصلة البطل", "Boussole du champion", "Compass Champion"),
                    prompt = lt("وجّه سامبوت للأعلى (0°) وتحرك 50 خطوة، ثم وجهه لليسار (-90°) وتحرك 40 خطوة.", "Oriente vers le haut (0°) avance 50, puis vers la gauche (-90°) avance 40.", "Point Up (0°) move 50, then point Left (-90°) move 40!"),
                    stagePreset = StagePreset.OPEN_STUDIO,
                    starterScripts = listOf(scriptOf("sam_bot", blk(BlockType.ON_GREEN_FLAG))),
                    allowedBlocks = listOf(BlockType.ON_GREEN_FLAG, BlockType.POINT_DIRECTION, BlockType.MOVE_STEPS),
                    rules = listOf(BehaviorRule.PrimarySpriteEndedNear(-40f, 50f, 10f), BehaviorRule.PrimarySpriteDirection(-90f)),
                    hint = lt("اتجه نحو 0 ← تحرك 50 ← اتجه نحو -90 ← تحرك 40.", "S'orienter 0 → Avancer 50 → S'orienter -90 → Avancer 40.", "Point 0 → Move 50 → Point -90 → Move 40.")
                ),
                exitQuiz = QuizQuestion(
                    prompt = lt("أي زاوية تجعل الكائن ينظر إلى الأعلى؟", "Quel angle oriente vers le haut ?", "Which heading points straight Up?"),
                    options = listOf(lt("0°", "0°", "0°"), lt("180°", "180°", "180°")),
                    correctIndex = 0,
                    explanation = lt("0° دائماً للأعلى!", "0° toujours vers le haut !", "0° is always straight Up!")
                ),
                remediation = RemediationPackage(
                    supportTip = lt("تخيّل ساعة الحائط: 12 في الأعلى هي 0°، 3 يميناً هي 90°، 6 أسفل هي 180°، 9 يساراً هي -90°.", "Horloge : 12h = 0°, 3h = 90°, 6h = 180°, 9h = -90°.", "Think of a clock: 12 = 0°, 3 = 90°, 6 = 180°, 9 = -90°!"),
                    practicePrompt = lt("على ساعة البوصلة، ما قيمة الزاوية عند الساعة 6 (أسفل)؟", "Quelle valeur à 6h (en bas) ?", "What heading is at 6 o'clock (Down)?"),
                    practiceOptions = listOf(lt("180°", "180°", "180°"), lt("0°", "0°", "0°")),
                    practiceCorrectIndex = 0,
                    alternativeQuiz = QuizQuestion(
                        prompt = lt("ما الاتجاه المعاكس لـ 90° (اليمين)؟", "Quelle direction est opposée à 90° (droite) ?", "What heading is opposite to 90° (Right)?"),
                        options = listOf(lt("-90° (اليسار)", "-90° (Gauche)", "-90° (Left)"), lt("0° (الأعلى)", "0° (Haut)", "0° (Up)")),
                        correctIndex = 0,
                        explanation = lt("أحسنت! -90° نحو اليسار.", "Bravo ! -90° vers la gauche.", "Right! -90° points Left.")
                    )
                )
            )
        )
    )
}
