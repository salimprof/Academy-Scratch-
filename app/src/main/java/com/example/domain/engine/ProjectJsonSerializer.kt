package com.example.domain.engine

import org.json.JSONArray
import org.json.JSONObject

/**
 * Documented JSON Schema (v1) for SamPro Scratch Academy project export & import:
 * {
 *   "schema": "sampro.scratch.project.v1",
 *   "author": "Salim El Mokhtar / Student",
 *   "title": "Project Title",
 *   "description": "Project summary",
 *   "stagePreset": "OPEN_STUDIO | MAZE_BASIC | ...",
 *   "scripts": [
 *     {
 *       "id": "script-uuid",
 *       "spriteId": "sam_bot",
 *       "blocks": [
 *         {
 *           "id": "block-uuid",
 *           "type": "MOVE_STEPS",
 *           "numParam": 20,
 *           "numParam2": 0,
 *           "textParam": "",
 *           "condition": { "type": "TOUCHING_STAR", "varName": "score", "threshold": 1, "keyName": "SPACE" },
 *           "children": [],
 *           "elseChildren": []
 *         }
 *       ]
 *     }
 *   ]
 * }
 */
data class ExportedProjectPayload(
    val title: String,
    val description: String,
    val stagePreset: StagePreset,
    val scripts: List<SpriteScript>
)

object ProjectJsonSerializer {
    const val SCHEMA_VERSION = "sampro.scratch.project.v1"

    fun exportToJson(
        title: String,
        description: String,
        stagePreset: StagePreset,
        scripts: List<SpriteScript>
    ): String {
        val root = JSONObject()
        root.put("schema", SCHEMA_VERSION)
        root.put("title", title)
        root.put("description", description)
        root.put("stagePreset", stagePreset.name)
        root.put("scripts", scriptsToJsonArray(scripts))
        return root.toString(2)
    }

    fun scriptsToJsonString(scripts: List<SpriteScript>): String =
        scriptsToJsonArray(scripts).toString()

    fun scriptsFromJsonString(json: String): List<SpriteScript> {
        if (json.isBlank()) return emptyList()
        val arr = JSONArray(json)
        return jsonArrayToScripts(arr)
    }

    fun importFromJson(rawJson: String): Result<ExportedProjectPayload> = runCatching {
        val obj = JSONObject(rawJson.trim())
        val schema = obj.optString("schema", "")
        require(schema == SCHEMA_VERSION) {
            "Unsupported project schema: $schema"
        }
        val title = obj.optString("title", "Imported Project").ifBlank { "Imported Project" }
        val description = obj.optString("description", "")
        val presetName = obj.optString("stagePreset", StagePreset.OPEN_STUDIO.name)
        val preset = StagePreset.entries.firstOrNull { it.name == presetName } ?: StagePreset.OPEN_STUDIO
        val scriptsArr = obj.optJSONArray("scripts") ?: JSONArray()
        ExportedProjectPayload(
            title = title,
            description = description,
            stagePreset = preset,
            scripts = jsonArrayToScripts(scriptsArr)
        )
    }

    private fun scriptsToJsonArray(scripts: List<SpriteScript>): JSONArray {
        val arr = JSONArray()
        scripts.forEach { script ->
            val sObj = JSONObject()
            sObj.put("id", script.id)
            sObj.put("spriteId", script.spriteId)
            sObj.put("blocks", blocksToJsonArray(script.blocks))
            arr.put(sObj)
        }
        return arr
    }

    private fun jsonArrayToScripts(arr: JSONArray): List<SpriteScript> {
        val list = mutableListOf<SpriteScript>()
        for (i in 0 until arr.length()) {
            val sObj = arr.getJSONObject(i)
            val id = sObj.optString("id", java.util.UUID.randomUUID().toString())
            val spriteId = sObj.optString("spriteId", "sam_bot")
            val blocksArr = sObj.optJSONArray("blocks") ?: JSONArray()
            list.add(
                SpriteScript(
                    id = id,
                    spriteId = spriteId,
                    blocks = jsonArrayToBlocks(blocksArr)
                )
            )
        }
        return list
    }

    private fun blocksToJsonArray(blocks: List<BlockInstance>): JSONArray {
        val arr = JSONArray()
        blocks.forEach { b ->
            val bObj = JSONObject()
            bObj.put("id", b.id)
            bObj.put("type", b.type.name)
            bObj.put("numParam", b.numParam)
            bObj.put("numParam2", b.numParam2)
            bObj.put("textParam", b.textParam)
            val cObj = JSONObject()
            cObj.put("type", b.condition.type.name)
            cObj.put("varName", b.condition.varName)
            cObj.put("threshold", b.condition.threshold)
            cObj.put("keyName", b.condition.keyName)
            bObj.put("condition", cObj)
            bObj.put("children", blocksToJsonArray(b.children))
            bObj.put("elseChildren", blocksToJsonArray(b.elseChildren))
            arr.put(bObj)
        }
        return arr
    }

    private fun jsonArrayToBlocks(arr: JSONArray): List<BlockInstance> {
        val list = mutableListOf<BlockInstance>()
        for (i in 0 until arr.length()) {
            val bObj = arr.getJSONObject(i)
            val typeName = bObj.optString("type", BlockType.MOVE_STEPS.name)
            val type = BlockType.entries.firstOrNull { it.name == typeName } ?: continue
            val cObj = bObj.optJSONObject("condition")
            val cond = if (cObj != null) {
                val cType = ConditionType.entries.firstOrNull { it.name == cObj.optString("type") }
                    ?: ConditionType.TOUCHING_STAR
                BlockCondition(
                    type = cType,
                    varName = cObj.optString("varName", "score"),
                    threshold = cObj.optInt("threshold", 1),
                    keyName = cObj.optString("keyName", "SPACE")
                )
            } else {
                BlockCondition()
            }
            list.add(
                BlockInstance(
                    id = bObj.optString("id", java.util.UUID.randomUUID().toString()),
                    type = type,
                    numParam = bObj.optInt("numParam", BlockInstance.defaultNumParam(type)),
                    numParam2 = bObj.optInt("numParam2", 0),
                    textParam = bObj.optString("textParam", BlockInstance.defaultTextParam(type)),
                    condition = cond,
                    children = jsonArrayToBlocks(bObj.optJSONArray("children") ?: JSONArray()),
                    elseChildren = jsonArrayToBlocks(bObj.optJSONArray("elseChildren") ?: JSONArray())
                )
            )
        }
        return list
    }
}
