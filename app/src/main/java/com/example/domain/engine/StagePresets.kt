package com.example.domain.engine

object StagePresets {
    fun create(preset: StagePreset): StageState = when (preset) {
        StagePreset.OPEN_STUDIO -> StageState(
            preset = preset,
            sprites = listOf(
                SpriteState(id = "sam_bot", name = "SamBot", kind = SpriteKind.SAM_BOT, x = 0f, y = 0f, direction = 90f)
            )
        )

        StagePreset.MAZE_BASIC -> StageState(
            preset = preset,
            sprites = listOf(
                SpriteState(
                    id = "sam_bot",
                    name = "SamBot",
                    kind = SpriteKind.SAM_BOT,
                    x = -60f,
                    y = 0f,
                    direction = 90f,
                    trail = listOf(-60f to 0f)
                )
            ),
            walls = listOf(
                RectZone(x = 0f, y = 45f, width = 160f, height = 20f),
                RectZone(x = 0f, y = -45f, width = 160f, height = 20f)
            ),
            stars = listOf(
                StarItem(id = "s1", x = -20f, y = 0f),
                StarItem(id = "s2", x = 20f, y = 0f)
            ),
            goalZone = RectZone(x = 60f, y = 0f, width = 28f, height = 28f)
        )

        StagePreset.MAZE_TURNS -> StageState(
            preset = preset,
            sprites = listOf(
                SpriteState(
                    id = "sam_bot",
                    name = "SamBot",
                    kind = SpriteKind.SAM_BOT,
                    x = -60f,
                    y = -50f,
                    direction = 90f,
                    trail = listOf(-60f to -50f)
                )
            ),
            walls = listOf(
                RectZone(x = -15f, y = -10f, width = 90f, height = 20f),
                RectZone(x = 65f, y = -50f, width = 20f, height = 100f)
            ),
            stars = listOf(
                StarItem(id = "s1", x = 20f, y = -50f),
                StarItem(id = "s2", x = 20f, y = 10f),
                StarItem(id = "s3", x = 20f, y = 50f)
            ),
            goalZone = RectZone(x = 20f, y = 60f, width = 30f, height = 30f)
        )

        StagePreset.STAR_COLLECTOR -> StageState(
            preset = preset,
            sprites = listOf(
                SpriteState(
                    id = "sam_bot",
                    name = "SamBot",
                    kind = SpriteKind.SAM_BOT,
                    x = -60f,
                    y = 0f,
                    direction = 90f,
                    trail = listOf(-60f to 0f)
                )
            ),
            stars = listOf(
                StarItem(id = "s1", x = -20f, y = 0f),
                StarItem(id = "s2", x = 20f, y = 0f),
                StarItem(id = "s3", x = 60f, y = 0f)
            ),
            variables = mapOf("score" to 0),
            requireExplicitCollect = true
        )

        StagePreset.TWO_SPRITES_DIALOGUE -> StageState(
            preset = preset,
            sprites = listOf(
                SpriteState(
                    id = "sam_bot",
                    name = "SamBot",
                    kind = SpriteKind.SAM_BOT,
                    x = -48f,
                    y = -10f,
                    direction = 90f,
                    trail = listOf(-48f to -10f)
                ),
                SpriteState(
                    id = "astro_cat",
                    name = "AstroCat",
                    kind = SpriteKind.ASTRO_CAT,
                    x = 48f,
                    y = -10f,
                    direction = -90f,
                    trail = listOf(48f to -10f)
                )
            )
        )

        StagePreset.TRAFFIC_SIM -> StageState(
            preset = preset,
            sprites = listOf(
                SpriteState(
                    id = "sam_bot",
                    name = "SamBot",
                    kind = SpriteKind.SAM_BOT,
                    x = -55f,
                    y = -35f,
                    direction = 90f,
                    trail = listOf(-55f to -35f)
                )
            ),
            showTrafficLight = true,
            trafficLight = TrafficColor.RED
        )

        StagePreset.SCIENCE_LAMP -> StageState(
            preset = preset,
            sprites = listOf(
                SpriteState(
                    id = "nova_bot",
                    name = "NovaBot",
                    kind = SpriteKind.NOVA_BOT,
                    x = -50f,
                    y = -25f,
                    direction = 90f,
                    trail = listOf(-50f to -25f)
                )
            ),
            showLamp = true,
            lampOn = false,
            variables = mapOf("power" to 1)
        )

        StagePreset.INTERACTIVE_STORY -> StageState(
            preset = preset,
            sprites = listOf(
                SpriteState(
                    id = "sam_bot",
                    name = "SamBot",
                    kind = SpriteKind.SAM_BOT,
                    x = -55f,
                    y = -20f,
                    direction = 90f,
                    trail = listOf(-55f to -20f)
                ),
                SpriteState(
                    id = "astro_cat",
                    name = "AstroCat",
                    kind = SpriteKind.ASTRO_CAT,
                    x = 45f,
                    y = -20f,
                    direction = -90f,
                    trail = listOf(45f to -20f)
                )
            ),
            stars = listOf(StarItem(id = "story_star", x = 0f, y = 40f)),
            goalZone = RectZone(x = 0f, y = 40f, width = 30f, height = 30f)
        )

        StagePreset.FREE_CAPSTONE -> StageState(
            preset = preset,
            sprites = listOf(
                SpriteState(
                    id = "sam_bot",
                    name = "SamBot",
                    kind = SpriteKind.SAM_BOT,
                    x = -50f,
                    y = -30f,
                    direction = 90f,
                    trail = listOf(-50f to -30f)
                ),
                SpriteState(
                    id = "nova_bot",
                    name = "NovaBot",
                    kind = SpriteKind.NOVA_BOT,
                    x = 50f,
                    y = -30f,
                    direction = -90f,
                    trail = listOf(50f to -30f)
                )
            ),
            stars = listOf(
                StarItem(id = "s1", x = -10f, y = -30f),
                StarItem(id = "s2", x = 30f, y = 20f)
            ),
            goalZone = RectZone(x = 55f, y = 55f, width = 28f, height = 28f),
            showLamp = true,
            variables = mapOf("score" to 0)
        )
    }
}
