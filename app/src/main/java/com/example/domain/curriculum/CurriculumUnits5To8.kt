package com.example.domain.curriculum

import com.example.domain.engine.BehaviorRule
import com.example.domain.engine.BlockType
import com.example.domain.engine.ConditionType
import com.example.domain.engine.StagePreset
import com.example.i18n.lt

object CurriculumUnits5To8 {
    val units: List<LearningUnit> = listOf(unit5(), unit6(), unit7(), unit8())

    private fun unit5() = LearningUnit(
        id = "unit_05",
        number = 5,
        title = lt("الأحداث: العلم الأخضر والأزرار", "Événements : Drapeau vert et touches", "Events: Green Flag & Buttons"),
        subtitle = lt("كيف تبدأ البرامج وتستجيب للنقر والمفاتيح؟", "Déclencher des scripts au clic ou au clavier", "Trigger scripts on flag, tap, or direction keys"),
        conceptId = "events",
        conceptName = lt("الأحداث والمثيرات (Events)", "Événements déclencheurs", "Event-Driven Triggers"),
        lessons = listOf(
            Lesson(
                id = "u05_l1", unitId = "unit_05", orderInUnit = 1, durationMinutes = 10,
                title = lt("حدث العلم الأخضر", "L'événement Drapeau Vert", "Green Flag Event"),
                recallQuestion = QuizQuestion(
                    prompt = lt("ما لون لبنات الأحداث في المختبر؟", "De quelle couleur sont les blocs Événements ?", "What color are Event blocks?"),
                    options = listOf(lt("أصفر ذهبي", "Jaune doré", "Gold/Yellow"), lt("أزرق", "Bleu", "Blue")),
                    correctIndex = 0,
                    explanation = lt("لبنات الأحداث صفراء ذهبية وتأتي في قمة البرنامج.", "Les événements sont dorés en haut du script.", "Events are gold and sit at the top of a script.")
                ),
                goalStatement = lt("سأتمكن من بدء تشغيل برنامجي بلبنة «عند نقر العلم الأخضر».", "Je serai capable de lancer mon programme avec le drapeau vert.", "I will be able to start scripts using 'When Green Flag Clicked'."),
                conceptSummary = lt("الحدث (Event) هو الإشارة التي توقظ البرنامج. بدون لبنة حدث، ينتظر الكائن إشارة البدء!", "Un événement réveille le script. Sans lui, le programme attend le signal !", "An Event is the signal that wakes up your script."),
                iDoDemoTitle = lt("بداية نظيفة بالعلم الأخضر", "Démarrer avec le Drapeau Vert", "Starting with Green Flag"),
                iDoPreset = StagePreset.OPEN_STUDIO,
                iDoScripts = listOf(scriptOf("sam_bot", blk(BlockType.ON_GREEN_FLAG), blk(BlockType.MOVE_STEPS, 40), blk(BlockType.SAY, 2, text = "انطلقنا!"))),
                iDoNarration = lt("عند النقر على تشغيل (العلم الأخضر)، تبدأ التعليمات أسفلها فوراً.", "Au clic sur le drapeau vert, les blocs dessous s'exécutent.", "When Run / Green Flag is tapped, blocks underneath start right away."),
                weDoActivity = GuidedActivity(
                    type = GuidedActivityType.COMPLETE_MISSING,
                    prompt = lt("ما اللبنة التي توضع في أعلى البرنامج ليعمل عند الضغط على تشغيل؟", "Quel bloc placer tout en haut pour démarrer au clic ?", "Which hat block goes on top to start on Run?"),
                    items = listOf(lt("عند نقر العلم الأخضر", "Quand drapeau vert cliqué", "When green flag clicked"), lt("انتظر 1 ثانية", "Attendre 1 sec", "Wait 1 sec"), lt("أطفئ المصباح", "Éteindre la lampe", "Turn lamp OFF")),
                    correctOptionIndex = 0,
                    hints = listOf(
                        lt("تلميح ١: نبحث عن لبنة قبعة صفراء.", "Indice 1 : Cherche un bloc chapeau jaune.", "Hint 1: Look for a gold hat block."),
                        lt("تلميح ٢: علم البداية الأخضر.", "Indice 2 : Le drapeau vert de départ.", "Hint 2: The green start flag."),
                        lt("تلميح ٣: الخيار الأول.", "Indice 3 : Première option.", "Hint 3: First option.")
                    )
                ),
                youDoChallenge = LabChallengeSpec(
                    id = "u05_l1_lab",
                    title = lt("انطلاقة العلم الأخضر", "Départ au drapeau vert", "Green Flag Launch"),
                    prompt = lt("ابدأ برنامجاً بالعلم الأخضر يجعل سامبوت يتقدم 50 خطوة ويصدر نغمة.", "Démarre au drapeau vert, avance de 50 et joue un bip.", "Start with Green Flag, move 50 steps, and play a tone!"),
                    stagePreset = StagePreset.OPEN_STUDIO,
                    starterScripts = emptyList(),
                    allowedBlocks = listOf(BlockType.ON_GREEN_FLAG, BlockType.MOVE_STEPS, BlockType.PLAY_BEEP, BlockType.SAY),
                    rules = listOf(BehaviorRule.UsedBlockType(BlockType.ON_GREEN_FLAG), BehaviorRule.PrimarySpriteMovedMinDistance(50f), BehaviorRule.PlayedSoundsMin(1)),
                    hint = lt("ضع «عند نقر العلم الأخضر» أولاً، ثم «تحرك 50»، ثم «شغل نغمة».", "Place Drapeau vert, puis Avancer 50, puis Jouer bip.", "Add Green Flag, Move 50, then Play beep.")
                ),
                exitQuiz = QuizQuestion(
                    prompt = lt("أين نضع لبنة «عند نقر العلم الأخضر»؟", "Où place-t-on « Quand drapeau vert cliqué » ?", "Where does 'When green flag clicked' belong?"),
                    options = listOf(lt("في أعلى سلسلة اللبنات", "Tout en haut du script", "At the very top of a script"), lt("في المنتصف دائماً", "Toujours au milieu", "Always in the middle")),
                    correctIndex = 0,
                    explanation = lt("لبنات الأحداث قبعات تبدأ السلسلة من الأعلى.", "Les événements sont des blocs chapeaux en haut.", "Event hat blocks sit at the top.")
                ),
                remediation = RemediationPackage(
                    supportTip = lt("تخيل العلم الأخضر كصافرة الحكم في السباق: يبدأ الجميع عند سماعه!", "Le drapeau vert est comme le coup de sifflet du départ !", "Think of the Green Flag as the race starting whistle!"),
                    practicePrompt = lt("متى تبدأ لبنة الحدث عملها؟", "Quand agit un bloc événement ?", "When does an Event block trigger?"),
                    practiceOptions = listOf(lt("عند حدوث الإشارة (مثل نقر العلم)", "Quand le signal arrive", "When its trigger signal happens"), lt("لا تعمل أبداً", "Jamais", "Never")),
                    practiceCorrectIndex = 0,
                    alternativeQuiz = QuizQuestion(
                        prompt = lt("لبنة الحدث تُعرف بشكلها المميز في:", "On reconnaît un bloc événement en :", "Hat event blocks sit at:"),
                        options = listOf(lt("قمة البرنامج", "Haut de la pile", "Top of the stack"), lt("أسفل البرنامج", "Bas de la pile", "Bottom of the stack")),
                        correctIndex = 0,
                        explanation = lt("ممتاز!", "Bravo !", "Awesome!")
                    )
                )
            ),
            Lesson(
                id = "u05_l2", unitId = "unit_05", orderInUnit = 2, durationMinutes = 11,
                title = lt("التفاعل عند نقر الكائن", "Cliquer sur le lutin", "When Sprite Clicked"),
                recallQuestion = QuizQuestion(
                    prompt = lt("ما وظيفة لبنات الأحداث؟", "À quoi servent les événements ?", "What do Event blocks do?"),
                    options = listOf(lt("تحدد متى يبدأ البرنامج", "Définir quand un script démarre", "Define when a script starts"), lt("تغير لون الخلفية فقط", "Changer juste la couleur", "Only change colors")),
                    correctIndex = 0,
                    explanation = lt("نعم، تحدد متى يبدأ التنفيذ!", "Oui, quand l'exécution démarre !", "Yes, when execution starts!")
                ),
                goalStatement = lt("سأتمكن من برمجة استجابة فورية عند لمس الكائن على المسرح.", "Je serai capable de déclencher une action quand on touche le lutin.", "I will be able to trigger an action when the user taps the sprite."),
                conceptSummary = lt("باستخدام «عند نقر الكائن»، يمكن للطفل أو اللاعب لمس الروبوت على المسرح ليتكلم أو يغير مظهره!", "Avec « Quand ce lutin cliqué », toucher le robot déclenche sa réaction !", "With 'When sprite clicked', tapping the character on stage triggers its reaction!"),
                iDoDemoTitle = lt("اضغط سامبوت على المسرح", "Touche SamBot sur la scène", "Tap SamBot on Stage"),
                iDoPreset = StagePreset.OPEN_STUDIO,
                iDoScripts = listOf(scriptOf("sam_bot", blk(BlockType.ON_SPRITE_CLICK), blk(BlockType.NEXT_COSTUME), blk(BlockType.SAY, 2, text = "لقد نقرتَ عليّ!"))),
                iDoNarration = lt("لاحظ أن هذا السكربت ينتظر نقرتك على الروبوت مباشرة فوق المسرح!", "Ce script attend ton toucher sur le robot directement sur la scène !", "This script waits for you to tap the robot right on the stage!"),
                weDoActivity = GuidedActivity(
                    type = GuidedActivityType.PREDICT_OUTPUT,
                    prompt = lt("وضعت «عند نقر الكائن» ← «شغل نغمة». متى سيصدر الصوت؟", "Tu mets « Quand lutin cliqué » → « Jouer bip ». Quand joue le son ?", "You snap 'When sprite clicked' → 'Play beep'. When does it beep?"),
                    items = listOf(lt("عندما تلمس الكائن على المسرح", "Quand tu touches le lutin sur la scène", "When you tap the sprite on stage"), lt("عندما تغلق الهاتف", "Quand tu éteins le téléphone", "When you turn off the phone")),
                    correctOptionIndex = 0,
                    hints = listOf(
                        lt("تلميح ١: اقرأ اسم لبنة الحدث.", "Indice 1 : Lis le nom du bloc.", "Hint 1: Read the hat block name."),
                        lt("تلميح ٢: يستجيب للمس الكائن.", "Indice 2 : Il réagit au toucher du lutin.", "Hint 2: It reacts to tapping the sprite."),
                        lt("تلميح ٣: الخيار الأول.", "Indice 3 : Première option.", "Hint 3: First option.")
                    )
                ),
                youDoChallenge = LabChallengeSpec(
                    id = "u05_l2_lab",
                    title = lt("الروبوت المتفاعل باللمس", "Robot interactif au toucher", "Tap-Reactive Robot"),
                    prompt = lt("اجعل سامبوت يرد بالتحية ويغير مظهره عند النقر عليه (أو عند التشغيل). جرّب نقره على المسرح!", "Fais réagir SamBot au clic sur le lutin : dire un mot et changer de costume.", "Use 'When sprite clicked' with Say and Next Costume (tap the robot on stage too!)."),
                    stagePreset = StagePreset.OPEN_STUDIO,
                    starterScripts = listOf(scriptOf("sam_bot", blk(BlockType.ON_SPRITE_CLICK))),
                    allowedBlocks = listOf(BlockType.ON_SPRITE_CLICK, BlockType.ON_GREEN_FLAG, BlockType.SAY, BlockType.NEXT_COSTUME, BlockType.PLAY_BEEP),
                    rules = listOf(BehaviorRule.UsedBlockType(BlockType.ON_SPRITE_CLICK), BehaviorRule.SpriteSpoke("sam_bot", 1), BehaviorRule.CostumeChanged("sam_bot")),
                    hint = lt("أضف «المظهر التالي» و«قل» أسفل «عند نقر الكائن»، واضغط الروبوت على المسرح لاختباره!", "Ajoute Costume suivant et Dire sous Quand lutin cliqué.", "Add Next Costume and Say under When sprite clicked!")
                ),
                exitQuiz = QuizQuestion(
                    prompt = lt("هل يمكن أن يكون للبرنامج أكثر من حدث واحد؟", "Un programme peut-il avoir plusieurs événements ?", "Can a program have more than one event script?"),
                    options = listOf(lt("نعم! مثلاً حدث للعلم الأخضر وآخر للنقر", "Oui ! Par exemple drapeau vert et clic lutin", "Yes! E.g. one for Green Flag and one for Sprite Click"), lt("لا، حدث واحد فقط", "Non, un seul", "No, only one")),
                    correctIndex = 0,
                    explanation = lt("تعدد الأحداث يجعل الألعاب تفاعلية!", "Plusieurs événements rendent les jeux interactifs !", "Multiple events make games interactive!")
                ),
                remediation = RemediationPackage(
                    supportTip = lt("كل حدث هو مسار مستقل: العلم يبدأ اللعبة، ونقر الكائن يغيّر شكله!", "Chaque événement est un chemin : drapeau lance, clic réagit !", "Each event is its own trigger: Flag starts, Sprite Click reacts!"),
                    practicePrompt = lt("أي لبنة تستخدم لزر تفاعلي نضغط عليه؟", "Quel bloc pour un bouton cliquable ?", "Which hat block makes a sprite clickable?"),
                    practiceOptions = listOf(lt("عند نقر الكائن", "Quand ce lutin est cliqué", "When sprite clicked"), lt("انتظر", "Attendre", "Wait")),
                    practiceCorrectIndex = 0,
                    alternativeQuiz = QuizQuestion(
                        prompt = lt("لماذا نستعمل «عند نقر الكائن» في الألعاب؟", "Pourquoi utiliser « Quand ce lutin est cliqué » ?", "Why use 'When sprite clicked' in games?"),
                        options = listOf(lt("ليتفاعل اللاعب باللمس مع الشخصيات", "Pour que le joueur interagisse au toucher", "So players can tap characters to interact"), lt("لإطفاء الصوت", "Pour couper le son", "To mute audio")),
                        correctIndex = 0,
                        explanation = lt("ممتاز!", "Super !", "Great!")
                    )
                )
            ),
            Lesson(
                id = "u05_l3", unitId = "unit_05", orderInUnit = 3, durationMinutes = 12,
                title = lt("التحكم بأزرار الاتجاه", "Contrôle avec les touches", "Direction Button Events"),
                recallQuestion = QuizQuestion(
                    prompt = lt("ما فائدة تعدد الأحداث في اللعبة؟", "Pourquoi avoir plusieurs événements ?", "Why use multiple events in a game?"),
                    options = listOf(lt("للاستجابة لأفعال مختلفة من اللاعب", "Répondre à différentes actions du joueur", "To respond to different player actions"), lt("لا فائدة", "Aucune utilité", "No reason")),
                    correctIndex = 0,
                    explanation = lt("صحيح!", "Exact !", "Correct!")
                ),
                goalStatement = lt("سأتمكن من تحريك الكائن عند ضغط أزرار الاتجاه على المسرح.", "Je serai capable de déplacer le lutin avec les boutons directionnels.", "I will be able to control a sprite using directional button events."),
                conceptSummary = lt("لبنة «عند ضغط زر [RIGHT/LEFT/UP/DOWN]» تربط أزرار التحكم بالحركة مثل ألعاب الفيديو!", "« Quand touche [RIGHT/UP...] » lie les flèches au mouvement comme dans un jeu vidéo !", "'When key [RIGHT/UP...] pressed' binds controller buttons to motion like real games!"),
                iDoDemoTitle = lt("تحكم بأزرار المسرح", "Contrôler avec les flèches de la scène", "Stage D-Pad Control"),
                iDoPreset = StagePreset.OPEN_STUDIO,
                iDoScripts = listOf(
                    scriptOf("sam_bot", blk(BlockType.ON_KEY_PRESS, text = "RIGHT"), blk(BlockType.CHANGE_X, 20)),
                    scriptOf("sam_bot", blk(BlockType.ON_KEY_PRESS, text = "UP"), blk(BlockType.CHANGE_Y, 20))
                ),
                iDoNarration = lt("عند ضغط زر اليمين يزيد X، وعند ضغط الأعلى يزيد Y!", "Touche droite ajoute à X, touche haut ajoute à Y !", "Pressing Right increases X; pressing Up increases Y!"),
                weDoActivity = GuidedActivity(
                    type = GuidedActivityType.COMPLETE_MISSING,
                    prompt = lt("نريد برمجة زر «UP» ليصعد الروبوت للأعلى. ماذا نضع تحته؟", "Pour le bouton « UP », quel bloc mettre dessous ?", "For 'When [UP] pressed', which block goes underneath?"),
                    items = listOf(lt("غيّر ص بمقدار (+20)", "Ajouter (+20) à y", "Change y by (+20)"), lt("غيّر ص بمقدار (-20)", "Ajouter (-20) à y", "Change y by (-20)"), lt("اجعل الحجم 50%", "Mettre taille à 50%", "Set size 50%")),
                    correctOptionIndex = 0,
                    hints = listOf(
                        lt("تلميح ١: الأعلى يعني Y موجب.", "Indice 1 : Vers le haut = Y positif.", "Hint 1: Up means positive Y."),
                        lt("تلميح ٢: غيّر ص بمقدار +20.", "Indice 2 : Ajouter +20 à y.", "Hint 2: Change y by +20."),
                        lt("تلميح ٣: الخيار الأول.", "Indice 3 : Première option.", "Hint 3: First option.")
                    )
                ),
                youDoChallenge = LabChallengeSpec(
                    id = "u05_l3_lab",
                    title = lt("وحدة تحكم الألعاب", "Manette de jeu", "Game Controller Challenge"),
                    prompt = lt("أضف لبنة «عند ضغط زر [RIGHT]» مع حركة بمقدار 30 على الأقل، واختبرها أو شغّل الاختبار.", "Ajoute « Quand touche [RIGHT] » pour avancer de 30 pas.", "Add 'When [RIGHT] pressed' with at least 30 steps of movement!"),
                    stagePreset = StagePreset.OPEN_STUDIO,
                    starterScripts = listOf(scriptOf("sam_bot", blk(BlockType.ON_KEY_PRESS, text = "RIGHT"))),
                    allowedBlocks = listOf(BlockType.ON_KEY_PRESS, BlockType.CHANGE_X, BlockType.CHANGE_Y, BlockType.MOVE_STEPS),
                    rules = listOf(BehaviorRule.UsedBlockType(BlockType.ON_KEY_PRESS), BehaviorRule.PrimarySpriteMovedMinDistance(30f)),
                    hint = lt("أضف «غيّر س بمقدار 30» أو «تحرك 30» تحت حدث زر اليمين.", "Ajoute Ajouter 30 à x sous l'événement touche.", "Add Change x by 30 under the key press hat.")
                ),
                exitQuiz = QuizQuestion(
                    prompt = lt("أي لبنة تحرّك الكائن يميناً ويساراً عبر أزرار التحكم؟", "Quel événement permet de piloter avec les flèches ?", "Which event lets players steer with arrow keys?"),
                    options = listOf(lt("عند ضغط زر الاتجاه", "Quand touche direction pressée", "When direction key pressed"), lt("انتظر 3 ثوانٍ", "Attendre 3 sec", "Wait 3 sec")),
                    correctIndex = 0,
                    explanation = lt("ممتاز! هذا أساس تصميم ألعاب المنصات والمتاهات.", "Bravo ! C'est la base des jeux vidéo.", "Awesome! That's the core of game controls.")
                ),
                remediation = RemediationPackage(
                    supportTip = lt("الأزرار الـ 4 في أسفل المسرح تطلق أحداث UP / DOWN / LEFT / RIGHT.", "Les 4 flèches sous la scène envoient UP, DOWN, LEFT, RIGHT.", "The 4 arrow pads below the stage trigger UP/DOWN/LEFT/RIGHT!"),
                    practicePrompt = lt("ماذا نربط بزر LEFT؟", "Que lier au bouton LEFT ?", "What pairs with LEFT?"),
                    practiceOptions = listOf(lt("غيّر س بمقدار -20", "Ajouter -20 à x", "Change x by -20"), lt("غيّر ص بمقدار +20", "Ajouter +20 à y", "Change y by +20")),
                    practiceCorrectIndex = 0,
                    alternativeQuiz = QuizQuestion(
                        prompt = lt("لتشغيل حركة للأعلى عند ضغط UP، نختار:", "Pour monter avec UP, on choisit :", "To move up on UP key:"),
                        options = listOf(lt("غيّر ص بمقدار +20", "Ajouter +20 à y", "Change y by +20"), lt("غيّر ص بمقدار -20", "Ajouter -20 à y", "Change y by -20")),
                        correctIndex = 0,
                        explanation = lt("أحسنت!", "Bien joué !", "Well done!")
                    )
                )
            )
        )
    )

