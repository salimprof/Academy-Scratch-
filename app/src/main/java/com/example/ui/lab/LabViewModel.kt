package com.example.ui.lab

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.domain.engine.BehaviorRule
import com.example.domain.engine.BehaviorValidator
import com.example.domain.engine.BlockEngine
import com.example.domain.engine.BlockInstance
import com.example.domain.engine.BlockType
import com.example.domain.engine.SpriteScript
import com.example.domain.engine.StagePreset
import com.example.domain.engine.StagePresets
import com.example.domain.engine.StageProgram
import com.example.domain.engine.StageState
import com.example.domain.engine.TriggerEvent
import com.example.domain.engine.ValidationOutcome
import com.example.ui.components.ContainerTarget
import com.example.ui.components.SoundEffectPlayer
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

enum class LabTab { BLOCKS, PROGRAM, STAGE }

data class LabUiState(
    val projectId: String? = null,
    val title: String = "SamPro Lab",
    val preset: StagePreset = StagePreset.OPEN_STUDIO,
    val scripts: List<SpriteScript> = listOf(SpriteScript(spriteId = "sam_bot")),
    val activeSpriteId: String = "sam_bot",
    val activeTarget: ContainerTarget = ContainerTarget.Root,
    val stageState: StageState = StagePresets.create(StagePreset.OPEN_STUDIO),
    val activeBlockId: String? = null,
    val isRunning: Boolean = false,
    val selectedTab: LabTab = LabTab.PROGRAM,
    val splitView: Boolean = false,
    val showGrid: Boolean = true,
    val canUndo: Boolean = false,
    val allowedBlocks: List<BlockType> = BlockType.entries,
    val validationOutcome: ValidationOutcome? = null,
    val lastStatusNote: String? = null
)

