package com.example.domain.curriculum

import com.example.domain.engine.BehaviorRule
import com.example.domain.engine.BlockType
import com.example.domain.engine.ConditionType
import com.example.domain.engine.StagePreset
import com.example.i18n.lt

object CurriculumUnits9To12 {
    val units: List<LearningUnit> = listOf(unit9(), unit10(), unit11(), unit12())

    private fun unit9() = LearningUnit(
        id = "unit_09",
        number = 9,
        title = lt("الشروط: إذا / إذا وإلا", "Conditions : Si / Si ... Sinon", "Conditionals: If / If-Else"),
        subtitle = lt("اتخاذ القرارات الذكية بمسارين مختلفين", "Prendre des décisions avec deux branches", "Make smart two-branch decisions in code"),
        conceptId = "conditionals",
        conceptName = lt("الجمل الشرطية (If / If-Else)", "Instructions conditionnelles", "If / If-Else Branching"),
        lessons = listOf(
            Lesson(
                id = "u09_l1", unitId = "unit_09", orderInUnit = 1, durationMinutes = 12,
                title = lt("القرار البسيط: إذا تحقق الشرط", "Décision simple : Si ... Alors", "Simple Decision: If ... Then"),
                recallQuestion = QuizQuestion(
                    prompt = lt("ما القيمتان اللتان يرجعهما أي شرط منطقي؟", "Quelles sont les deux réponses possibles d'une condition ?", "What two answers can any condition return?"),
                    options = listOf(lt("صحيح أو خطأ (True / False)", "Vrai ou Faux", "True or False"), lt("أحمر أو أزرق", "Rouge ou Bleu", "Red or Blue")),
                    correctIndex = 0,
                    explanation = lt("الشروط دائماً منطقية: صحيح أو خطأ!", "Une condition est toujours Vrai ou Faux !", "Conditions are always boolean: True or False!")
                ),
                goalStatement = lt("سأتمكن من تنفيذ إجراء خاص فقط عند تحقق شرط معين.", "Je serai capable d'exécuter une action uniquement si une condition est vraie.", "I will be able to run actions only when a condition is True."),
                conceptSummary = lt("لبنة «إذا <شرط>» تشبه حارس بوابة: تسمح بتنفيذ ما بداخلها فقط إذا كانت الإجابة «نعم»!", "« Si <condition> » est un gardien : il exécute les blocs seulement si c'est Vrai !", "'If <condition>' acts like a gatekeeper: blocks inside run only when True!"),
                iDoDemoTitle = lt("حارس الطاقة والمصباح", "Contrôle de lampe conditionnel", "Conditional Lamp Check"),
                iDoPreset = StagePreset.SCIENCE_LAMP,
                iDoScripts = listOf(
                    scriptOf("nova_bot", blk(BlockType.ON_GREEN_FLAG), blk(BlockType.IF_THEN, cond = cond(ConditionType.VAR_EQUALS, varName = "power", threshold = 1), children = listOf(blk(BlockType.SET_LAMP, 1), blk(BlockType.SAY, 2, text = "الطاقة متوفرة!"))))
                ),
                iDoNarration = lt("بما أن المتغير power = 1، تحقق الشرط فأضاء المصباح!", "Comme power = 1, la condition est vraie et la lampe s'allume !", "Since power = 1, the condition was True and the lamp lit up!"),
                weDoActivity = GuidedActivity(
                    type = GuidedActivityType.PREDICT_OUTPUT,
                    prompt = lt("المتغير power يساوي 0. والبرنامج يقول: إذا <power = 1> { شغّل المصباح }. ماذا يحدث للمصباح؟", "power = 0. Programme : Si <power = 1> { Allumer lampe }. Que fait la lampe ?", "power = 0. Script: If <power = 1> { Turn lamp ON }. What happens?"),
                    items = listOf(lt("يبقى مطفأً لأن الشرط غير متحقق", "Reste éteinte car condition fausse", "Stays OFF because condition is False"), lt("يضيء فوراً", "S'allume", "Turns ON")),
                    correctOptionIndex = 0,
                    hints = listOf(
                        lt("تلميح ١: هل 0 يساوي 1؟", "Indice 1 : 0 est-il égal à 1 ?", "Hint 1: Does 0 equal 1?"),
                        lt("تلميح ٢: لا، إذن لا يُنفذ ما داخل «إذا».", "Indice 2 : Non, donc le « Si » est ignoré.", "Hint 2: No, so the If body is skipped."),
                        lt("تلميح ٣: يبقى مطفأً.", "Indice 3 : Elle reste éteinte.", "Hint 3: Stays OFF.")
                    )
                ),
                youDoChallenge = LabChallengeSpec(
                    id = "u09_l1_lab",
                    title = lt("مفتاح المصباح الآمن", "Interrupteur sécurisé", "Safe Lamp Switch"),
                    prompt = lt("برمج نوفابوت ليشغّل المصباح فقط باستخدام لبنة «إذا» عندما تكون الطاقة 1.", "Allume la lampe avec un bloc « Si » quand power = 1.", "Use 'If' to turn the lamp ON when power equals 1 and announce it!"),
                    stagePreset = StagePreset.SCIENCE_LAMP,
                    starterScripts = listOf(scriptOf("nova_bot", blk(BlockType.ON_GREEN_FLAG))),
                    allowedBlocks = listOf(BlockType.ON_GREEN_FLAG, BlockType.IF_THEN, BlockType.SET_LAMP, BlockType.SAY),
                    rules = listOf(BehaviorRule.UsedBlockType(BlockType.IF_THEN), BehaviorRule.LampToggled(1)),
                    hint = lt("إذا <power = 1> { شغّل المصباح، قل أضاء! }.", "Si <power = 1> { Allumer lampe, Dire Allumé ! }.", "If <power = 1> { Turn lamp ON, Say Lit! }.")
                ),
                exitQuiz = QuizQuestion(
                    prompt = lt("متى ينفّذ الحاسوب اللبنات الموجودة داخل «إذا»؟", "Quand exécute-t-on le contenu d'un bloc « Si » ?", "When does the computer run blocks inside 'If'?"),
                    options = listOf(lt("عندما يكون الشرط صحيحاً فقط", "Seulement quand la condition est vraie", "Only when the condition is True"), lt("في كل الحالات حتى لو كان خطأ", "Même si c'est faux", "Even when False")),
                    correctIndex = 0,
                    explanation = lt("نعم، فقط عند تحقق الشرط!", "Oui, uniquement quand c'est vrai !", "Yes, only when True!")
                ),
                remediation = RemediationPackage(
                    supportTip = lt("«إذا أمطرت السماء، افتح المظلة». وإذا لم تمطر، تتجاوز فتح المظلة!", "« S'il pleut, ouvre le parapluie. » Sinon tu ne l'ouvres pas !", "'If it rains, open umbrella.' If sunny, skip it!"),
                    practicePrompt = lt("إذا كانت السماء صافية، هل تفتح المظلة في القاعدة السابقة؟", "S'il fait beau, ouvres-tu le parapluie ?", "If it is sunny, do you open the umbrella?"),
                    practiceOptions = listOf(lt("لا", "Non", "No"), lt("نعم", "Oui", "Yes")),
                    practiceCorrectIndex = 0,
                    alternativeQuiz = QuizQuestion(
                        prompt = lt("إذا أردنا تشغيل الصوت فقط عند تحقق شرط، أي لبنة نختار؟", "Quel bloc pour jouer un son sous condition ?", "Which block runs sound conditionally?"),
                        options = listOf(lt("إذا تحقق الشرط", "Si condition alors", "If condition then"), lt("كرّر للأبد", "Répéter toujours", "Repeat")),
                        correctIndex = 0,
                        explanation = lt("ممتاز!", "Super !", "Great!")
                    )
                )
            ),
            Lesson(
                id = "u09_l2", unitId = "unit_09", orderInUnit = 2, durationMinutes = 13,
                title = lt("الاختيار بين مسارين: إذا وإلا", "Deux chemins : Si ... Sinon", "Two Paths: If ... Else"),
                recallQuestion = QuizQuestion(
                    prompt = lt("ماذا تفعل «إذا» عندما يكون الشرط خطأ؟", "Que fait « Si » quand la condition est fausse ?", "What does 'If' do when False?"),
                    options = listOf(lt("تتخطى ما بداخلها", "Elle saute son contenu", "Skips its body"), lt("تتوقف اللعبة", "Arrête tout", "Crashes")),
                    correctIndex = 0,
                    explanation = lt("تتخطاه وتكمل ما بعده.", "Elle passe à la suite.", "It skips it and continues.")
                ),
                goalStatement = lt("سأتمكن من برمجة قرار ببديلين باستخدام «إذا ... وإلا».", "Je serai capable de programmer deux choix avec « Si ... Sinon ».", "I will be able to code two-way decisions using 'If ... Else'."),
                conceptSummary = lt("«إذا <شرط> وإلا» تضمن حدوث أحد أمرين: المسار الأول إذا كان الشرط صحيحاً، ومسار «وإلا» إذا كان خطأ!", "« Si <condition> sinon » choisit entre deux branches : une si Vrai, l'autre si Faux !", "'If <condition> else' picks between two branches: Then-branch if True, Else-branch if False!"),
                iDoDemoTitle = lt("مصباح ذكي يعمل حسب الطاقة", "Lampe intelligente avec Si/Sinon", "Smart Lamp with If/Else"),
                iDoPreset = StagePreset.SCIENCE_LAMP,
                iDoScripts = listOf(
                    scriptOf("nova_bot", blk(BlockType.ON_GREEN_FLAG), blk(BlockType.SET_VAR, 0, text = "power"), blk(BlockType.IF_ELSE, cond = cond(ConditionType.VAR_EQUALS, varName = "power", threshold = 1), children = listOf(blk(BlockType.SET_LAMP, 1), blk(BlockType.SAY, 2, text = "مضاء!")), elseChildren = listOf(blk(BlockType.SET_LAMP, 0), blk(BlockType.SAY, 2, text = "لا توجد طاقة!"))))
                ),
                iDoNarration = lt("لأن الطاقة 0، ذهب البرنامج فوراً إلى فرع «وإلا» وأخبرنا «لا توجد طاقة!».", "Comme power = 0, le programme va dans « Sinon » !", "Since power = 0, execution took the Else branch!"),
                weDoActivity = GuidedActivity(
                    type = GuidedActivityType.COMPLETE_MISSING,
                    prompt = lt("إذا <النتيجة > 5> قل «ممتاز!» وإلا قل «حاول مجدداً». النتيجة الحالية = 3. ماذا سيقول؟", "Si <score > 5> Dire « Bravo » sinon Dire « Réessaie ». score = 3. Que dit-il ?", "If <score > 5> Say 'Awesome!' else Say 'Try again'. score = 3. Output?"),
                    items = listOf(lt("حاول مجدداً (فرع وإلا)", "Réessaie (branche Sinon)", "Try again (Else branch)"), lt("ممتاز!", "Bravo !", "Awesome!")),
                    correctOptionIndex = 0,
                    hints = listOf(
                        lt("تلميح ١: هل 3 أكبر من 5؟", "Indice 1 : 3 est-il > 5 ?", "Hint 1: Is 3 > 5?"),
                        lt("تلميح ٢: لا، إذن يُنفذ فرع «وإلا».", "Indice 2 : Non, donc on prend Sinon.", "Hint 2: No, so Else runs."),
                        lt("تلميح ٣: الخيار الأول.", "Indice 3 : Première option.", "Hint 3: First option.")
                    )
                ),
                youDoChallenge = LabChallengeSpec(
                    id = "u09_l2_lab",
                    title = lt("مختبر المصباح الذكي", "Labo Lampe Si/Sinon", "Smart Lamp If/Else Lab"),
                    prompt = lt("استخدم «إذا وإلا»: إذا <المصباح مضاء> أطفئه، وإلا شغّله!", "Utilise « Si ... Sinon » : Si <Lampe allumée> éteins-la, sinon allume-la !", "Use If/Else: If <Lamp is ON> turn it OFF, else turn it ON!"),
                    stagePreset = StagePreset.SCIENCE_LAMP,
                    starterScripts = listOf(scriptOf("nova_bot", blk(BlockType.ON_GREEN_FLAG))),
                    allowedBlocks = listOf(BlockType.ON_GREEN_FLAG, BlockType.IF_ELSE, BlockType.SET_LAMP, BlockType.SAY),
                    rules = listOf(BehaviorRule.UsedBlockType(BlockType.IF_ELSE), BehaviorRule.LampToggled(1)),
                    hint = lt("اختر شرط <المصباح مضاء>: في الفرع الأول أطفئ المصباح، وفي فرع وإلا شغّله.", "Condition <Lampe allumée> : dans Alors éteindre, dans Sinon allumer.", "Condition <Lamp is ON>: Then turn OFF, Else turn ON.")
                ),
                exitQuiz = QuizQuestion(
                    prompt = lt("هل يمكن تنفيذ فرعي «إذا» و«وإلا» معاً في نفس المرة؟", "Peut-on exécuter Alors ET Sinon en une seule passe ?", "Can BOTH the If and Else branches run on the same check?"),
                    options = listOf(lt("لا، يُنفذ أحدهما فقط حسب الشرط", "Non, un seul des deux selon la condition", "No, only one runs depending on the condition"), lt("نعم دائماً", "Oui toujours", "Yes always")),
                    correctIndex = 0,
                    explanation = lt("دائماً مسار واحد فقط من الاثنين!", "Toujours un seul des deux chemins !", "Always one path or the other, never both!")
                ),
                remediation = RemediationPackage(
                    supportTip = lt("مثل مفترق طرق: إما تذهب يميناً أو يساراً، لا يمكن المشي في الطريقين معاً!", "Comme un carrefour : soit à droite, soit à gauche !", "Like a fork in the road: take left OR right, never both at once!"),
                    practicePrompt = lt("في «إذا <نجحت> افرح، وإلا تدرّب»، كم فرعاً سيُنفذ بعد الامتحان؟", "Combien de branches s'exécutent ?", "How many branches run after an exam?"),
                    practiceOptions = listOf(lt("فرع واحد فقط", "Une seule branche", "Only one branch"), lt("فرعان", "Les deux", "Both")),
                    practiceCorrectIndex = 0,
                    alternativeQuiz = QuizQuestion(
                        prompt = lt("متى نختار «إذا وإلا» بدل «إذا»؟", "Quand préférer « Si ... Sinon » à « Si » ?", "When use 'If...Else' instead of 'If'?"),
                        options = listOf(lt("عندما نريد فعلاً بديلاً إذا لم يتحقق الشرط", "Quand il faut une action alternative si faux", "When we need an alternative action if False"), lt("عندما لا نريد شروطاً", "Sans condition", "Without conditions")),
                        correctIndex = 0,
                        explanation = lt("أحسنت!", "Exact !", "Well done!")
                    )
                )
            ),
            Lesson(
                id = "u09_l3", unitId = "unit_09", orderInUnit = 3, durationMinutes = 13,
                title = lt("دمج الشروط مع الحلقات", "Conditions dans les boucles", "Conditionals Inside Loops"),
                recallQuestion = QuizQuestion(
                    prompt = lt("ما فائدة «وإلا»؟", "À quoi sert « Sinon » ?", "What does 'Else' do?"),
                    options = listOf(lt("تحدد ما يحدث عندما يكون الشرط خطأ", "Définit l'action quand la condition est fausse", "Defines what runs when condition is False"), lt("تمسح المتغيرات", "Efface les variables", "Clears variables")),
                    correctIndex = 0,
                    explanation = lt("ممتاز!", "Bravo !", "Awesome!")
                ),
                goalStatement = lt("سأتمكن من وضع شرط داخل حلقة لفحص البيئة في كل خطوة.", "Je serai capable de placer une condition dans une boucle.", "I will be able to place conditionals inside loops to inspect every step."),
                conceptSummary = lt("وضع «إذا/وإلا» داخل «كرّر» يجعل الكائن يفحص كل خطوة: إذا لمس نجمة يجمعها، وإلا يواصل البحث!", "Mettre Si/Sinon dans Répéter permet de réagir à chaque pas !", "Nesting If/Else inside Repeat lets the sprite check and react at every single step!"),
                iDoDemoTitle = lt("فحص النجوم والهدف معاً", "Vérifier étoiles et arrivée en boucle", "Checking Stars & Goal in Loop"),
                iDoPreset = StagePreset.MAZE_BASIC,
                iDoScripts = listOf(
                    scriptOf("sam_bot", blk(BlockType.ON_GREEN_FLAG), blk(BlockType.REPEAT, 6, children = listOf(blk(BlockType.MOVE_STEPS, 20), blk(BlockType.IF_ELSE, cond = cond(ConditionType.TOUCHING_GOAL), children = listOf(blk(BlockType.SAY, 2, text = "وصلت!"), blk(BlockType.PLAY_BEEP, 5)), elseChildren = listOf(blk(BlockType.NEXT_COSTUME))))))
                ),
                iDoNarration = lt("في كل خطوة يبدل المظهر، وعند البوابة يحتفل بالوصول!", "À chaque pas il change de costume, et au portail il célèbre !", "Every step swaps costume until reaching the portal where it celebrates!"),
                weDoActivity = GuidedActivity(
                    type = GuidedActivityType.ORDER_STEPS,
                    prompt = lt("رتب منطق روبوت يبحث عن هدف في حلقة:", "Ordonne la logique du robot chercheur :", "Order the logic of a goal-seeking robot:"),
                    items = listOf(lt("1) كرّر 6 مرات:", "1) Répéter 6 fois :", "1) Repeat 6 times:"), lt("2) تحرّك 20 خطوة", "2) Avancer de 20 pas", "2) Move 20 steps"), lt("3) إذا <ملامس للهدف> قل فزت!", "3) Si <Touche l'arrivée> Dire Gagné !", "3) If <Touching goal> Say Won!")),
                    correctOrderIndices = listOf(0, 1, 2),
                    hints = listOf(
                        lt("تلميح ١: الحلقة تحيط بالحركة والفحص.", "Indice 1 : La boucle entoure mouvement et test.", "Hint 1: Loop wraps movement and check."),
                        lt("تلميح ٢: يتحرك ثم يفحص.", "Indice 2 : Il avance puis vérifie.", "Hint 2: Move then check."),
                        lt("تلميح ٣: 1 ← 2 ← 3.", "Indice 3 : 1 → 2 → 3.", "Hint 3: 1 → 2 → 3.")
                    )
                ),
                youDoChallenge = LabChallengeSpec(
                    id = "u09_l3_lab",
                    title = lt("مستكشف المتاهة الشرطي", "Explorateur conditionnel", "Conditional Maze Explorer"),
                    prompt = lt("استخدم حلقة + شرط للوصول للبوابة في المتاهة والاحتفال بالصوت أو الكلام!", "Utilise boucle + condition pour atteindre le portail et fêter !", "Combine a Repeat loop and If/If-Else to reach the maze goal and celebrate!"),
                    stagePreset = StagePreset.MAZE_BASIC,
                    starterScripts = listOf(scriptOf("sam_bot", blk(BlockType.ON_GREEN_FLAG))),
                    allowedBlocks = listOf(BlockType.ON_GREEN_FLAG, BlockType.REPEAT, BlockType.MOVE_STEPS, BlockType.IF_THEN, BlockType.IF_ELSE, BlockType.SAY, BlockType.PLAY_BEEP),
                    rules = listOf(BehaviorRule.ReachedGoal, BehaviorRule.UsedBlockType(BlockType.REPEAT), BehaviorRule.SpriteSpoke("sam_bot", 1)),
                    hint = lt("كرر 6 { تحرك 20، إذا <ملامس للهدف> { قل وصلت! } }.", "Répéter 6 { Avancer 20, Si <Touche l'arrivée> { Dire Arrivé ! } }.", "Repeat 6 { Move 20, If <Touching goal> { Say Reached! } }.")
                ),
                exitQuiz = QuizQuestion(
                    prompt = lt("ما فائدة وضع الشرط داخل الحلقة؟", "Pourquoi mettre une condition dans une boucle ?", "Why place a conditional inside a loop?"),
                    options = listOf(lt("لإعادة فحص الشرط مع كل حركة جديدة", "Pour revérifier la condition à chaque pas", "To re-check the condition on every step"), lt("لتشغيل الشرط مرة واحدة قبل البدء", "Pour tester avant de bouger", "To check once before moving")),
                    correctIndex = 0,
                    explanation = lt("ممتاز! هكذا تعمل محركات الألعاب الحقيقية.", "Bravo ! C'est ainsi que marchent les jeux.", "Awesome! That's how real game loops work.")
                ),
                remediation = RemediationPackage(
                    supportTip = lt("لو وضعت الشرط خارج الحلقة سيفحص مرة واحدة فقط وينسى باقي الخطوات!", "Hors de la boucle, il ne vérifie qu'une seule fois !", "Outside the loop, it checks only once and misses future steps!"),
                    practicePrompt = lt("كم مرة يُفحص الشرط داخل «كرّر 5»؟", "Combien de fois est testée la condition dans Répéter 5 ?", "How many times is a condition tested inside Repeat 5?"),
                    practiceOptions = listOf(lt("5 مرات", "5 fois", "5 times"), lt("مرة واحدة", "1 fois", "1 time")),
                    practiceCorrectIndex = 0,
                    alternativeQuiz = QuizQuestion(
                        prompt = lt("عند دمج التكرار والشرط يصبح الكائن:", "En combinant boucle et condition, le lutin devient :", "Combining loops and conditionals makes a sprite:"),
                        options = listOf(lt("متيقظاً يراقب كل خطوة", "Vigilant à chaque étape", "Alert at every step"), lt("ثابتاً لا يتحرك", "Immobile", "Frozen")),
                        correctIndex = 0,
                        explanation = lt("رائع!", "Super !", "Great!")
                    )
                )
            )
        )
    )

