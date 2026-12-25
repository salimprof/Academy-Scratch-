package com.example.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.domain.engine.SpriteKind
import com.example.domain.engine.SpriteState
import com.example.domain.engine.StageState
import com.example.domain.engine.TrafficColor
import com.example.i18n.AppLanguage
import com.example.i18n.lt
import com.example.ui.theme.AcademyBlue
import com.example.ui.theme.AcademyOutline
import com.example.ui.theme.AcademyPurple
import com.example.ui.theme.AcademyTurquoise
import com.example.ui.theme.AcademyYellow
import com.example.ui.theme.SuccessGreen
import kotlin.math.cos
import kotlin.math.hypot
import kotlin.math.sin

@Composable
fun InteractiveStageCard(
    stage: StageState,
    showGrid: Boolean,
    showDPad: Boolean,
    language: AppLanguage,
    onSpriteTapped: (String) -> Unit,
    onDirectionKey: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val primary = stage.primarySprite()
    val animatedX by animateFloatAsState(targetValue = primary.x, animationSpec = spring(stiffness = 380f), label = "sx")
    val animatedY by animateFloatAsState(targetValue = primary.y, animationSpec = spring(stiffness = 380f), label = "sy")

    Column(modifier = modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        // Variable / Timer / Sound HUD strip
        Surface(
            shape = RoundedCornerShape(14.dp),
            color = Color(0xFFEEF3FF),
            border = BorderStroke(1.dp, AcademyOutline)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "X: ${primary.x.toInt()}  Y: ${primary.y.toInt()}  ∠${primary.direction.toInt()}°",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color(0xFF283A6E)
                    )
                    stage.variables.forEach { (k, v) ->
                        Surface(shape = RoundedCornerShape(8.dp), color = Color(0xFFFF8C1A)) {
                            Text(
                                text = "$k: $v",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.White,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                            )
                        }
                    }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    if (stage.soundsPlayed.isNotEmpty()) {
                        Icon(
                            Icons.Filled.MusicNote,
                            contentDescription = "Sound played",
                            tint = Color(0xFFCF63CF),
                            modifier = Modifier.size(16.dp)
                        )
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Filled.Timer, contentDescription = null, tint = AcademyBlue, modifier = Modifier.size(14.dp))
                        Spacer(Modifier.width(3.dp))
                        Text("${stage.timerSeconds}s", style = MaterialTheme.typography.labelSmall, color = AcademyBlue)
                    }
                }
            }
        }

        // Main Interactive Canvas Stage
        Surface(
            shape = RoundedCornerShape(22.dp),
            border = BorderStroke(2.dp, AcademyOutline),
            shadowElevation = 2.dp,
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1.22f)
                .testTag("stage_canvas")
        ) {
            Box(modifier = Modifier.fillMaxSize()) {
                Canvas(
                    modifier = Modifier
                        .fillMaxSize()
                        .pointerInput(stage.sprites) {
                            detectTapGestures { offset ->
                                val w = size.width.toFloat()
                                val h = size.height.toFloat()
                                val stageX = ((offset.x / w) * 200f) - 100f
                                val stageY = 100f - ((offset.y / h) * 200f)
                                val hit = stage.sprites.firstOrNull { sp ->
                                    hypot((sp.x - stageX).toDouble(), (sp.y - stageY).toDouble()) <= 26.0
                                }
                                onSpriteTapped(hit?.id ?: primary.id)
                            }
                        }
                ) {
                    drawStageBackdrop(stage)
                    if (showGrid) {
                        drawCoordinateGrid()
                    }
                    drawWalls(stage)
                    drawGoalPortal(stage)
                    drawStars(stage)
                    if (stage.showTrafficLight) {
                        drawTrafficLightWidget(stage.trafficLight)
                    }
                    if (stage.showLamp) {
                        drawScienceLampWidget(stage.lampOn)
                    }
                    stage.sprites.forEachIndexed { idx, sprite ->
                        val drawX = if (idx == 0) animatedX else sprite.x
                        val drawY = if (idx == 0) animatedY else sprite.y
                        drawSpriteTrail(sprite)
                        drawCustomSprite(sprite, drawX, drawY)
                    }
                }

                // Speech bubbles overlaid cleanly
                stage.sprites.forEachIndexed { idx, sp ->
                    val speech = sp.speechText
                    if (!speech.isNullOrBlank()) {
                        val align = if (idx == 0) Alignment.TopStart else Alignment.TopEnd
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = Color.White.copy(alpha = 0.96f),
                            border = BorderStroke(1.5.dp, AcademyPurple),
                            shadowElevation = 4.dp,
                            modifier = Modifier
                                .align(align)
                                .padding(10.dp)
                                .testTag("speech_bubble_${sp.id}")
                        ) {
                            Text(
                                text = "${sp.name}: $speech",
                                style = MaterialTheme.typography.labelMedium,
                                color = Color(0xFF1F2440),
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                            )
                        }
                    }
                }

                // Wall hit warning pill
                if (stage.hitWallCount > 0) {
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = Color(0xFFFEE2E2),
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(8.dp)
                    ) {
                        Text(
                            text = lt("اصطدام بجدار ×${stage.hitWallCount}", "Mur touché ×${stage.hitWallCount}", "Wall bumps ×${stage.hitWallCount}").get(language),
                            style = MaterialTheme.typography.labelSmall,
                            color = Color(0xFFB91C1C),
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                }
            }
        }

        // Optional on-stage D-pad for Event Key scripts
        if (showDPad) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                FilledTonalIconButton(onClick = { onDirectionKey("LEFT") }, modifier = Modifier.testTag("dpad_left")) {
                    Icon(Icons.AutoMirrored.Filled.KeyboardArrowLeft, contentDescription = "Left")
                }
                FilledTonalIconButton(onClick = { onDirectionKey("UP") }, modifier = Modifier.testTag("dpad_up")) {
                    Icon(Icons.Filled.KeyboardArrowUp, contentDescription = "Up")
                }
                FilledTonalIconButton(onClick = { onDirectionKey("DOWN") }, modifier = Modifier.testTag("dpad_down")) {
                    Icon(Icons.Filled.KeyboardArrowDown, contentDescription = "Down")
                }
                FilledTonalIconButton(onClick = { onDirectionKey("RIGHT") }, modifier = Modifier.testTag("dpad_right")) {
                    Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = "Right")
                }
            }
        }
    }
}

