package com.example

import com.example.domain.curriculum.CurriculumRepository
import com.example.domain.engine.BehaviorRule
import com.example.domain.engine.BehaviorValidator
import com.example.domain.engine.BlockCondition
import com.example.domain.engine.BlockEngine
import com.example.domain.engine.BlockInstance
import com.example.domain.engine.BlockType
import com.example.domain.engine.ConditionType
import com.example.domain.engine.SpriteScript
import com.example.domain.engine.StagePreset
import com.example.domain.engine.StagePresets
import com.example.domain.engine.StageProgram
import com.example.domain.engine.StopReason
import com.example.domain.engine.TrafficColor
import com.example.domain.engine.TriggerEvent
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class BlockEngineAcceptanceTest {

    private val engine = BlockEngine()

    @Test
    fun `motion and direction execute accurately in Scratch coordinate system`() {
        val stage = StagePresets.create(StagePreset.OPEN_STUDIO)
        val scripts = listOf(
            SpriteScript(
                spriteId = "sam_bot",
                blocks = listOf(
                    BlockInstance(type = BlockType.ON_GREEN_FLAG),
                    BlockInstance(type = BlockType.MOVE_STEPS, numParam = 50), // -> (50, 0)
                    BlockInstance(type = BlockType.TURN_LEFT, numParam = 90), // facing 0 (Up)
                    BlockInstance(type = BlockType.MOVE_STEPS, numParam = 40)  // -> (50, 40)
                )
            )
        )
        val result = engine.executeAll(StageProgram(initialStage = stage, scripts = scripts))
        val sp = result.finalState.primarySprite()
        assertEquals(50f, sp.x, 0.5f)
        assertEquals(40f, sp.y, 0.5f)
        assertEquals(0f, sp.direction, 0.5f)
        assertEquals(StopReason.COMPLETED, result.stopReason)
    }

    @Test
    fun `repeat loop draws square and safety cap prevents infinite freeze`() {
        val stage = StagePresets.create(StagePreset.OPEN_STUDIO)
        val squareScript = listOf(
            SpriteScript(
                spriteId = "sam_bot",
                blocks = listOf(
                    BlockInstance(type = BlockType.ON_GREEN_FLAG),
                    BlockInstance(
                        type = BlockType.REPEAT,
                        numParam = 4,
                        children = listOf(
                            BlockInstance(type = BlockType.MOVE_STEPS, numParam = 40),
                            BlockInstance(type = BlockType.TURN_RIGHT, numParam = 90)
                        )
                    )
                )
            )
        )
        val squareRes = engine.executeAll(StageProgram(initialStage = stage, scripts = squareScript))
        val sp = squareRes.finalState.primarySprite()
        assertEquals(0f, sp.x, 0.5f)
        assertEquals(0f, sp.y, 0.5f)
        assertEquals(StopReason.COMPLETED, squareRes.stopReason)

        // Huge loop safety test
        val hugeLoop = listOf(
            SpriteScript(
                spriteId = "sam_bot",
                blocks = listOf(
                    BlockInstance(type = BlockType.ON_GREEN_FLAG),
                    BlockInstance(
                        type = BlockType.REPEAT,
                        numParam = 100,
                        children = listOf(
                            BlockInstance(type = BlockType.MOVE_STEPS, numParam = 1),
                            BlockInstance(type = BlockType.CHANGE_VAR, numParam = 1, textParam = "c"),
                            BlockInstance(type = BlockType.NEXT_COSTUME),
                            BlockInstance(type = BlockType.PLAY_BEEP, numParam = 1),
                            BlockInstance(type = BlockType.TURN_RIGHT, numParam = 10),
                            BlockInstance(type = BlockType.TURN_LEFT, numParam = 10)
                        )
                    )
                )
            )
        )
        val bounded = engine.executeAll(StageProgram(initialStage = stage, scripts = hugeLoop))
        assertEquals(StopReason.MAX_STEPS_LIMIT, bounded.stopReason)
        assertTrue(bounded.finalState.totalStepsExecuted <= 500)
    }

    @Test
    fun `conditional if-else and sensing counter work together`() {
        val stage = StagePresets.create(StagePreset.STAR_COLLECTOR)
        val scripts = listOf(
            SpriteScript(
                spriteId = "sam_bot",
                blocks = listOf(
                    BlockInstance(type = BlockType.ON_GREEN_FLAG),
                    BlockInstance(type = BlockType.SET_VAR, numParam = 0, textParam = "score"),
                    BlockInstance(
                        type = BlockType.REPEAT,
                        numParam = 3,
                        children = listOf(
                            BlockInstance(type = BlockType.MOVE_STEPS, numParam = 40),
                            BlockInstance(
                                type = BlockType.IF_ELSE,
                                condition = BlockCondition(ConditionType.TOUCHING_STAR),
                                children = listOf(
                                    BlockInstance(type = BlockType.COLLECT_STAR),
                                    BlockInstance(type = BlockType.CHANGE_VAR, numParam = 1, textParam = "score")
                                ),
                                elseChildren = listOf(
                                    BlockInstance(type = BlockType.SAY, numParam = 1, textParam = "no star")
                                )
                            )
                        )
                    )
                )
            )
        )
        val res = engine.executeAll(StageProgram(initialStage = stage, scripts = scripts))
        assertEquals(3, res.finalState.collectedStarsCount)
        assertEquals(3, res.finalState.variables["score"])
    }

    @Test
    fun `broadcast message triggers second sprite and debugging fix passes validation`() {
        val stage = StagePresets.create(StagePreset.TWO_SPRITES_DIALOGUE)
        val scripts = listOf(
            SpriteScript(
                spriteId = "sam_bot",
                blocks = listOf(
                    BlockInstance(type = BlockType.ON_GREEN_FLAG),
                    BlockInstance(type = BlockType.SAY, numParam = 1, textParam = "Hello"),
                    BlockInstance(type = BlockType.BROADCAST, textParam = "reply")
                )
            ),
            SpriteScript(
                spriteId = "astro_cat",
                blocks = listOf(
                    BlockInstance(type = BlockType.ON_RECEIVE_MESSAGE, textParam = "reply"),
                    BlockInstance(type = BlockType.SAY, numParam = 1, textParam = "Hi back!"),
                    BlockInstance(type = BlockType.PLAY_BEEP, numParam = 3)
                )
            )
        )
        val res = engine.executeAll(StageProgram(initialStage = stage, scripts = scripts))
        assertEquals(2, res.finalState.dialogueHistory.size)
        assertEquals("astro_cat", res.finalState.dialogueHistory[1].first)
        assertEquals(1, res.finalState.soundsPlayed.size)
    }

    @Test
    fun `behavior validator accepts alternative valid solutions for the same maze`() {
        val maze = StagePresets.create(StagePreset.MAZE_BASIC)
        val rules = listOf(BehaviorRule.ReachedGoal, BehaviorRule.MinStarsCollected(2), BehaviorRule.NoWallHits)

        // Solution A: single 120 move
        val solA = listOf(
            SpriteScript(
                spriteId = "sam_bot",
                blocks = listOf(
                    BlockInstance(type = BlockType.ON_GREEN_FLAG),
                    BlockInstance(type = BlockType.MOVE_STEPS, numParam = 120)
                )
            )
        )
        // Solution B: Repeat 3 x 40
        val solB = listOf(
            SpriteScript(
                spriteId = "sam_bot",
                blocks = listOf(
                    BlockInstance(type = BlockType.ON_GREEN_FLAG),
                    BlockInstance(
                        type = BlockType.REPEAT,
                        numParam = 3,
                        children = listOf(BlockInstance(type = BlockType.MOVE_STEPS, numParam = 40))
                    )
                )
            )
        )

        val outA = BehaviorValidator.validate(maze, engine.executeAll(StageProgram(initialStage = maze, scripts = solA)), solA, rules)
        val outB = BehaviorValidator.validate(maze, engine.executeAll(StageProgram(initialStage = maze, scripts = solB)), solB, rules)
        assertTrue(outA.passed)
        assertTrue(outB.passed)
    }

    @Test
    fun `curriculum has 12 units 36 lessons and all 7 templates execute cleanly`() {
        assertEquals(12, CurriculumRepository.units.size)
        assertEquals(36, CurriculumRepository.allLessons.size)
        CurriculumRepository.units.forEach { unit ->
            assertEquals(3, unit.lessons.size)
        }
        assertEquals(7, CurriculumRepository.projectTemplates.size)
        CurriculumRepository.projectTemplates.forEach { tpl ->
            val initial = StagePresets.create(tpl.stagePreset)
            val res = engine.executeAll(StageProgram(initialStage = initial, scripts = tpl.scripts), TriggerEvent.GREEN_FLAG)
            assertEquals("Template ${tpl.id} did not complete cleanly", StopReason.COMPLETED, res.stopReason)
        }
        // Verify traffic light template visited all 3 colors
        val trafficTpl = CurriculumRepository.findTemplate("tpl_traffic_light")!!
        val trafficRes = engine.executeAll(StageProgram(initialStage = StagePresets.create(trafficTpl.stagePreset), scripts = trafficTpl.scripts))
        assertTrue(trafficRes.finalState.trafficHistory.containsAll(listOf(TrafficColor.RED, TrafficColor.GREEN, TrafficColor.YELLOW)))
    }
}