    private fun unit6() = LearningUnit(
        id = "unit_06",
        number = 6,
        title = lt("المظاهر والحوار والأصوات", "Apparence, Dialogue et Sons", "Looks, Dialogue & Sounds"),
        subtitle = lt("اجعل شخصياتك تتكلم وتبدّل ملابسها وتغني", "Fais parler tes lutins, changer de costume et chanter", "Give sprites speech bubbles, costumes, and sound effects"),
        conceptId = "looks_sound",
        conceptName = lt("التعبير البصري والصوتي", "Expression visuelle et sonore", "Visual Looks, Speech & Audio"),
        lessons = listOf(
            Lesson(
                id = "u06_l1", unitId = "unit_06", orderInUnit = 1, durationMinutes = 10,
                title = lt("فقاعات الحوار وتوقيتها", "Bulles de dialogue", "Speech Bubbles & Timing"),
                recallQuestion = QuizQuestion(
                    prompt = lt("ما فئة لبنة «قل»؟", "À quelle catégorie appartient « Dire » ?", "Which category has the 'Say' block?"),
                    options = listOf(lt("المظهر (البنفسجي)", "Apparence (Violet)", "Looks (Purple)"), lt("الحركة", "Mouvement", "Motion")),
                    correctIndex = 0,
                    explanation = lt("نعم، المظهر!", "Oui, Apparence !", "Yes, Looks!")
                ),
                goalStatement = lt("سأتمكن من إنشاء حوار متسلسل باستخدام «قل» و«انتظر».", "Je serai capable de créer un dialogue rythmé avec Dire et Attendre.", "I will be able to time character dialogue with Say and Wait."),
                conceptSummary = lt("لبنة «قل» تظهر فقاعة كلام فوق الكائن. استخدام «انتظر» بين الجمل يجعل القصة واضحة ومريحة للقراءة!", "« Dire » affiche une bulle. « Attendre » rythme la lecture de l'histoire !", "'Say' shows a speech bubble. 'Wait' paces sentences so readers can enjoy the story!"),
                iDoDemoTitle = lt("جملتان مرتبتان بوقت انتظار", "Deux répliques avec pause", "Timed Two-Line Dialogue"),
                iDoPreset = StagePreset.OPEN_STUDIO,
                iDoScripts = listOf(scriptOf("sam_bot", blk(BlockType.ON_GREEN_FLAG), blk(BlockType.SAY, 2, text = "مرحباً بك!"), blk(BlockType.WAIT, 1), blk(BlockType.SAY, 2, text = "لنبرمج معاً!"))),
                iDoNarration = lt("أعطت لبنة «انتظر» القارئ فرصة لقراءة الجملة الأولى قبل ظهور الثانية.", "« Attendre » laisse le temps de lire la première phrase.", "'Wait' gave the reader time before the second line appeared."),
                weDoActivity = GuidedActivity(
                    type = GuidedActivityType.ORDER_STEPS,
                    prompt = lt("رتب خطوات مشهد ترحيب واضح:", "Ordonne les étapes d'une scène claire :", "Order the steps for a readable greeting:"),
                    items = listOf(lt("1) قل: السلام عليكم", "1) Dire : Bonjour !", "1) Say: Hello!"), lt("2) انتظر 1 ثانية", "2) Attendre 1 sec", "2) Wait 1 sec"), lt("3) قل: أنا الروبوت سام", "3) Dire : Je suis Sam", "3) Say: I am Sam")),
                    correctOrderIndices = listOf(0, 1, 2),
                    hints = listOf(
                        lt("تلميح ١: ابدأ بالجملة الأولى.", "Indice 1 : Commence par la 1ère phrase.", "Hint 1: Start with line 1."),
                        lt("تلميح ٢: الانتظار يفصل بين الجملتين.", "Indice 2 : Attendre sépare les deux phrases.", "Hint 2: Wait separates the two lines."),
                        lt("تلميح ٣: 1 ← 2 ← 3.", "Indice 3 : 1 → 2 → 3.", "Hint 3: 1 → 2 → 3.")
                    )
                ),
                youDoChallenge = LabChallengeSpec(
                    id = "u06_l1_lab",
                    title = lt("مذيع المسرح", "Présentateur sur scène", "Stage Announcer"),
                    prompt = lt("اجعل سامبوت يقول جملتين على الأقل مع وقفة انتظار بينهما.", "Fais dire au moins 2 phrases à SamBot avec une pause entre elles.", "Make SamBot say at least 2 lines with a Wait block between them!"),
                    stagePreset = StagePreset.OPEN_STUDIO,
                    starterScripts = listOf(scriptOf("sam_bot", blk(BlockType.ON_GREEN_FLAG))),
                    allowedBlocks = listOf(BlockType.ON_GREEN_FLAG, BlockType.SAY, BlockType.WAIT),
                    rules = listOf(BehaviorRule.SpriteSpoke("sam_bot", 2), BehaviorRule.UsedBlockType(BlockType.WAIT)),
                    hint = lt("أضف: قل ← انتظر ← قل.", "Ajoute : Dire → Attendre → Dire.", "Add: Say → Wait → Say.")
                ),
                exitQuiz = QuizQuestion(
                    prompt = lt("لماذا نضع «انتظر» بين جملتين في القصة؟", "Pourquoi mettre « Attendre » entre deux dialogues ?", "Why put 'Wait' between two Say blocks?"),
                    options = listOf(lt("حتى يتمكن المستخدم من قراءة كل جملة بوضوح", "Pour laisser le temps de lire chaque phrase", "So the user has time to read each line"), lt("لمسح المسرح", "Pour vider la scène", "To clear the stage")),
                    correctIndex = 0,
                    explanation = lt("رائع!", "Super !", "Awesome!")
                ),
                remediation = RemediationPackage(
                    supportTip = lt("بدون انتظار، تظهر الجملة الأولى وتختفي فوراً في جزء من الثانية!", "Sans Attendre, la 1ère bulle disparaît en un clin d'œil !", "Without Wait, the first bubble flashes away in a millisecond!"),
                    practicePrompt = lt("ماذا نضيف لإبطاء تبديل الجمل؟", "Que mettre pour ralentir le dialogue ?", "What slows down dialogue transitions?"),
                    practiceOptions = listOf(lt("انتظر (Wait)", "Attendre", "Wait"), lt("تحرك 100", "Avancer 100", "Move 100")),
                    practiceCorrectIndex = 0,
                    alternativeQuiz = QuizQuestion(
                        prompt = lt("أي لبنة تعرض نصاً فوق رأس الروبوت؟", "Quel bloc affiche une bulle au-dessus du robot ?", "Which block shows text above the robot?"),
                        options = listOf(lt("قل (Say)", "Dire", "Say"), lt("استدر", "Tourner", "Turn")),
                        correctIndex = 0,
                        explanation = lt("نعم، «قل»!", "Oui, « Dire » !", "Yes, 'Say'!")
                    )
                )
            ),
            Lesson(
                id = "u06_l2", unitId = "unit_06", orderInUnit = 2, durationMinutes = 11,
                title = lt("تبديل المظاهر والحجم", "Costumes et Taille", "Costumes & Sprite Size"),
                recallQuestion = QuizQuestion(
                    prompt = lt("أي لبنة تفصل زمنياً بين عبارتين؟", "Quel bloc crée une pause entre deux phrases ?", "Which block pauses between lines?"),
                    options = listOf(lt("انتظر", "Attendre", "Wait"), lt("شغل نغمة", "Jouer bip", "Play beep")),
                    correctIndex = 0,
                    explanation = lt("أحسنت!", "Bravo !", "Great!")
                ),
                goalStatement = lt("سأتمكن من تغيير مظهر الكائن وحجمه لإظهار الحركة والتعبير.", "Je serai capable de changer le costume et la taille d'un lutin.", "I will be able to switch costumes and scale sprite size for expression."),
                conceptSummary = lt("تغيير المظهر (Next Costume) يجعل الروبوت يغيّر ألوانه وتعابيره، و«اجعل الحجم %» يكبّره أو يصغّره.", "« Costume suivant » change le style du robot, « Mettre taille à % » le grandit ou rétrécit.", "'Next Costume' switches the robot's style; 'Set Size %' makes it grow or shrink."),
                iDoDemoTitle = lt("عرض الأزياء الروبوتي", "Défilé de costumes du robot", "Robot Costume Parade"),
                iDoPreset = StagePreset.OPEN_STUDIO,
                iDoScripts = listOf(scriptOf("sam_bot", blk(BlockType.ON_GREEN_FLAG), blk(BlockType.NEXT_COSTUME), blk(BlockType.SET_SIZE, 140), blk(BlockType.SAY, 2, text = "مظهر عملاق!"))),
                iDoNarration = lt("تبدّل لون سامبوت وتضاعف حجمه على المسرح!", "SamBot change de couleur et grandit à l'écran !", "SamBot switched color style and grew bigger on stage!"),
                weDoActivity = GuidedActivity(
                    type = GuidedActivityType.PREDICT_OUTPUT,
                    prompt = lt("إذا كان حجم الكائن 100% واستعملنا «اجعل الحجم 150%»، فكيف سيبدو؟", "Si la taille passe de 100% à 150%, que voit-on ?", "If size changes from 100% to 150%, how does it look?"),
                    items = listOf(lt("يكبر الكائن بنسبة النصف", "Le lutin devient plus grand", "The sprite looks noticeably larger"), lt("يختفي تماماً", "Il disparaît", "It disappears completely")),
                    correctOptionIndex = 0,
                    hints = listOf(
                        lt("تلميح ١: 150 أكبر من 100.", "Indice 1 : 150 est plus grand que 100.", "Hint 1: 150 is bigger than 100."),
                        lt("تلميح ٢: النسبة الأكبر من 100 تكبّر الشكل.", "Indice 2 : Plus de 100% agrandit.", "Hint 2: Over 100% enlarges."),
                        lt("تلميح ٣: الخيار الأول.", "Indice 3 : Première option.", "Hint 3: First option.")
                    )
                ),
                youDoChallenge = LabChallengeSpec(
                    id = "u06_l2_lab",
                    title = lt("تحوّل البطل", "Transformation du héros", "Hero Transformation"),
                    prompt = lt("اجعل سامبوت يغيّر مظهره ويقول جملة بحجم مختلف!", "Change le costume de SamBot et fais-le parler.", "Switch SamBot's costume, resize it, and make it speak!"),
                    stagePreset = StagePreset.OPEN_STUDIO,
                    starterScripts = listOf(scriptOf("sam_bot", blk(BlockType.ON_GREEN_FLAG))),
                    allowedBlocks = listOf(BlockType.ON_GREEN_FLAG, BlockType.NEXT_COSTUME, BlockType.SET_SIZE, BlockType.SAY),
                    rules = listOf(BehaviorRule.CostumeChanged("sam_bot"), BehaviorRule.SpriteSpoke("sam_bot", 1)),
                    hint = lt("أضف «المظهر التالي» + «اجعل الحجم 130%» + «قل».", "Ajoute Costume suivant + Mettre taille 130% + Dire.", "Add Next Costume + Set Size 130 + Say.")
                ),
                exitQuiz = QuizQuestion(
                    prompt = lt("أي لبنة تبدّل شكل الكائن إلى الشكل التالي؟", "Quel bloc passe à l'apparence suivante ?", "Which block switches to the next sprite appearance?"),
                    options = listOf(lt("المظهر التالي", "Costume suivant", "Next costume"), lt("تحرك 10", "Avancer 10", "Move 10")),
                    correctIndex = 0,
                    explanation = lt("نعم، المظهر التالي!", "Oui, Costume suivant !", "Yes, Next costume!")
                ),
                remediation = RemediationPackage(
                    supportTip = lt("المظاهر مثل ملابس مختلفة لنفس الشخصية تعطي إحساساً بالحركة والحياة.", "Les costumes sont comme plusieurs tenues pour le même personnage.", "Costumes are different outfits for the same character!"),
                    practicePrompt = lt("لجعل الكائن أصغر من الطبيعي (100%)، أي قيمة نختار؟", "Pour rétrécir sous 100%, quelle valeur ?", "To make a sprite smaller than normal (100%), pick:"),
                    practiceOptions = listOf(lt("60%", "60%", "60%"), lt("180%", "180%", "180%")),
                    practiceCorrectIndex = 0,
                    alternativeQuiz = QuizQuestion(
                        prompt = lt("الحجم الطبيعي للكائن يساوي:", "La taille normale est :", "Normal default sprite size is:"),
                        options = listOf(lt("100%", "100%", "100%"), lt("0%", "0%", "0%")),
                        correctIndex = 0,
                        explanation = lt("100% هو الحجم الطبيعي!", "100% est la taille normale !", "100% is normal size!")
                    )
                )
            ),
            Lesson(
                id = "u06_l3", unitId = "unit_06", orderInUnit = 3, durationMinutes = 11,
                title = lt("إضافة المؤثرات الصوتية", "Ajouter des effets sonores", "Adding Sound Effects"),
                recallQuestion = QuizQuestion(
                    prompt = lt("ماذا تفعل لبنة «المظهر التالي»؟", "Que fait « Costume suivant » ?", "What does 'Next costume' do?"),
                    options = listOf(lt("تغير شكل/لون الكائن", "Change l'apparence du lutin", "Changes the sprite's appearance"), lt("تصفر العداد", "Remet le score à zéro", "Resets score")),
                    correctIndex = 0,
                    explanation = lt("ممتاز!", "Parfait !", "Awesome!")
                ),
                goalStatement = lt("سأتمكن من دمج الأصوات مع الحركة والمظاهر لبناء مشهد حيوي.", "Je serai capable d'ajouter des sons synchronisés au mouvement.", "I will be able to synchronize sound tones with movement and looks."),
                conceptSummary = lt("لبنة «شغّل نغمة (1..5)» تضيف نغمات موسيقية لطيفة عند الفوز أو القفز أو الكلام.", "« Jouer bip (1..5) » ajoute des notes musicales quand le robot agit !", "'Play tone (1..5)' adds cheerful musical beeps for actions and celebrations!"),
                iDoDemoTitle = lt("مقطوعة موسيقية قصيرة مع الرقص", "Petite mélodie et danse", "Short Melody & Dance"),
                iDoPreset = StagePreset.OPEN_STUDIO,
                iDoScripts = listOf(scriptOf("sam_bot", blk(BlockType.ON_GREEN_FLAG), blk(BlockType.PLAY_BEEP, 1), blk(BlockType.MOVE_STEPS, 30), blk(BlockType.PLAY_BEEP, 3), blk(BlockType.NEXT_COSTUME), blk(BlockType.PLAY_BEEP, 5))),
                iDoNarration = lt("ثلاث نغمات تصاعدية (1، 3، 5) متزامنة مع الحركة وتبديل المظهر!", "Trois notes (1, 3, 5) synchronisées avec le mouvement !", "Three ascending tones (1, 3, 5) synced with movement and costume!"),
                weDoActivity = GuidedActivity(
                    type = GuidedActivityType.COMPLETE_MISSING,
                    prompt = lt("أكمل المقطع الاحتفالي عند الوصول للهدف: تحرك 40 ← قل مبروك! ← [...]", "Complète la célébration : Avancer 40 → Dire Bravo ! → [...]", "Complete the victory sequence: Move 40 → Say Yay! → [...]"),
                    items = listOf(lt("شغّل نغمة (5)", "Jouer bip (5)", "Play beep (5)"), lt("أعد ضبط المؤقت", "Réinitialiser chrono", "Reset timer")),
                    correctOptionIndex = 0,
                    hints = listOf(
                        lt("تلميح ١: نريد تأثيراً سمعياً للاحتفال.", "Indice 1 : On veut un effet audio.", "Hint 1: We want an audio celebration."),
                        lt("تلميح ٢: اختر لبنة الصوت الوردية.", "Indice 2 : Choisis le bloc rose Son.", "Hint 2: Pick the pink Sound block."),
                        lt("تلميح ٣: شغّل نغمة (5).", "Indice 3 : Jouer bip (5).", "Hint 3: Play beep (5).")
                    )
                ),
                youDoChallenge = LabChallengeSpec(
                    id = "u06_l3_lab",
                    title = lt("حفلة الروبوت الموسيقية", "Concert du robot", "Robot Mini Concert"),
                    prompt = lt("برمج عرضاً يجمع حركتين ونغمتين مختلفتين وجملة ترحيب.", "Programme un spectacle avec déplacement, 2 sons et un dialogue.", "Code a mini show with movement, at least 2 sound beeps, and speech!"),
                    stagePreset = StagePreset.OPEN_STUDIO,
                    starterScripts = listOf(scriptOf("sam_bot", blk(BlockType.ON_GREEN_FLAG))),
                    allowedBlocks = listOf(BlockType.ON_GREEN_FLAG, BlockType.MOVE_STEPS, BlockType.TURN_RIGHT, BlockType.PLAY_BEEP, BlockType.SAY, BlockType.NEXT_COSTUME),
                    rules = listOf(BehaviorRule.PlayedSoundsMin(2), BehaviorRule.PrimarySpriteMovedMinDistance(20f), BehaviorRule.SpriteSpoke("sam_bot", 1)),
                    hint = lt("جرب: تحرك 30 ← شغل نغمة 2 ← المظهر التالي ← شغل نغمة 4 ← قل مرحباً.", "Essaie : Avancer 30, Bip 2, Costume suivant, Bip 4, Dire.", "Try: Move 30, Beep 2, Next Costume, Beep 4, Say.")
                ),
                exitQuiz = QuizQuestion(
                    prompt = lt("أين تُستعمل لبنات الصوت عادة في الألعاب؟", "À quoi servent les sons dans un jeu ?", "How are sound blocks typically used in games?"),
                    options = listOf(lt("لتنبيه اللاعب عند جمع نجمة أو الفوز", "Alerter au gain d'étoile ou à la victoire", "Rewarding star pickups, jumps, or winning"), lt("لإخفاء المتاهة", "Cacher le labyrinthe", "Hiding the maze")),
                    correctIndex = 0,
                    explanation = lt("الصوت يضيف متعة وتغذية راجعة فورية!", "Le son rend le jeu vivant et réactif !", "Sound adds instant feedback and fun!")
                ),
                remediation = RemediationPackage(
                    supportTip = lt("يمكنك كتم الصوت من الإعدادات في أي وقت مع استمرار رؤية موجات الصوت على المسرح!", "Tu peux couper le son dans les paramètres tout en voyant les ondes !", "You can mute sound in Settings anytime while still seeing visual sound waves on stage!"),
                    practicePrompt = lt("أي رقم نغمة يعطي صوتاً أعلى حدة؟", "Quelle note est plus aiguë ?", "Which tone number sounds higher pitched?"),
                    practiceOptions = listOf(lt("نغمة 5", "Bip 5", "Tone 5"), lt("نغمة 1", "Bip 1", "Tone 1")),
                    practiceCorrectIndex = 0,
                    alternativeQuiz = QuizQuestion(
                        prompt = lt("لجمع المظهر والصوت معاً نستخدم:", "Pour combiner visuel et audio :", "To combine visuals and audio, use:"),
                        options = listOf(lt("لبنات المظهر مع لبنات الصوت", "Blocs Apparence + Blocs Son", "Looks blocks + Sound blocks"), lt("لبنة واحدة فقط", "Un seul bloc", "Only one block")),
                        correctIndex = 0,
                        explanation = lt("ممتاز!", "Parfait !", "Perfect!")
                    )
                )
            )
        )
    )