private fun DrawScope.toPx(stageX: Float, stageY: Float): Offset {
    val px = ((stageX + 100f) / 200f) * size.width
    val py = ((100f - stageY) / 200f) * size.height
    return Offset(px, py)
}

private fun DrawScope.drawStageBackdrop(stage: StageState) {
    val top = when {
        stage.showLamp && !stage.lampOn -> Color(0xFF1E2642)
        stage.showLamp && stage.lampOn -> Color(0xFFFFFBE6)
        else -> Color(0xFFF3F7FF)
    }
    val bottom = when {
        stage.showLamp && !stage.lampOn -> Color(0xFF283459)
        stage.showLamp && stage.lampOn -> Color(0xFFEAF6FF)
        else -> Color(0xFFE5EEFF)
    }
    drawRect(brush = Brush.verticalGradient(listOf(top, bottom)))
}

private fun DrawScope.drawCoordinateGrid() {
    val gridColor = Color(0xFF93A8D8).copy(alpha = 0.25f)
    for (v in -80..80 step 20) {
        val xPos = toPx(v.toFloat(), 0f).x
        val yPos = toPx(0f, v.toFloat()).y
        drawLine(gridColor, Offset(xPos, 0f), Offset(xPos, size.height), strokeWidth = if (v == 0) 2.2f else 1f)
        drawLine(gridColor, Offset(0f, yPos), Offset(size.width, yPos), strokeWidth = if (v == 0) 2.2f else 1f)
    }
}

private fun DrawScope.drawWalls(stage: StageState) {
    stage.walls.forEach { wall ->
        val topLeft = toPx(wall.x - wall.width / 2f, wall.y + wall.height / 2f)
        val bottomRight = toPx(wall.x + wall.width / 2f, wall.y - wall.height / 2f)
        val w = (bottomRight.x - topLeft.x).coerceAtLeast(8f)
        val h = (bottomRight.y - topLeft.y).coerceAtLeast(8f)
        drawRoundRect(
            color = Color(0xFF5A6B9C),
            topLeft = topLeft,
            size = Size(w, h),
            cornerRadius = CornerRadius(14f, 14f)
        )
        drawRoundRect(
            color = Color(0xFF8193C9),
            topLeft = topLeft,
            size = Size(w, h * 0.35f),
            cornerRadius = CornerRadius(14f, 14f)
        )
    }
}

