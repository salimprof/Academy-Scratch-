package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.DirectionsRun
import androidx.compose.material.icons.filled.AddCircleOutline
import androidx.compose.material.icons.filled.AltRoute
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.DataObject
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Repeat
import androidx.compose.material.icons.filled.Sensors
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.domain.engine.BlockCategory
import com.example.domain.engine.BlockCondition
import com.example.domain.engine.BlockInstance
import com.example.domain.engine.BlockType
import com.example.domain.engine.ConditionType
import com.example.i18n.AppLanguage
import com.example.i18n.BlockLocalization
import com.example.i18n.lt
import com.example.ui.theme.AcademyYellow
import com.example.ui.theme.BlockControlColor
import com.example.ui.theme.BlockEventsColor
import com.example.ui.theme.BlockLooksColor
import com.example.ui.theme.BlockMotionColor
import com.example.ui.theme.BlockSensingColor
import com.example.ui.theme.BlockSoundColor
import com.example.ui.theme.BlockVariablesColor

fun blockCategoryColor(category: BlockCategory): Color = when (category) {
    BlockCategory.EVENTS -> BlockEventsColor
    BlockCategory.MOTION -> BlockMotionColor
    BlockCategory.LOOKS -> BlockLooksColor
    BlockCategory.SOUND -> BlockSoundColor
    BlockCategory.CONTROL -> BlockControlColor
    BlockCategory.SENSING -> BlockSensingColor
    BlockCategory.VARIABLES -> BlockVariablesColor
}

fun blockTypeIcon(type: BlockType): ImageVector = when (type.category) {
    BlockCategory.EVENTS -> Icons.Filled.Flag
    BlockCategory.MOTION -> Icons.AutoMirrored.Filled.DirectionsRun
    BlockCategory.LOOKS -> Icons.Filled.AutoAwesome
    BlockCategory.SOUND -> Icons.Filled.MusicNote
    BlockCategory.CONTROL -> when (type) {
        BlockType.REPEAT -> Icons.Filled.Repeat
        BlockType.BROADCAST -> Icons.Filled.Campaign
        else -> Icons.Filled.AltRoute
    }
    BlockCategory.SENSING -> Icons.Filled.Sensors
    BlockCategory.VARIABLES -> Icons.Filled.DataObject
}

@Composable
fun PaletteBlockButton(
    type: BlockType,
    language: AppLanguage,
    onAdd: () -> Unit,
    modifier: Modifier = Modifier
) {
    val bg = blockCategoryColor(type.category)
    Surface(
        onClick = onAdd,
        shape = RoundedCornerShape(14.dp),
        color = bg,
        shadowElevation = 2.dp,
        modifier = modifier
            .fillMaxWidth()
            .testTag("palette_block_${type.name}")
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(blockTypeIcon(type), contentDescription = null, tint = Color.White, modifier = Modifier.size(20.dp))
            Spacer(Modifier.width(10.dp))
            Text(
                text = BlockLocalization.paletteLabel(type, language),
                style = MaterialTheme.typography.labelLarge,
                color = Color.White,
                modifier = Modifier.weight(1f)
            )
            Icon(Icons.Filled.AddCircleOutline, contentDescription = null, tint = Color.White.copy(alpha = 0.9f), modifier = Modifier.size(18.dp))
        }
    }
}

sealed interface ContainerTarget {
    data object Root : ContainerTarget
    data class ChildrenOf(val blockId: String, val isElse: Boolean = false) : ContainerTarget
}