    private fun unit7() = LearningUnit(
        id = "unit_07",
        number = 7,
        title = lt("الحلقات والتكرار", "Boucles et Répétition", "Loops & Repetition"),
        subtitle = lt("اختصر 20 لبنة متشابهة في حلقة واحدة ذكية", "Remplace des blocs répétés par une boucle", "Replace repetitive blocks with smart Repeat loops"),
        conceptId = "loops",
        conceptName = lt("الحلقات التكرارية (Repeat)", "Boucles de répétition", "Repeat Loops"),
        lessons = listOf(
            Lesson(
                id = "u07_l1", unitId = "unit_07", orderInUnit = 1, durationMinutes = 12,
                title = lt("اكتشاف الأنماط المتكررة", "Repérer les motifs répétés", "Spotting Repeating Patterns"),
                recallQuestion = QuizQuestion(
                    prompt = lt("في وحدة المربع، كم مرة كررنا [تحرك 40 + استدر 90°]؟", "Pour le carré, combien de fois [Avancer 40 + Tourner 90°] ?", "For a square, how many times did we repeat [Move 40 + Turn 90°]?"),
                    options = listOf(lt("4 مرات", "4 fois", "4 times"), lt("1 مرة", "1 fois", "1 time")),
                    correctIndex = 0,
                    explanation = lt("4 مرات! وهذا نمط متكرر مثالي للحلقة.", "4 fois ! Un motif parfait pour une boucle.", "4 times! A classic pattern for a loop.")
                ),
                goalStatement = lt("سأتمكن من استبدال الأوامر المكررة بلبنة «كرّر (ن) مرات».", "Je serai capable d'utiliser la boucle « Répéter (n) fois ».", "I will be able to replace repeated commands using a 'Repeat (n) times' loop."),
                conceptSummary = lt("لبنة «كرّر» تضع بداخلها الأوامر التي تتكرر. هذا يجعل البرنامج أقصر وأسهل قراءة!", "« Répéter » englobe les blocs qui se répètent. Le code devient court et propre !", "'Repeat' wraps the blocks that repeat, making scripts shorter and cleaner!"),
                iDoDemoTitle = lt("مربع بـ 3 لبنات داخل حلقة", "Un carré avec une boucle Répéter 4", "Square with Repeat 4 Loop"),
                iDoPreset = StagePreset.OPEN_STUDIO,
                iDoScripts = listOf(
                    scriptOf("sam_bot", blk(BlockType.ON_GREEN_FLAG), blk(BlockType.REPEAT, 4, children = listOf(blk(BlockType.MOVE_STEPS, 45), blk(BlockType.TURN_LEFT, 90))))
                ),
                iDoNarration = lt("بدل 8 لبنات طويلة، وضعنا لبنتين داخل «كرّر 4 مرات» ورسمنا مربعاً كاملاً!", "Au lieu de 8 blocs, 2 blocs dans « Répéter 4 fois » suffisent !", "Instead of 8 blocks, 2 blocks inside 'Repeat 4 times' trace a full square!"),
                weDoActivity = GuidedActivity(
                    type = GuidedActivityType.PREDICT_OUTPUT,
                    prompt = lt("إذا وضعنا «تحرك 20» داخل «كرّر 3 مرات»، فكم خطوة سيتحرك الروبوت إجمالاً؟", "« Avancer 20 » dans « Répéter 3 fois » donne combien de pas au total ?", "'Move 20' inside 'Repeat 3 times' moves how many steps total?"),
                    items = listOf(lt("60 خطوة (20 × 3)", "60 pas (20 × 3)", "60 steps (20 × 3)"), lt("23 خطوة", "23 pas", "23 steps"), lt("20 خطوة", "20 pas", "20 steps")),
                    correctOptionIndex = 0,
                    hints = listOf(
                        lt("تلميح ١: ينفّذ «تحرك 20» ثلاث مرات متتالية.", "Indice 1 : Il avance de 20 trois fois.", "Hint 1: It runs Move 20 three times."),
                        lt("تلميح ٢: 20 + 20 + 20 = ؟", "Indice 2 : 20 + 20 + 20 = ?", "Hint 2: 20 + 20 + 20 = ?"),
                        lt("تلميح ٣: 60 خطوة.", "Indice 3 : 60 pas.", "Hint 3: 60 steps.")
                    )
                ),
                youDoChallenge = LabChallengeSpec(
                    id = "u07_l1_lab",
                    title = lt("العبور الذكي بالحلقة", "Traversée avec boucle", "Smart Loop Crossing"),
                    prompt = lt("استخدم لبنة «كرّر» لإيصال سامبوت عبر الممر المستقيم إلى البوابة (+60) وجمع النجمتين!", "Utilise « Répéter » pour mener SamBot au portail (+60).", "Use a 'Repeat' loop to move SamBot across the corridor to the goal (+60)!"),
                    stagePreset = StagePreset.MAZE_BASIC,
                    starterScripts = listOf(scriptOf("sam_bot", blk(BlockType.ON_GREEN_FLAG))),
                    allowedBlocks = listOf(BlockType.ON_GREEN_FLAG, BlockType.REPEAT, BlockType.MOVE_STEPS),
                    rules = listOf(BehaviorRule.UsedBlockType(BlockType.REPEAT), BehaviorRule.ReachedGoal, BehaviorRule.MinStarsCollected(2)),
                    hint = lt("أضف «كرّر 3 مرات» وبداخلها «تحرك 40» (أو كرر 6 مرات × 20)!", "Ajoute Répéter 3 fois avec Avancer 40 à l'intérieur !", "Use Repeat 3 with Move 40 inside (or Repeat 6 with Move 20)!")
                ),
                exitQuiz = QuizQuestion(
                    prompt = lt("ما الفائدة الكبرى لاستعمال الحلقات؟", "Principal avantage des boucles ?", "Main benefit of using loops?"),
                    options = listOf(lt("تقليل التكرار وجعل البرنامج أقصر وأسهل تعديلاً", "Éviter la répétition et simplifier le code", "Avoid repeating code and make scripts shorter"), lt("إيقاف الحاسوب", "Éteindre l'ordinateur", "Shut down computer")),
                    correctIndex = 0,
                    explanation = lt("بالضبط! مبدأ عدم التكرار أساسي في البرمجة.", "Exact ! Moins de blocs, plus clair.", "Exactly! Less repetition, cleaner code.")
                ),
                remediation = RemediationPackage(
                    supportTip = lt("الحلقة تقول للحاسوب: افعل ما بداخل الصندوق البرتقالي عدداً محدداً من المرات!", "La boucle répète tout ce qui est dedans N fois !", "A loop tells the computer: run everything inside the orange C-block N times!"),
                    practicePrompt = lt("لتنفيذ خطوة 5 مرات، كم نكتب في عدد مرات التكرار؟", "Pour faire une action 5 fois, quel nombre dans Répéter ?", "To run an action 5 times, what number goes in Repeat?"),
                    practiceOptions = listOf(lt("5", "5", "5"), lt("1", "1", "1")),
                    practiceCorrectIndex = 0,
                    alternativeQuiz = QuizQuestion(
                        prompt = lt("كرّر 4 مرات { تحرك 10 } تساوي:", "Répéter 4 { Avancer 10 } équivaut à :", "Repeat 4 { Move 10 } equals:"),
                        options = listOf(lt("40 خطوة", "40 pas", "40 steps"), lt("14 خطوة", "14 pas", "14 steps")),
                        correctIndex = 0,
                        explanation = lt("4 × 10 = 40!", "4 × 10 = 40 !", "4 × 10 = 40!")
                    )
                )
            ),
            Lesson(
                id = "u07_l2", unitId = "unit_07", orderInUnit = 2, durationMinutes = 12,
                title = lt("الحلقات مع الحركات والرسوم المتحركة", "Boucles et animations", "Loops & Animations"),
                recallQuestion = QuizQuestion(
                    prompt = lt("كم خطوة يقطعها كرّر 5 { تحرك 10 }؟", "Combien de pas pour Répéter 5 { Avancer 10 } ?", "How many steps in Repeat 5 { Move 10 }?"),
                    options = listOf(lt("50 خطوة", "50 pas", "50 steps"), lt("15 خطوة", "15 pas", "15 steps")),
                    correctIndex = 0,
                    explanation = lt("5 × 10 = 50.", "5 × 10 = 50.", "5 × 10 = 50.")
                ),
                goalStatement = lt("سأتمكن من تحريك مظهر الكائن وصوته بشكل متكرر لصنع رسم متحرك.", "Je serai capable d'animer un lutin avec une boucle.", "I will be able to animate a sprite's costume and movement inside a loop."),
                conceptSummary = lt("وضع «المظهر التالي» و«تحرك» و«انتظر» داخل حلقة «كرّر» يصنع حركة مشي ورسوماً متحركة!", "Mettre Costume suivant + Avancer + Attendre dans Répéter crée une vraie animation !", "Putting Next Costume + Move + Wait inside Repeat creates smooth walking animations!"),
                iDoDemoTitle = lt("مشي الروبوت المتلون", "Marche animée du robot", "Animated Robot Walk"),
                iDoPreset = StagePreset.OPEN_STUDIO,
                iDoScripts = listOf(scriptOf("sam_bot", blk(BlockType.ON_GREEN_FLAG), blk(BlockType.REPEAT, 4, children = listOf(blk(BlockType.MOVE_STEPS, 20), blk(BlockType.NEXT_COSTUME), blk(BlockType.WAIT, 1))))),
                iDoNarration = lt("في كل تكرار يتقدم الروبوت ويبدّل لونه فيبدو كأنه يمشي!", "À chaque tour il avance et change de costume !", "Each iteration moves forward and switches costume!"),
                weDoActivity = GuidedActivity(
                    type = GuidedActivityType.FIND_BUG,
                    prompt = lt("وضع طالب «كرّر 1000 مرة { تحرك 20 }». ما المشكلة المحتملة؟", "Un élève écrit « Répéter 1000 fois { Avancer 20 } ». Quel est le souci ?", "A student wrote 'Repeat 1000 { Move 20 }'. What is the issue?"),
                    items = listOf(lt("تكرار مبالغ فيه يوقف الحماية الزمنية/العددية للبرنامج", "Boucle excessive qui déclenche la limite de sécurité", "Excessive loop count hits safety limit"), lt("المتغير خطأ", "Mauvaise variable", "Wrong variable")),
                    correctOptionIndex = 0,
                    hints = listOf(
                        lt("تلميح ١: فكر في حدود المسرح والأمان.", "Indice 1 : Pense aux limites de la scène et sécurité.", "Hint 1: Think about stage bounds and safety."),
                        lt("تلميح ٢: محركنا يضع حداً أقصى لحماية التطبيق من التجمد.", "Indice 2 : Notre moteur limite les boucles trop grandes.", "Hint 2: Our engine bounds huge loops so the app never freezes."),
                        lt("تلميح ٣: الخيار الأول.", "Indice 3 : Première option.", "Hint 3: First option.")
                    )
                ),
                youDoChallenge = LabChallengeSpec(
                    id = "u07_l2_lab",
                    title = lt("رسوم الروبوت الراقص", "Danse animée du robot", "Animated Robot Dance"),
                    prompt = lt("اصنع حلقة «كرّر» تجعل الروبوت يتحرك ويبدّل مظهره ويصدر صوتين على الأقل.", "Crée une boucle avec mouvement, changement de costume et au moins 2 bips.", "Create a loop with movement, costume changes, and at least 2 sound beeps!"),
                    stagePreset = StagePreset.OPEN_STUDIO,
                    starterScripts = listOf(scriptOf("sam_bot", blk(BlockType.ON_GREEN_FLAG))),
                    allowedBlocks = listOf(BlockType.ON_GREEN_FLAG, BlockType.REPEAT, BlockType.MOVE_STEPS, BlockType.NEXT_COSTUME, BlockType.PLAY_BEEP, BlockType.TURN_RIGHT),
                    rules = listOf(BehaviorRule.UsedBlockType(BlockType.REPEAT), BehaviorRule.PlayedSoundsMin(2), BehaviorRule.CostumeChanged("sam_bot")),
                    hint = lt("كرر 3 مرات { تحرك 15، المظهر التالي، شغل نغمة 2 }.", "Répéter 3 { Avancer 15, Costume suivant, Bip 2 }.", "Repeat 3 { Move 15, Next Costume, Play Beep 2 }.")
                ),
                exitQuiz = QuizQuestion(
                    prompt = lt("لماذا يضع محرك البرمجة حداً أقصى لعدد خطوات الحلقات؟", "Pourquoi le moteur limite-t-il le nombre max de pas d'une boucle ?", "Why does the engine cap maximum loop steps?"),
                    options = listOf(lt("لمنع تجمد التطبيق عند كتابة تكرار كبير جداً", "Pour empêcher le gel de l'application", "To keep the app responsive and prevent freezes"), lt("لمنع الرسوم المتحركة", "Pour bloquer l'animation", "To stop animations")),
                    correctIndex = 0,
                    explanation = lt("الأمان والاستقرار يحميان تطبيقك دائماً!", "La sécurité garde l'application fluide !", "Safety bounds keep the app smooth and responsive!")
                ),
                remediation = RemediationPackage(
                    supportTip = lt("حلقات قصيرة بين 2 و10 مرات تكفي لمعظم الألعاب والرسوم!", "Entre 2 et 10 répétitions suffisent presque toujours !", "Short loops between 2 and 10 times handle most animations!"),
                    practicePrompt = lt("كم مرة نكرر { المظهر التالي } ليعود الشكل الأصلي من 3 مظاهر؟", "Avec 3 costumes, combien de fois Costume suivant pour revenir au 1er ?", "With 3 costumes, how many Next Costumes return to start?"),
                    practiceOptions = listOf(lt("3 مرات", "3 fois", "3 times"), lt("1 مرة", "1 fois", "1 time")),
                    practiceCorrectIndex = 0,
                    alternativeQuiz = QuizQuestion(
                        prompt = lt("ماذا نضع داخل الحلقة لتبديل شكل الروبوت في كل خطوة؟", "Que mettre dans la boucle pour animer le lutin ?", "What goes in the loop to animate the sprite?"),
                        options = listOf(lt("المظهر التالي", "Costume suivant", "Next costume"), lt("أعد ضبط المؤقت", "Réinitialiser chrono", "Reset timer")),
                        correctIndex = 0,
                        explanation = lt("صحيح!", "Exact !", "Correct!")
                    )
                )
            ),
            Lesson(
                id = "u07_l3", unitId = "unit_07", orderInUnit = 3, durationMinutes = 13,
                title = lt("السلّم والحلقات المركبة", "Escaliers et boucles combinées", "Staircases & Multi-Step Loops"),
                recallQuestion = QuizQuestion(
                    prompt = lt("كم لبنة نحتاج داخل «كرّر» لرسم مربع؟", "Combien de blocs dans Répéter pour un carré ?", "How many blocks inside Repeat for a square?"),
                    options = listOf(lt("2 (تحرك + استدر)", "2 (Avancer + Tourner)", "2 (Move + Turn)"), lt("10", "10", "10")),
                    correctIndex = 0,
                    explanation = lt("نعم، لبنتان فقط تتكرران 4 مرات.", "Oui, 2 blocs répétés 4 fois.", "Yes, just 2 blocks repeated 4 times.")
                ),
                goalStatement = lt("سأتمكن من وضع عدة خطوات داخل حلقة واحدة لرسم أشكال هندسية.", "Je serai capable d'enchaîner plusieurs actions dans une boucle.", "I will be able to combine multiple actions inside one loop to build geometric patterns."),
                conceptSummary = lt("يمكن للحلقة أن تحتوي 4 أو 5 لبنات معاً لتكرار حركة معقدة مثل صعود درج.", "Une boucle peut contenir plusieurs blocs pour répéter un motif comme un escalier.", "A loop can contain several blocks to repeat a multi-step pattern like climbing stairs!"),
                iDoDemoTitle = lt("صعود 3 درجات بالحلقة", "Monter 3 marches en boucle", "Climbing 3 Stairs with a Loop"),
                iDoPreset = StagePreset.OPEN_STUDIO,
                iDoScripts = listOf(scriptOf("sam_bot", blk(BlockType.ON_GREEN_FLAG), blk(BlockType.REPEAT, 3, children = listOf(blk(BlockType.MOVE_STEPS, 25), blk(BlockType.TURN_LEFT, 90), blk(BlockType.MOVE_STEPS, 25), blk(BlockType.TURN_RIGHT, 90))))),
                iDoNarration = lt("أربع لبنات داخل «كرّر 3» رسمت سلماً جميلاً من 3 درجات!", "4 blocs dans Répéter 3 dessinent un bel escalier !", "4 blocks inside Repeat 3 drew a neat 3-step staircase!"),
                weDoActivity = GuidedActivity(
                    type = GuidedActivityType.PREDICT_OUTPUT,
                    prompt = lt("في حلقة السلم: تحرك 20 لليمين، اصعد 20 للأعلى، تتكرر 3 مرات من (0,0). أين ينتهي الروبوت؟", "Escalier (+20 droite, +20 haut) répété 3 fois depuis (0, 0). Position finale ?", "Staircase (+20 right, +20 up) repeated 3 times from (0, 0). Final spot?"),
                    items = listOf(lt("(60, 60)", "(60, 60)", "(60, 60)"), lt("(20, 20)", "(20, 20)", "(20, 20)"), lt("(0, 60)", "(0, 60)", "(0, 60)")),
                    correctOptionIndex = 0,
                    hints = listOf(
                        lt("تلميح ١: في كل درجة يزيد X بـ 20 و Y بـ 20.", "Indice 1 : Chaque marche ajoute +20 à X et Y.", "Hint 1: Each step adds +20 to X and Y."),
                        lt("تلميح ٢: 3 × 20 = 60.", "Indice 2 : 3 × 20 = 60.", "Hint 2: 3 × 20 = 60."),
                        lt("تلميح ٣: (60, 60).", "Indice 3 : (60, 60).", "Hint 3: (60, 60).")
                    )
                ),
                youDoChallenge = LabChallengeSpec(
                    id = "u07_l3_lab",
                    title = lt("برج الإحداثيات بالحلقة", "Escalier vers (60, 60)", "Staircase to (60, 60)"),
                    prompt = lt("استخدم حلقة «كرّر» للوصول من (0, 0) إلى (60, 60) عبر 3 خطوات أو درجات.", "Utilise Répéter pour aller de (0, 0) à (60, 60).", "Use a Repeat loop to reach (60, 60) from (0, 0)!"),
                    stagePreset = StagePreset.OPEN_STUDIO,
                    starterScripts = listOf(scriptOf("sam_bot", blk(BlockType.ON_GREEN_FLAG))),
                    allowedBlocks = listOf(BlockType.ON_GREEN_FLAG, BlockType.REPEAT, BlockType.CHANGE_X, BlockType.CHANGE_Y, BlockType.MOVE_STEPS, BlockType.TURN_LEFT, BlockType.TURN_RIGHT),
                    rules = listOf(BehaviorRule.UsedBlockType(BlockType.REPEAT), BehaviorRule.PrimarySpriteEndedNear(60f, 60f, 10f)),
                    hint = lt("كرر 3 مرات { غيّر س بمقدار 20، غيّر ص بمقدار 20 }.", "Répéter 3 { Ajouter 20 à x, Ajouter 20 à y }.", "Repeat 3 { Change x by 20, Change y by 20 }.")
                ),
                exitQuiz = QuizQuestion(
                    prompt = lt("هل يمكن وضع أكثر من نوع من اللبنات داخل حلقة «كرّر»؟", "Peut-on mettre plusieurs types de blocs dans Répéter ?", "Can you put different types of blocks inside one Repeat loop?"),
                    options = listOf(lt("نعم، أي عدد من اللبنات بالترتيب", "Oui, autant de blocs qu'on veut", "Yes, any sequence of blocks"), lt("لا، لبنة واحدة فقط", "Non, un seul bloc", "No, only one block")),
                    correctIndex = 0,
                    explanation = lt("نعم! وتُنفذ جميعها بالترتيب في كل دورة.", "Oui ! Tous s'exécutent dans l'ordre à chaque tour.", "Yes! All run in order every iteration.")
                ),
                remediation = RemediationPackage(
                    supportTip = lt("تخيّل الحلقة مثل أغنية لها لازمة تتكرر من 3 أسطر!", "La boucle est comme un refrain de 3 lignes qu'on chante 3 fois !", "A loop is like a chorus with multiple lines sung together!"),
                    practicePrompt = lt("كرّر 2 { تحرك 10، قل أهلاً } كم مرة ستظهر كلمة أهلاً؟", "Répéter 2 { Avancer 10, Dire Salut } : combien de « Salut » ?", "Repeat 2 { Move 10, Say Hi } — how many times does it say Hi?"),
                    practiceOptions = listOf(lt("مرتين", "2 fois", "2 times"), lt("مرة واحدة", "1 fois", "1 time")),
                    practiceCorrectIndex = 0,
                    alternativeQuiz = QuizQuestion(
                        prompt = lt("ما ترتيب تنفيذ { أ ، ب } داخل كرّر 2؟", "Ordre d'exécution de { A, B } dans Répéter 2 ?", "Execution order of { A, B } inside Repeat 2?"),
                        options = listOf(lt("أ ← ب ← أ ← ب", "A → B → A → B", "A → B → A → B"), lt("أ ← أ ← ب ← ب", "A → A → B → B", "A → A → B → B")),
                        correctIndex = 0,
                        explanation = lt("أحسنت! ينفذ الكل ثم يعيد من البداية.", "Bravo ! Tout le bloc puis recommence.", "Right! Runs full body, then repeats.")
                    )
                )
            )
        )
    )