private fun DrawScope.drawGoalPortal(stage: StageState) {
    val goal = stage.goalZone ?: return
    val center = toPx(goal.x, goal.y)
    val radius = (goal.width / 200f) * size.width * 0.55f
    drawCircle(
        brush = Brush.radialGradient(listOf(AcademyTurquoise.copy(alpha = 0.45f), Color.Transparent), center = center, radius = radius * 1.45f),
        radius = radius * 1.45f,
        center = center
    )
    drawCircle(color = AcademyTurquoise, radius = radius, center = center, style = Stroke(width = 6f))
    drawCircle(color = SuccessGreen.copy(alpha = 0.3f), radius = radius * 0.65f, center = center)
}

private fun DrawScope.drawStars(stage: StageState) {
    stage.stars.filter { !it.collected }.forEach { star ->
        val c = toPx(star.x, star.y)
        val outer = size.minDimension * 0.048f
        val inner = outer * 0.46f
        val path = Path()
        for (i in 0 until 10) {
            val angle = Math.toRadians((i * 36.0) - 90.0)
            val r = if (i % 2 == 0) outer else inner
            val px = c.x + (r * cos(angle)).toFloat()
            val py = c.y + (r * sin(angle)).toFloat()
            if (i == 0) path.moveTo(px, py) else path.lineTo(px, py)
        }
        path.close()
        drawPath(path, color = AcademyYellow)
        drawPath(path, color = Color(0xFFE08B00), style = Stroke(width = 2.5f))
    }
}

private fun DrawScope.drawTrafficLightWidget(color: TrafficColor) {
    val boxCenter = toPx(58f, 35f)
    val boxW = size.minDimension * 0.16f
    val boxH = size.minDimension * 0.38f
    val topLeft = Offset(boxCenter.x - boxW / 2f, boxCenter.y - boxH / 2f)
    drawRoundRect(Color(0xFF282E42), topLeft, Size(boxW, boxH), CornerRadius(18f, 18f))
    val r = boxW * 0.27f
    val colors = listOf(
        Triple(TrafficColor.RED, Color(0xFFEF4444), -0.28f),
        Triple(TrafficColor.YELLOW, Color(0xFFFACC15), 0f),
        Triple(TrafficColor.GREEN, Color(0xFF22C55E), 0.28f)
    )
    colors.forEach { (tc, litColor, yOff) ->
        val active = tc == color
        val c = Offset(boxCenter.x, boxCenter.y + boxH * yOff)
        drawCircle(if (active) litColor else Color(0xFF475569), radius = r, center = c)
        if (active) {
            drawCircle(litColor.copy(alpha = 0.35f), radius = r * 1.5f, center = c)
        }
    }
}

private fun DrawScope.drawScienceLampWidget(lampOn: Boolean) {
    val c = toPx(45f, 35f)
    val r = size.minDimension * 0.11f
    if (lampOn) {
        drawCircle(
            brush = Brush.radialGradient(listOf(Color(0xFFFFEA70).copy(alpha = 0.85f), Color.Transparent), center = c, radius = r * 2.8f),
            radius = r * 2.8f,
            center = c
        )
    }
    drawCircle(
        color = if (lampOn) Color(0xFFFFD54F) else Color(0xFF94A3B8),
        radius = r,
        center = c
    )
    drawCircle(
        color = if (lampOn) Color(0xFFF59E0B) else Color(0xFF64748B),
        radius = r,
        center = c,
        style = Stroke(width = 4f)
    )
    drawRoundRect(
        color = Color(0xFF475569),
        topLeft = Offset(c.x - r * 0.45f, c.y + r * 0.85f),
        size = Size(r * 0.9f, r * 0.55f),
        cornerRadius = CornerRadius(6f, 6f)
    )
}

private fun DrawScope.drawSpriteTrail(sprite: SpriteState) {
    if (sprite.trail.size < 2) return
    val trailColor = when (sprite.kind) {
        SpriteKind.SAM_BOT -> AcademyBlue.copy(alpha = 0.45f)
        SpriteKind.ASTRO_CAT -> AcademyPurple.copy(alpha = 0.45f)
        SpriteKind.NOVA_BOT -> AcademyTurquoise.copy(alpha = 0.45f)
    }
    for (i in 1 until sprite.trail.size) {
        val p1 = toPx(sprite.trail[i - 1].first, sprite.trail[i - 1].second)
        val p2 = toPx(sprite.trail[i].first, sprite.trail[i].second)
        drawLine(trailColor, p1, p2, strokeWidth = 4f)
    }
}

