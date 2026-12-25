package com.example.domain.engine

import java.util.UUID

enum class BlockCategory {
    EVENTS,
    MOTION,
    LOOKS,
    SOUND,
    CONTROL,
    SENSING,
    VARIABLES
}

enum class BlockType(val category: BlockCategory, val isHat: Boolean = false, val isContainer: Boolean = false) {
    // Events (Hat blocks)
    ON_GREEN_FLAG(BlockCategory.EVENTS, isHat = true),
    ON_SPRITE_CLICK(BlockCategory.EVENTS, isHat = true),
    ON_KEY_PRESS(BlockCategory.EVENTS, isHat = true),
    ON_RECEIVE_MESSAGE(BlockCategory.EVENTS, isHat = true),

    // Motion
    MOVE_STEPS(BlockCategory.MOTION),
    TURN_RIGHT(BlockCategory.MOTION),
    TURN_LEFT(BlockCategory.MOTION),
    POINT_DIRECTION(BlockCategory.MOTION),
    GO_TO_XY(BlockCategory.MOTION),
    CHANGE_X(BlockCategory.MOTION),
    CHANGE_Y(BlockCategory.MOTION),

    // Looks & World Visuals
    SAY(BlockCategory.LOOKS),
    NEXT_COSTUME(BlockCategory.LOOKS),
    SET_SIZE(BlockCategory.LOOKS),
    SET_LAMP(BlockCategory.LOOKS),
    SET_TRAFFIC_LIGHT(BlockCategory.LOOKS),

    // Sound
    PLAY_BEEP(BlockCategory.SOUND),

    // Control
    WAIT(BlockCategory.CONTROL),
    REPEAT(BlockCategory.CONTROL, isContainer = true),
    IF_THEN(BlockCategory.CONTROL, isContainer = true),
    IF_ELSE(BlockCategory.CONTROL, isContainer = true),
    BROADCAST(BlockCategory.CONTROL),

    // Sensing action
    COLLECT_STAR(BlockCategory.SENSING),

    // Variables
    SET_VAR(BlockCategory.VARIABLES),
    CHANGE_VAR(BlockCategory.VARIABLES),
    RESET_TIMER(BlockCategory.VARIABLES)
}

enum class ConditionType {
    ALWAYS_TRUE,
    TOUCHING_GOAL,
    TOUCHING_STAR,
    TOUCHING_WALL,
    VAR_EQUALS,
    VAR_GREATER_THAN,
    TIMER_GREATER_THAN,
    LAMP_IS_ON,
    KEY_MATCHES
}

data class BlockCondition(
    val type: ConditionType = ConditionType.TOUCHING_STAR,
    val varName: String = "score",
    val threshold: Int = 1,
    val keyName: String = "SPACE"
)

data class BlockInstance(
    val id: String = UUID.randomUUID().toString(),
    val type: BlockType,
    val numParam: Int = defaultNumParam(type),
    val numParam2: Int = 0,
    val textParam: String = defaultTextParam(type),
    val condition: BlockCondition = BlockCondition(),
    val children: List<BlockInstance> = emptyList(),
    val elseChildren: List<BlockInstance> = emptyList()
) {
    companion object {
        fun defaultNumParam(type: BlockType): Int = when (type) {
            BlockType.MOVE_STEPS -> 20
            BlockType.TURN_RIGHT, BlockType.TURN_LEFT -> 90
            BlockType.POINT_DIRECTION -> 90
            BlockType.CHANGE_X, BlockType.CHANGE_Y -> 20
            BlockType.SAY -> 2
            BlockType.SET_SIZE -> 120
            BlockType.SET_LAMP -> 1
            BlockType.PLAY_BEEP -> 1
            BlockType.WAIT -> 1
            BlockType.REPEAT -> 4
            BlockType.SET_VAR -> 0
            BlockType.CHANGE_VAR -> 1
            else -> 0
        }

        fun defaultTextParam(type: BlockType): String = when (type) {
            BlockType.ON_KEY_PRESS -> "RIGHT"
            BlockType.ON_RECEIVE_MESSAGE, BlockType.BROADCAST -> "go"
            BlockType.SAY -> "مرحباً!"
            BlockType.SET_TRAFFIC_LIGHT -> "GREEN"
            BlockType.SET_VAR, BlockType.CHANGE_VAR -> "score"
            else -> ""
        }
    }
}

data class SpriteScript(
    val id: String = UUID.randomUUID().toString(),
    val spriteId: String = "sam_bot",
    val blocks: List<BlockInstance> = emptyList()
)