    private fun unit10() = LearningUnit(
        id = "unit_10",
        number = 10,
        title = lt("المتغيرات والنقاط والمؤقت", "Variables, Score et Chrono", "Variables, Score & Timer"),
        subtitle = lt("احفظ النقاط وقِس الزمن في ألعابك", "Garde les points et mesure le temps dans tes jeux", "Track player score and time in your games"),
        conceptId = "variables",
        conceptName = lt("المتغيرات والعدادات والمؤقت", "Variables, compteurs et chronomètre", "Variables, Counters & Timer"),
        lessons = listOf(
            Lesson(
                id = "u10_l1", unitId = "unit_10", orderInUnit = 1, durationMinutes = 11,
                title = lt("ما هو المتغير؟ (صندوق الذاكرة)", "Qu'est-ce qu'une variable ?", "What is a Variable?"),
                recallQuestion = QuizQuestion(
                    prompt = lt("أين تحفظ اللعبة عدد النجوم التي جمعتها؟", "Où le jeu garde-t-il ton nombre de points ?", "Where does a game remember your points?"),
                    options = listOf(lt("في متغير (مثل score)", "Dans une variable (score)", "In a variable (like score)"), lt("في سلك السماعة", "Dans le haut-parleur", "In the speaker")),
                    correctIndex = 0,
                    explanation = lt("المتغير صندوق يحفظ رقماً يتغير أثناء اللعب!", "Une variable est une boîte mémoire pour un nombre !", "A variable is a labeled box holding a changing number!")
                ),
                goalStatement = lt("سأتمكن من تهيئة متغير النقاط وتغييره بالزيادة.", "Je serai capable d'initialiser et d'augmenter une variable de score.", "I will be able to initialize a score variable and increase it."),
                conceptSummary = lt("«اجعل [score] = 0» تصفر العداد بداية اللعبة، و«غيّر [score] بمقدار 1» تضيف نقطة كلما ربحت!", "« Mettre [score] à 0 » initialise, « Ajouter 1 à [score] » augmente le compteur !", "'Set [score] to 0' resets at start; 'Change [score] by 1' adds a point!"),
                iDoDemoTitle = lt("عداد النقاط التلقائي", "Compteur de points automatique", "Automatic Score Counter"),
                iDoPreset = StagePreset.STAR_COLLECTOR,
                iDoScripts = listOf(
                    scriptOf("sam_bot", blk(BlockType.ON_GREEN_FLAG), blk(BlockType.SET_VAR, 0, text = "score"), blk(BlockType.REPEAT, 3, children = listOf(blk(BlockType.MOVE_STEPS, 40), blk(BlockType.IF_THEN, cond = cond(ConditionType.TOUCHING_STAR), children = listOf(blk(BlockType.COLLECT_STAR), blk(BlockType.CHANGE_VAR, 1, text = "score"))))))
                ),
                iDoNarration = lt("شاهد لوحة المتغيرات أعلى المسرح: ترتفع النقاط من 0 إلى 1 ثم 2 ثم 3!", "Regarde le compteur en haut : score monte 0 → 1 → 2 → 3 !", "Watch the stage HUD: score climbs 0 → 1 → 2 → 3!"),
                weDoActivity = GuidedActivity(
                    type = GuidedActivityType.PREDICT_OUTPUT,
                    prompt = lt("اجعل [score] = 0 ← غيّر [score] بمقدار 2 ← غيّر [score] بمقدار 3. كم تصبح قيمة score؟", "Mettre score à 0, Ajouter 2, Ajouter 3. Valeur finale ?", "Set score to 0, Change by 2, Change by 3. Final score?"),
                    items = listOf(lt("5", "5", "5"), lt("3", "3", "3"), lt("2", "2", "2")),
                    correctOptionIndex = 0,
                    hints = listOf(
                        lt("تلميح ١: تبدأ من 0 ثم تضيف 2.", "Indice 1 : 0 + 2 = 2.", "Hint 1: 0 + 2 = 2."),
                        lt("تلميح ٢: ثم تضيف 3 إلى 2.", "Indice 2 : 2 + 3 = ?", "Hint 2: 2 + 3 = ?"),
                        lt("تلميح ٣: الجواب 5.", "Indice 3 : 5.", "Hint 3: 5.")
                    )
                ),
                youDoChallenge = LabChallengeSpec(
                    id = "u10_l1_lab",
                    title = lt("لعبة جامع النجوم بالعداد", "Jeu de collecte avec score", "Star Collector with Score"),
                    prompt = lt("اجمع النجوم الثلاث واجعل المتغير score يساوي 3 في النهاية!", "Collecte les 3 étoiles et atteins un score de 3 !", "Collect all 3 stars and make variable 'score' equal 3!"),
                    stagePreset = StagePreset.STAR_COLLECTOR,
                    starterScripts = listOf(scriptOf("sam_bot", blk(BlockType.ON_GREEN_FLAG), blk(BlockType.SET_VAR, 0, text = "score"))),
                    allowedBlocks = listOf(BlockType.ON_GREEN_FLAG, BlockType.SET_VAR, BlockType.CHANGE_VAR, BlockType.REPEAT, BlockType.MOVE_STEPS, BlockType.IF_THEN, BlockType.COLLECT_STAR, BlockType.PLAY_BEEP),
                    rules = listOf(BehaviorRule.MinStarsCollected(3), BehaviorRule.VariableEquals("score", 3)),
                    hint = lt("داخل الحلقة: تحرك 40، إذا <ملامس لنجمة> { التقط النجمة، غيّر [score] بمقدار 1 }.", "Dans Répéter 3 : Avancer 40, Si <Touche étoile> { Collecter, Ajouter 1 à score }.", "Inside Repeat 3: Move 40, If <Touching star> { Collect star, Change score by 1 }.")
                ),
                exitQuiz = QuizQuestion(
                    prompt = lt("لماذا نصفر المتغير score (= 0) عند نقر العلم الأخضر؟", "Pourquoi mettre score à 0 au drapeau vert ?", "Why set score to 0 on Green Flag?"),
                    options = listOf(lt("لتبدأ كل جولة جديدة من الصفر", "Pour recommencer chaque partie à zéro", "So every new game round starts fresh at 0"), lt("لمسح البرنامج", "Pour effacer le code", "To delete the code")),
                    correctIndex = 0,
                    explanation = lt("تصفير المتغيرات في البداية عادة برمجية ممتازة!", "Initialiser au début est une règle d'or !", "Resetting variables on start is a golden coding habit!")
                ),
                remediation = RemediationPackage(
                    supportTip = lt("تخيّل المتغير مثل لوحة نتيجة في مباراة كرة قدم: نبدأ دائماً بـ 0!", "Comme un tableau d'affichage sportif : on commence à 0 !", "Think of a scoreboard in football: every match starts at 0!"),
                    practicePrompt = lt("ماذا نستخدم لإضافة نقطة عند لمس نجمة؟", "Que faire pour ajouter 1 point ?", "Which block adds 1 point?"),
                    practiceOptions = listOf(lt("غيّر [score] بمقدار 1", "Ajouter 1 à [score]", "Change [score] by 1"), lt("اجعل [score] = 0", "Mettre [score] à 0", "Set [score] to 0")),
                    practiceCorrectIndex = 0,
                    alternativeQuiz = QuizQuestion(
                        prompt = lt("لو لم نصفر العداد عند إعادة اللعب، فماذا سيحدث؟", "Que se passe-t-il si on n'initialise pas à 0 ?", "What happens if we forget to reset score to 0?"),
                        options = listOf(lt("تتراكم نقاط الجولة القديمة على الجديدة", "Les anciens points restent ajoutés", "Old points carry over to the new game"), lt("ينكسر المسرح", "La scène casse", "Stage breaks")),
                        correctIndex = 0,
                        explanation = lt("نعم، سيتبقى الرقم القديم!", "Oui, l'ancien score reste !", "Yes, the old score stays!")
                    )
                )
            ),
            Lesson(
                id = "u10_l2", unitId = "unit_10", orderInUnit = 2, durationMinutes = 12,
                title = lt("شرط الفوز بالمتغيرات", "Condition de victoire par score", "Winning with Variable Conditions"),
                recallQuestion = QuizQuestion(
                    prompt = lt("ما الفرق بين «اجعل المتغير = 1» و«غيّر المتغير بمقدار 1»؟", "Différence entre Mettre à 1 et Ajouter 1 ?", "Difference between Set to 1 and Change by 1?"),
                    options = listOf(lt("الأولى تثبته عند 1، والثانية تزيده بـ 1", "Mettre fixe à 1 ; Ajouter augmente de 1", "Set fixes at 1; Change adds 1"), lt("لا فرق", "Aucune différence", "No difference")),
                    correctIndex = 0,
                    explanation = lt("رائع!", "Parfait !", "Awesome!")
                ),
                goalStatement = lt("سأتمكن من فحص قيمة المتغير لإعلان الفوز في اللعبة.", "Je serai capable de tester la valeur d'une variable pour annoncer la victoire.", "I will be able to check a variable condition to trigger a win state."),
                conceptSummary = lt("يمكننا الجمع بين المتغيرات والشروط: إذا <score > 2> ← قل «بطل النجوم!».", "On combine variable et condition : Si <score > 2> → Dire « Champion ! ».", "Combine variables & conditionals: If <score > 2> → Say 'Star Champion!'."),
                iDoDemoTitle = lt("الفوز عند جمع 3 نقاط", "Gagner à 3 points", "Win Trigger at Score 3"),
                iDoPreset = StagePreset.STAR_COLLECTOR,
                iDoScripts = listOf(
                    scriptOf("sam_bot", blk(BlockType.ON_GREEN_FLAG), blk(BlockType.SET_VAR, 0, text = "score"), blk(BlockType.REPEAT, 3, children = listOf(blk(BlockType.MOVE_STEPS, 40), blk(BlockType.COLLECT_STAR), blk(BlockType.CHANGE_VAR, 1, text = "score"))), blk(BlockType.IF_THEN, cond = cond(ConditionType.VAR_GREATER_THAN, varName = "score", threshold = 2), children = listOf(blk(BlockType.SAY, 2, text = "فوز!"), blk(BlockType.PLAY_BEEP, 5))))
                ),
                iDoNarration = lt("بعد جمع النجوم الثلاث تحقق الشرط score > 2 فاحتفل الروبوت بالفوز!", "À 3 points, score > 2 devient vrai et le robot fête !", "At 3 points, score > 2 became True and the robot celebrated!"),
                weDoActivity = GuidedActivity(
                    type = GuidedActivityType.PREDICT_OUTPUT,
                    prompt = lt("score = 2. الشرط هو <score > 2>. هل يتحقق الشرط؟", "score = 2. La condition <score > 2> est-elle vraie ?", "score = 2. Is <score > 2> True?"),
                    items = listOf(lt("لا، لأن 2 ليست أكبر من 2", "Non, car 2 n'est pas strictement > 2", "No, because 2 is not greater than 2"), lt("نعم", "Oui", "Yes")),
                    correctOptionIndex = 0,
                    hints = listOf(
                        lt("تلميح ١: علامة > تعني أكبر تماماً.", "Indice 1 : > signifie strictement plus grand.", "Hint 1: > means strictly greater than."),
                        lt("تلميح ٢: 2 تساوي 2 وليست أكبر منها.", "Indice 2 : 2 est égal à 2.", "Hint 2: 2 equals 2."),
                        lt("تلميح ٣: لا، الجواب الأول.", "Indice 3 : Non, première option.", "Hint 3: No, first option.")
                    )
                ),
                youDoChallenge = LabChallengeSpec(
                    id = "u10_l2_lab",
                    title = lt("احتفال النقاط الثلاث", "Célébration aux 3 points", "3-Point Victory Check"),
                    prompt = lt("اجمع 3 نجوم وارفع score إلى 3، ثم استخدم شرطاً على المتغير ليقول الروبوت جملة فوز!", "Atteins score = 3 et utilise une condition sur score pour dire un message de victoire !", "Collect 3 stars (score = 3) and use a variable condition to announce victory!"),
                    stagePreset = StagePreset.STAR_COLLECTOR,
                    starterScripts = listOf(scriptOf("sam_bot", blk(BlockType.ON_GREEN_FLAG), blk(BlockType.SET_VAR, 0, text = "score"))),
                    allowedBlocks = listOf(BlockType.ON_GREEN_FLAG, BlockType.SET_VAR, BlockType.CHANGE_VAR, BlockType.REPEAT, BlockType.MOVE_STEPS, BlockType.COLLECT_STAR, BlockType.IF_THEN, BlockType.SAY, BlockType.PLAY_BEEP),
                    rules = listOf(BehaviorRule.VariableAtLeast("score", 3), BehaviorRule.UsedBlockType(BlockType.IF_THEN), BehaviorRule.SpriteSpoke("sam_bot", 1)),
                    hint = lt("بعد الحلقة أضف: إذا <score > 2> { قل فزت! }.", "Après la boucle : Si <score > 2> { Dire Gagné ! }.", "After the loop: If <score > 2> { Say Victory! }.")
                ),
                exitQuiz = QuizQuestion(
                    prompt = lt("أي شرط يتحقق عندما تصل النقاط إلى 3؟", "Quelle condition est vraie quand score = 3 ?", "Which condition is True when score = 3?"),
                    options = listOf(lt("score = 3 أو score > 2", "score = 3 ou score > 2", "score = 3 or score > 2"), lt("score > 5", "score > 5", "score > 5")),
                    correctIndex = 0,
                    explanation = lt("كلاهما صحيح! ولهذا قد تتعدد الحلول الصحيحة.", "Les deux marchent ! Il existe plusieurs solutions valides.", "Both work! Multiple solutions can be right.")
                ),
                remediation = RemediationPackage(
                    supportTip = lt("للتحقق من وصول العداد لـ 3، تستطيع كتابة <score = 3> أو <score > 2>!", "Pour vérifier 3, <score = 3> ou <score > 2> fonctionnent !", "To check reaching 3, either <score = 3> or <score > 2> works!"),
                    practicePrompt = lt("إذا كان score = 4، هل <score > 2> صحيح؟", "Si score = 4, <score > 2> est-il vrai ?", "If score = 4, is <score > 2> True?"),
                    practiceOptions = listOf(lt("نعم صحيح", "Oui, Vrai", "Yes, True"), lt("لا خطأ", "Non, Faux", "No, False")),
                    practiceCorrectIndex = 0,
                    alternativeQuiz = QuizQuestion(
                        prompt = lt("ماذا نحتاج لصنع نظام مستويات أو فوز في لعبة؟", "Que faut-il pour un système de victoire par score ?", "What builds a score-based win condition?"),
                        options = listOf(lt("متغير + شرط يفحصه", "Variable + Condition qui la teste", "A variable + condition checking it"), lt("الصوت فقط", "Juste le son", "Only audio")),
                        correctIndex = 0,
                        explanation = lt("أحسنت!", "Bravo !", "Great!")
                    )
                )
            ),
            Lesson(
                id = "u10_l3", unitId = "unit_10", orderInUnit = 3, durationMinutes = 12,
                title = lt("المؤقت الزمني (Timer)", "Le Chronomètre (Timer)", "Using the Timer"),
                recallQuestion = QuizQuestion(
                    prompt = lt("كيف نحفظ النتيجة أثناء اللعبة؟", "Comment garder le score pendant le jeu ?", "How do we keep score during a game?"),
                    options = listOf(lt("باستخدام متغير", "Avec une variable", "With a variable"), lt("بالتكرار فقط", "Juste avec Répéter", "Only Repeat")),
                    correctIndex = 0,
                    explanation = lt("صحيح!", "Exact !", "Correct!")
                ),
                goalStatement = lt("سأتمكن من ضبط المؤقت واستخدام الزمن داخل برامجي.", "Je serai capable de réinitialiser le chronomètre et l'utiliser.", "I will be able to reset the timer and trigger events based on elapsed time."),
                conceptSummary = lt("المؤقت يحسب الثواني أثناء الانتظار والحركة. يمكن إعادة ضبطه بـ«أعد ضبط المؤقت» وفحصه بشرط <المؤقت > 2>.", "Le chrono mesure le temps écoulé. « Réinitialiser chrono » le remet à 0.", "The timer tracks elapsed seconds. Reset it with 'Reset timer' and check <Timer > 2>."),
                iDoDemoTitle = lt("سباق ضد المؤقت", "Course contre le chrono", "Race Against the Timer"),
                iDoPreset = StagePreset.OPEN_STUDIO,
                iDoScripts = listOf(
                    scriptOf("sam_bot", blk(BlockType.ON_GREEN_FLAG), blk(BlockType.RESET_TIMER), blk(BlockType.MOVE_STEPS, 40), blk(BlockType.WAIT, 2), blk(BlockType.IF_THEN, cond = cond(ConditionType.TIMER_GREATER_THAN, threshold = 1), children = listOf(blk(BlockType.SAY, 2, text = "انتهى وقت المرحلة!"))))
                ),
                iDoNarration = lt("أعدنا ضبط المؤقت إلى 0، ثم انتظرنا ثانيتين فتحقق الشرط <المؤقت > 1>!", "Chrono à 0, puis attente 2s : <Chrono > 1> devient vrai !", "Reset timer to 0, waited 2s, then <Timer > 1> became True!"),
                weDoActivity = GuidedActivity(
                    type = GuidedActivityType.COMPLETE_MISSING,
                    prompt = lt("نريد إعادة عدّ الزمن من 0 في بداية التحدي. أي لبنة نضعها أولاً؟", "Comment remettre le chrono à 0 au début ?", "How do we restart the timer from 0 at the start?"),
                    items = listOf(lt("أعد ضبط المؤقت", "Réinitialiser chrono", "Reset timer"), lt("انتظر 3 ثوانٍ", "Attendre 3 sec", "Wait 3 sec")),
                    correctOptionIndex = 0,
                    hints = listOf(
                        lt("تلميح ١: ابحث في فئة المتغيرات البرتقالية الداكنة.", "Indice 1 : Regarde dans Variables.", "Hint 1: Look in Variables."),
                        lt("تلميح ٢: أعد ضبط المؤقت.", "Indice 2 : Réinitialiser chrono.", "Hint 2: Reset timer."),
                        lt("تلميح ٣: الخيار الأول.", "Indice 3 : Première option.", "Hint 3: First option.")
                    )
                ),
                youDoChallenge = LabChallengeSpec(
                    id = "u10_l3_lab",
                    title = lt("ساعة التوقيت التفاعلية", "Minuteur interactif", "Interactive Countdown Timer"),
                    prompt = lt("أعد ضبط المؤقت، انتظر ثانيتين على الأقل، ثم تحقق من شرط <المؤقت > 1> ليقول الروبوت انتهى الوقت!", "Réinitialise le chrono, attends 2s+, puis teste <Chrono > 1> pour parler !", "Reset timer, wait 2+ sec, then check <Timer > 1> to say Time's Up!"),
                    stagePreset = StagePreset.OPEN_STUDIO,
                    starterScripts = listOf(scriptOf("sam_bot", blk(BlockType.ON_GREEN_FLAG))),
                    allowedBlocks = listOf(BlockType.ON_GREEN_FLAG, BlockType.RESET_TIMER, BlockType.WAIT, BlockType.IF_THEN, BlockType.SAY, BlockType.PLAY_BEEP),
                    rules = listOf(BehaviorRule.UsedBlockType(BlockType.RESET_TIMER), BehaviorRule.UsedBlockType(BlockType.IF_THEN), BehaviorRule.SpriteSpoke("sam_bot", 1)),
                    hint = lt("أعد ضبط المؤقت ← انتظر 2 ← إذا <المؤقت > 1> { قل انتهى! }.", "Réinitialiser → Attendre 2 → Si <Chrono > 1> { Dire Fini ! }.", "Reset timer → Wait 2 → If <Timer > 1> { Say Done! }.")
                ),
                exitQuiz = QuizQuestion(
                    prompt = lt("ماذا يحدث لقيمة المؤقت عند تنفيذ «انتظر 3 ثوانٍ»؟", "Que devient le chrono après « Attendre 3 sec » ?", "What happens to the timer after 'Wait 3 sec'?"),
                    options = listOf(lt("يزداد بمقدار 3 ثوانٍ", "Il augmente de 3 secondes", "It increases by 3 seconds"), lt("يتناقص دائماً", "Diminue toujours", "Always decreases")),
                    correctIndex = 0,
                    explanation = lt("المؤقت يقيس الزمن المتراكم بالثواني!", "Le chrono compte le temps cumulé !", "The timer counts cumulative seconds!")
                ),
                remediation = RemediationPackage(
                    supportTip = lt("المؤقت مثل ساعة الإيقاف: يبدأ من 0 ويزيد مع الانتظار.", "Le chrono est un chronomètre sportif qui démarre à 0.", "Timer works like a stopwatch starting from 0!"),
                    practicePrompt = lt("إذا أعدنا ضبط المؤقت ثم انتظرنا 1 ثانية ثم 1 ثانية، كم يقرأ المؤقت؟", "Chrono à 0, Attendre 1s, Attendre 1s. Valeur ?", "Reset timer, Wait 1s, Wait 1s. Timer value?"),
                    practiceOptions = listOf(lt("2 ثانية", "2 sec", "2 sec"), lt("0 ثانية", "0 sec", "0 sec")),
                    practiceCorrectIndex = 0,
                    alternativeQuiz = QuizQuestion(
                        prompt = lt("أي لبنة تصفر ساعة الإيقاف في الكود؟", "Quel bloc remet le chrono à zéro ?", "Which block resets the stopwatch?"),
                        options = listOf(lt("أعد ضبط المؤقت", "Réinitialiser chrono", "Reset timer"), lt("تحرك 10", "Avancer 10", "Move 10")),
                        correctIndex = 0,
                        explanation = lt("أحسنت!", "Bravo !", "Awesome!")
                    )
                )
            )
        )
    )