class LabViewModel(
    private val engine: BlockEngine = BlockEngine()
) : ViewModel() {

    private val _uiState = MutableStateFlow(LabUiState())
    val uiState: StateFlow<LabUiState> = _uiState.asStateFlow()

    private val undoStack = ArrayDeque<List<SpriteScript>>()
    private var runJob: Job? = null
    private var stepSession: BlockEngine.Session? = null
    var soundEnabled: Boolean = true
    var stepDelayMs: Long = 450L

    fun loadWorkspace(
        projectId: String? = null,
        title: String = "SamPro Lab",
        preset: StagePreset = StagePreset.OPEN_STUDIO,
        initialScripts: List<SpriteScript> = emptyList(),
        allowedBlocks: List<BlockType> = BlockType.entries,
        showGrid: Boolean = true
    ) {
        stopExecution()
        undoStack.clear()
        stepSession = null
        val initialStage = StagePresets.create(preset)
        val normalizedScripts = if (initialScripts.isEmpty()) {
            initialStage.sprites.map { SpriteScript(spriteId = it.id, blocks = listOf(BlockInstance(type = BlockType.ON_GREEN_FLAG))) }
        } else {
            initialScripts
        }
        _uiState.value = LabUiState(
            projectId = projectId,
            title = title,
            preset = preset,
            scripts = normalizedScripts,
            activeSpriteId = initialStage.sprites.first().id,
            stageState = initialStage,
            allowedBlocks = allowedBlocks,
            showGrid = showGrid,
            canUndo = false
        )
    }

    fun selectTab(tab: LabTab) {
        _uiState.update { it.copy(selectedTab = tab) }
    }

    fun toggleSplitView() {
        _uiState.update { it.copy(splitView = !it.splitView) }
    }

    fun toggleGrid() {
        _uiState.update { it.copy(showGrid = !it.showGrid) }
    }

    fun selectSprite(spriteId: String) {
        _uiState.update { it.copy(activeSpriteId = spriteId, activeTarget = ContainerTarget.Root) }
    }

    fun selectTarget(target: ContainerTarget) {
        _uiState.update { it.copy(activeTarget = target) }
    }

    fun updateTitle(title: String) {
        _uiState.update { it.copy(title = title) }
    }

    fun switchPreset(preset: StagePreset) {
        stopExecution()
        stepSession = null
        val stage = StagePresets.create(preset)
        val currentScripts = _uiState.value.scripts
        val updatedScripts = if (stage.sprites.any { sp -> currentScripts.none { it.spriteId == sp.id } }) {
            stage.sprites.map { sp ->
                currentScripts.firstOrNull { it.spriteId == sp.id }
                    ?: SpriteScript(spriteId = sp.id, blocks = listOf(BlockInstance(type = BlockType.ON_GREEN_FLAG)))
            }
        } else {
            currentScripts
        }
        _uiState.update {
            it.copy(
                preset = preset,
                stageState = stage,
                scripts = updatedScripts,
                activeSpriteId = stage.sprites.first().id,
                validationOutcome = null
            )
        }
    }

    fun addBlock(type: BlockType) {
        val state = _uiState.value
        pushUndo(state.scripts)
        val newBlock = BlockInstance(type = type)
        val spriteId = state.activeSpriteId
        val updated = ensureSpriteScript(state.scripts, spriteId).map { script ->
            if (script.spriteId != spriteId) {
                script
            } else {
                when (val target = state.activeTarget) {
                    ContainerTarget.Root -> script.copy(blocks = script.blocks + newBlock)
                    is ContainerTarget.ChildrenOf -> script.copy(
                        blocks = insertIntoContainer(script.blocks, target.blockId, target.isElse, newBlock)
                    )
                }
            }
        }
        _uiState.update { it.copy(scripts = updated, canUndo = undoStack.isNotEmpty(), validationOutcome = null) }
    }

    fun updateBlock(updatedBlock: BlockInstance) {
        pushUndo(_uiState.value.scripts)
        val updated = _uiState.value.scripts.map { script ->
            script.copy(blocks = replaceBlockInTree(script.blocks, updatedBlock))
        }
        _uiState.update { it.copy(scripts = updated, canUndo = undoStack.isNotEmpty(), validationOutcome = null) }
    }

    fun moveBlockUp(blockId: String) {
        pushUndo(_uiState.value.scripts)
        val updated = _uiState.value.scripts.map { script ->
            script.copy(blocks = moveBlockInTree(script.blocks, blockId, -1))
        }
        _uiState.update { it.copy(scripts = updated, canUndo = undoStack.isNotEmpty()) }
    }

    fun moveBlockDown(blockId: String) {
        pushUndo(_uiState.value.scripts)
        val updated = _uiState.value.scripts.map { script ->
            script.copy(blocks = moveBlockInTree(script.blocks, blockId, +1))
        }
        _uiState.update { it.copy(scripts = updated, canUndo = undoStack.isNotEmpty()) }
    }

    fun deleteBlock(blockId: String) {
        pushUndo(_uiState.value.scripts)
        val updated = _uiState.value.scripts.map { script ->
            script.copy(blocks = deleteFromTree(script.blocks, blockId))
        }
        val nextTarget = if (_uiState.value.activeTarget is ContainerTarget.ChildrenOf &&
            (_uiState.value.activeTarget as ContainerTarget.ChildrenOf).blockId == blockId
        ) {
            ContainerTarget.Root
        } else {
            _uiState.value.activeTarget
        }
        _uiState.update { it.copy(scripts = updated, activeTarget = nextTarget, canUndo = undoStack.isNotEmpty()) }
    }

    fun clearActiveScript() {
        pushUndo(_uiState.value.scripts)
        val active = _uiState.value.activeSpriteId
        val updated = _uiState.value.scripts.map { script ->
            if (script.spriteId == active) {
                script.copy(blocks = listOf(BlockInstance(type = BlockType.ON_GREEN_FLAG)))
            } else {
                script
            }
        }
        _uiState.update {
            it.copy(
                scripts = updated,
                activeTarget = ContainerTarget.Root,
                canUndo = undoStack.isNotEmpty(),
                validationOutcome = null
            )
        }
    }

    fun undo() {
        if (undoStack.isEmpty()) return
        val prev = undoStack.removeLast()
        _uiState.update {
            it.copy(
                scripts = prev,
                activeTarget = ContainerTarget.Root,
                canUndo = undoStack.isNotEmpty(),
                validationOutcome = null
            )
        }
    }

    fun runGreenFlag() {
        runTrigger(TriggerEvent.GREEN_FLAG)
    }

    fun triggerSpriteTapped(spriteId: String) {
        runTrigger(TriggerEvent.SPRITE_CLICK, clickedSpriteId = spriteId, resetFirst = false)
    }

    fun triggerDirectionKey(keyName: String) {
        runTrigger(TriggerEvent.KEY_PRESS, keyName = keyName, resetFirst = false)
    }

    private fun runTrigger(
        trigger: TriggerEvent,
        clickedSpriteId: String? = null,
        keyName: String? = null,
        resetFirst: Boolean = true
    ) {
        runJob?.cancel()
        val initial = if (resetFirst) StagePresets.create(_uiState.value.preset) else _uiState.value.stageState
        val session = engine.createSession(initial, _uiState.value.scripts)
        session.enqueueScriptsForTrigger(trigger, clickedSpriteId, keyName)
        stepSession = session
        if (!session.hasPendingSteps()) {
            _uiState.update { it.copy(stageState = session.state, isRunning = false, activeBlockId = null) }
            return
        }
        _uiState.update { it.copy(stageState = initial, isRunning = true, validationOutcome = null) }
        runJob = viewModelScope.launch {
            while (session.hasPendingSteps()) {
                val prevSoundCount = session.state.soundsPlayed.size
                val step = session.step() ?: break
                if (session.state.soundsPlayed.size > prevSoundCount) {
                    val lastSound = session.state.soundsPlayed.last()
                    SoundEffectPlayer.playBeep(lastSound.tone, soundEnabled)
                }
                _uiState.update {
                    it.copy(
                        stageState = session.state,
                        activeBlockId = step.blockId
                    )
                }
                val waitExtra = step.waitMillis.coerceAtMost(900L)
                delay((stepDelayMs + waitExtra).coerceAtLeast(180L))
            }
            _uiState.update {
                it.copy(
                    stageState = session.state,
                    isRunning = false,
                    activeBlockId = null
                )
            }
        }
    }

    fun stepOnce() {
        runJob?.cancel()
        val session = stepSession ?: run {
            val initial = StagePresets.create(_uiState.value.preset)
            engine.createSession(initial, _uiState.value.scripts).also {
                it.enqueueScriptsForTrigger(TriggerEvent.GREEN_FLAG)
                stepSession = it
            }
        }
        if (!session.hasPendingSteps()) {
            // Restart session cleanly if finished
            val fresh = engine.createSession(StagePresets.create(_uiState.value.preset), _uiState.value.scripts)
            fresh.enqueueScriptsForTrigger(TriggerEvent.GREEN_FLAG)
            stepSession = fresh
            if (!fresh.hasPendingSteps()) return
            val step = fresh.step()
            _uiState.update {
                it.copy(stageState = fresh.state, activeBlockId = step?.blockId, isRunning = false)
            }
            return
        }
        val prevSounds = session.state.soundsPlayed.size
        val step = session.step()
        if (session.state.soundsPlayed.size > prevSounds) {
            SoundEffectPlayer.playBeep(session.state.soundsPlayed.last().tone, soundEnabled)
        }
        _uiState.update {
            it.copy(
                stageState = session.state,
                activeBlockId = if (session.hasPendingSteps()) step?.blockId else null,
                isRunning = false
            )
        }
    }

    fun stopExecution() {
        runJob?.cancel()
        stepSession?.stopByUser()
        _uiState.update { it.copy(isRunning = false, activeBlockId = null) }
    }

    fun resetStage() {
        stopExecution()
        stepSession = null
        val fresh = StagePresets.create(_uiState.value.preset)
        _uiState.update { it.copy(stageState = fresh, activeBlockId = null, validationOutcome = null) }
    }

    fun verifyBehavior(rules: List<BehaviorRule>): ValidationOutcome {
        stopExecution()
        val initial = StagePresets.create(_uiState.value.preset)
        val program = StageProgram(title = _uiState.value.title, initialStage = initial, scripts = _uiState.value.scripts)
        var result = engine.executeAll(program, TriggerEvent.GREEN_FLAG)
        // Also test Sprite Click or Key Press if scripts exist for those triggers and rules weren't satisfied yet
        val hasClickHat = _uiState.value.scripts.any { it.blocks.firstOrNull()?.type == BlockType.ON_SPRITE_CLICK }
        val hasKeyHat = _uiState.value.scripts.any { it.blocks.firstOrNull()?.type == BlockType.ON_KEY_PRESS }
        if (hasClickHat) {
            val clickRes = engine.executeAll(
                StageProgram(initialStage = result.finalState, scripts = _uiState.value.scripts),
                TriggerEvent.SPRITE_CLICK
            )
            result = clickRes
        }
        if (hasKeyHat) {
            val keyBlock = _uiState.value.scripts.firstNotNullOfOrNull { sc ->
                sc.blocks.firstOrNull { it.type == BlockType.ON_KEY_PRESS }
            }
            val keyRes = engine.executeAll(
                StageProgram(initialStage = result.finalState, scripts = _uiState.value.scripts),
                TriggerEvent.KEY_PRESS,
                keyName = keyBlock?.textParam ?: "RIGHT"
            )
            result = keyRes
        }
        val outcome = BehaviorValidator.validate(initial, result, _uiState.value.scripts, rules)
        _uiState.update { it.copy(stageState = result.finalState, validationOutcome = outcome) }
        return outcome
    }

    private fun pushUndo(snapshot: List<SpriteScript>) {
        if (undoStack.size >= 30) undoStack.removeFirst()
        undoStack.addLast(snapshot)
    }

    private fun ensureSpriteScript(scripts: List<SpriteScript>, spriteId: String): List<SpriteScript> =
        if (scripts.any { it.spriteId == spriteId }) scripts else scripts + SpriteScript(spriteId = spriteId)

    private fun insertIntoContainer(
        blocks: List<BlockInstance>,
        containerId: String,
        isElse: Boolean,
        newBlock: BlockInstance
    ): List<BlockInstance> = blocks.map { b ->
        when {
            b.id == containerId && !isElse -> b.copy(children = b.children + newBlock)
            b.id == containerId && isElse -> b.copy(elseChildren = b.elseChildren + newBlock)
            else -> b.copy(
                children = insertIntoContainer(b.children, containerId, isElse, newBlock),
                elseChildren = insertIntoContainer(b.elseChildren, containerId, isElse, newBlock)
            )
        }
    }

    private fun replaceBlockInTree(blocks: List<BlockInstance>, updated: BlockInstance): List<BlockInstance> =
        blocks.map { b ->
            if (b.id == updated.id) {
                updated
            } else {
                b.copy(
                    children = replaceBlockInTree(b.children, updated),
                    elseChildren = replaceBlockInTree(b.elseChildren, updated)
                )
            }
        }

    private fun moveBlockInTree(blocks: List<BlockInstance>, blockId: String, delta: Int): List<BlockInstance> {
        val idx = blocks.indexOfFirst { it.id == blockId }
        if (idx >= 0) {
            val targetIdx = idx + delta
            if (targetIdx in blocks.indices) {
                val mutable = blocks.toMutableList()
                val item = mutable.removeAt(idx)
                mutable.add(targetIdx, item)
                return mutable
            }
            return blocks
        }
        return blocks.map { b ->
            b.copy(
                children = moveBlockInTree(b.children, blockId, delta),
                elseChildren = moveBlockInTree(b.elseChildren, blockId, delta)
            )
        }
    }

    private fun deleteFromTree(blocks: List<BlockInstance>, blockId: String): List<BlockInstance> =
        blocks.filterNot { it.id == blockId }.map { b ->
            b.copy(
                children = deleteFromTree(b.children, blockId),
                elseChildren = deleteFromTree(b.elseChildren, blockId)
            )
        }
}
