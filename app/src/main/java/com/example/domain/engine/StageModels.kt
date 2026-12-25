package com.example.domain.engine

enum class SpriteKind {
    SAM_BOT,
    ASTRO_CAT,
    NOVA_BOT
}

enum class TrafficColor {
    OFF,
    RED,
    YELLOW,
    GREEN;

    companion object {
        fun fromString(raw: String): TrafficColor =
            entries.firstOrNull { it.name.equals(raw, ignoreCase = true) } ?: OFF
    }
}

enum class StagePreset {
    OPEN_STUDIO,
    MAZE_BASIC,
    MAZE_TURNS,
    STAR_COLLECTOR,
    TWO_SPRITES_DIALOGUE,
    TRAFFIC_SIM,
    SCIENCE_LAMP,
    INTERACTIVE_STORY,
    FREE_CAPSTONE
}

data class RectZone(
    val x: Float,
    val y: Float,
    val width: Float,
    val height: Float
) {
    fun contains(px: Float, py: Float, radius: Float = 8f): Boolean {
        val halfW = width / 2f + radius
        val halfH = height / 2f + radius
        return px >= x - halfW && px <= x + halfW && py >= y - halfH && py <= y + halfH
    }
}

data class StarItem(
    val id: String,
    val x: Float,
    val y: Float,
    val collected: Boolean = false
)

data class SpriteState(
    val id: String,
    val name: String,
    val kind: SpriteKind,
    val x: Float = 0f,
    val y: Float = 0f,
    val direction: Float = 90f, // Scratch convention: 90 = Right, 0 = Up, 180 = Down, -90/270 = Left
    val costumeIndex: Int = 0,
    val sizePercent: Int = 100,
    val speechText: String? = null,
    val speechTimerSec: Int = 0,
    val trail: List<Pair<Float, Float>> = listOf(0f to 0f)
)

data class SoundEvent(
    val spriteId: String,
    val tone: Int,
    val stepIndex: Int
)

data class ExecutionStep(
    val stepNumber: Int,
    val spriteId: String,
    val blockId: String,
    val blockType: BlockType,
    val description: String,
    val waitMillis: Long = 0L
)

enum class StopReason {
    COMPLETED,
    MAX_STEPS_LIMIT,
    USER_STOPPED
}

data class StageState(
    val preset: StagePreset = StagePreset.OPEN_STUDIO,
    val sprites: List<SpriteState> = listOf(
        SpriteState(id = "sam_bot", name = "SamBot", kind = SpriteKind.SAM_BOT)
    ),
    val walls: List<RectZone> = emptyList(),
    val stars: List<StarItem> = emptyList(),
    val goalZone: RectZone? = null,
    val trafficLight: TrafficColor = TrafficColor.OFF,
    val showTrafficLight: Boolean = false,
    val lampOn: Boolean = false,
    val showLamp: Boolean = false,
    val variables: Map<String, Int> = emptyMap(),
    val timerSeconds: Int = 0,
    val broadcastsSent: List<String> = emptyList(),
    val soundsPlayed: List<SoundEvent> = emptyList(),
    val dialogueHistory: List<Pair<String, String>> = emptyList(),
    val trafficHistory: List<TrafficColor> = emptyList(),
    val lampToggleCount: Int = 0,
    val hitWallCount: Int = 0,
    val activeKeyPressed: String? = null,
    val requireExplicitCollect: Boolean = false,
    val totalStepsExecuted: Int = 0,
    val stopReason: StopReason? = null
) {
    fun sprite(id: String): SpriteState? = sprites.firstOrNull { it.id == id }
    fun primarySprite(): SpriteState = sprites.first()
    val collectedStarsCount: Int get() = stars.count { it.collected }
    val reachedGoal: Boolean
        get() {
            val goal = goalZone ?: return false
            val p = primarySprite()
            return goal.contains(p.x, p.y, radius = 12f)
        }
}

data class StageProgram(
    val title: String = "Untitled",
    val initialStage: StageState = StageState(),
    val scripts: List<SpriteScript> = emptyList()
)
