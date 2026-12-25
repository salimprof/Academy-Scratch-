package com.example.domain.engine

import com.example.i18n.LocalizedText
import com.example.i18n.lt

sealed interface BehaviorRule {
    data object ReachedGoal : BehaviorRule
    data class MinStarsCollected(val minCount: Int) : BehaviorRule
    data class PrimarySpriteMovedMinDistance(val minDistance: Float) : BehaviorRule
    data class PrimarySpriteEndedNear(val x: Float, val y: Float, val tolerance: Float = 15f) : BehaviorRule
    data class PrimarySpriteDirection(val expectedDeg: Float, val tolerance: Float = 5f) : BehaviorRule
    data class SpriteSpoke(val spriteId: String? = null, val minCount: Int = 1) : BehaviorRule
    data class PlayedSoundsMin(val minCount: Int = 1) : BehaviorRule
    data class UsedBlockType(val blockType: BlockType) : BehaviorRule
    data class VariableAtLeast(val name: String, val minValue: Int) : BehaviorRule
    data class VariableEquals(val name: String, val expectedValue: Int) : BehaviorRule
    data class BroadcastSent(val message: String? = null) : BehaviorRule
    data class TrafficColorsVisited(val minColors: Int) : BehaviorRule
    data class LampToggled(val minToggles: Int = 1) : BehaviorRule
    data class CostumeChanged(val spriteId: String = "sam_bot") : BehaviorRule
    data object NoWallHits : BehaviorRule
}

data class ValidationOutcome(
    val passed: Boolean,
    val feedback: LocalizedText
)