    private fun unit11() = LearningUnit(
        id = "unit_11",
        number = 11,
        title = lt("تصحيح الأخطاء وإرسال الرسائل", "Débogage et Messages diffusés", "Debugging & Broadcast Messages"),
        subtitle = lt("أصلح الأخطاء البرمجية واجعل الكائنات تتحادث", "Corrige les bugs et fais communiquer deux lutins", "Fix bugs and let sprites talk via broadcasts"),
        conceptId = "debugging_broadcast",
        conceptName = lt("تصحيح الأخطاء والبثّ المتزامن", "Débogage et diffusion de messages", "Debugging & Broadcast Messaging"),
        lessons = listOf(
            Lesson(
                id = "u11_l1", unitId = "unit_11", orderInUnit = 1, durationMinutes = 12,
                title = lt("فن تصحيح الأخطاء (Debugging)", "L'art du débogage", "The Art of Debugging"),
                recallQuestion = QuizQuestion(
                    prompt = lt("ما معنى كلمة Bug (خطأ برمجي)؟", "Que signifie « Bug » en programmation ?", "What does 'Bug' mean in coding?"),
                    options = listOf(lt("خطأ في الكود يجعل النتيجة غير صحيحة", "Une erreur dans le code qui fausse le résultat", "A mistake in code causing wrong behavior"), lt("حشرة على الشاشة", "Un insecte réel", "A real insect")),
                    correctIndex = 0,
                    explanation = lt("واكتشافه وإصلاحه يسمى Debugging!", "Le corriger s'appelle le débogage !", "Finding and fixing it is called Debugging!")
                ),
                goalStatement = lt("سأتمكن من تتبع برنامج معطل واكتشاف الخطأ وإصلاحه.", "Je serai capable de repérer et corriger un bug dans un script.", "I will be able to trace a broken script, spot the bug, and fix it."),
                conceptSummary = lt("الأخطاء الشائعة 3: ترتيب مقلوب، رقم مسافة خاطئ، أو اتجاه دوران معكوس. استعمل «خطوة» للعثور عليها!", "3 bugs fréquents : ordre inversé, mauvaise distance ou sens opposé. Utilise Pas à pas !", "3 common bugs: wrong order, wrong number, or reversed turn. Use Step-by-Step to catch them!"),
                iDoDemoTitle = lt("إصلاح متاهة مكسورة", "Réparer un labyrinthe cassé", "Fixing a Buggy Maze Script"),
                iDoPreset = StagePreset.MAZE_TURNS,
                iDoScripts = listOf(
                    scriptOf("sam_bot", blk(BlockType.ON_GREEN_FLAG), blk(BlockType.MOVE_STEPS, 80), blk(BlockType.TURN_LEFT, 90), blk(BlockType.MOVE_STEPS, 110))
                ),
                iDoNarration = lt("كان البرنامج الأصلي يدور يميناً نحو الحافة، فأصلحناها إلى استدارة يساراً 90°!", "L'ancien script tournait à droite ; on l'a corrigé vers la gauche !", "The buggy version turned right into the edge; we fixed it to Turn Left 90°!"),
                weDoActivity = GuidedActivity(
                    type = GuidedActivityType.FIND_BUG,
                    prompt = lt("هذا البرنامج يفترض أن يجمع 3 نجوم لكنه يجمع نجمة واحدة فقط:\n[اجعل score=0] ← [تحرك 40] ← [التقط النجمة] ← [غيّر score بمقدار 1]. ما الناقص؟", "Ce script ne collecte qu'1 étoile sur 3 :\n[Mettre score=0] → [Avancer 40] → [Collecter] → [Ajouter 1 à score]. Quel est le bug ?", "This script only collects 1 of 3 stars:\n[Set score=0] → [Move 40] → [Collect] → [Change score by 1]. What's wrong?"),
                    items = listOf(lt("ينقصه حلقة «كرّر 3 مرات» حول الحركة والالتقاط", "Il manque une boucle « Répéter 3 fois »", "Missing a 'Repeat 3 times' loop around Move & Collect"), lt("لون الروبوت خاطئ", "Mauvaise couleur", "Wrong robot color")),
                    correctOptionIndex = 0,
                    hints = listOf(
                        lt("تلميح ١: توجد 3 نجوم على مسافات 40 خطوة.", "Indice 1 : Il y a 3 étoiles espacées de 40 pas.", "Hint 1: There are 3 stars 40 steps apart."),
                        lt("تلميح ٢: البرنامج ينفذ الحركة مرة واحدة فقط.", "Indice 2 : Le code n'avance qu'une fois.", "Hint 2: Code only runs once."),
                        lt("تلميح ٣: ينقصه «كرّر 3 مرات».", "Indice 3 : Il manque Répéter 3 fois.", "Hint 3: Missing Repeat 3 times.")
                    )
                ),
                youDoChallenge = LabChallengeSpec(
                    id = "u11_l1_lab",
                    title = lt("عيادة إصلاح الكود", "Clinique de débogage", "Debug the Broken Maze"),
                    prompt = lt("البرنامج الجاهز فيه خطأ: يتحرك 40 خطوة فقط ثم يستدير يميناً نحو الجدار! أصلحه ليصل للبوابة.", "Le script de départ a un bug (il avance de 40 et tourne à droite). Corrige-le !", "The starter script has a bug (moves 40 and turns right into a wall). Debug it to reach the goal!"),
                    stagePreset = StagePreset.MAZE_TURNS,
                    starterScripts = listOf(scriptOf("sam_bot", blk(BlockType.ON_GREEN_FLAG), blk(BlockType.MOVE_STEPS, 40), blk(BlockType.TURN_RIGHT, 90), blk(BlockType.MOVE_STEPS, 50))),
                    allowedBlocks = listOf(BlockType.ON_GREEN_FLAG, BlockType.MOVE_STEPS, BlockType.TURN_LEFT, BlockType.TURN_RIGHT),
                    rules = listOf(BehaviorRule.ReachedGoal, BehaviorRule.NoWallHits),
                    hint = lt("عدّل المسافة الأولى إلى 80، بدّل الدوران إلى يسار 90°، والمسافة الثانية إلى 110.", "Mets 80 pas, tourne à gauche 90°, puis avance 110.", "Fix first move to 80, turn left 90°, second move 110.")
                ),
                exitQuiz = QuizQuestion(
                    prompt = lt("ما أول خطوة صحيحة عند وجود خطأ في برنامجك؟", "Premier réflexe face à un bug ?", "First smart step when your code has a bug?"),
                    options = listOf(lt("تشغيله خطوة بخطوة وملاحظة مكان الخطأ", "Exécuter pas à pas pour voir où ça dévie", "Run Step-by-Step and watch where it goes wrong"), lt("حذف التطبيق", "Supprimer l'app", "Delete the app")),
                    correctIndex = 0,
                    explanation = lt("التجربة والملاحظة الهادئة أساس التصحيح!", "Observer calmement pas à pas résout tout !", "Calm observation step-by-step solves any bug!")
                ),
                remediation = RemediationPackage(
                    supportTip = lt("الأخطاء البرمجية ليست فشلاً — كل مبرمج محترف يصحح أخطاءه يومياً!", "Les bugs sont normaux : tout programmeur débugge chaque jour !", "Bugs aren't failure—every pro programmer debugs every day!"),
                    practicePrompt = lt("إذا تحرك الروبوت خطوة قصيرة جداً ولم يصل، ماذا تعدّل؟", "S'il s'arrête trop tôt, que modifier ?", "If the robot stops short of the goal, what do you adjust?"),
                    practiceOptions = listOf(lt("زيادة رقم الخطوات", "Augmenter le nombre de pas", "Increase the step count"), lt("إضافة انتظر", "Ajouter Attendre", "Add Wait")),
                    practiceCorrectIndex = 0,
                    alternativeQuiz = QuizQuestion(
                        prompt = lt("عملية البحث عن الأخطاء وإصلاحها تسمى:", "Chercher et corriger les erreurs s'appelle :", "Finding and fixing errors is called:"),
                        options = listOf(lt("تصحيح الأخطاء (Debugging)", "Débogage", "Debugging"), lt("التلوين", "Coloriage", "Coloring")),
                        correctIndex = 0,
                        explanation = lt("ممتاز!", "Bravo !", "Great!")
                    )
                )
            ),
            Lesson(
                id = "u11_l2", unitId = "unit_11", orderInUnit = 2, durationMinutes = 12,
                title = lt("بثّ الرسائل بين الكائنات", "Messages entre lutins", "Broadcast Messages Between Sprites"),
                recallQuestion = QuizQuestion(
                    prompt = lt("كيف يعرف كائن ثانٍ أن الكائن الأول انتهى من كلامه؟", "Comment un 2e lutin sait que le 1er a fini ?", "How does Sprite 2 know Sprite 1 finished speaking?"),
                    options = listOf(lt("عن طريق إرسال رسالة بثّ (Broadcast)", "Par un message diffusé (Broadcast)", "Via a Broadcast message"), lt("لا يمكنه معرفة ذلك", "Impossible", "Impossible")),
                    correctIndex = 0,
                    explanation = lt("البثّ يربط الشخصيات معاً في وقت مثالي!", "La diffusion synchronise les lutins !", "Broadcasts synchronize multiple sprites cleanly!")
                ),
                goalStatement = lt("سأتمكن من إرسال رسالة بثّ من كائن ليستقبلها كائن آخر ويرد عليها.", "Je serai capable d'envoyer et recevoir des messages entre deux lutins.", "I will be able to send a broadcast from one sprite and react in another sprite."),
                conceptSummary = lt("لبنة «بثّ رسالة [hi]» ترسل إشارة خفية للجميع، والكائن الذي لديه «عندما أستقبل [hi]» يبدأ العمل فوراً!", "« Envoyer à tous [hi] » envoie un signal ; « Quand je reçois [hi] » le capte aussitôt !", "'Broadcast [hi]' sends a signal; 'When I receive [hi]' triggers the other sprite immediately!"),
                iDoDemoTitle = lt("حوار متزامن بين سامبوت وأستروكات", "Dialogue entre SamBot et AstroCat", "Dialogue Between SamBot & AstroCat"),
                iDoPreset = StagePreset.TWO_SPRITES_DIALOGUE,
                iDoScripts = listOf(
                    scriptOf("sam_bot", blk(BlockType.ON_GREEN_FLAG), blk(BlockType.SAY, 2, text = "مرحباً يا قط الفضاء!"), blk(BlockType.BROADCAST, text = "turn")),
                    scriptOf("astro_cat", blk(BlockType.ON_RECEIVE_MESSAGE, text = "turn"), blk(BlockType.SAY, 2, text = "أهلاً سامبوت!"), blk(BlockType.PLAY_BEEP, 4))
                ),
                iDoNarration = lt("تكلّم سامبوت أولاً ثم بثّ رسالة [turn] فاستجاب قط الفضاء فوراً دون تداخل!", "SamBot parle puis diffuse [turn], et AstroCat répond sans chevauchement !", "SamBot spoke first, broadcast [turn], and AstroCat replied right on cue!"),
                weDoActivity = GuidedActivity(
                    type = GuidedActivityType.FIND_BUG,
                    prompt = lt("سامبوت يبثّ رسالة [go]، لكن قط الفضاء لديه «عندما أستقبل [stop]». لماذا لم يرد قط الفضاء؟", "SamBot envoie [go], mais AstroCat attend [stop]. Pourquoi aucune réponse ?", "SamBot broadcasts [go], but AstroCat listens for [stop]. Why no reply?"),
                    items = listOf(lt("يجب أن يتطابق اسم الرسالة في البثّ والاستقبال", "Le nom du message doit être identique", "Broadcast and Receive message names must match"), lt("المسرح صغير", "Scène trop petite", "Stage too small")),
                    correctOptionIndex = 0,
                    hints = listOf(
                        lt("تلميح ١: قارن كلمة [go] بكلمة [stop].", "Indice 1 : Compare [go] et [stop].", "Hint 1: Compare [go] and [stop]."),
                        lt("تلميح ٢: المستقبل ينتظر نفس الاسم تماماً.", "Indice 2 : Il faut exactement le même texte.", "Hint 2: Exact same text is needed."),
                        lt("تلميح ٣: الخيار الأول.", "Indice 3 : Première option.", "Hint 3: First option.")
                    )
                ),
                youDoChallenge = LabChallengeSpec(
                    id = "u11_l2_lab",
                    title = lt("أصدقاء الفضاء المتحاورون", "Dialogue des amis de l'espace", "Space Friends Dialogue"),
                    prompt = lt("برمج سامبوت ليقول جملة ويبثّ رسالة [hello]، وبرمج قط الفضاء ليستقبلها ويرد بكلام!", "SamBot parle et envoie [hello] ; AstroCat le reçoit et répond !", "Make SamBot speak and broadcast [hello], and AstroCat receive it and reply!"),
                    stagePreset = StagePreset.TWO_SPRITES_DIALOGUE,
                    starterScripts = listOf(
                        scriptOf("sam_bot", blk(BlockType.ON_GREEN_FLAG), blk(BlockType.SAY, 2, text = "مرحباً!")),
                        scriptOf("astro_cat", blk(BlockType.ON_RECEIVE_MESSAGE, text = "hello"))
                    ),
                    allowedBlocks = listOf(BlockType.ON_GREEN_FLAG, BlockType.ON_RECEIVE_MESSAGE, BlockType.BROADCAST, BlockType.SAY, BlockType.PLAY_BEEP, BlockType.NEXT_COSTUME),
                    rules = listOf(BehaviorRule.BroadcastSent("hello"), BehaviorRule.SpriteSpoke("sam_bot", 1), BehaviorRule.SpriteSpoke("astro_cat", 1)),
                    hint = lt("في سامبوت أضف «بث رسالة [hello]»، وفي قط الفضاء أضف «قل» تحت «عندما أستقبل [hello]».", "Ajoute Diffuser [hello] à SamBot, et Dire sous Quand je reçois [hello] chez AstroCat.", "Add Broadcast [hello] to SamBot, and Say under When I receive [hello] on AstroCat.")
                ),
                exitQuiz = QuizQuestion(
                    prompt = lt("ما الشرط الأساسي لنجاح التواصل بالرسائل بين كائنين؟", "Condition clé pour communiquer par message ?", "Key rule for broadcasts between sprites?"),
                    options = listOf(lt("تطابق اسم الرسالة بين المرسل والمستقبل", "Nom de message identique à l'envoi et réception", "Matching message name on Broadcast and Receive"), lt("استخدام نفس اللون", "Même couleur", "Same color")),
                    correctIndex = 0,
                    explanation = lt("نعم، نفس اسم الرسالة يربط بين الكائنين!", "Oui, le même nom relie les deux !", "Yes, matching names connect the sprites!")
                ),
                remediation = RemediationPackage(
                    supportTip = lt("الرسالة مثل قناة لاسلكي: إذا تحدثت على القناة 'go'، يجب أن يضبط صديقك جهازه على 'go'!", "Comme un talkie-walkie : il faut la même fréquence !", "Like walkie-talkies: both sprites must tune to the exact same message name!"),
                    practicePrompt = lt("إذا بثّ سامبوت [start]، فماذا يكتب قط الفضاء في «عندما أستقبل»؟", "Si SamBot envoie [start], que met AstroCat ?", "If SamBot broadcasts [start], AstroCat receives:"),
                    practiceOptions = listOf(lt("[start]", "[start]", "[start]"), lt("[end]", "[end]", "[end]")),
                    practiceCorrectIndex = 0,
                    alternativeQuiz = QuizQuestion(
                        prompt = lt("أي لبنة توضع في أعلى سكربت الكائن الثاني ليستقبل الإشارة؟", "Quel chapeau reçoit le signal sur le 2e lutin ?", "Which hat block receives the broadcast on Sprite 2?"),
                        options = listOf(lt("عندما أستقبل رسالة", "Quand je reçois message", "When I receive message"), lt("اتجه نحو", "S'orienter à", "Point in direction")),
                        correctIndex = 0,
                        explanation = lt("أحسنت!", "Bravo !", "Well done!")
                    )
                )
            ),
            Lesson(
                id = "u11_l3", unitId = "unit_11", orderInUnit = 3, durationMinutes = 13,
                title = lt("تنسيق حركة وصوت متعددة الكائنات", "Chorégraphie multi-lutins", "Multi-Sprite Choreography"),
                recallQuestion = QuizQuestion(
                    prompt = lt("لماذا نستخدم البثّ بدل التخمين بالثواني الطويلة؟", "Pourquoi utiliser les messages plutôt que deviner les secondes ?", "Why use Broadcast instead of guessing long Wait times?"),
                    options = listOf(lt("لأنه دقيق ومنظم دون تداخل", "C'est précis et sans chevauchement", "Exact timing with zero overlap"), lt("لإبطاء اللعبة", "Pour ralentir", "To slow down")),
                    correctIndex = 0,
                    explanation = lt("دقيق ومنظم!", "Précis et propre !", "Accurate and clean!")
                ),
                goalStatement = lt("سأتمكن من تنسيق حوار وحركة ومؤثرات بين شخصيتين متتابعتين.", "Je serai capable de coordonner deux personnages en séquence.", "I will be able to coordinate movement, dialogue, and sound across two sprites."),
                conceptSummary = lt("يمكن للكائن الثاني أن يستقبل رسالة، يتحرك، يتكلم، ثم يبث رسالة ردّ للأول!", "Le 2e lutin peut bouger, parler puis renvoyer un message au 1er !", "Sprite 2 can receive, move, speak, and broadcast back to Sprite 1!"),
                iDoDemoTitle = lt("تحية متبادلة وحركة", "Salutation croisée et mouvement", "Cross-Stage Greeting & Motion"),
                iDoPreset = StagePreset.TWO_SPRITES_DIALOGUE,
                iDoScripts = listOf(
                    scriptOf("sam_bot", blk(BlockType.ON_GREEN_FLAG), blk(BlockType.MOVE_STEPS, 20), blk(BlockType.SAY, 1, text = "دورك!"), blk(BlockType.BROADCAST, text = "go")),
                    scriptOf("astro_cat", blk(BlockType.ON_RECEIVE_MESSAGE, text = "go"), blk(BlockType.MOVE_STEPS, 20), blk(BlockType.NEXT_COSTUME), blk(BlockType.SAY, 1, text = "وصلت!"))
                ),
                iDoNarration = lt("تقدّم الاثنان نحو المنتصف بالتناوب عبر رسالة [go]!", "Les deux avancent au centre à tour de rôle !", "Both stepped toward the center in turn via [go]!"),
                weDoActivity = GuidedActivity(
                    type = GuidedActivityType.ORDER_STEPS,
                    prompt = lt("رتب مشهد تمرير الرسالة بين كائنين:", "Ordonne le passage de relais entre 2 lutins :", "Order the relay sequence between 2 sprites:"),
                    items = listOf(lt("1) سامبوت يتكلم ويبث [next]", "1) SamBot parle et envoie [next]", "1) SamBot speaks & broadcasts [next]"), lt("2) قط الفضاء يستقبل [next]", "2) AstroCat reçoit [next]", "2) AstroCat receives [next]"), lt("3) قط الفضاء يغير مظهره ويرد", "3) AstroCat change de costume et répond", "3) AstroCat changes costume & replies")),
                    correctOrderIndices = listOf(0, 1, 2),
                    hints = listOf(
                        lt("تلميح ١: يبدأ الإرسال قبل الاستقبال.", "Indice 1 : L'envoi précède la réception.", "Hint 1: Sending happens before receiving."),
                        lt("تلميح ٢: ثم ينفذ المستقبِل رده.", "Indice 2 : Puis le destinataire réagit.", "Hint 2: Then receiver reacts."),
                        lt("تلميح ٣: 1 ← 2 ← 3.", "Indice 3 : 1 → 2 → 3.", "Hint 3: 1 → 2 → 3.")
                    )
                ),
                youDoChallenge = LabChallengeSpec(
                    id = "u11_l3_lab",
                    title = lt("الرقصة الثنائية المتزامنة", "Duo synchronisé", "Synchronized Duo"),
                    prompt = lt("نسّق بين سامبوت وقط الفضاء بالبث بحيث يتحرك الأول، يبث رسالة، ويتكلم كلاهما مع نغمة!", "Coordonne SamBot et AstroCat par message avec parole et son !", "Coordinate SamBot & AstroCat with a Broadcast so both speak and play a tone!"),
                    stagePreset = StagePreset.TWO_SPRITES_DIALOGUE,
                    starterScripts = listOf(
                        scriptOf("sam_bot", blk(BlockType.ON_GREEN_FLAG)),
                        scriptOf("astro_cat", blk(BlockType.ON_RECEIVE_MESSAGE, text = "go"))
                    ),
                    allowedBlocks = listOf(BlockType.ON_GREEN_FLAG, BlockType.ON_RECEIVE_MESSAGE, BlockType.BROADCAST, BlockType.MOVE_STEPS, BlockType.SAY, BlockType.NEXT_COSTUME, BlockType.PLAY_BEEP),
                    rules = listOf(BehaviorRule.BroadcastSent(), BehaviorRule.SpriteSpoke("sam_bot", 1), BehaviorRule.SpriteSpoke("astro_cat", 1), BehaviorRule.PlayedSoundsMin(1)),
                    hint = lt("سامبوت: تحرك 20 ← قل هيا! ← بث [go]. قط الفضاء: عندما أستقبل [go] ← قل جاهز! ← شغل نغمة.", "SamBot : Avancer 20, Dire, Diffuser [go]. AstroCat : Recevoir [go], Dire, Bip.", "SamBot: Move 20, Say, Broadcast [go]. AstroCat: Receive [go], Say, Beep.")
                ),
                exitQuiz = QuizQuestion(
                    prompt = lt("عند بثّ رسالة واحدة، كم كائناً يمكنه استقبالها؟", "Combien de lutins peuvent recevoir un même message ?", "How many sprites can listen to one broadcast message?"),
                    options = listOf(lt("أي عدد من الكائنات لديها لبنة الاستقبال", "Autant de lutins qu'on veut", "As many sprites as have the Receive block"), lt("كائن واحد فقط", "Un seul", "Only one")),
                    correctIndex = 0,
                    explanation = lt("البث يصل لكل كائن مستمع على المسرح!", "Le message est diffusé à tous les lutins !", "Broadcast reaches every listening sprite!")
                ),
                remediation = RemediationPackage(
                    supportTip = lt("كلمة Broadcast تعني الإذاعة: كل من يفتح الراديو على نفس الموجة يسمع النداء!", "Diffuser = radio : tous ceux sur la même fréquence entendent !", "Broadcast is like radio: everyone tuned in hears the call!"),
                    practicePrompt = lt("كيف يختار المبرمج الكائن الذي سيبرمجه الآن؟", "Comment choisir le lutin à coder ?", "How do you switch which sprite you are editing?"),
                    practiceOptions = listOf(lt("من شريط الكائن النشط في المختبر", "Depuis le sélecteur de lutin actif", "From the Active Sprite selector in Lab"), lt("بإطفاء الهاتف", "Éteindre l'appareil", "Turn off device")),
                    practiceCorrectIndex = 0,
                    alternativeQuiz = QuizQuestion(
                        prompt = lt("لإنشاء قصة من شخصيتين ترد إحداهما على الأخرى نحتاج:", "Pour une histoire à 2 personnages qui se répondent :", "For a two-character story taking turns:"),
                        options = listOf(lt("قل + بثّ رسالة + عندما أستقبل", "Dire + Diffuser + Quand je reçois", "Say + Broadcast + When I receive"), lt("الحركة فقط", "Mouvement seul", "Motion only")),
                        correctIndex = 0,
                        explanation = lt("ممتاز!", "Parfait !", "Awesome!")
                    )
                )
            )
        )
    )