    private fun unit8() = LearningUnit(
        id = "unit_08",
        number = 8,
        title = lt("الاستشعار والتفاعل", "Capteurs et Interaction", "Sensing & Interaction"),
        subtitle = lt("اجعل الروبوت يحسّ بالنجوم والجدران والهدف", "Permets au robot de détecter étoiles, murs et arrivée", "Let the robot sense stars, walls, and goals"),
        conceptId = "sensing",
        conceptName = lt("الاستشعار والتفاعل مع البيئة", "Détection et capteurs", "Environmental Sensing"),
        lessons = listOf(
            Lesson(
                id = "u08_l1", unitId = "unit_08", orderInUnit = 1, durationMinutes = 11,
                title = lt("ملامسة النجمة والتقاطها", "Toucher et collecter une étoile", "Touching & Collecting Stars"),
                recallQuestion = QuizQuestion(
                    prompt = lt("كيف يعرف اللاعب أنه جمع نجمة في اللعبة؟", "Comment un jeu sait-il qu'une étoile est touchée ?", "How does a game know a player touched a star?"),
                    options = listOf(lt("عبر الاستشعار بالملامسة (Sensing)", "Grâce aux capteurs de contact", "Using Sensing / Touch detection"), lt("بالتخمين العشوائي", "Au hasard", "Random guessing")),
                    correctIndex = 0,
                    explanation = lt("الاستشعار هو حواس الكائن في العالم الرقمي!", "Les capteurs sont les sens du lutin !", "Sensing gives sprites senses in their world!")
                ),
                goalStatement = lt("سأتمكن من التقاط النجوم والتفاعل معها باستخدام الاستشعار.", "Je serai capable de détecter et collecter les étoiles.", "I will be able to detect and collect stars using Sensing."),
                conceptSummary = lt("في ساحة جمع النجوم، يتحسس الروبوت وجود نجمة قريبة عبر الشرط <ملامس لنجمة> ثم ينفّذ «التقط النجمة»!", "Le capteur <Touche étoile> vérifie la proximité pour déclencher « Collecter l'étoile » !", "<Touching star> checks if a star is nearby so the robot can 'Collect star'!"),
                iDoDemoTitle = lt("فحص والتقاط النجوم في حلقة", "Détecter et collecter en boucle", "Sense & Collect in a Loop"),
                iDoPreset = StagePreset.STAR_COLLECTOR,
                iDoScripts = listOf(
                    scriptOf("sam_bot", blk(BlockType.ON_GREEN_FLAG), blk(BlockType.REPEAT, 3, children = listOf(blk(BlockType.MOVE_STEPS, 40), blk(BlockType.IF_THEN, cond = cond(ConditionType.TOUCHING_STAR), children = listOf(blk(BlockType.COLLECT_STAR), blk(BlockType.PLAY_BEEP, 4))))))
                ),
                iDoNarration = lt("في كل خطوة يفحص سامبوت: هل ألمس نجمة؟ نعم ← يلتقطها ويصدر رنيناً!", "À chaque pas : est-ce que je touche une étoile ? Oui → Collecte et Bip !", "Each step SamBot checks: Touching star? Yes → Collects it & beeps!"),
                weDoActivity = GuidedActivity(
                    type = GuidedActivityType.COMPLETE_MISSING,
                    prompt = lt("لمس الروبوت نجمة على المسرح. ماذا نضع داخل «إذا <ملامس لنجمة>» لإخفائها؟", "Le robot touche une étoile. Que mettre dans « Si <Touche étoile> » ?", "Robot touches a star. What goes inside 'If <Touching star>'?"),
                    items = listOf(lt("التقط النجمة", "Collecter l'étoile", "Collect star"), lt("اتجه 180°", "S'orienter 180°", "Point 180°"), lt("انتظر 5 ثوانٍ", "Attendre 5 sec", "Wait 5 sec")),
                    correctOptionIndex = 0,
                    hints = listOf(
                        lt("تلميح ١: نريد جمع النجمة من المسرح.", "Indice 1 : On veut ramasser l'étoile.", "Hint 1: We want to pick up the star."),
                        lt("تلميح ٢: ابحث في فئة الاستشعار السماوية.", "Indice 2 : Regarde dans la catégorie Capteurs.", "Hint 2: Check cyan Sensing blocks."),
                        lt("تلميح ٣: التقط النجمة.", "Indice 3 : Collecter l'étoile.", "Hint 3: Collect star.")
                    )
                ),
                youDoChallenge = LabChallengeSpec(
                    id = "u08_l1_lab",
                    title = lt("صياد النجوم الثلاث", "Chasseur des 3 étoiles", "3-Star Collector"),
                    prompt = lt("اجعل سامبوت يلتقط النجوم الثلاث (عند -20، +20، +60) باستخدام «التقط النجمة».", "Collecte les 3 étoiles à (-20, +20, +60) avec « Collecter l'étoile ».", "Move SamBot to collect all 3 stars at (-20, +20, +60) using Collect Star!"),
                    stagePreset = StagePreset.STAR_COLLECTOR,
                    starterScripts = listOf(scriptOf("sam_bot", blk(BlockType.ON_GREEN_FLAG))),
                    allowedBlocks = listOf(BlockType.ON_GREEN_FLAG, BlockType.REPEAT, BlockType.MOVE_STEPS, BlockType.IF_THEN, BlockType.COLLECT_STAR, BlockType.PLAY_BEEP),
                    rules = listOf(BehaviorRule.MinStarsCollected(3), BehaviorRule.UsedBlockType(BlockType.COLLECT_STAR)),
                    hint = lt("كرر 3 مرات { تحرك 40، التقط النجمة }!", "Répéter 3 { Avancer 40, Collecter étoile } !", "Repeat 3 { Move 40, Collect star }!")
                ),
                exitQuiz = QuizQuestion(
                    prompt = lt("ماذا يُرجع مستشعر <ملامس لنجمة> عندما يكون الروبوت بعيداً عنها؟", "Que renvoie <Touche étoile> si le robot est loin ?", "What does <Touching star> report when far from stars?"),
                    options = listOf(lt("خطأ (False)", "Faux (False)", "False"), lt("صحيح دائماً", "Toujours vrai", "Always True")),
                    correctIndex = 0,
                    explanation = lt("المستشعر يرجع صحيح فقط عند تحقق التلامس!", "Le capteur est vrai uniquement au contact !", "Sensing is True only when actually touching!")
                ),
                remediation = RemediationPackage(
                    supportTip = lt("المستشعرات تجيب بنعم (صحيح) أو لا (خطأ) في اللحظة الحالية من موقع الروبوت.", "Un capteur répond Oui ou Non selon la position actuelle.", "Sensors answer Yes/True or No/False based on current position!"),
                    practicePrompt = lt("متى يصبح <ملامس لنجمة> صحيحاً؟", "Quand <Touche étoile> devient-il Vrai ?", "When does <Touching star> become True?"),
                    practiceOptions = listOf(lt("عندما يقترب الروبوت فوق النجمة", "Quand le robot arrive sur l'étoile", "When robot lands on a star"), lt("قبل أن يتحرك أبداً", "Avant de bouger", "Before moving")),
                    practiceCorrectIndex = 0,
                    alternativeQuiz = QuizQuestion(
                        prompt = lt("أي فئة تحتوي لبنة «التقط النجمة»؟", "Où trouver « Collecter étoile » ?", "Which category holds 'Collect star'?"),
                        options = listOf(lt("الاستشعار (السماوي)", "Capteurs (Cyan)", "Sensing (Cyan)"), lt("الأصوات", "Sons", "Sound")),
                        correctIndex = 0,
                        explanation = lt("صحيح!", "Exact !", "Correct!")
                    )
                )
            ),
            Lesson(
                id = "u08_l2", unitId = "unit_08", orderInUnit = 2, durationMinutes = 12,
                title = lt("استشعار الجدران في المتاهة", "Détecter les murs", "Sensing Maze Walls"),
                recallQuestion = QuizQuestion(
                    prompt = lt("ما حواس الروبوت داخل المسرح؟", "Quels sont les sens du robot ?", "What are the robot's senses on stage?"),
                    options = listOf(lt("لبنات وشروط الاستشعار", "Les capteurs", "Sensing blocks & conditions"), lt("الخلفية فقط", "Le fond seul", "Background only")),
                    correctIndex = 0,
                    explanation = lt("ممتاز!", "Bravo !", "Awesome!")
                ),
                goalStatement = lt("سأتمكن من استشعار جدار أمامي لتغيير الاتجاه قبل الاصطدام.", "Je serai capable de détecter un mur devant et tourner.", "I will be able to sense a wall ahead and turn before bumping."),
                conceptSummary = lt("الشرط <جدار أمامي> يفحص المنطقة أمام الروبوت مباشرة، فيستدير ذكياً عند وجود حاجز!", "<Mur devant> vérifie devant le robot pour tourner avant de cogner !", "<Wall ahead> checks right in front of the robot so it can turn smartly!"),
                iDoDemoTitle = lt("روبوت ذكي يتفادى الجدار", "Robot intelligent évitant un mur", "Smart Wall-Avoiding Robot"),
                iDoPreset = StagePreset.MAZE_TURNS,
                iDoScripts = listOf(
                    scriptOf("sam_bot", blk(BlockType.ON_GREEN_FLAG), blk(BlockType.REPEAT, 8, children = listOf(blk(BlockType.IF_THEN, cond = cond(ConditionType.TOUCHING_WALL), children = listOf(blk(BlockType.TURN_LEFT, 90))), blk(BlockType.MOVE_STEPS, 20))))
                ),
                iDoNarration = lt("كلما رأى جداراً أمامه، يستدير يساراً 90° ثم يكمل طريقه!", "Dès qu'un mur est devant, il tourne à gauche 90° puis avance !", "Whenever a wall is ahead, it turns left 90° and keeps moving!"),
                weDoActivity = GuidedActivity(
                    type = GuidedActivityType.PREDICT_OUTPUT,
                    prompt = lt("يمشي الروبوت للأمام ويفحص: إذا <جدار أمامي> ← استدر يساراً 90°. ماذا يحدث إذا كان الطريق مفتوحاً؟", "Si <Mur devant> → Tourner gauche 90°. Que fait-il si la voie est libre ?", "If <Wall ahead> → Turn left 90°. What happens if the path is clear?"),
                    items = listOf(lt("لا يستدير ويكمل سيره للأمام", "Il ne tourne pas et continue tout droit", "Skips the turn and keeps moving straight"), lt("يتوقف نهائياً", "Il s'arrête pour toujours", "Stops forever")),
                    correctOptionIndex = 0,
                    hints = listOf(
                        lt("تلميح ١: الشرط يكون خطأ عند خلو الطريق.", "Indice 1 : La condition est Fausse si rien n'est devant.", "Hint 1: Condition is False when clear."),
                        lt("تلميح ٢: ما بداخل «إذا» لا يُنفذ إلا عندما يكون الشرط صحيحاً.", "Indice 2 : Le contenu du « Si » ne s'exécute que si Vrai.", "Hint 2: Body of If only runs when True."),
                        lt("تلميح ٣: يكمل سيره للأمام.", "Indice 3 : Il continue tout droit.", "Hint 3: Keeps moving straight.")
                    )
                ),
                youDoChallenge = LabChallengeSpec(
                    id = "u08_l2_lab",
                    title = lt("الروبوت المتفادي للجدران", "Éviteur de murs", "Smart Wall Avoider"),
                    prompt = lt("استخدم الشرط <جدار أمامي> داخل حلقة ليوصل سامبوت نفسه للبوابة دون أي اصطدام!", "Utilise <Mur devant> dans une boucle pour atteindre le portail sans choc !", "Use <Wall ahead> inside a loop so SamBot steers around walls to the goal!"),
                    stagePreset = StagePreset.MAZE_TURNS,
                    starterScripts = listOf(scriptOf("sam_bot", blk(BlockType.ON_GREEN_FLAG))),
                    allowedBlocks = listOf(BlockType.ON_GREEN_FLAG, BlockType.REPEAT, BlockType.IF_THEN, BlockType.MOVE_STEPS, BlockType.TURN_LEFT, BlockType.TURN_RIGHT),
                    rules = listOf(BehaviorRule.ReachedGoal, BehaviorRule.NoWallHits, BehaviorRule.UsedBlockType(BlockType.IF_THEN)),
                    hint = lt("كرر 9 مرات { إذا <جدار أمامي> { استدر يساراً 90° }، تحرك 20 }.", "Répéter 9 { Si <Mur devant> { Tourner gauche 90° }, Avancer 20 }.", "Repeat 9 { If <Wall ahead> { Turn left 90° }, Move 20 }.")
                ),
                exitQuiz = QuizQuestion(
                    prompt = lt("ما الفائدة من فحص <جدار أمامي> قبل التحرك؟", "Pourquoi tester <Mur devant> avant d'avancer ?", "Why test <Wall ahead> before moving?"),
                    options = listOf(lt("لتغيير الاتجاه تلقائياً قبل الاصطدام", "Pour tourner automatiquement avant le choc", "To turn automatically before hitting the wall"), lt("لإبطاء الساعة", "Pour ralentir l'horloge", "To slow the clock")),
                    correctIndex = 0,
                    explanation = lt("هذا سر الروبوتات الذكية ذاتية القيادة!", "C'est le secret des robots autonomes !", "That's how real autonomous robots navigate!")
                ),
                remediation = RemediationPackage(
                    supportTip = lt("مثل الحساس الأمامي في السيارة الذكية: يرى العائق قبل لمسه!", "Comme le capteur de recul d'une voiture : il prévient avant le choc !", "Like a smart car sensor: detects obstacles before bumping!"),
                    practicePrompt = lt("ماذا ننفذ إذا كان هناك جدار أمامنا؟", "Que faire s'il y a un mur devant ?", "What should we do if a wall is ahead?"),
                    practiceOptions = listOf(lt("نستدير 90° لطريق مفتوح", "Tourner de 90° vers la voie libre", "Turn 90° toward open path"), lt("ندخل داخل الجدار", "Traverser le mur", "Walk into the wall")),
                    practiceCorrectIndex = 0,
                    alternativeQuiz = QuizQuestion(
                        prompt = lt("أين نضع فحص <جدار أمامي> ليعمل طوال الرحلة؟", "Où placer <Mur devant> pour vérifier tout le trajet ?", "Where should <Wall ahead> sit to check continuously?"),
                        options = listOf(lt("داخل حلقة تكرار", "Dans une boucle Répéter", "Inside a Repeat loop"), lt("خارج البرنامج", "Hors du programme", "Outside the script")),
                        correctIndex = 0,
                        explanation = lt("أحسنت! داخل الحلقة يفحص باستمرار.", "Bravo ! Dans la boucle il vérifie en continu.", "Great! Inside a loop it checks continuously.")
                    )
                )
            ),
            Lesson(
                id = "u08_l3", unitId = "unit_08", orderInUnit = 3, durationMinutes = 11,
                title = lt("استشعار الوصول للهدف", "Détecter l'arrivée", "Sensing Goal Arrival"),
                recallQuestion = QuizQuestion(
                    prompt = lt("كيف نمنع الروبوت من الاصطدام بالجدار؟", "Comment éviter les murs ?", "How do we avoid bumping walls?"),
                    options = listOf(lt("نفحص <جدار أمامي> ونستدير", "Tester <Mur devant> et tourner", "Check <Wall ahead> and turn"), lt("نحذف الكائن", "Supprimer le lutin", "Delete sprite")),
                    correctIndex = 0,
                    explanation = lt("صحيح!", "Exact !", "Correct!")
                ),
                goalStatement = lt("سأتمكن من تفعيل احتفال الفوز عند استشعار ملامسة بوابة الهدف.", "Je serai capable de célébrer la victoire au contact du portail.", "I will be able to trigger a victory celebration when sensing the goal portal."),
                conceptSummary = lt("الشرط <ملامس للهدف> يكتشف لحظة دخول الروبوت في البوابة ليقول «فزت!» ويطلق نغمة النصر.", "<Touche l'arrivée> détecte le portail pour lancer son et message de victoire !", "<Touching goal> detects the portal so your character can cheer and chime!"),
                iDoDemoTitle = lt("حفل الوصول للبوابة", "Célébration au portail", "Portal Victory Celebration"),
                iDoPreset = StagePreset.MAZE_BASIC,
                iDoScripts = listOf(
                    scriptOf("sam_bot", blk(BlockType.ON_GREEN_FLAG), blk(BlockType.MOVE_STEPS, 120), blk(BlockType.IF_THEN, cond = cond(ConditionType.TOUCHING_GOAL), children = listOf(blk(BlockType.PLAY_BEEP, 5), blk(BlockType.SAY, 2, text = "وصلت للهدف!"))))
                ),
                iDoNarration = lt("بمجرد وصوله للبوابة تحقق الشرط <ملامس للهدف> فانطلق الصوت والرسالة!", "Dès qu'il atteint le portail, <Touche l'arrivée> déclenche son et joie !", "As soon as it reached the portal, <Touching goal> triggered sound & speech!"),
                weDoActivity = GuidedActivity(
                    type = GuidedActivityType.COMPLETE_MISSING,
                    prompt = lt("وصل الروبوت للبوابة ونريد تشغيل صوت النصر فقط إذا لامس الهدف. أي شرط نختار؟", "Quel capteur choisir pour fêter uniquement à l'arrivée ?", "Which condition celebrates only when touching the portal?"),
                    items = listOf(lt("ملامس للهدف", "Touche l'arrivée", "Touching goal"), lt("جدار أمامي", "Mur devant", "Wall ahead")),
                    correctOptionIndex = 0,
                    hints = listOf(
                        lt("تلميح ١: نريد فحص بوابة النهاية.", "Indice 1 : On veut vérifier le portail d'arrivée.", "Hint 1: Check the goal portal."),
                        lt("تلميح ٢: ملامس للهدف.", "Indice 2 : Touche l'arrivée.", "Hint 2: Touching goal."),
                        lt("تلميح ٣: الخيار الأول.", "Indice 3 : Première option.", "Hint 3: First option.")
                    )
                ),
                youDoChallenge = LabChallengeSpec(
                    id = "u08_l3_lab",
                    title = lt("بوابة النصر التفاعلية", "Portail de victoire", "Victory Portal Challenge"),
                    prompt = lt("أوصل سامبوت لبوابة الهدف واستعمل <ملامس للهدف> ليهتف ويطلق نغمة!", "Atteins le portail et utilise <Touche l'arrivée> pour parler et jouer un bip !", "Reach the goal and use If <Touching goal> to say victory and play a beep!"),
                    stagePreset = StagePreset.MAZE_BASIC,
                    starterScripts = listOf(scriptOf("sam_bot", blk(BlockType.ON_GREEN_FLAG))),
                    allowedBlocks = listOf(BlockType.ON_GREEN_FLAG, BlockType.MOVE_STEPS, BlockType.REPEAT, BlockType.IF_THEN, BlockType.SAY, BlockType.PLAY_BEEP),
                    rules = listOf(BehaviorRule.ReachedGoal, BehaviorRule.UsedBlockType(BlockType.IF_THEN), BehaviorRule.SpriteSpoke("sam_bot", 1), BehaviorRule.PlayedSoundsMin(1)),
                    hint = lt("تحرك 120، ثم أضف: إذا <ملامس للهدف> { شغل نغمة 5، قل وصلت! }.", "Avance 120, puis Si <Touche l'arrivée> { Bip 5, Dire Gagné ! }.", "Move 120, then If <Touching goal> { Play beep 5, Say Won! }.")
                ),
                exitQuiz = QuizQuestion(
                    prompt = lt("ماذا نحتاج لجعل الكائن يردّ تلقائياً على محيطه؟", "Que faut-il pour qu'un lutin réagisse à son environnement ?", "What lets a sprite react automatically to its surroundings?"),
                    options = listOf(lt("دمج الاستشعار مع الشروط", "Combiner capteurs et conditions", "Combining sensing with conditionals"), lt("مسح كل اللبنات", "Tout supprimer", "Deleting all blocks")),
                    correctIndex = 0,
                    explanation = lt("استشعار + شرط = ذكاء تفاعلي حقيقي!", "Capteur + condition = vraie interactivité !", "Sensing + condition = real interactive intelligence!")
                ),
                remediation = RemediationPackage(
                    supportTip = lt("الاستشعار يخبرنا «ماذا يحدث الآن؟» والشرط يقرر «ماذا نفعل الآن؟».", "Le capteur dit « Que se passe-t-il ? », la condition décide « Que faire ? ».", "Sensing tells 'What is happening?', Condition decides 'What should we do?'."),
                    practicePrompt = lt("إذا تحرك 20 خطوة فقط في الممر (ولم يصل للبوابة عند +60)، هل ينطلق صوت الفوز داخل <ملامس للهدف>؟", "S'il s'arrête loin du portail, le son de victoire dans <Touche l'arrivée> joue-t-il ?", "If stopped far from the portal, does the sound inside <Touching goal> play?"),
                    practiceOptions = listOf(lt("لا، لأن الشرط لم يتحقق بعد", "Non, car la condition est fausse", "No, because the condition is False"), lt("نعم دائماً", "Oui toujours", "Yes always")),
                    practiceCorrectIndex = 0,
                    alternativeQuiz = QuizQuestion(
                        prompt = lt("أي شرط يتحقق عند دخول البوابة؟", "Quel capteur devient vrai dans le portail ?", "Which condition is True inside the portal?"),
                        options = listOf(lt("ملامس للهدف", "Touche l'arrivée", "Touching goal"), lt("المصباح مضاء", "Lampe allumée", "Lamp is ON")),
                        correctIndex = 0,
                        explanation = lt("أحسنت!", "Parfait !", "Great!")
                    )
                )
            )
        )
    )
}
