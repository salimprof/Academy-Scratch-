package com.example.domain.curriculum

import com.example.domain.engine.BlockType
import com.example.domain.engine.ConditionType
import com.example.domain.engine.StagePreset
import com.example.i18n.lt

object ProjectTemplates {
    val templates: List<ProjectTemplate> = listOf(
        ProjectTemplate(
            id = "tpl_maze_robot",
            difficulty = 1,
            title = lt("١. روبوت يسير داخل متاهة", "1. Robot dans un labyrinthe", "1. Robot Maze Explorer"),
            description = lt(
                "يمشي سامبوت داخل ممر المتاهة متجنباً الجدران ليجمع النجوم ويصل للبوابة.",
                "SamBot traverse les couloirs, évite les murs, ramasse les étoiles et atteint le portail.",
                "SamBot navigates maze corridors, avoids walls, grabs stars, and reaches the portal."
            ),
            stagePreset = StagePreset.MAZE_TURNS,
            scripts = listOf(
                scriptOf(
                    "sam_bot",
                    blk(BlockType.ON_GREEN_FLAG),
                    blk(BlockType.MOVE_STEPS, 80),
                    blk(BlockType.TURN_LEFT, 90),
                    blk(BlockType.MOVE_STEPS, 110),
                    blk(BlockType.PLAY_BEEP, 5),
                    blk(BlockType.SAY, 2, text = "خرجتُ من المتاهة!")
                )
            ),
            conceptsCovered = listOf(lt("الحركة", "Mouvement", "Motion"), lt("الزوايا", "Angles", "Turns"))
        ),
        ProjectTemplate(
            id = "tpl_two_dialogue",
            difficulty = 1,
            title = lt("٢. حوار بين شخصيتين", "2. Dialogue entre deux personnages", "2. Two-Character Dialogue"),
            description = lt(
                "محادثة منظمة بين سامبوت وأستروكات باستخدام رسائل البثّ والمظاهر.",
                "Conversation synchronisée entre SamBot et AstroCat par messages diffusés.",
                "Synchronized chat between SamBot and AstroCat using broadcast messages."
            ),
            stagePreset = StagePreset.TWO_SPRITES_DIALOGUE,
            scripts = listOf(
                scriptOf(
                    "sam_bot",
                    blk(BlockType.ON_GREEN_FLAG),
                    blk(BlockType.SAY, 2, text = "مرحباً يا أستروكات! هل نبدأ البرمجة؟"),
                    blk(BlockType.WAIT, 1),
                    blk(BlockType.BROADCAST, text = "reply")
                ),
                scriptOf(
                    "astro_cat",
                    blk(BlockType.ON_RECEIVE_MESSAGE, text = "reply"),
                    blk(BlockType.NEXT_COSTUME),
                    blk(BlockType.SAY, 2, text = "أهلاً سامبوت! أنا متحمس جداً!"),
                    blk(BlockType.PLAY_BEEP, 4)
                )
            ),
            conceptsCovered = listOf(lt("الحوار", "Dialogue", "Dialogue"), lt("البثّ", "Diffusion", "Broadcast"))
        ),
        ProjectTemplate(
            id = "tpl_star_collector",
            difficulty = 2,
            title = lt("٣. لعبة جمع النجوم مع العداد", "3. Jeu d'étoiles avec compteur", "3. Star Collector Game"),
            description = lt(
                "يتحرك الروبوت في حلقة، يستشعر النجوم، يجمعها ويرفع عداد النقاط.",
                "Le robot boucle, détecte les étoiles, les ramasse et augmente le score.",
                "Robot loops, senses stars, collects them, and increments the score counter."
            ),
            stagePreset = StagePreset.STAR_COLLECTOR,
            scripts = listOf(
                scriptOf(
                    "sam_bot",
                    blk(BlockType.ON_GREEN_FLAG),
                    blk(BlockType.SET_VAR, 0, text = "score"),
                    blk(
                        BlockType.REPEAT, 3,
                        children = listOf(
                            blk(BlockType.MOVE_STEPS, 40),
                            blk(
                                BlockType.IF_THEN,
                                cond = cond(ConditionType.TOUCHING_STAR),
                                children = listOf(
                                    blk(BlockType.COLLECT_STAR),
                                    blk(BlockType.CHANGE_VAR, 1, text = "score"),
                                    blk(BlockType.PLAY_BEEP, 4)
                                )
                            )
                        )
                    ),
                    blk(BlockType.SAY, 2, text = "جمعت كل النجوم!")
                )
            ),
            conceptsCovered = listOf(lt("الحلقات", "Boucles", "Loops"), lt("الاستشعار", "Capteurs", "Sensing"), lt("المتغيرات", "Variables", "Variables"))
        ),
        ProjectTemplate(
            id = "tpl_traffic_light",
            difficulty = 2,
            title = lt("٤. محاكاة إشارة مرور", "4. Simulation feu tricolore", "4. Traffic Light Simulation"),
            description = lt(
                "نموذج لإشارة مرور واقعية تتبدل بين الأحمر والأخضر والأصفر بتوقيت منتظم.",
                "Un feu tricolore réaliste alternant Rouge, Vert et Jaune en boucle.",
                "Realistic traffic signal cycling Red, Green, and Yellow on a loop."
            ),
            stagePreset = StagePreset.TRAFFIC_SIM,
            scripts = listOf(
                scriptOf(
                    "sam_bot",
                    blk(BlockType.ON_GREEN_FLAG),
                    blk(
                        BlockType.REPEAT, 2,
                        children = listOf(
                            blk(BlockType.SET_TRAFFIC_LIGHT, text = "RED"),
                            blk(BlockType.SAY, 1, text = "قف! إشارة حمراء"),
                            blk(BlockType.WAIT, 1),
                            blk(BlockType.SET_TRAFFIC_LIGHT, text = "GREEN"),
                            blk(BlockType.SAY, 1, text = "انطلق! إشارة خضراء"),
                            blk(BlockType.WAIT, 1),
                            blk(BlockType.SET_TRAFFIC_LIGHT, text = "YELLOW"),
                            blk(BlockType.SAY, 1, text = "انتبه! إشارة صفراء"),
                            blk(BlockType.WAIT, 1)
                        )
                    )
                )
            ),
            conceptsCovered = listOf(lt("التكرار", "Répétition", "Loops"), lt("التوقيت", "Minuterie", "Timing"))
        ),
        ProjectTemplate(
            id = "tpl_interactive_story",
            difficulty = 2,
            title = lt("٥. قصة تفاعلية", "5. Histoire interactive", "5. Interactive Space Story"),
            description = lt(
                "قصة من فصلين تتفاعل مع نقر الكائن وبثّ الرسائل للوصول لنجمة القمة.",
                "Histoire interactive réagissant au clic et aux messages jusqu'à l'étoile.",
                "Two-chapter interactive story using sprite clicks, broadcasts, and costume swaps."
            ),
            stagePreset = StagePreset.INTERACTIVE_STORY,
            scripts = listOf(
                scriptOf(
                    "sam_bot",
                    blk(BlockType.ON_GREEN_FLAG),
                    blk(BlockType.SAY, 2, text = "لنبحث عن نجمة القمر!"),
                    blk(BlockType.MOVE_STEPS, 55),
                    blk(BlockType.TURN_LEFT, 90),
                    blk(BlockType.MOVE_STEPS, 60),
                    blk(BlockType.BROADCAST, text = "found")
                ),
                scriptOf(
                    "astro_cat",
                    blk(BlockType.ON_RECEIVE_MESSAGE, text = "found"),
                    blk(BlockType.NEXT_COSTUME),
                    blk(BlockType.PLAY_BEEP, 5),
                    blk(BlockType.SAY, 2, text = "وجدنا النجمة معاً!")
                )
            ),
            conceptsCovered = listOf(lt("الأحداث", "Événements", "Events"), lt("القصص", "Récit", "Storytelling"))
        ),
        ProjectTemplate(
            id = "tpl_science_lamp",
            difficulty = 3,
            title = lt("٦. مشروع علمي: مصباح يعمل ويطفأ", "6. Sciences : Lampe interactive", "6. Science Lab: Smart Lamp"),
            description = lt(
                "محاكاة لدائرة كهربائية تضيء وتطفئ المصباح تلقائياً بناءً على الشرط «إذا وإلا».",
                "Simulation de circuit électrique allumant/éteignant la lampe via Si/Sinon.",
                "Electric circuit simulation toggling a bulb ON and OFF using If/Else logic."
            ),
            stagePreset = StagePreset.SCIENCE_LAMP,
            scripts = listOf(
                scriptOf(
                    "nova_bot",
                    blk(BlockType.ON_GREEN_FLAG),
                    blk(
                        BlockType.REPEAT, 2,
                        children = listOf(
                            blk(
                                BlockType.IF_ELSE,
                                cond = cond(ConditionType.LAMP_IS_ON),
                                children = listOf(
                                    blk(BlockType.SET_LAMP, 0),
                                    blk(BlockType.SAY, 1, text = "أطفأتُ المصباح لتوفير الطاقة")
                                ),
                                elseChildren = listOf(
                                    blk(BlockType.SET_LAMP, 1),
                                    blk(BlockType.PLAY_BEEP, 3),
                                    blk(BlockType.SAY, 1, text = "أضأتُ المصباح!")
                                )
                            ),
                            blk(BlockType.WAIT, 1)
                        )
                    )
                )
            ),
            conceptsCovered = listOf(lt("إذا وإلا", "Si/Sinon", "If/Else"), lt("العلوم", "Sciences", "Science"))
        ),
        ProjectTemplate(
            id = "tpl_capstone_free",
            difficulty = 3,
            title = lt("٧. المشروع النهائي الحر المتكامل", "7. Projet final complet libre", "7. Complete Free Capstone"),
            description = lt(
                "يجمع الحركة والأحداث والتكرار والشروط والمتغيرات والبثّ في عالم واحد!",
                "Réunit mouvement, événements, boucles, conditions, variables et diffusion !",
                "Combines Motion, Events, Loops, Conditionals, Variables, and Broadcasts!"
            ),
            stagePreset = StagePreset.FREE_CAPSTONE,
            scripts = listOf(
                scriptOf(
                    "sam_bot",
                    blk(BlockType.ON_GREEN_FLAG),
                    blk(BlockType.SET_VAR, 0, text = "score"),
                    blk(BlockType.RESET_TIMER),
                    blk(
                        BlockType.REPEAT, 2,
                        children = listOf(
                            blk(BlockType.MOVE_STEPS, 40),
                            blk(BlockType.CHANGE_VAR, 1, text = "score"),
                            blk(BlockType.PLAY_BEEP, 3)
                        )
                    ),
                    blk(BlockType.TURN_LEFT, 90),
                    blk(BlockType.MOVE_STEPS, 85),
                    blk(
                        BlockType.IF_ELSE,
                        cond = cond(ConditionType.VAR_GREATER_THAN, varName = "score", threshold = 1),
                        children = listOf(
                            blk(BlockType.SET_LAMP, 1),
                            blk(BlockType.BROADCAST, text = "victory"),
                            blk(BlockType.SAY, 2, text = "أكملتُ كل المهارات!")
                        ),
                        elseChildren = listOf(
                            blk(BlockType.SAY, 2, text = "أحتاج نقاطاً أكثر")
                        )
                    )
                ),
                scriptOf(
                    "nova_bot",
                    blk(BlockType.ON_RECEIVE_MESSAGE, text = "victory"),
                    blk(BlockType.NEXT_COSTUME),
                    blk(BlockType.PLAY_BEEP, 5),
                    blk(BlockType.SAY, 2, text = "أحسنت يا مبرمج!")
                )
            ),
            conceptsCovered = listOf(lt("المشروع المتكامل", "Projet complet", "Full Capstone"))
        )
    )
}
