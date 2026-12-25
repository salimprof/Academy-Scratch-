package com.example.ui.lab

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Undo
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DeleteSweep
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.GridOn
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material.icons.filled.Splitscreen
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.domain.engine.BlockCategory
import com.example.domain.engine.BlockInstance
import com.example.domain.engine.BlockType
import com.example.i18n.AppLanguage
import com.example.i18n.AppStrings
import com.example.i18n.BlockLocalization
import com.example.ui.components.BlockEditDialog
import com.example.ui.components.InteractiveStageCard
import com.example.ui.components.PaletteBlockButton
import com.example.ui.components.WorkspaceBlockList
import com.example.ui.components.blockCategoryColor
import com.example.ui.theme.AcademyBlue
import com.example.ui.theme.AcademyOutline
import com.example.ui.theme.AcademyTurquoise
import com.example.ui.theme.ErrorCoral
import com.example.ui.theme.ErrorCoralContainer
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SuccessGreenContainer

@Composable
fun LabEditorView(
    state: LabUiState,
    language: AppLanguage,
    onSelectTab: (LabTab) -> Unit,
    onToggleSplit: () -> Unit,
    onToggleGrid: () -> Unit,
    onSelectSprite: (String) -> Unit,
    onSelectTarget: (com.example.ui.components.ContainerTarget) -> Unit,
    onAddBlock: (BlockType) -> Unit,
    onUpdateBlock: (BlockInstance) -> Unit,
    onMoveUp: (String) -> Unit,
    onMoveDown: (String) -> Unit,
    onDeleteBlock: (String) -> Unit,
    onClearScript: () -> Unit,
    onUndo: () -> Unit,
    onRun: () -> Unit,
    onStep: () -> Unit,
    onStop: () -> Unit,
    onReset: () -> Unit,
    onSpriteTapped: (String) -> Unit,
    onDirectionKey: (String) -> Unit,
    verifyButtonText: String? = null,
    onVerifyClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    var editingBlock by remember { mutableStateOf<BlockInstance?>(null) }
    var selectedCategory by remember { mutableStateOf<BlockCategory?>(null) }

    val availableCategories = remember(state.allowedBlocks) {
        BlockCategory.entries.filter { cat -> state.allowedBlocks.any { it.category == cat } }
    }
    val activeCategory = if (selectedCategory in availableCategories) selectedCategory else availableCategories.firstOrNull()
    val hasKeyBlocks = remember(state.scripts, state.allowedBlocks) {
        state.allowedBlocks.contains(BlockType.ON_KEY_PRESS) ||
            state.scripts.any { sc -> sc.blocks.any { it.type == BlockType.ON_KEY_PRESS } }
    }

    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(8.dp)) {
        // Execution & Editing Control Strip
        Surface(
            shape = RoundedCornerShape(16.dp),
            color = Color.White,
            border = BorderStroke(1.dp, AcademyOutline)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .padding(horizontal = 8.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = onRun,
                    colors = ButtonDefaults.buttonColors(containerColor = SuccessGreen),
                    modifier = Modifier.testTag("lab_run_button")
                ) {
                    Icon(Icons.Filled.Flag, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(4.dp))
                    Text(AppStrings.runCode.get(language))
                }
                OutlinedButton(onClick = onStep, modifier = Modifier.testTag("lab_step_button")) {
                    Icon(Icons.Filled.SkipNext, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(4.dp))
                    Text(AppStrings.stepCode.get(language))
                }
                if (state.isRunning) {
                    OutlinedButton(onClick = onStop, modifier = Modifier.testTag("lab_stop_button")) {
                        Icon(Icons.Filled.Stop, contentDescription = null, tint = ErrorCoral, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(4.dp))
                        Text(AppStrings.stopCode.get(language), color = ErrorCoral)
                    }
                }
                IconButton(onClick = onReset, modifier = Modifier.testTag("lab_reset_button")) {
                    Icon(Icons.Filled.Refresh, contentDescription = AppStrings.resetStage.get(language))
                }
                IconButton(onClick = onUndo, enabled = state.canUndo, modifier = Modifier.testTag("lab_undo_button")) {
                    Icon(Icons.AutoMirrored.Filled.Undo, contentDescription = AppStrings.undoAction.get(language))
                }
                IconButton(onClick = onClearScript, modifier = Modifier.testTag("lab_clear_button")) {
                    Icon(Icons.Filled.DeleteSweep, contentDescription = AppStrings.clearAll.get(language))
                }
                IconButton(onClick = onToggleGrid, modifier = Modifier.testTag("lab_grid_button")) {
                    Icon(
                        Icons.Filled.GridOn,
                        contentDescription = AppStrings.gridToggle.get(language),
                        tint = if (state.showGrid) AcademyBlue else Color.Gray
                    )
                }
                IconButton(onClick = onToggleSplit, modifier = Modifier.testTag("lab_split_button")) {
                    Icon(
                        Icons.Filled.Splitscreen,
                        contentDescription = AppStrings.splitViewLabel.get(language),
                        tint = if (state.splitView) AcademyTurquoise else Color.Gray
                    )
                }
            }
        }

        // Sprite switcher if multiple sprites exist on stage
        if (state.stageState.sprites.size > 1) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(AppStrings.activeSpriteLabel.get(language), style = MaterialTheme.typography.labelLarge)
                state.stageState.sprites.forEach { sp ->
                    FilterChip(
                        selected = sp.id == state.activeSpriteId,
                        onClick = { onSelectSprite(sp.id) },
                        label = { Text(sp.name) },
                        modifier = Modifier.testTag("sprite_chip_${sp.id}")
                    )
                }
            }
        }

        // Validation Banner (if verifying)
        state.validationOutcome?.let { outcome ->
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = if (outcome.passed) SuccessGreenContainer else ErrorCoralContainer,
                border = BorderStroke(1.5.dp, if (outcome.passed) SuccessGreen else ErrorCoral),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("validation_banner")
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        Icons.Filled.CheckCircle,
                        contentDescription = null,
                        tint = if (outcome.passed) SuccessGreen else ErrorCoral
                    )
                    Text(
                        text = outcome.feedback.get(language),
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFF17203A)
                    )
                }
            }
        }

        // Adaptive Workspace Area
        BoxWithConstraints(
            modifier = Modifier.fillMaxWidth()
        ) {
            val isWideTablet = maxWidth >= 700.dp

            if (isWideTablet) {
                // 3-Pane Desktop/Tablet Studio Layout
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(520.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    PalettePane(
                        categories = availableCategories,
                        activeCategory = activeCategory,
                        allowedBlocks = state.allowedBlocks,
                        language = language,
                        onSelectCategory = { selectedCategory = it },
                        onAddBlock = onAddBlock,
                        modifier = Modifier
                            .weight(0.95f)
                            .fillMaxHeight()
                    )
                    ProgramPane(
                        state = state,
                        language = language,
                        onSelectTarget = onSelectTarget,
                        onEditBlock = { editingBlock = it },
                        onMoveUp = onMoveUp,
                        onMoveDown = onMoveDown,
                        onDelete = onDeleteBlock,
                        modifier = Modifier
                            .weight(1.15f)
                            .fillMaxHeight()
                    )
                    Box(
                        modifier = Modifier
                            .weight(1.15f)
                            .verticalScroll(rememberScrollState())
                    ) {
                        InteractiveStageCard(
                            stage = state.stageState,
                            showGrid = state.showGrid,
                            showDPad = hasKeyBlocks,
                            language = language,
                            onSpriteTapped = onSpriteTapped,
                            onDirectionKey = onDirectionKey
                        )
                    }
                }
            } else if (state.splitView) {
                // Horizontal/Split Option on phones: Stage + Program/Blocks side by side
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    InteractiveStageCard(
                        stage = state.stageState,
                        showGrid = state.showGrid,
                        showDPad = hasKeyBlocks,
                        language = language,
                        onSpriteTapped = onSpriteTapped,
                        onDirectionKey = onDirectionKey
                    )
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(290.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        PalettePane(
                            categories = availableCategories,
                            activeCategory = activeCategory,
                            allowedBlocks = state.allowedBlocks,
                            language = language,
                            onSelectCategory = { selectedCategory = it },
                            onAddBlock = onAddBlock,
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxHeight()
                        )
                        ProgramPane(
                            state = state,
                            language = language,
                            onSelectTarget = onSelectTarget,
                            onEditBlock = { editingBlock = it },
                            onMoveUp = onMoveUp,
                            onMoveDown = onMoveDown,
                            onDelete = onDeleteBlock,
                            modifier = Modifier
                                .weight(1.1f)
                                .fillMaxHeight()
                        )
                    }
                }
            } else {
                // Compact Phone Mode: Clean 3-Tab Switcher
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                        val tabs = listOf(
                            LabTab.BLOCKS to AppStrings.tabBlocks.get(language),
                            LabTab.PROGRAM to AppStrings.tabProgram.get(language),
                            LabTab.STAGE to AppStrings.tabStage.get(language)
                        )
                        tabs.forEachIndexed { idx, (tab, label) ->
                            SegmentedButton(
                                selected = state.selectedTab == tab,
                                onClick = { onSelectTab(tab) },
                                shape = SegmentedButtonDefaults.itemShape(index = idx, count = tabs.size),
                                modifier = Modifier.testTag("lab_tab_${tab.name}")
                            ) {
                                Text(label, style = MaterialTheme.typography.labelLarge)
                            }
                        }
                    }

                    when (state.selectedTab) {
                        LabTab.BLOCKS -> PalettePane(
                            categories = availableCategories,
                            activeCategory = activeCategory,
                            allowedBlocks = state.allowedBlocks,
                            language = language,
                            onSelectCategory = { selectedCategory = it },
                            onAddBlock = {
                                onAddBlock(it)
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(380.dp)
                        )
                        LabTab.PROGRAM -> ProgramPane(
                            state = state,
                            language = language,
                            onSelectTarget = onSelectTarget,
                            onEditBlock = { editingBlock = it },
                            onMoveUp = onMoveUp,
                            onMoveDown = onMoveDown,
                            onDelete = onDeleteBlock,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(380.dp)
                        )
                        LabTab.STAGE -> InteractiveStageCard(
                            stage = state.stageState,
                            showGrid = state.showGrid,
                            showDPad = hasKeyBlocks,
                            language = language,
                            onSpriteTapped = onSpriteTapped,
                            onDirectionKey = onDirectionKey
                        )
                    }
                }
            }
        }

        if (verifyButtonText != null && onVerifyClick != null) {
            Button(
                onClick = onVerifyClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("lab_verify_button"),
                colors = ButtonDefaults.buttonColors(containerColor = AcademyBlue)
            ) {
                Icon(Icons.Filled.PlayArrow, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text(verifyButtonText, style = MaterialTheme.typography.labelLarge)
            }
        }
    }

    editingBlock?.let { block ->
        BlockEditDialog(
            block = block,
            language = language,
            onDismiss = { editingBlock = null },
            onSave = { updated ->
                onUpdateBlock(updated)
                editingBlock = null
            }
        )
    }
}

