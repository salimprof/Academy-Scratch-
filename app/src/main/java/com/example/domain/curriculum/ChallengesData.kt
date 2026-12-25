package com.example.domain.curriculum

import com.example.domain.engine.BehaviorRule
import com.example.domain.engine.BlockType
import com.example.domain.engine.ConditionType
import com.example.domain.engine.StagePreset
import com.example.i18n.lt

object ChallengesData {
    val challenges: List<StandaloneChallenge> = listOf(
        StandaloneChallenge(
            id = "ch_maze_speed",
            mode = ChallengeMode.CREATIVE_MAZE,
            difficulty = 1,
            unitNumber = 3,
            title = lt("متاهة البطل السريع", "Labyrinthe éclair", "Lightning Maze"),
            description = lt(
                "وجّه سامبوت لجمع النجوم الثلاث في متاهة الزوايا دون الاصطدام بأي جدار.",
                "Guide SamBot à travers les virages pour ramasser les 3 étoiles sans toucher les murs.",
                "Steer SamBot around the corner maze to collect all 3 stars with zero wall hits."
            ),
            labSpec = LabChallengeSpec(
                id = "ch_maze_speed_lab",
                title = lt("تحدي المتاهة", "Défi Labyrinthe", "Maze Challenge"),
                prompt = lt("اجمع النجوم الـ 3 واصل للبوابة!", "Ramasse les 3 étoiles et atteins le portail !", "Grab all 3 stars and reach the goal!"),
                stagePreset = StagePreset.MAZE_TURNS,
                starterScripts = listOf(scriptOf("sam_bot", blk(BlockType.ON_GREEN_FLAG))),
                allowedBlocks = listOf(BlockType.ON_GREEN_FLAG, BlockType.MOVE_STEPS, BlockType.TURN_LEFT, BlockType.TURN_RIGHT, BlockType.REPEAT, BlockType.IF_THEN),
                rules = listOf(BehaviorRule.ReachedGoal, BehaviorRule.MinStarsCollected(3), BehaviorRule.NoWallHits),
                hint = lt("تقدم 80 خطوة يميناً، استدر يساراً 90°، ثم تقدم 110 خطوة.", "Avance 80, tourne gauche 90°, avance 110.", "Move 80, turn left 90°, move 110.")
            )
        ),
        StandaloneChallenge(
            id = "ch_debug_counter",
            mode = ChallengeMode.DEBUG,
            difficulty = 2,
            unitNumber = 11,
            title = lt("إصلاح عداد النجوم المعطّل", "Réparer le compteur cassé", "Fix the Broken Score Counter"),
            description = lt(
                "البرنامج يمشي مرة واحدة ويزيد النقاط بـ 0! أصلح الكود ليجمع الـ 3 نجوم ويصبح score = 3.",
                "Le script n'avance qu'une fois et ajoute 0 ! Corrige-le pour atteindre score = 3.",
                "The script only moves once and adds 0! Fix it so all 3 stars are collected and score = 3."
            ),
            labSpec = LabChallengeSpec(
                id = "ch_debug_counter_lab",
                title = lt("تصحيح العداد", "Débogage Score", "Debug Score Counter"),
                prompt = lt("اجمع النجوم الـ 3 واجعل العداد score = 3!", "Collecte les 3 étoiles avec score = 3 !", "Collect all 3 stars with score = 3!"),
                stagePreset = StagePreset.STAR_COLLECTOR,
                starterScripts = listOf(
                    scriptOf(
                        "sam_bot",
                        blk(BlockType.ON_GREEN_FLAG),
                        blk(BlockType.SET_VAR, 0, text = "score"),
                        blk(BlockType.REPEAT, 1, children = listOf(
                            blk(BlockType.MOVE_STEPS, 40),
                            blk(BlockType.COLLECT_STAR),
                            blk(BlockType.CHANGE_VAR, 0, text = "score")
                        ))
                    )
                ),
                allowedBlocks = listOf(BlockType.ON_GREEN_FLAG, BlockType.SET_VAR, BlockType.CHANGE_VAR, BlockType.REPEAT, BlockType.MOVE_STEPS, BlockType.COLLECT_STAR, BlockType.IF_THEN),
                rules = listOf(BehaviorRule.MinStarsCollected(3), BehaviorRule.VariableEquals("score", 3)),
                hint = lt("غيّر عدد التكرار من 1 إلى 3، وعدّل الزيادة في score من 0 إلى 1.", "Change Répéter de 1 à 3 et l'ajout à score de 0 à 1.", "Change Repeat from 1 to 3 and Change score from 0 to 1.")
            )
        ),
        StandaloneChallenge(
            id = "ch_complete_traffic",
            mode = ChallengeMode.COMPLETE_CODE,
            difficulty = 2,
            unitNumber = 12,
            title = lt("أكمل إشارة المرور", "Compléter le feu tricolore", "Complete the Traffic Signal"),
            description = lt(
                "الإشارة تعرض الأحمر فقط! أضف الأخضر والأصفر مع الانتظار لتعمل بأمان.",
                "Le feu n'affiche que le rouge ! Ajoute Vert et Jaune avec pauses.",
                "Signal only shows Red! Add Green and Yellow with waits."
            ),
            labSpec = LabChallengeSpec(
                id = "ch_complete_traffic_lab",
                title = lt("إكمال الإشارة", "Compléter Feu", "Complete Signal"),
                prompt = lt("اجعل الإشارة تمر بالألوان الثلاثة (أحمر، أخضر، أصفر).", "Fais passer le feu par Rouge, Vert et Jaune.", "Cycle through Red, Green, and Yellow!"),
                stagePreset = StagePreset.TRAFFIC_SIM,
                starterScripts = listOf(
                    scriptOf("sam_bot", blk(BlockType.ON_GREEN_FLAG), blk(BlockType.SET_TRAFFIC_LIGHT, text = "RED"), blk(BlockType.WAIT, 1))
                ),
                allowedBlocks = listOf(BlockType.ON_GREEN_FLAG, BlockType.SET_TRAFFIC_LIGHT, BlockType.WAIT, BlockType.REPEAT, BlockType.PLAY_BEEP),
                rules = listOf(BehaviorRule.TrafficColorsVisited(3)),
                hint = lt("أضف «إشارة المرور: أخضر» و«إشارة المرور: أصفر» مع «انتظر».", "Ajoute Feu Vert et Feu Jaune avec Attendre.", "Add Traffic Light GREEN and YELLOW with Wait.")
            )
        ),
        StandaloneChallenge(
            id = "ch_predict_broadcast",
            mode = ChallengeMode.PREDICT,
            difficulty = 3,
            unitNumber = 11,
            title = lt("مسرح الحوار والمصباح", "Théâtre et Lampe", "Dialogue & Smart Lamp"),
            description = lt(
                "تعاون بين سامبوت ونوفابوت: أرسل رسالة بثّ، أضئ المصباح، وتحدث على المسرح!",
                "Fais coopérer SamBot et NovaBot par message pour allumer la lampe et parler !",
                "Coordinate sprites with a broadcast, toggle the smart lamp, and speak!"
            ),
            labSpec = LabChallengeSpec(
                id = "ch_predict_broadcast_lab",
                title = lt("تحدي التنسيق", "Défi Coordination", "Coordination Challenge"),
                prompt = lt("أضئ المصباح عبر شرط + بثّ رسالة + كلام على المسرح.", "Allume la lampe avec Si, envoie un message et parle.", "Toggle the lamp, broadcast a message, and speak!"),
                stagePreset = StagePreset.FREE_CAPSTONE,
                starterScripts = listOf(
                    scriptOf("sam_bot", blk(BlockType.ON_GREEN_FLAG), blk(BlockType.SAY, 1, text = "تجهيز الطاقة!")),
                    scriptOf("nova_bot", blk(BlockType.ON_RECEIVE_MESSAGE, text = "lamp"))
                ),
                allowedBlocks = BlockType.entries,
                rules = listOf(BehaviorRule.BroadcastSent("lamp"), BehaviorRule.LampToggled(1), BehaviorRule.SpriteSpoke(null, 2)),
                hint = lt("سامبوت يبث [lamp]؛ نوفابوت يستقبل [lamp] ويشغّل المصباح ويقول تم!", "SamBot diffuse [lamp] ; NovaBot reçoit, allume la lampe et parle.", "SamBot broadcasts [lamp]; NovaBot receives [lamp], turns lamp ON & speaks.")
            )
        )
    )
}