@Composable
fun WorkspaceBlockList(
    blocks: List<BlockInstance>,
    language: AppLanguage,
    activeBlockId: String?,
    activeTarget: ContainerTarget,
    onSelectTarget: (ContainerTarget) -> Unit,
    onEditBlock: (BlockInstance) -> Unit,
    onMoveUp: (String) -> Unit,
    onMoveDown: (String) -> Unit,
    onDelete: (String) -> Unit,
    parentTarget: ContainerTarget = ContainerTarget.Root,
    depth: Int = 0
) {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        blocks.forEachIndexed { index, block ->
            val isExecuting = block.id == activeBlockId
            val baseColor = blockCategoryColor(block.type.category)
            val containerColor by animateColorAsState(
                targetValue = if (isExecuting) AcademyYellow else baseColor,
                label = "blkHighlight"
            )
            val textColor = if (isExecuting) Color(0xFF17203A) else Color.White

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = (depth * 14).dp)
            ) {
                Surface(
                    shape = if (block.type.isHat) {
                        RoundedCornerShape(topStart = 22.dp, topEnd = 22.dp, bottomStart = 10.dp, bottomEnd = 10.dp)
                    } else {
                        RoundedCornerShape(12.dp)
                    },
                    color = containerColor,
                    border = if (isExecuting) BorderStroke(3.dp, Color(0xFF17203A)) else null,
                    shadowElevation = if (isExecuting) 6.dp else 2.dp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("workspace_block_${block.id}")
                ) {
                    Row(
                        modifier = Modifier
                            .clickable { onEditBlock(block) }
                            .padding(horizontal = 10.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(blockTypeIcon(block.type), contentDescription = null, tint = textColor, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(8.dp))
                        Text(
                            text = BlockLocalization.formatBlock(block, language),
                            style = MaterialTheme.typography.labelLarge,
                            color = textColor,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.weight(1f)
                        )
                        IconButton(onClick = { onEditBlock(block) }) {
                            Icon(Icons.Filled.Edit, contentDescription = "Edit", tint = textColor, modifier = Modifier.size(18.dp))
                        }
                        if (index > 0) {
                            IconButton(onClick = { onMoveUp(block.id) }) {
                                Icon(Icons.Filled.ArrowUpward, contentDescription = "Up", tint = textColor, modifier = Modifier.size(18.dp))
                            }
                        }
                        if (index < blocks.lastIndex) {
                            IconButton(onClick = { onMoveDown(block.id) }) {
                                Icon(Icons.Filled.ArrowDownward, contentDescription = "Down", tint = textColor, modifier = Modifier.size(18.dp))
                            }
                        }
                        IconButton(onClick = { onDelete(block.id) }) {
                            Icon(Icons.Filled.DeleteOutline, contentDescription = "Delete", tint = textColor, modifier = Modifier.size(18.dp))
                        }
                    }
                }

                // Nested C-Block body
                if (block.type.isContainer) {
                    val thenTarget = ContainerTarget.ChildrenOf(block.id, isElse = false)
                    val isTargetingThen = activeTarget == thenTarget
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 12.dp, top = 4.dp)
                            .background(baseColor.copy(alpha = 0.14f), RoundedCornerShape(12.dp))
                            .padding(8.dp)
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            WorkspaceBlockList(
                                blocks = block.children,
                                language = language,
                                activeBlockId = activeBlockId,
                                activeTarget = activeTarget,
                                onSelectTarget = onSelectTarget,
                                onEditBlock = onEditBlock,
                                onMoveUp = onMoveUp,
                                onMoveDown = onMoveDown,
                                onDelete = onDelete,
                                parentTarget = thenTarget,
                                depth = 0
                            )
                            Surface(
                                onClick = { onSelectTarget(if (isTargetingThen) ContainerTarget.Root else thenTarget) },
                                shape = RoundedCornerShape(10.dp),
                                color = if (isTargetingThen) baseColor else Color.White.copy(alpha = 0.85f),
                                border = BorderStroke(1.dp, baseColor)
                            ) {
                                Text(
                                    text = if (isTargetingThen) {
                                        lt("جاري الإضافة هنا ✓ (انقر للإلغاء)", "Ajout ici ✓ (toucher pour sortir)", "Adding inside here ✓").get(language)
                                    } else {
                                        lt("+ أضف لبنات بالداخل", "+ Ajouter dedans", "+ Add blocks inside").get(language)
                                    },
                                    style = MaterialTheme.typography.labelMedium,
                                    color = if (isTargetingThen) Color.White else baseColor,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                                )
                            }
                        }
                    }

                    if (block.type == BlockType.IF_ELSE) {
                        val elseTarget = ContainerTarget.ChildrenOf(block.id, isElse = true)
                        val isTargetingElse = activeTarget == elseTarget
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = lt("وإلا (Else):", "Sinon :", "Else:").get(language),
                            style = MaterialTheme.typography.labelMedium,
                            color = baseColor,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(start = 12.dp)
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(start = 12.dp, top = 4.dp)
                                .background(baseColor.copy(alpha = 0.10f), RoundedCornerShape(12.dp))
                                .padding(8.dp)
                        ) {
                            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                WorkspaceBlockList(
                                    blocks = block.elseChildren,
                                    language = language,
                                    activeBlockId = activeBlockId,
                                    activeTarget = activeTarget,
                                    onSelectTarget = onSelectTarget,
                                    onEditBlock = onEditBlock,
                                    onMoveUp = onMoveUp,
                                    onMoveDown = onMoveDown,
                                    onDelete = onDelete,
                                    parentTarget = elseTarget,
                                    depth = 0
                                )
                                Surface(
                                    onClick = { onSelectTarget(if (isTargetingElse) ContainerTarget.Root else elseTarget) },
                                    shape = RoundedCornerShape(10.dp),
                                    color = if (isTargetingElse) baseColor else Color.White.copy(alpha = 0.85f),
                                    border = BorderStroke(1.dp, baseColor)
                                ) {
                                    Text(
                                        text = if (isTargetingElse) {
                                            lt("جاري الإضافة في «وإلا» ✓", "Ajout dans Sinon ✓", "Adding in Else ✓").get(language)
                                        } else {
                                            lt("+ أضف في «وإلا»", "+ Ajouter dans Sinon", "+ Add in Else").get(language)
                                        },
                                        style = MaterialTheme.typography.labelMedium,
                                        color = if (isTargetingElse) Color.White else baseColor,
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun BlockEditDialog(
    block: BlockInstance,
    language: AppLanguage,
    onDismiss: () -> Unit,
    onSave: (BlockInstance) -> Unit
) {
    var num1 by remember(block) { mutableIntStateOf(block.numParam) }
    var num2 by remember(block) { mutableIntStateOf(block.numParam2) }
    var text by remember(block) { mutableStateOf(block.textParam) }
    var condType by remember(block) { mutableStateOf(block.condition.type) }
    var condVar by remember(block) { mutableStateOf(block.condition.varName) }
    var condThreshold by remember(block) { mutableIntStateOf(block.condition.threshold) }
    var condMenuOpen by remember { mutableStateOf(false) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(BlockLocalization.paletteLabel(block.type, language)) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                when (block.type) {
                    BlockType.MOVE_STEPS,
                    BlockType.TURN_RIGHT,
                    BlockType.TURN_LEFT,
                    BlockType.POINT_DIRECTION,
                    BlockType.CHANGE_X,
                    BlockType.CHANGE_Y,
                    BlockType.SET_SIZE,
                    BlockType.PLAY_BEEP,
                    BlockType.WAIT,
                    BlockType.REPEAT -> {
                        NumberStepperRow(
                            label = lt("القيمة:", "Valeur :", "Value:").get(language),
                            value = num1,
                            step = when (block.type) {
                                BlockType.MOVE_STEPS, BlockType.CHANGE_X, BlockType.CHANGE_Y -> 10
                                BlockType.TURN_RIGHT, BlockType.TURN_LEFT, BlockType.POINT_DIRECTION -> 45
                                BlockType.SET_SIZE -> 20
                                else -> 1
                            },
                            onChange = { num1 = it }
                        )
                    }

                    BlockType.GO_TO_XY -> {
                        NumberStepperRow("X:", num1, 10) { num1 = it.coerceIn(-90, 90) }
                        NumberStepperRow("Y:", num2, 10) { num2 = it.coerceIn(-90, 90) }
                    }

                    BlockType.SAY -> {
                        OutlinedTextField(
                            value = text,
                            onValueChange = { text = it },
                            label = { Text(lt("النص", "Texte", "Message").get(language)) },
                            singleLine = true
                        )
                        NumberStepperRow(lt("الثواني:", "Secondes :", "Seconds:").get(language), num1.coerceIn(1, 5), 1) {
                            num1 = it.coerceIn(1, 5)
                        }
                    }

                    BlockType.SET_LAMP -> {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Button(onClick = { num1 = 1 }) { Text(lt("تشغيل (ON)", "Allumer (ON)", "ON").get(language)) }
                            OutlinedButton(onClick = { num1 = 0 }) { Text(lt("إطفاء (OFF)", "Éteindre (OFF)", "OFF").get(language)) }
                        }
                    }

                    BlockType.SET_TRAFFIC_LIGHT -> {
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            listOf("RED", "YELLOW", "GREEN").forEach { col ->
                                OutlinedButton(onClick = { text = col }) { Text(col) }
                            }
                        }
                    }

                    BlockType.ON_KEY_PRESS -> {
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            listOf("UP", "DOWN", "LEFT", "RIGHT").forEach { key ->
                                OutlinedButton(onClick = { text = key }) { Text(key) }
                            }
                        }
                    }

                    BlockType.BROADCAST, BlockType.ON_RECEIVE_MESSAGE -> {
                        OutlinedTextField(
                            value = text,
                            onValueChange = { text = it },
                            label = { Text(lt("اسم الرسالة", "Nom du message", "Message name").get(language)) },
                            singleLine = true
                        )
                    }

                    BlockType.SET_VAR, BlockType.CHANGE_VAR -> {
                        OutlinedTextField(
                            value = text,
                            onValueChange = { text = it },
                            label = { Text(lt("اسم المتغير", "Nom de variable", "Variable name").get(language)) },
                            singleLine = true
                        )
                        NumberStepperRow(lt("الرقم:", "Nombre :", "Amount:").get(language), num1, 1) { num1 = it }
                    }

                    BlockType.IF_THEN, BlockType.IF_ELSE -> {
                        Box {
                            OutlinedButton(onClick = { condMenuOpen = true }) {
                                Text(BlockLocalization.formatCondition(BlockCondition(condType, condVar, condThreshold), language))
                            }
                            DropdownMenu(expanded = condMenuOpen, onDismissRequest = { condMenuOpen = false }) {
                                ConditionType.entries.forEach { ct ->
                                    DropdownMenuItem(
                                        text = { Text(BlockLocalization.formatCondition(BlockCondition(ct, condVar, condThreshold), language)) },
                                        onClick = {
                                            condType = ct
                                            condMenuOpen = false
                                        }
                                    )
                                }
                            }
                        }
                        if (condType == ConditionType.VAR_EQUALS || condType == ConditionType.VAR_GREATER_THAN || condType == ConditionType.TIMER_GREATER_THAN) {
                            if (condType != ConditionType.TIMER_GREATER_THAN) {
                                OutlinedTextField(
                                    value = condVar,
                                    onValueChange = { condVar = it },
                                    label = { Text(lt("المتغير", "Variable", "Variable").get(language)) },
                                    singleLine = true
                                )
                            }
                            NumberStepperRow(lt("الحد:", "Seuil :", "Threshold:").get(language), condThreshold, 1) {
                                condThreshold = it
                            }
                        }
                    }

                    else -> {
                        Text(lt("لا توجد معاملات إضافية لهذه اللبنة.", "Aucun paramètre modifiable.", "No editable parameters for this block.").get(language))
                    }
                }
            }
        },
        confirmButton = {
            Button(onClick = {
                onSave(
                    block.copy(
                        numParam = num1,
                        numParam2 = num2,
                        textParam = text,
                        condition = block.condition.copy(
                            type = condType,
                            varName = condVar,
                            threshold = condThreshold
                        )
                    )
                )
            }) {
                Text(lt("حفظ", "Valider", "Apply").get(language))
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(lt("إلغاء", "Annuler", "Cancel").get(language))
            }
        }
    )
}

@Composable
private fun NumberStepperRow(
    label: String,
    value: Int,
    step: Int,
    onChange: (Int) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, style = MaterialTheme.typography.titleMedium)
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedButton(onClick = { onChange(value - step) }) { Text("-$step") }
            Text(value.toString(), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            OutlinedButton(onClick = { onChange(value + step) }) { Text("+$step") }
        }
    }
}