    private fun unit12() = LearningUnit(
        id = "unit_12",
        number = 12,
        title = lt("المشاريع الإبداعية المستقلة", "Projets Créatifs Autonomes", "Independent Creative Projects"),
        subtitle = lt("اجمع كل مهاراتك لبناء مشاريع علمية وألعاب كاملة", "Assemble toutes tes compétences dans des projets complets", "Combine everything you learned into real games & science labs"),
        conceptId = "creative_projects",
        conceptName = lt("التصميم والتركيب الإبداعي المتكامل", "Conception de projets complets", "Integrated Creative Project Design"),
        lessons = listOf(
            Lesson(
                id = "u12_l1", unitId = "unit_12", orderInUnit = 1, durationMinutes = 14,
                title = lt("محاكاة إشارة المرور الذكية", "Simulation de feu tricolore", "Traffic Light Simulation"),
                recallQuestion = QuizQuestion(
                    prompt = lt("ما اللبنات التي تجعل الضوء يتغير ثم ينتظر ثم يكرر؟", "Quels blocs pour changer, attendre et répéter ?", "Which blocks change, pause, and repeat?"),
                    options = listOf(lt("المظهر + انتظر + كرّر", "Apparence + Attendre + Répéter", "Looks + Wait + Repeat"), lt("الحركة فقط", "Mouvement seul", "Motion only")),
                    correctIndex = 0,
                    explanation = lt("أحسنت!", "Bravo !", "Great!")
                ),
                goalStatement = lt("سأتمكن من برمجة دورة إشارة مرور متكررة (أحمر، أخضر، أصفر).", "Je serai capable de programmer un cycle complet de feu tricolore.", "I will be able to simulate a repeating Red-Green-Yellow traffic light."),
                conceptSummary = lt("تبديل ألوان إشارة المرور بترتيب واقعي مع «انتظر» وحلقة «كرّر» يحاكي الأنظمة الهندسية الحقيقية!", "Alterner Rouge, Vert, Jaune avec Attendre dans une boucle simule un vrai feu !", "Cycling Red, Green, Yellow with Wait inside Repeat models real-world engineering!"),
                iDoDemoTitle = lt("دورة إشارة المرور التلقائية", "Cycle automatique du feu", "Automated Traffic Cycle"),
                iDoPreset = StagePreset.TRAFFIC_SIM,
                iDoScripts = listOf(
                    scriptOf("sam_bot", blk(BlockType.ON_GREEN_FLAG), blk(BlockType.REPEAT, 2, children = listOf(blk(BlockType.SET_TRAFFIC_LIGHT, text = "RED"), blk(BlockType.WAIT, 1), blk(BlockType.SET_TRAFFIC_LIGHT, text = "GREEN"), blk(BlockType.WAIT, 1), blk(BlockType.SET_TRAFFIC_LIGHT, text = "YELLOW"), blk(BlockType.WAIT, 1))))
                ),
                iDoNarration = lt("يتغير لون الإشارة تلقائياً عبر الألوان الثلاثة في حلقة منظمة.", "Le feu change proprement entre les 3 couleurs !", "The signal cycles cleanly through all 3 colors!"),
                weDoActivity = GuidedActivity(
                    type = GuidedActivityType.ORDER_STEPS,
                    prompt = lt("رتب دورة إشارة المرور الآمنة:", "Ordonne un cycle réaliste de feu :", "Order a realistic traffic light cycle:"),
                    items = listOf(lt("1) أحمر (توقف) + انتظر", "1) Rouge (Stop) + Attendre", "1) Red (Stop) + Wait"), lt("2) أخضر (انطلق) + انتظر", "2) Vert (Passer) + Attendre", "2) Green (Go) + Wait"), lt("3) أصفر (استعد للتوقف) + انتظر", "3) Jaune (Attention) + Attendre", "3) Yellow (Caution) + Wait")),
                    correctOrderIndices = listOf(0, 1, 2),
                    hints = listOf(
                        lt("تلميح ١: نبدأ باللون الأحمر.", "Indice 1 : On commence au Rouge.", "Hint 1: Start at Red."),
                        lt("تلميح ٢: الأصفر يأتي للتحذير قبل العودة للأحمر.", "Indice 2 : Le Jaune prévient avant le Rouge.", "Hint 2: Yellow warns before Red."),
                        lt("تلميح ٣: أحمر ← أخضر ← أصفر.", "Indice 3 : Rouge → Vert → Jaune.", "Hint 3: Red → Green → Yellow.")
                    )
                ),
                youDoChallenge = LabChallengeSpec(
                    id = "u12_l1_lab",
                    title = lt("مهندس إشارة المرور", "Ingénieur feu tricolore", "Traffic Engineer"),
                    prompt = lt("برمج الإشارة لتمر بالألوان الثلاثة (أحمر، أخضر، أصفر) باستخدام حلقة «كرّر»!", "Fais passer le feu par les 3 couleurs avec une boucle Répéter !", "Cycle the traffic light through all 3 colors (RED, GREEN, YELLOW) using Repeat!"),
                    stagePreset = StagePreset.TRAFFIC_SIM,
                    starterScripts = listOf(scriptOf("sam_bot", blk(BlockType.ON_GREEN_FLAG))),
                    allowedBlocks = listOf(BlockType.ON_GREEN_FLAG, BlockType.REPEAT, BlockType.SET_TRAFFIC_LIGHT, BlockType.WAIT, BlockType.SAY),
                    rules = listOf(BehaviorRule.TrafficColorsVisited(3), BehaviorRule.UsedBlockType(BlockType.REPEAT)),
                    hint = lt("كرر 2 { أحمر ← انتظر 1 ← أخضر ← انتظر 1 ← أصفر ← انتظر 1 }.", "Répéter 2 { Rouge, Attendre, Vert, Attendre, Jaune, Attendre }.", "Repeat 2 { Red, Wait, Green, Wait, Yellow, Wait }.")
                ),
                exitQuiz = QuizQuestion(
                    prompt = lt("ما أهمية لبنة «انتظر» في إشارة المرور؟", "Pourquoi « Attendre » est crucial pour le feu ?", "Why is 'Wait' essential in a traffic light?"),
                    options = listOf(lt("ليبقى كل لون مرئياً مدة كافية للسيارات", "Pour que chaque couleur reste visible assez longtemps", "So each color stays visible long enough"), lt("لإطفاء الشاشة", "Éteindre l'écran", "Turn off screen")),
                    correctIndex = 0,
                    explanation = lt("بدون انتظار تتبدل الألوان بسرعة فائقة لا تُرى!", "Sans pause, les couleurs changent trop vite !", "Without Wait, colors flash too fast to see!")
                ),
                remediation = RemediationPackage(
                    supportTip = lt("يمكنك النقر على لبنة «إشارة المرور» في مساحتك لتغيير لونها بين RED / YELLOW / GREEN.", "Touche le bloc Feu dans ton script pour choisir RED, YELLOW ou GREEN.", "Tap the Traffic Light block in your workspace to pick RED, YELLOW, or GREEN!"),
                    practicePrompt = lt("كم لوناً في إشارة المرور القياسية؟", "Combien de couleurs dans un feu standard ?", "How many colors in a standard traffic light?"),
                    practiceOptions = listOf(lt("3 ألوان", "3 couleurs", "3 colors"), lt("1 لون", "1 couleur", "1 color")),
                    practiceCorrectIndex = 0,
                    alternativeQuiz = QuizQuestion(
                        prompt = lt("تسمى كتابة برنامج يقلّد نظاماً في العالم الحقيقي:", "Imiter un système réel par un programme s'appelle :", "Modeling a real-world system in code is called:"),
                        options = listOf(lt("محاكاة (Simulation)", "Simulation", "Simulation"), lt("حذف", "Suppression", "Deletion")),
                        correctIndex = 0,
                        explanation = lt("ممتاز!", "Bravo !", "Great!")
                    )
                )
            ),
            Lesson(
                id = "u12_l2", unitId = "unit_12", orderInUnit = 2, durationMinutes = 14,
                title = lt("المشروع العلمي: المصباح الكهربائي", "Projet sciences : Lampe électrique", "Science Project: Smart Electric Lamp"),
                recallQuestion = QuizQuestion(
                    prompt = lt("ماذا يفعل فرع «وإلا» في «إذا وإلا»؟", "Que fait la branche « Sinon » ?", "What does the Else branch do?"),
                    options = listOf(lt("ينفذ البديل عند عدم تحقق الشرط", "Exécute l'alternative si faux", "Runs fallback when condition is False"), lt("لا يفعل شيئاً", "Rien", "Nothing")),
                    correctIndex = 0,
                    explanation = lt("أحسنت!", "Exact !", "Correct!")
                ),
                goalStatement = lt("سأتمكن من محاكاة دائرة مصباح كهربائي يستجيب لمتغير الطاقة.", "Je serai capable de simuler un circuit de lampe contrôlé par variable.", "I will be able to simulate an electric lamp circuit controlled by a power variable."),
                conceptSummary = lt("في العلوم: الدائرة المغلقة (power=1) تضيء المصباح، والمفتوحة (power=0) تطفئه!", "En sciences : circuit fermé (power=1) allume ; ouvert (power=0) éteint !", "In science: closed circuit (power=1) lights the bulb; open circuit (power=0) turns it off!"),
                iDoDemoTitle = lt("اختبار الدائرة الكهربائية", "Test du circuit électrique", "Testing the Electric Circuit"),
                iDoPreset = StagePreset.SCIENCE_LAMP,
                iDoScripts = listOf(
                    scriptOf("nova_bot", blk(BlockType.ON_GREEN_FLAG), blk(BlockType.SET_VAR, 1, text = "power"), blk(BlockType.IF_ELSE, cond = cond(ConditionType.VAR_EQUALS, varName = "power", threshold = 1), children = listOf(blk(BlockType.SET_LAMP, 1), blk(BlockType.SAY, 1, text = "الدائرة مغلقة: مضاء!")), elseChildren = listOf(blk(BlockType.SET_LAMP, 0), blk(BlockType.SAY, 1, text = "الدائرة مفتوحة"))))
                ),
                iDoNarration = lt("لاحظ توهج المصباح على المسرح عند إغلاق الدائرة!", "Regarde la lampe briller quand le circuit est fermé !", "Watch the bulb glow on stage when the circuit closes!"),
                weDoActivity = GuidedActivity(
                    type = GuidedActivityType.PREDICT_OUTPUT,
                    prompt = lt("تريد برمجة وميض المصباح (يضيء ثم ينطفئ مرتين). أي حلقة تستخدم؟", "Pour faire clignoter la lampe 2 fois, quelle structure ?", "To blink the lamp ON and OFF twice, what structure helps?"),
                    items = listOf(lt("كرّر 2 { شغّل المصباح ← انتظر ← أطفئ المصباح ← انتظر }", "Répéter 2 { Allumer, Attendre, Éteindre, Attendre }", "Repeat 2 { Lamp ON, Wait, Lamp OFF, Wait }"), lt("قل مرحباً فقط", "Dire bonjour seul", "Just Say Hello")),
                    correctOptionIndex = 0,
                    hints = listOf(
                        lt("تلميح ١: الوميض يعني تشغيل ثم انتظار ثم إطفاء.", "Indice 1 : Clignoter = allumer, pause, éteindre.", "Hint 1: Blinking = ON, Wait, OFF."),
                        lt("تلميح ٢: نكرر هذه الخطوات مرتين.", "Indice 2 : On répète cela 2 fois.", "Hint 2: Repeat it twice."),
                        lt("تلميح ٣: الخيار الأول.", "Indice 3 : Première option.", "Hint 3: First option.")
                    )
                ),
                youDoChallenge = LabChallengeSpec(
                    id = "u12_l2_lab",
                    title = lt("مختبر الدائرة الكهربائية", "Circuit électrique interactif", "Electric Circuit Lab"),
                    prompt = lt("اجعل نوفابوت يضيء المصباح ويطفئه (أو يختبر power بشرط) ويصدر نغمة عند الإضاءة!", "Fais allumer/éteindre la lampe et jouer un son avec NovaBot !", "Have NovaBot switch the lamp ON and OFF (or test power) and play a tone!"),
                    stagePreset = StagePreset.SCIENCE_LAMP,
                    starterScripts = listOf(scriptOf("nova_bot", blk(BlockType.ON_GREEN_FLAG))),
                    allowedBlocks = listOf(BlockType.ON_GREEN_FLAG, BlockType.SET_VAR, BlockType.IF_ELSE, BlockType.REPEAT, BlockType.SET_LAMP, BlockType.WAIT, BlockType.PLAY_BEEP, BlockType.SAY),
                    rules = listOf(BehaviorRule.LampToggled(2), BehaviorRule.PlayedSoundsMin(1)),
                    hint = lt("شغّل المصباح ← شغل نغمة ← انتظر 1 ← أطفئ المصباح.", "Allumer lampe → Bip → Attendre 1 → Éteindre lampe.", "Lamp ON → Play beep → Wait 1 → Lamp OFF.")
                ),
                exitQuiz = QuizQuestion(
                    prompt = lt("ماذا تمثل القيمة 1 و 0 في دوائر الكهرباء والبرمجة؟", "Que représentent 1 et 0 en électricité et code ?", "What do 1 and 0 represent in circuits and code?"),
                    options = listOf(lt("تشغيل (ON) وإيقاف (OFF)", "Allumé (ON) et Éteint (OFF)", "ON and OFF states"), lt("الأحمر والأخضر فقط", "Rouge et Vert", "Only colors")),
                    correctIndex = 0,
                    explanation = lt("1 = تشغيل، 0 = إيقاف — أساس لغة الحاسوب الثنائية!", "1 = ON, 0 = OFF — la base du binaire !", "1 = ON, 0 = OFF — the foundation of binary!")
                ),
                remediation = RemediationPackage(
                    supportTip = lt("الزر الكهربائي له حالتان فقط: مغلق (1 / مضاء) ومفتوح (0 / مطفأ).", "Un interrupteur a 2 états : 1 (Allumé) et 0 (Éteint).", "A switch has just 2 states: 1 (ON) and 0 (OFF)."),
                    practicePrompt = lt("إذا أردنا وميض المصباح من الإطفاء إلى التشغيل، كم تبديلاً نحتاج؟", "Pour passer d'éteint à allumé puis éteint, combien de changements ?", "Turning OFF -> ON -> OFF counts how many toggles?"),
                    practiceOptions = listOf(lt("تبديلان (2)", "2 changements", "2 toggles"), lt("0", "0", "0")),
                    practiceCorrectIndex = 0,
                    alternativeQuiz = QuizQuestion(
                        prompt = lt("أين نجد لبنة التحكم بالمصباح؟", "Où trouver le bloc Lampe ?", "Where is the Set Lamp block?"),
                        options = listOf(lt("المظهر (البنفسجي)", "Apparence (Violet)", "Looks (Purple)"), lt("الأحداث", "Événements", "Events")),
                        correctIndex = 0,
                        explanation = lt("صحيح!", "Exact !", "Correct!")
                    )
                )
            ),
            Lesson(
                id = "u12_l3", unitId = "unit_12", orderInUnit = 3, durationMinutes = 15,
                title = lt("مشروع التخرج الإبداعي الحر", "Projet final créatif libre", "Final Free Creative Project"),
                recallQuestion = QuizQuestion(
                    prompt = lt("ما الركائز الخمس للمشروع المتكامل؟", "Quels sont les piliers d'un projet complet ?", "What are the pillars of a complete project?"),
                    options = listOf(lt("الأحداث، الحركة، التكرار، الشروط، والمتغيرات", "Événements, Mouvement, Boucles, Conditions, Variables", "Events, Motion, Loops, Conditionals & Variables"), lt("الحركة وحدها", "Mouvement seul", "Motion alone")),
                    correctIndex = 0,
                    explanation = lt("أنت الآن جاهز لبناء مشروعك الخاص!", "Tu es prêt(e) pour ton chef-d'œuvre !", "You're ready to build your capstone!")
                ),
                goalStatement = lt("سأتمكن من ابتكار مشروع متكامل يجمع الأحداث والحركة والتكرار والشروط والمتغيرات.", "Je serai capable de créer un projet complet combinant tous les concepts.", "I will be able to design a full project combining Events, Motion, Loops, Conditionals, and Variables."),
                conceptSummary = lt("هذا مشروع التخرج! اجمع النجمتين، فعّل المصباح، ارفع العداد، واحتفل مع نوفابوت عند البوابة!", "Projet final : collecte les étoiles, augmente le score, allume la lampe et célèbre au portail !", "Capstone! Grab stars, boost score, check conditions, and celebrate at the portal!"),
                iDoDemoTitle = lt("نموذج مشروع متكامل", "Aperçu d'un projet complet", "Full Capstone Demo"),
                iDoPreset = StagePreset.FREE_CAPSTONE,
                iDoScripts = listOf(
                    scriptOf("sam_bot", blk(BlockType.ON_GREEN_FLAG), blk(BlockType.SET_VAR, 0, text = "score"), blk(BlockType.REPEAT, 2, children = listOf(blk(BlockType.MOVE_STEPS, 40), blk(BlockType.CHANGE_VAR, 1, text = "score"))), blk(BlockType.TURN_LEFT, 90), blk(BlockType.MOVE_STEPS, 85), blk(BlockType.IF_THEN, cond = cond(ConditionType.VAR_GREATER_THAN, varName = "score", threshold = 1), children = listOf(blk(BlockType.SET_LAMP, 1), blk(BlockType.BROADCAST, text = "win"), blk(BlockType.SAY, 2, text = "تخرجتُ بنجاح!")))),
                    scriptOf("nova_bot", blk(BlockType.ON_RECEIVE_MESSAGE, text = "win"), blk(BlockType.PLAY_BEEP, 5), blk(BlockType.SAY, 2, text = "مبارك لك!"))
                ),
                iDoNarration = lt("مشروع يجمع العلم الأخضر، المتغير، التكرار، الحركة، الشرط، المصباح، والبثّ بين شخصيتين!", "Événement, variable, boucle, mouvement, condition, lampe et message réunis !", "Events, variables, loops, motion, conditions, lamp, and broadcast all in harmony!"),
                weDoActivity = GuidedActivity(
                    type = GuidedActivityType.ORDER_STEPS,
                    prompt = lt("رتب مراحل تخطيط مشروع مستقل ناجح:", "Ordonne les étapes d'un projet créatif :", "Order the steps to build an independent project:"),
                    items = listOf(lt("1) تحديد الفكرة والكائنات والأهداف", "1) Choisir l'idée et les objectifs", "1) Plan idea, sprites & goals"), lt("2) تصفير المتغيرات وبدء الحدث", "2) Initialiser variables et événement", "2) Reset variables & start event"), lt("3) بناء الحلقات والشروط واختبارها", "3) Coder boucles/conditions et tester", "3) Build loops/conditionals & test")),
                    correctOrderIndices = listOf(0, 1, 2),
                    hints = listOf(
                        lt("تلميح ١: نخطط أولاً قبل البرمجة.", "Indice 1 : On planifie avant de coder.", "Hint 1: Plan before coding."),
                        lt("تلميح ٢: نهيئ المتغيرات في بداية الكود.", "Indice 2 : On initialise au début du script.", "Hint 2: Initialize at script start."),
                        lt("تلميح ٣: 1 ← 2 ← 3.", "Indice 3 : 1 → 2 → 3.", "Hint 3: 1 → 2 → 3.")
                    )
                ),
                youDoChallenge = LabChallengeSpec(
                    id = "u12_l3_lab",
                    title = lt("مشروع التخرج الحر", "Projet Final Libre", "Free Capstone Project"),
                    prompt = lt("أنشئ مشروعك الذي يجمع: العلم الأخضر + حلقة كرّر + شرط إذا + متغير score >= 2 + حركة أو بثّ!", "Crée ton projet : Drapeau vert + Répéter + Si + score >= 2 + mouvement !", "Build your capstone combining Green Flag + Repeat + If + score >= 2 + movement!"),
                    stagePreset = StagePreset.FREE_CAPSTONE,
                    starterScripts = listOf(
                        scriptOf("sam_bot", blk(BlockType.ON_GREEN_FLAG), blk(BlockType.SET_VAR, 0, text = "score")),
                        scriptOf("nova_bot", blk(BlockType.ON_RECEIVE_MESSAGE, text = "win"))
                    ),
                    allowedBlocks = BlockType.entries,
                    rules = listOf(
                        BehaviorRule.UsedBlockType(BlockType.REPEAT),
                        BehaviorRule.UsedBlockType(BlockType.IF_THEN),
                        BehaviorRule.VariableAtLeast("score", 2),
                        BehaviorRule.PrimarySpriteMovedMinDistance(40f)
                    ),
                    hint = lt("استخدم كرّر لجمع النجوم ورفع score، ثم شرط إذا <score > 1> لإضاءة المصباح أو بث [win]!", "Répéter pour avancer et monter score, puis Si <score > 1> pour allumer/diffuser !", "Use Repeat to move and raise score, then If <score > 1> to celebrate!")
                ),
                exitQuiz = QuizQuestion(
                    prompt = lt("ما أهم مهارة اكتسبتها في SamPro Scratch Academy؟", "Quelle est la clé de ta réussite en programmation ?", "What is the biggest takeaway from SamPro Scratch Academy?"),
                    options = listOf(lt("القدرة على التفكير المنطقي، التجربة، وتصحيح الأخطاء لصناعة مشاريعي", "Penser logiquement, tester et corriger pour créer mes projets", "Thinking logically, testing, and debugging to create my own projects"), lt("حفظ الحلول دون فهمها", "Apprendre par cœur sans comprendre", "Memorizing without understanding")),
                    correctIndex = 0,
                    explanation = lt("مبارك تخرجك يا مبرمج المستقبل!", "Félicitations jeune créateur !", "Congratulations, Future Creator!")
                ),
                remediation = RemediationPackage(
                    supportTip = lt("يمكنك دائماً حفظ مشروعك في «مشاريعي» وتصديره بصيغة JSON لمشاركته مع أستاذك أو عائلتك!", "Sauvegarde dans « Mes projets » et exporte en JSON !", "You can save in 'My Projects' and export JSON to share with your teacher or parents!"),
                    practicePrompt = lt("ماذا نختبر بعد كل تعديل في مشروعنا الكبير؟", "Que faire après chaque ajout dans un grand projet ?", "What should you do after each change in a big project?"),
                    practiceOptions = listOf(lt("نختبر التشغيل للتأكد من سلامته", "Tester l'exécution", "Test run it right away"), lt("لا نختبره أبداً", "Ne jamais tester", "Never test")),
                    practiceCorrectIndex = 0,
                    alternativeQuiz = QuizQuestion(
                        prompt = lt("يمكن دمج لبنات الحركة والتكرار والشروط والمتغيرات في:", "On peut combiner mouvement, boucles, conditions et variables dans :", "You can combine motion, loops, conditions, and variables in:"),
                        options = listOf(lt("مشروع واحد متكامل", "Un seul projet complet", "One complete creative project"), lt("مستحيل", "Impossible", "Impossible")),
                        correctIndex = 0,
                        explanation = lt("ممتاز!", "Bravo !", "Awesome!")
                    )
                )
            )
        )
    )
}
