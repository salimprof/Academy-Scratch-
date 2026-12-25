package com.example.domain.curriculum

import com.example.domain.engine.BlockCondition
import com.example.domain.engine.BlockInstance
import com.example.domain.engine.BlockType
import com.example.domain.engine.ConditionType
import com.example.domain.engine.SpriteScript

internal fun blk(
    type: BlockType,
    num: Int = BlockInstance.defaultNumParam(type),
    num2: Int = 0,
    text: String = BlockInstance.defaultTextParam(type),
    cond: BlockCondition = BlockCondition(),
    children: List<BlockInstance> = emptyList(),
    elseChildren: List<BlockInstance> = emptyList()
): BlockInstance = BlockInstance(
    type = type,
    numParam = num,
    numParam2 = num2,
    textParam = text,
    condition = cond,
    children = children,
    elseChildren = elseChildren
)

internal fun scriptOf(
    spriteId: String = "sam_bot",
    vararg blocks: BlockInstance
): SpriteScript = SpriteScript(spriteId = spriteId, blocks = blocks.toList())

internal fun cond(
    type: ConditionType,
    varName: String = "score",
    threshold: Int = 1,
    keyName: String = "SPACE"
): BlockCondition = BlockCondition(type, varName, threshold, keyName)