object BehaviorValidator {
    fun validate(
        initial: StageState,
        result: ExecutionResult,
        scripts: List<SpriteScript>,
        rules: List<BehaviorRule>
    ): ValidationOutcome {
        if (result.stopReason == StopReason.MAX_STEPS_LIMIT) {
            return ValidationOutcome(
                passed = false,
                feedback = lt(
                    ar = "توقّف البرنامج لأن التكرار تجاوز الحد الآمن. جرّب تقليل عدد التكرارات!",
                    fr = "Le programme s'est arrêté par sécurité : trop de répétitions.",
                    en = "Program stopped safely: too many loop steps. Try a smaller repeat count!"
                )
            )
        }

        val finalState = result.finalState
        val startSprite = initial.primarySprite()
        val endSprite = finalState.primarySprite()
        val allBlocks = scripts.flatMap { flattenBlocks(it.blocks) }

        for (rule in rules) {
            when (rule) {
                is BehaviorRule.ReachedGoal -> {
                    if (!finalState.reachedGoal) {
                        return ValidationOutcome(
                            false,
                            lt(
                                "لم يصل الروبوت إلى بوابة الهدف بعد. راجع المسافة أو الاتجاه.",
                                "Le robot n'a pas encore atteint le portail d'arrivée.",
                                "The robot hasn't reached the goal portal yet. Check steps or turns!"
                            )
                        )
                    }
                }
                is BehaviorRule.MinStarsCollected -> {
                    if (finalState.collectedStarsCount < rule.minCount) {
                        return ValidationOutcome(
                            false,
                            lt(
                                "اجمع ${rule.minCount} نجوم على الأقل (المجموع الحالي: ${finalState.collectedStarsCount}).",
                                "Collecte au moins ${rule.minCount} étoiles (actuel : ${finalState.collectedStarsCount}).",
                                "Collect at least ${rule.minCount} stars (current: ${finalState.collectedStarsCount})."
                            )
                        )
                    }
                }
                is BehaviorRule.PrimarySpriteMovedMinDistance -> {
                    val dist = kotlin.math.hypot(
                        (endSprite.x - startSprite.x).toDouble(),
                        (endSprite.y - startSprite.y).toDouble()
                    ).toFloat()
                    if (dist < rule.minDistance) {
                        return ValidationOutcome(
                            false,
                            lt(
                                "حرّك الروبوت مسافة أكبر على المسرح.",
                                "Déplace le robot un peu plus loin sur la scène.",
                                "Move the robot further across the stage."
                            )
                        )
                    }
                }
                is BehaviorRule.PrimarySpriteEndedNear -> {
                    val dist = kotlin.math.hypot(
                        (endSprite.x - rule.x).toDouble(),
                        (endSprite.y - rule.y).toDouble()
                    ).toFloat()
                    if (dist > rule.tolerance) {
                        return ValidationOutcome(
                            false,
                            lt(
                                "تحقق من الإحداثيات المستهدفة (${rule.x.toInt()}, ${rule.y.toInt()}).",
                                "Vérifie les coordonnées cibles (${rule.x.toInt()}, ${rule.y.toInt()}).",
                                "Check the target coordinates (${rule.x.toInt()}, ${rule.y.toInt()})."
                            )
                        )
                    }
                }
                is BehaviorRule.PrimarySpriteDirection -> {
                    val diff = kotlin.math.abs(endSprite.direction - rule.expectedDeg)
                    if (diff > rule.tolerance && kotlin.math.abs(diff - 360f) > rule.tolerance) {
                        return ValidationOutcome(
                            false,
                            lt(
                                "تأكد من اتجاه الروبوت بعد الدوران.",
                                "Vérifie la direction du robot après la rotation.",
                                "Check the robot's facing direction after turning."
                            )
                        )
                    }
                }
                is BehaviorRule.SpriteSpoke -> {
                    val count = if (rule.spriteId == null) {
                        finalState.dialogueHistory.size
                    } else {
                        finalState.dialogueHistory.count { it.first == rule.spriteId }
                    }
                    if (count < rule.minCount) {
                        return ValidationOutcome(
                            false,
                            lt(
                                "أضف لبنة «قل» ليظهر حوار على المسرح.",
                                "Ajoute un bloc « Dire » pour afficher un dialogue.",
                                "Add a 'Say' block so the character speaks on stage."
                            )
                        )
                    }
                }
                is BehaviorRule.PlayedSoundsMin -> {
                    if (finalState.soundsPlayed.size < rule.minCount) {
                        return ValidationOutcome(
                            false,
                            lt(
                                "شغّل صوتاً واحداً على الأقل باستخدام لبنة الصوت.",
                                "Joue au moins un son avec le bloc Son.",
                                "Play at least one sound using a Sound block."
                            )
                        )
                    }
                }
                is BehaviorRule.UsedBlockType -> {
                    if (allBlocks.none { it.type == rule.blockType }) {
                        return ValidationOutcome(
                            false,
                            lt(
                                "استخدم اللبنة المطلوبة لهذا التحدي لإتقان المفهوم.",
                                "Utilise le bloc demandé pour maîtriser ce concept.",
                                "Use the required block type to practice this concept."
                            )
                        )
                    }
                }
                is BehaviorRule.VariableAtLeast -> {
                    val valNow = finalState.variables[rule.name] ?: 0
                    if (valNow < rule.minValue) {
                        return ValidationOutcome(
                            false,
                            lt(
                                "يجب أن تصل قيمة المتغير '${rule.name}' إلى ${rule.minValue} على الأقل.",
                                "La variable '${rule.name}' doit atteindre au moins ${rule.minValue}.",
                                "Variable '${rule.name}' should reach at least ${rule.minValue}."
                            )
                        )
                    }
                }
                is BehaviorRule.VariableEquals -> {
                    val valNow = finalState.variables[rule.name] ?: 0
                    if (valNow != rule.expectedValue) {
                        return ValidationOutcome(
                            false,
                            lt(
                                "القيمة المتوقعة للمتغير '${rule.name}' هي ${rule.expectedValue}.",
                                "La valeur attendue pour '${rule.name}' est ${rule.expectedValue}.",
                                "Expected '${rule.name}' to equal ${rule.expectedValue}."
                            )
                        )
                    }
                }
                is BehaviorRule.BroadcastSent -> {
                    val sent = if (rule.message == null) {
                        finalState.broadcastsSent.isNotEmpty()
                    } else {
                        finalState.broadcastsSent.any { it.equals(rule.message, ignoreCase = true) }
                    }
                    if (!sent) {
                        return ValidationOutcome(
                            false,
                            lt(
                                "أرسل رسالة بث لتنسيق التفاعل بين الشخصيات.",
                                "Envoie un message diffusé pour coordonner les personnages.",
                                "Send a broadcast message to coordinate the characters."
                            )
                        )
                    }
                }
                is BehaviorRule.TrafficColorsVisited -> {
                    if (finalState.trafficHistory.distinct().size < rule.minColors) {
                        return ValidationOutcome(
                            false,
                            lt(
                                "بدّل إشارة المرور بين ${rule.minColors} ألوان على الأقل.",
                                "Change le feu entre au moins ${rule.minColors} couleurs.",
                                "Switch the traffic light through at least ${rule.minColors} colors."
                            )
                        )
                    }
                }
                is BehaviorRule.LampToggled -> {
                    if (finalState.lampToggleCount < rule.minToggles) {
                        return ValidationOutcome(
                            false,
                            lt(
                                "تحكّم في تشغيل أو إطفاء المصباح الكهربائي.",
                                "Allume ou éteins la lampe électrique.",
                                "Turn the electric lamp on or off."
                            )
                        )
                    }
                }
                is BehaviorRule.CostumeChanged -> {
                    val sp = finalState.sprite(rule.spriteId)
                    if (sp == null || sp.costumeIndex == 0) {
                        return ValidationOutcome(
                            false,
                            lt(
                                "غيّر مظهر الشخصية باستخدام «المظهر التالي».",
                                "Change l'apparence du personnage avec « Costume suivant ».",
                                "Change the character's look using 'Next Costume'."
                            )
                        )
                    }
                }
                is BehaviorRule.NoWallHits -> {
                    if (finalState.hitWallCount > 0) {
                        return ValidationOutcome(
                            false,
                            lt(
                                "اصطدم الروبوت بالجدار! عدّل المسار ليتجنب الحواجز.",
                                "Le robot a touché un mur ! Ajuste le chemin.",
                                "The robot bumped into a wall! Adjust your path."
                            )
                        )
                    }
                }
            }
        }

        return ValidationOutcome(
            passed = true,
            feedback = lt(
                ar = "أحسنت! حقق برنامجك السلوك المطلوب بنجاح.",
                fr = "Bravo ! Ton programme a réalisé le comportement attendu.",
                en = "Awesome! Your program achieved the expected behavior."
            )
        )
    }

    private fun flattenBlocks(blocks: List<BlockInstance>): List<BlockInstance> =
        blocks.flatMap { listOf(it) + flattenBlocks(it.children) + flattenBlocks(it.elseChildren) }
}