@Composable
private fun PalettePane(
    categories: List<BlockCategory>,
    activeCategory: BlockCategory?,
    allowedBlocks: List<BlockType>,
    language: AppLanguage,
    onSelectCategory: (BlockCategory) -> Unit,
    onAddBlock: (BlockType) -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = Color.White,
        border = BorderStroke(1.dp, AcademyOutline),
        modifier = modifier
    ) {
        Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
                text = AppStrings.addBlockHint.get(language),
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                categories.forEach { cat ->
                    val selected = cat == activeCategory
                    val catColor = blockCategoryColor(cat)
                    Surface(
                        onClick = { onSelectCategory(cat) },
                        shape = RoundedCornerShape(50),
                        color = if (selected) catColor else catColor.copy(alpha = 0.14f),
                        modifier = Modifier.testTag("cat_${cat.name}")
                    ) {
                        Text(
                            text = BlockLocalization.categoryLabel(cat, language),
                            style = MaterialTheme.typography.labelMedium,
                            color = if (selected) Color.White else catColor,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                        )
                    }
                }
            }

            val blocksForCat = allowedBlocks.filter { it.category == activeCategory }
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(blocksForCat, key = { it.name }) { type ->
                    PaletteBlockButton(
                        type = type,
                        language = language,
                        onAdd = { onAddBlock(type) }
                    )
                }
            }
        }
    }
}

@Composable
private fun ProgramPane(
    state: LabUiState,
    language: AppLanguage,
    onSelectTarget: (com.example.ui.components.ContainerTarget) -> Unit,
    onEditBlock: (BlockInstance) -> Unit,
    onMoveUp: (String) -> Unit,
    onMoveDown: (String) -> Unit,
    onDelete: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val activeScript = state.scripts.firstOrNull { it.spriteId == state.activeSpriteId }
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = Color(0xFFFAFBFD),
        border = BorderStroke(1.dp, AcademyOutline),
        modifier = modifier
    ) {
        if (activeScript == null || activeScript.blocks.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = AppStrings.emptyScriptHint.get(language),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(10.dp)
            ) {
                WorkspaceBlockList(
                    blocks = activeScript.blocks,
                    language = language,
                    activeBlockId = state.activeBlockId,
                    activeTarget = state.activeTarget,
                    onSelectTarget = onSelectTarget,
                    onEditBlock = onEditBlock,
                    onMoveUp = onMoveUp,
                    onMoveDown = onMoveDown,
                    onDelete = onDelete
                )
            }
        }
    }
}