private fun DrawScope.drawCustomSprite(sprite: SpriteState, stageX: Float, stageY: Float) {
    val c = toPx(stageX, stageY)
    val scale = (sprite.sizePercent / 100f).coerceIn(0.4f, 2f)
    val baseRadius = size.minDimension * 0.075f * scale

    val primaryColor = when (sprite.kind) {
        SpriteKind.SAM_BOT -> when (sprite.costumeIndex % 3) {
            0 -> AcademyBlue
            1 -> AcademyTurquoise
            else -> AcademyPurple
        }
        SpriteKind.ASTRO_CAT -> when (sprite.costumeIndex % 3) {
            0 -> AcademyPurple
            1 -> Color(0xFFEC4899)
            else -> AcademyYellow
        }
        SpriteKind.NOVA_BOT -> when (sprite.costumeIndex % 3) {
            0 -> AcademyTurquoise
            1 -> AcademyBlue
            else -> SuccessGreen
        }
    }

    // Rotate sprite heading (Scratch 0=Up, 90=Right -> canvas 0=Up so rotation = direction)
    rotate(degrees = sprite.direction, pivot = c) {
        // Drop shadow
        drawCircle(Color.Black.copy(alpha = 0.10f), radius = baseRadius * 1.05f, center = Offset(c.x, c.y + 4f))

        // Antenna / Ears
        if (sprite.kind == SpriteKind.ASTRO_CAT) {
            val leftEar = Path().apply {
                moveTo(c.x - baseRadius * 0.7f, c.y - baseRadius * 0.4f)
                lineTo(c.x - baseRadius * 0.45f, c.y - baseRadius * 1.15f)
                lineTo(c.x - baseRadius * 0.1f, c.y - baseRadius * 0.7f)
                close()
            }
            val rightEar = Path().apply {
                moveTo(c.x + baseRadius * 0.7f, c.y - baseRadius * 0.4f)
                lineTo(c.x + baseRadius * 0.45f, c.y - baseRadius * 1.15f)
                lineTo(c.x + baseRadius * 0.1f, c.y - baseRadius * 0.7f)
                close()
            }
            drawPath(leftEar, primaryColor)
            drawPath(rightEar, primaryColor)
        } else {
            drawLine(
                primaryColor,
                Offset(c.x, c.y - baseRadius * 0.85f),
                Offset(c.x, c.y - baseRadius * 1.25f),
                strokeWidth = 4f
            )
            drawCircle(AcademyYellow, radius = baseRadius * 0.18f, center = Offset(c.x, c.y - baseRadius * 1.3f))
        }

        // Rounded Robot Head/Body
        drawRoundRect(
            color = primaryColor,
            topLeft = Offset(c.x - baseRadius, c.y - baseRadius * 0.85f),
            size = Size(baseRadius * 2f, baseRadius * 1.7f),
            cornerRadius = CornerRadius(baseRadius * 0.65f, baseRadius * 0.65f)
        )
        // Visor
        drawRoundRect(
            color = Color(0xFF17203A),
            topLeft = Offset(c.x - baseRadius * 0.72f, c.y - baseRadius * 0.48f),
            size = Size(baseRadius * 1.44f, baseRadius * 0.9f),
            cornerRadius = CornerRadius(baseRadius * 0.35f, baseRadius * 0.35f)
        )
        // Expressive glowing eyes
        drawCircle(AcademyYellow, radius = baseRadius * 0.18f, center = Offset(c.x - baseRadius * 0.32f, c.y - baseRadius * 0.08f))
        drawCircle(AcademyYellow, radius = baseRadius * 0.18f, center = Offset(c.x + baseRadius * 0.32f, c.y - baseRadius * 0.08f))
        // Forward direction chevron on top of visor
        val arrow = Path().apply {
            moveTo(c.x, c.y - baseRadius * 1.05f)
            lineTo(c.x - baseRadius * 0.22f, c.y - baseRadius * 0.78f)
            lineTo(c.x + baseRadius * 0.22f, c.y - baseRadius * 0.78f)
            close()
        }
        drawPath(arrow, Color.White)
    }
}
