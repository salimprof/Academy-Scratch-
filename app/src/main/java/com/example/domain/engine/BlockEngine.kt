package com.example.domain.engine

import kotlin.math.cos
import kotlin.math.hypot
import kotlin.math.roundToInt
import kotlin.math.sin

enum class TriggerEvent {
    GREEN_FLAG,
    SPRITE_CLICK,
    KEY_PRESS
}

data class ExecutionResult(
    val finalState: StageState,
    val steps: List<ExecutionStep>,
    val stopReason: StopReason
)

private data class ExecutionFrame(
    val spriteId: String,
    val blocks: List<BlockInstance>,
    var index: Int = 0,
    var remainingIterations: Int = 1
)

class BlockEngine(
    private val maxLoopIterations: Int = 100,
    private val maxTotalSteps: Int = 500
) {

    class Session(
        initialStage: StageState,
        private val scripts: List<SpriteScript>,
        private val maxLoopIterations: Int,
        private val maxTotalSteps: Int
    ) {
        var state: StageState = initialStage
            private set

        private val stack = ArrayDeque<ExecutionFrame>()
        val trace = mutableListOf<ExecutionStep>()
        var isFinished: Boolean = false
            private set

        fun enqueueScriptsForTrigger(
            trigger: TriggerEvent,
            clickedSpriteId: String? = null,
            keyName: String? = null
        ) {
            state = state.copy(activeKeyPressed = keyName)
            val matching = scripts.filter { script ->
                if (script.blocks.isEmpty()) return@filter false
                val hat = script.blocks.firstOrNull()
                when (trigger) {
                    TriggerEvent.GREEN_FLAG -> hat?.type == BlockType.ON_GREEN_FLAG || hat?.type?.isHat != true
                    TriggerEvent.SPRITE_CLICK -> hat?.type == BlockType.ON_SPRITE_CLICK &&
                        (clickedSpriteId == null || script.spriteId == clickedSpriteId)
                    TriggerEvent.KEY_PRESS -> hat?.type == BlockType.ON_KEY_PRESS &&
                        (keyName == null || hat.textParam.equals(keyName, ignoreCase = true))
                }
            }
            // Push in reverse order so first script executes first
            matching.asReversed().forEach { script ->
                val body = if (script.blocks.firstOrNull()?.type?.isHat == true) {
                    script.blocks.drop(1)
                } else {
                    script.blocks
                }
                if (body.isNotEmpty()) {
                    stack.addFirst(ExecutionFrame(script.spriteId, body, index = 0, remainingIterations = 1))
                }
            }
            isFinished = stack.isEmpty()
        }

        fun hasPendingSteps(): Boolean = !isFinished && stack.isNotEmpty()

        fun step(): ExecutionStep? {
            if (isFinished) return null

            while (stack.isNotEmpty()) {
                val top = stack.first()
                if (top.index < top.blocks.size) {
                    break
                }
                if (top.remainingIterations > 1) {
                    top.remainingIterations -= 1
                    top.index = 0
                } else {
                    stack.removeFirst()
                }
            }

            if (stack.isEmpty()) {
                isFinished = true
                state = state.copy(stopReason = StopReason.COMPLETED)
                return null
            }

            if (state.totalStepsExecuted >= maxTotalSteps) {
                isFinished = true
                stack.clear()
                state = state.copy(stopReason = StopReason.MAX_STEPS_LIMIT)
                return null
            }

            val frame = stack.first()
            val block = frame.blocks[frame.index++]
            val nextStepNum = state.totalStepsExecuted + 1
            var waitMs = 0L

            state = executeSingleBlock(state, frame.spriteId, block, nextStepNum) { wait ->
                waitMs = wait
            }

            val stepRecord = ExecutionStep(
                stepNumber = nextStepNum,
                spriteId = frame.spriteId,
                blockId = block.id,
                blockType = block.type,
                description = "${frame.spriteId}:${block.type.name}",
                waitMillis = waitMs
            )
            trace.add(stepRecord)

            // Peek whether anything remains
            if (stack.all { it.index >= it.blocks.size && it.remainingIterations <= 1 }) {
                stack.clear()
                isFinished = true
                state = state.copy(stopReason = StopReason.COMPLETED)
            }
            return stepRecord
        }

        fun stopByUser() {
            stack.clear()
            isFinished = true
            state = state.copy(stopReason = StopReason.USER_STOPPED)
        }

        private fun executeSingleBlock(
            current: StageState,
            spriteId: String,
            block: BlockInstance,
            stepNum: Int,
            onWait: (Long) -> Unit
        ): StageState {
            var next = current.copy(totalStepsExecuted = stepNum)
            val sprite = next.sprite(spriteId) ?: return next

            when (block.type) {
                BlockType.ON_GREEN_FLAG,
                BlockType.ON_SPRITE_CLICK,
                BlockType.ON_KEY_PRESS,
                BlockType.ON_RECEIVE_MESSAGE -> Unit

                BlockType.MOVE_STEPS -> {
                    val rad = Math.toRadians(sprite.direction.toDouble())
                    val dx = (block.numParam * sin(rad)).toFloat()
                    val dy = (block.numParam * cos(rad)).toFloat()
                    next = moveSprite(next, spriteId, sprite.x + dx, sprite.y + dy)
                }

                BlockType.CHANGE_X -> {
                    next = moveSprite(next, spriteId, sprite.x + block.numParam, sprite.y)
                }

                BlockType.CHANGE_Y -> {
                    next = moveSprite(next, spriteId, sprite.x, sprite.y + block.numParam)
                }

                BlockType.GO_TO_XY -> {
                    next = moveSprite(next, spriteId, block.numParam.toFloat(), block.numParam2.toFloat())
                }

                BlockType.TURN_RIGHT -> {
                    val newDir = normalizeAngle(sprite.direction + block.numParam)
                    next = updateSprite(next, spriteId) { it.copy(direction = newDir) }
                }

                BlockType.TURN_LEFT -> {
                    val newDir = normalizeAngle(sprite.direction - block.numParam)
                    next = updateSprite(next, spriteId) { it.copy(direction = newDir) }
                }

                BlockType.POINT_DIRECTION -> {
                    val newDir = normalizeAngle(block.numParam.toFloat())
                    next = updateSprite(next, spriteId) { it.copy(direction = newDir) }
                }

                BlockType.SAY -> {
                    val text = block.textParam.ifBlank { "..." }
                    next = updateSprite(next, spriteId) {
                        it.copy(speechText = text, speechTimerSec = block.numParam.coerceAtLeast(1))
                    }.copy(dialogueHistory = next.dialogueHistory + (spriteId to text))
                }

                BlockType.NEXT_COSTUME -> {
                    next = updateSprite(next, spriteId) {
                        it.copy(costumeIndex = (it.costumeIndex + 1) % 3)
                    }
                }

                BlockType.SET_SIZE -> {
                    val size = block.numParam.coerceIn(40, 200)
                    next = updateSprite(next, spriteId) { it.copy(sizePercent = size) }
                }

                BlockType.SET_LAMP -> {
                    val turnOn = block.numParam != 0
                    val toggled = if (turnOn != next.lampOn) next.lampToggleCount + 1 else next.lampToggleCount
                    next = next.copy(lampOn = turnOn, lampToggleCount = toggled)
                }

                BlockType.SET_TRAFFIC_LIGHT -> {
                    val color = TrafficColor.fromString(block.textParam)
                    next = next.copy(
                        trafficLight = color,
                        trafficHistory = next.trafficHistory + color
                    )
                }

                BlockType.PLAY_BEEP -> {
                    val event = SoundEvent(spriteId = spriteId, tone = block.numParam.coerceIn(1, 5), stepIndex = stepNum)
                    next = next.copy(soundsPlayed = next.soundsPlayed + event)
                }

                BlockType.WAIT -> {
                    val sec = block.numParam.coerceIn(1, 5)
                    next = next.copy(timerSeconds = next.timerSeconds + sec)
                    onWait(sec * 350L)
                }

                BlockType.REPEAT -> {
                    val count = block.numParam.coerceIn(0, maxLoopIterations)
                    if (count > 0 && block.children.isNotEmpty()) {
                        stack.addFirst(
                            ExecutionFrame(
                                spriteId = spriteId,
                                blocks = block.children,
                                index = 0,
                                remainingIterations = count
                            )
                        )
                    }
                }

                BlockType.IF_THEN -> {
                    if (evaluateCondition(next, sprite, block.condition) && block.children.isNotEmpty()) {
                        stack.addFirst(
                            ExecutionFrame(
                                spriteId = spriteId,
                                blocks = block.children,
                                index = 0,
                                remainingIterations = 1
                            )
                        )
                    }
                }

                BlockType.IF_ELSE -> {
                    val branch = if (evaluateCondition(next, sprite, block.condition)) {
                        block.children
                    } else {
                        block.elseChildren
                    }
                    if (branch.isNotEmpty()) {
                        stack.addFirst(
                            ExecutionFrame(
                                spriteId = spriteId,
                                blocks = branch,
                                index = 0,
                                remainingIterations = 1
                            )
                        )
                    }
                }

                BlockType.BROADCAST -> {
                    val msg = block.textParam.trim()
                    next = next.copy(broadcastsSent = next.broadcastsSent + msg)
                    val receivers = scripts.filter { script ->
                        val hat = script.blocks.firstOrNull()
                        hat?.type == BlockType.ON_RECEIVE_MESSAGE &&
                            hat.textParam.trim().equals(msg, ignoreCase = true)
                    }
                    receivers.asReversed().forEach { receiver ->
                        val body = receiver.blocks.drop(1)
                        if (body.isNotEmpty()) {
                            stack.addFirst(
                                ExecutionFrame(
                                    spriteId = receiver.spriteId,
                                    blocks = body,
                                    index = 0,
                                    remainingIterations = 1
                                )
                            )
                        }
                    }
                }

                BlockType.COLLECT_STAR -> {
                    var collectedAny = false
                    val updatedStars = next.stars.map { star ->
                        if (!star.collected && isTouchingStar(sprite, star)) {
                            collectedAny = true
                            star.copy(collected = true)
                        } else {
                            star
                        }
                    }
                    if (collectedAny) {
                        next = next.copy(stars = updatedStars)
                    }
                }

                BlockType.SET_VAR -> {
                    val key = block.textParam.ifBlank { "score" }
                    next = next.copy(variables = next.variables + (key to block.numParam))
                }

                BlockType.CHANGE_VAR -> {
                    val key = block.textParam.ifBlank { "score" }
                    val prev = next.variables[key] ?: 0
                    next = next.copy(variables = next.variables + (key to prev + block.numParam))
                }

                BlockType.RESET_TIMER -> {
                    next = next.copy(timerSeconds = 0)
                }
            }

            return next
        }

        private fun moveSprite(current: StageState, spriteId: String, rawX: Float, rawY: Float): StageState {
            val start = current.sprite(spriteId) ?: return current
            val targetX = ((rawX * 10f).roundToInt() / 10f).coerceIn(-95f, 95f)
            val targetY = ((rawY * 10f).roundToInt() / 10f).coerceIn(-95f, 95f)
            val dist = hypot((targetX - start.x).toDouble(), (targetY - start.y).toDouble()).toFloat()
            val stepsCount = maxOf(1, (dist / 8f).toInt() + 1)

            val sampledPoints = (1..stepsCount).map { idx ->
                val t = idx.toFloat() / stepsCount.toFloat()
                val px = start.x + (targetX - start.x) * t
                val py = start.y + (targetY - start.y) * t
                px to py
            }

            val hitsWall = sampledPoints.any { (px, py) ->
                current.walls.any { it.contains(px, py, radius = 6f) }
            }
            if (hitsWall) {
                return current.copy(hitWallCount = current.hitWallCount + 1)
            }

            var updated = updateSprite(current, spriteId) { sp ->
                sp.copy(
                    x = targetX,
                    y = targetY,
                    trail = sp.trail + (targetX to targetY)
                )
            }

            // Auto-collect maze stars touched anywhere along the movement segment if explicit collection is not required
            if (!updated.requireExplicitCollect && updated.stars.isNotEmpty()) {
                val newStars = updated.stars.map { star ->
                    val touchedAlongPath = !star.collected && sampledPoints.any { (px, py) ->
                        hypot((px - star.x).toDouble(), (py - star.y).toDouble()) <= 16.0
                    }
                    if (touchedAlongPath) star.copy(collected = true) else star
                }
                updated = updated.copy(stars = newStars)
            }
            return updated
        }

        private fun updateSprite(
            stage: StageState,
            spriteId: String,
            transform: (SpriteState) -> SpriteState
        ): StageState = stage.copy(
            sprites = stage.sprites.map { if (it.id == spriteId) transform(it) else it }
        )

        private fun evaluateCondition(
            stage: StageState,
            sprite: SpriteState,
            condition: BlockCondition
        ): Boolean = when (condition.type) {
            ConditionType.ALWAYS_TRUE -> true
            ConditionType.TOUCHING_GOAL -> stage.goalZone?.contains(sprite.x, sprite.y, radius = 12f) == true
            ConditionType.TOUCHING_STAR -> stage.stars.any { !it.collected && isTouchingStar(sprite, it) }
            ConditionType.TOUCHING_WALL -> {
                val rad = Math.toRadians(sprite.direction.toDouble())
                val aheadX = sprite.x + (15f * sin(rad)).toFloat()
                val aheadY = sprite.y + (15f * cos(rad)).toFloat()
                stage.walls.any { it.contains(aheadX, aheadY, radius = 6f) }
            }
            ConditionType.VAR_EQUALS -> (stage.variables[condition.varName] ?: 0) == condition.threshold
            ConditionType.VAR_GREATER_THAN -> (stage.variables[condition.varName] ?: 0) > condition.threshold
            ConditionType.TIMER_GREATER_THAN -> stage.timerSeconds > condition.threshold
            ConditionType.LAMP_IS_ON -> stage.lampOn
            ConditionType.KEY_MATCHES -> stage.activeKeyPressed?.equals(condition.keyName, ignoreCase = true) == true
        }

        private fun isTouchingStar(sprite: SpriteState, star: StarItem): Boolean =
            hypot((sprite.x - star.x).toDouble(), (sprite.y - star.y).toDouble()) <= 16.0

        private fun normalizeAngle(angle: Float): Float {
            var a = angle % 360f
            if (a > 180f) a -= 360f
            if (a <= -180f) a += 360f
            return a
        }
    }

    fun createSession(initialStage: StageState, scripts: List<SpriteScript>): Session =
        Session(initialStage, scripts, maxLoopIterations, maxTotalSteps)

    fun executeAll(
        program: StageProgram,
        trigger: TriggerEvent = TriggerEvent.GREEN_FLAG,
        clickedSpriteId: String? = null,
        keyName: String? = null
    ): ExecutionResult {
        val session = createSession(program.initialStage, program.scripts)
        session.enqueueScriptsForTrigger(trigger, clickedSpriteId, keyName)
        while (session.hasPendingSteps()) {
            session.step()
        }
        return ExecutionResult(
            finalState = session.state,
            steps = session.trace.toList(),
            stopReason = session.state.stopReason ?: StopReason.COMPLETED
        )
    }
}
