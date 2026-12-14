package com.example.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.TextMeasurer
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.VisualizerType
import com.example.ui.theme.AmberGold
import com.example.ui.theme.ChemistryEmerald
import com.example.ui.theme.CyberBorder
import com.example.ui.theme.CyberPanel
import com.example.ui.theme.DeepSpaceNavy
import com.example.ui.theme.ElectricCyan
import com.example.ui.theme.EmeraldGlow
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.MathViolet
import com.example.ui.theme.NeonViolet
import com.example.ui.theme.PlasmaBlue
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.pow
import kotlin.math.sin
import kotlin.math.sqrt

@Composable
fun TopicVisualizerCard(
    visualizerType: VisualizerType,
    formulaLabel: String,
    accentColor: Color,
    modifier: Modifier = Modifier
) {
    var playing by remember(visualizerType) { mutableStateOf(true) }
    var paramSlider by remember(visualizerType) { mutableFloatStateOf(0.55f) }

    val transition = rememberInfiniteTransition(label = "visualizer_loop")
    val rawPhase by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 4200, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "phase"
    )
    var frozenPhase by remember { mutableFloatStateOf(0.35f) }
    val activePhase = if (playing) {
        frozenPhase = rawPhase
        rawPhase
    } else {
        frozenPhase
    }

    val textMeasurer = rememberTextMeasurer()

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFF071430), CyberPanel)
                )
            )
            .border(1.dp, accentColor.copy(alpha = 0.45f), RoundedCornerShape(18.dp))
            .padding(14.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "LIVE LAB • ${visualizerType.title.uppercase()}",
                    style = MaterialTheme.typography.labelMedium,
                    color = accentColor
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = formulaLabel,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontFamily = JetBrainsMonoFontFamily,
                        fontWeight = FontWeight.Medium
                    ),
                    color = TextPrimary
                )
            }
            FilledTonalIconButton(
                onClick = { playing = !playing },
                modifier = Modifier.size(48.dp),
                colors = IconButtonDefaults.filledTonalIconButtonColors(
                    containerColor = accentColor.copy(alpha = 0.18f),
                    contentColor = accentColor
                )
            ) {
                Icon(
                    imageVector = if (playing) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                    contentDescription = if (playing) "Pause simulation" else "Play simulation"
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(210.dp)
                .clip(RoundedCornerShape(14.dp))
                .background(DeepSpaceNavy)
                .border(1.dp, CyberBorder, RoundedCornerShape(14.dp))
        ) {
            Canvas(modifier = Modifier.matchParentSize()) {
                drawFuturisticGrid()
                when (visualizerType) {
                    VisualizerType.PROJECTILE_KINEMATICS ->
                        drawProjectileLab(activePhase, paramSlider, textMeasurer)
                    VisualizerType.SHM_OSCILLATION_WAVE ->
                        drawShmWaveLab(activePhase, paramSlider, textMeasurer)
                    VisualizerType.THERMO_KINETIC ->
                        drawThermoKineticLab(activePhase, paramSlider, textMeasurer)
                    VisualizerType.ELECTROMAGNETIC_ORBIT ->
                        drawElectromagneticOrbitLab(activePhase, paramSlider, textMeasurer)
                    VisualizerType.OPTICS_INTERFERENCE ->
                        drawOpticsInterferenceLab(activePhase, paramSlider, textMeasurer)
                    VisualizerType.CHEM_MOLECULAR_REACTION ->
                        drawChemReactionLab(activePhase, paramSlider, textMeasurer)
                    VisualizerType.CALCULUS_DERIVATIVE_INTEGRAL ->
                        drawCalculusLab(activePhase, paramSlider, textMeasurer)
                    VisualizerType.CONIC_VECTOR_GEOMETRY ->
                        drawConicVectorLab(activePhase, paramSlider, textMeasurer)
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        val sliderLabel = when (visualizerType) {
            VisualizerType.PROJECTILE_KINEMATICS -> "Launch Angle θ: ${(25 + paramSlider * 55).toInt()}°"
            VisualizerType.SHM_OSCILLATION_WAVE -> "Amplitude A: ${(40 + paramSlider * 60).toInt()}%"
            VisualizerType.THERMO_KINETIC -> "Temperature T: ${(250 + paramSlider * 550).toInt()} K"
            VisualizerType.ELECTROMAGNETIC_ORBIT -> "Orbit / Field B: ${(1 + paramSlider * 4).toInt()}x"
            VisualizerType.OPTICS_INTERFERENCE -> "Slit Gap d: ${"%.1f".format(1.0f + paramSlider * 2.5f)} mm"
            VisualizerType.CHEM_MOLECULAR_REACTION -> "Catalyst Ea Drop: ${(paramSlider * 50).toInt()}%"
            VisualizerType.CALCULUS_DERIVATIVE_INTEGRAL -> "Point x: ${"%.2f".format(0.15f + paramSlider * 0.7f)}π"
            VisualizerType.CONIC_VECTOR_GEOMETRY -> "Vector Angle / e: ${(20 + paramSlider * 100).toInt()}°"
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = sliderLabel,
                style = MaterialTheme.typography.labelMedium,
                color = TextSecondary,
                modifier = Modifier.weight(0.48f)
            )
            Slider(
                value = paramSlider,
                onValueChange = { paramSlider = it },
                modifier = Modifier.weight(0.52f),
                colors = SliderDefaults.colors(
                    thumbColor = accentColor,
                    activeTrackColor = accentColor,
                    inactiveTrackColor = CyberBorder
                )
            )
        }
        Text(
            text = visualizerType.hint,
            style = MaterialTheme.typography.bodyMedium,
            color = TextSecondary
        )
    }
}

private fun DrawScope.drawFuturisticGrid() {
    val step = 28.dp.toPx()
    var x = step
    while (x < size.width) {
        drawLine(Color(0xFF0F2147), Offset(x, 0f), Offset(x, size.height), 1f)
        x += step
    }
    var y = step
    while (y < size.height) {
        drawLine(Color(0xFF0F2147), Offset(0f, y), Offset(size.width, y), 1f)
        y += step
    }
}

private fun DrawScope.drawLabel(
    measurer: TextMeasurer,
    text: String,
    pos: Offset,
    color: Color = TextPrimary,
    sizeSp: Float = 10.5f
) {
    val layout = measurer.measure(
        text = text,
        style = TextStyle(
            fontFamily = JetBrainsMonoFontFamily,
            fontWeight = FontWeight.SemiBold,
            fontSize = sizeSp.sp,
            color = color
        )
    )
    val safeX = pos.x.coerceIn(4f, (size.width - layout.size.width - 4f).coerceAtLeast(4f))
    val safeY = pos.y.coerceIn(4f, (size.height - layout.size.height - 4f).coerceAtLeast(4f))
    drawRoundRect(
        color = Color(0xCC04091A),
        topLeft = Offset(safeX - 4f, safeY - 2f),
        size = Size(layout.size.width + 8f, layout.size.height + 4f),
        cornerRadius = androidx.compose.ui.geometry.CornerRadius(6f, 6f)
    )
    drawText(layout, topLeft = Offset(safeX, safeY))
}

private fun DrawScope.drawArrow(
    start: Offset,
    end: Offset,
    color: Color,
    strokeWidth: Float = 3.2f
) {
    drawLine(color, start, end, strokeWidth, cap = StrokeCap.Round)
    val dx = end.x - start.x
    val dy = end.y - start.y
    val len = sqrt(dx * dx + dy * dy)
    if (len > 8f) {
        val ux = dx / len
        val uy = dy / len
        val head = 9f
        val left = Offset(end.x - ux * head - uy * (head * 0.55f), end.y - uy * head + ux * (head * 0.55f))
        val right = Offset(end.x - ux * head + uy * (head * 0.55f), end.y - uy * head - ux * (head * 0.55f))
        drawLine(color, end, left, strokeWidth)
        drawLine(color, end, right, strokeWidth)
    }
}

private fun DrawScope.drawProjectileLab(phase: Float, param: Float, measurer: TextMeasurer) {
    val groundY = size.height - 28.dp.toPx()
    val startX = 28.dp.toPx()
    val maxRangePx = size.width - 56.dp.toPx()
    val angleRad = ((25f + param * 55f) * PI / 180.0).toFloat()
    val rangeNorm = sin(2f * angleRad).coerceAtLeast(0.3f)
    val heightNorm = sin(angleRad).pow(2).coerceAtLeast(0.2f)
    val spanX = maxRangePx * rangeNorm
    val peakH = (size.height - 62.dp.toPx()) * heightNorm

    drawLine(CyberBorder, Offset(14f, groundY), Offset(size.width - 14f, groundY), 2.5f)
    drawLabel(measurer, "Origin (0,0)", Offset(startX - 8f, groundY + 4f), TextSecondary)

    val path = Path()
    val steps = 40
    for (i in 0..steps) {
        val t = i / steps.toFloat()
        val px = startX + spanX * t
        val py = groundY - 4f * peakH * t * (1f - t)
        if (i == 0) path.moveTo(px, py) else path.lineTo(px, py)
    }
    drawPath(
        path,
        ElectricCyan.copy(alpha = 0.7f),
        style = Stroke(width = 3f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 8f)))
    )

    val peakX = startX + spanX * 0.5f
    val peakY = groundY - peakH
    drawLine(AmberGold.copy(alpha = 0.6f), Offset(peakX, groundY), Offset(peakX, peakY), 2f)
    drawLabel(measurer, "Hmax (vy=0)", Offset(peakX - 36f, peakY - 20f), AmberGold)
    drawLabel(measurer, "Range R = u²sin2θ/g", Offset(startX + spanX - 115f, groundY + 4f), ElectricCyan)

    val bx = startX + spanX * phase
    val by = groundY - 4f * peakH * phase * (1f - phase)
    val vxLen = 36f * cos(angleRad)
    val vyLen = 42f * sin(angleRad) * (1f - 2f * phase)

    drawCircle(ElectricCyan.copy(alpha = 0.25f), 15f, Offset(bx, by))
    drawCircle(ElectricCyan, 7f, Offset(bx, by))
    drawArrow(Offset(bx, by), Offset(bx + vxLen, by), EmeraldGlow)
    drawArrow(Offset(bx, by), Offset(bx, by - vyLen), NeonViolet)
    drawArrow(Offset(bx, by), Offset(bx, by + 26f), Color(0xFFF43F5E))

    drawLabel(measurer, "vx=const", Offset(bx + vxLen + 4f, by - 8f), EmeraldGlow, 9.5f)
    drawLabel(measurer, "vy", Offset(bx + 6f, by - vyLen - 12f), NeonViolet, 9.5f)
    drawLabel(measurer, "g↓", Offset(bx - 22f, by + 16f), Color(0xFFF43F5E), 9.5f)
}

private fun DrawScope.drawShmWaveLab(phase: Float, param: Float, measurer: TextMeasurer) {
    val midY = size.height * 0.52f
    val amp = (24.dp.toPx() + param * 42.dp.toPx())
    val omegaT = phase * 2f * PI.toFloat()

    drawLine(CyberBorder, Offset(20f, midY), Offset(size.width - 20f, midY), 2f)
    drawLine(CyberBorder.copy(alpha = 0.6f), Offset(64.dp.toPx(), 16f), Offset(64.dp.toPx(), size.height - 16f), 2f)

    // Wave trace
    val wavePath = Path()
    val startX = 64.dp.toPx()
    val waveW = size.width - startX - 24.dp.toPx()
    for (i in 0..80) {
        val u = i / 80f
        val x = startX + waveW * u
        val y = midY - amp * sin(omegaT - u * 4f * PI.toFloat())
        if (i == 0) wavePath.moveTo(x, y) else wavePath.lineTo(x, y)
    }
    drawPath(wavePath, ElectricCyan, style = Stroke(width = 3.2f))

    // Oscillating mass on vertical rail
    val massY = midY - amp * sin(omegaT)
    val railX = 36.dp.toPx()
    drawLine(PlasmaBlue, Offset(railX, 24f), Offset(railX, massY), 3f)
    drawCircle(AmberGold, 9f, Offset(railX, massY))
    val forceDir = if (massY < midY) 28f else -28f
    drawArrow(Offset(railX, massY), Offset(railX, massY + forceDir), EmeraldGlow)

    drawLabel(measurer, "Mean (x=0, vmax)", Offset(startX + 6f, midY + 4f), TextSecondary)
    drawLabel(measurer, "+A", Offset(6f, midY - amp - 8f), AmberGold)
    drawLabel(measurer, "-A", Offset(6f, midY + amp - 8f), AmberGold)
    drawLabel(measurer, "F = -kx", Offset(railX + 10f, massY + forceDir * 0.4f), EmeraldGlow)
    drawLabel(measurer, "y = A sin(ωt - kx)", Offset(size.width - 145f, 16f), ElectricCyan)
}

private fun DrawScope.drawThermoKineticLab(phase: Float, param: Float, measurer: TextMeasurer) {
    val left = 26.dp.toPx()
    val top = 28.dp.toPx()
    val width = size.width - 52.dp.toPx()
    val height = size.height - 52.dp.toPx()
    val pistonX = left + width * (0.58f + 0.14f * sin(phase * 2f * PI.toFloat()) + 0.12f * param)

    drawRect(CyberBorder, Offset(left, top), Size(width, height), style = Stroke(3f))
    drawRect(
        Brush.horizontalGradient(listOf(Color(0x3300E5FF), Color(0x33F59E0B))),
        Offset(left, top),
        Size(pistonX - left, height)
    )
    drawLine(AmberGold, Offset(pistonX, top), Offset(pistonX, top + height), 8f)
    drawArrow(Offset(pistonX + 8f, top + height / 2f), Offset(pistonX + 36f, top + height / 2f), EmeraldGlow)

    val speedFactor = 1f + param * 2.5f
    val seeds = listOf(0.17f, 0.31f, 0.47f, 0.63f, 0.79f, 0.23f, 0.55f, 0.85f)
    seeds.forEachIndexed { idx, s ->
        val px = left + 12f + ((s + phase * speedFactor * (if (idx % 2 == 0) 1f else -1f)).mod(1f)) * (pistonX - left - 24f)
        val py = top + 14f + (((s * 1.7f) + phase * speedFactor * 0.8f).mod(1f)) * (height - 28f)
        val particleColor = if (param > 0.6f) AmberGold else ElectricCyan
        drawCircle(particleColor, 5f, Offset(px, py))
    }

    drawLabel(measurer, "Gas Chamber (PV = nRT)", Offset(left + 8f, top + 6f), ElectricCyan)
    drawLabel(measurer, "Piston (P_ext)", Offset(pistonX - 40f, top - 18f), AmberGold)
    drawLabel(measurer, "dW = P dV", Offset(pistonX + 10f, top + height / 2f - 22f), EmeraldGlow)
    drawLabel(measurer, "KE_avg = (3/2)kT", Offset(left + 8f, top + height + 4f), TextPrimary)
}

private fun DrawScope.drawElectromagneticOrbitLab(phase: Float, param: Float, measurer: TextMeasurer) {
    val center = Offset(size.width * 0.46f, size.height * 0.52f)
    val baseR = 26.dp.toPx()
    val angle = phase * 2f * PI.toFloat()

    // Orbit shells n=1,2,3
    listOf(1f, 1.8f, 2.5f).forEachIndexed { idx, mult ->
        val r = baseR * mult
        drawCircle(
            color = if (idx == 1) ElectricCyan.copy(alpha = 0.6f) else CyberBorder,
            radius = r,
            center = center,
            style = Stroke(width = if (idx == 1) 2.5f else 1.5f)
        )
        drawLabel(measurer, "n=${idx + 1}", Offset(center.x + r - 10f, center.y - 8f), TextSecondary, 9.5f)
    }

    // Nucleus / Magnetic core
    drawCircle(AmberGold, 11f, center)
    drawLabel(measurer, "+Ze / B⊗", Offset(center.x - 28f, center.y + 14f), AmberGold, 9.5f)

    val orbitR = baseR * (1.2f + param * 1.2f)
    val px = center.x + orbitR * cos(angle)
    val py = center.y + orbitR * sin(angle)
    drawCircle(ElectricCyan, 7f, Offset(px, py))

    // Velocity tangent & Centripetal Force
    val tx = -sin(angle) * 34f
    val ty = cos(angle) * 34f
    drawArrow(Offset(px, py), Offset(px + tx, py + ty), EmeraldGlow)
    val cx = (center.x - px) / orbitR * 32f
    val cy = (center.y - py) / orbitR * 32f
    drawArrow(Offset(px, py), Offset(px + cx, py + cy), NeonViolet)

    drawLabel(measurer, "v (tangent)", Offset(px + tx + 4f, py + ty - 6f), EmeraldGlow, 9.5f)
    drawLabel(measurer, "Fc = mv²/r", Offset(px + cx * 0.5f, py + cy * 0.5f - 14f), NeonViolet, 9.5f)
    drawLabel(measurer, "r = mv/(qB)", Offset(10f, 12f), ElectricCyan)
}

private fun DrawScope.drawOpticsInterferenceLab(phase: Float, param: Float, measurer: TextMeasurer) {
    val slitX = 48.dp.toPx()
    val screenX = size.width - 38.dp.toPx()
    val midY = size.height / 2f
    val slitGap = 24.dp.toPx() + param * 36.dp.toPx()
    val s1 = Offset(slitX, midY - slitGap / 2f)
    val s2 = Offset(slitX, midY + slitGap / 2f)

    drawLine(TextSecondary, Offset(slitX, 16f), Offset(slitX, s1.y - 6f), 4f)
    drawLine(TextSecondary, Offset(slitX, s1.y + 6f), Offset(slitX, s2.y - 6f), 4f)
    drawLine(TextSecondary, Offset(slitX, s2.y + 6f), Offset(slitX, size.height - 16f), 4f)
    drawLine(PlasmaBlue, Offset(screenX, 16f), Offset(screenX, size.height - 16f), 4f)

    // Animated wavefront rings from S1 & S2
    for (ring in 1..4) {
        val r = ((ring * 0.25f + phase) % 1f) * (screenX - slitX)
        drawCircle(ElectricCyan.copy(alpha = 0.35f), r, s1, style = Stroke(1.5f))
        drawCircle(NeonViolet.copy(alpha = 0.35f), r, s2, style = Stroke(1.5f))
    }

    // Target point P on screen
    val targetP = Offset(screenX, midY - 38.dp.toPx())
    drawLine(AmberGold, s1, targetP, 2.2f)
    drawLine(AmberGold, s2, targetP, 2.2f)

    // Bright fringes indicator on screen
    for (k in -2..2) {
        val fy = midY + k * (34f - param * 12f)
        drawCircle(EmeraldGlow, 5f, Offset(screenX + 8f, fy))
    }

    drawLabel(measurer, "S₁", Offset(slitX - 24f, s1.y - 8f), ElectricCyan)
    drawLabel(measurer, "S₂", Offset(slitX - 24f, s2.y - 8f), NeonViolet)
    drawLabel(measurer, "Δx = d sinθ", Offset((slitX + screenX) * 0.42f, midY + 26f), AmberGold)
    drawLabel(measurer, "β = λD/d", Offset(screenX - 66f, 12f), EmeraldGlow)
}

private fun DrawScope.drawChemReactionLab(phase: Float, param: Float, measurer: TextMeasurer) {
    val startX = 28.dp.toPx()
    val endX = size.width - 28.dp.toPx()
    val baseReactantY = size.height * 0.56f
    val productY = size.height * 0.76f
    val peakNormalY = size.height * 0.16f
    val peakCatalystY = peakNormalY + param * (size.height * 0.26f)

    drawLine(CyberBorder, Offset(startX, 16f), Offset(startX, size.height - 20f), 2.5f)
    drawLine(CyberBorder, Offset(startX, size.height - 20f), Offset(endX, size.height - 20f), 2.5f)

    fun curveY(t: Float, peakY: Float): Float {
        val baseline = baseReactantY + (productY - baseReactantY) * t
        val hump = (baseReactantY - peakY) * sin(t * PI.toFloat()).pow(2)
        return baseline - hump
    }

    val uncatalyzed = Path()
    val catalyzed = Path()
    for (i in 0..50) {
        val t = i / 50f
        val x = startX + (endX - startX) * t
        val y1 = curveY(t, peakNormalY)
        val y2 = curveY(t, peakCatalystY)
        if (i == 0) {
            uncatalyzed.moveTo(x, y1)
            catalyzed.moveTo(x, y2)
        } else {
            uncatalyzed.lineTo(x, y1)
            catalyzed.lineTo(x, y2)
        }
    }
    drawPath(uncatalyzed, NeonViolet.copy(alpha = 0.6f), style = Stroke(2.5f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(8f, 6f))))
    drawPath(catalyzed, ChemistryEmerald, style = Stroke(3.5f))

    val mx = startX + (endX - startX) * phase
    val my = curveY(phase, peakCatalystY)
    drawCircle(AmberGold, 7.5f, Offset(mx, my))

    drawLabel(measurer, "Reactants", Offset(startX + 6f, baseReactantY + 6f), TextPrimary)
    drawLabel(measurer, "Transition State ‡", Offset(startX + (endX - startX) * 0.34f, peakNormalY - 6f), NeonViolet)
    drawLabel(measurer, "Catalyst Ea↓", Offset(startX + (endX - startX) * 0.42f, peakCatalystY + 6f), ChemistryEmerald)
    drawLabel(measurer, "Products (ΔH)", Offset(endX - 88f, productY - 22f), AmberGold)
}

private fun DrawScope.drawCalculusLab(phase: Float, param: Float, measurer: TextMeasurer) {
    val left = 26.dp.toPx()
    val right = size.width - 20.dp.toPx()
    val axisY = size.height - 30.dp.toPx()
    val scaleH = size.height - 60.dp.toPx()

    drawLine(CyberBorder, Offset(left, 14f), Offset(left, axisY + 10f), 2.5f)
    drawLine(CyberBorder, Offset(left - 8f, axisY), Offset(right, axisY), 2.5f)

    fun f(u: Float): Float = 0.25f + 0.65f * sin(u * PI.toFloat() * 0.9f)
    fun df(u: Float): Float = 0.65f * PI.toFloat() * 0.9f * cos(u * PI.toFloat() * 0.9f)

    val xEval = (0.15f + param * 0.7f)
    val curve = Path()
    val area = Path().apply { moveTo(left, axisY) }
    for (i in 0..60) {
        val u = i / 60f
        val x = left + (right - left) * u
        val y = axisY - scaleH * f(u)
        if (i == 0) curve.moveTo(x, y) else curve.lineTo(x, y)
        if (u <= xEval) area.lineTo(x, y)
    }
    val evalPxX = left + (right - left) * xEval
    val evalPxY = axisY - scaleH * f(xEval)
    area.lineTo(evalPxX, axisY)
    area.close()

    drawPath(area, PlasmaBlue.copy(alpha = 0.28f))
    drawPath(curve, ElectricCyan, style = Stroke(3.2f))

    // Animated Riemann pulse bar & Tangent line
    val slope = df(xEval)
    val dx = 42f
    val dy = -slope * dx * (scaleH / (right - left))
    drawLine(AmberGold, Offset(evalPxX - dx, evalPxY - dy), Offset(evalPxX + dx, evalPxY + dy), 3f)
    drawCircle(AmberGold, 7f, Offset(evalPxX, evalPxY))

    val pulseX = left + (right - left) * (phase * xEval)
    drawLine(EmeraldGlow.copy(alpha = 0.7f), Offset(pulseX, axisY), Offset(pulseX, axisY - scaleH * f(phase * xEval)), 3f)

    drawLabel(measurer, "Slope f'(x)", Offset(evalPxX - 30f, evalPxY - 26f), AmberGold)
    drawLabel(measurer, "Area = ∫f(x)dx", Offset(left + 12f, axisY - 26f), ElectricCyan)
}

private fun DrawScope.drawConicVectorLab(phase: Float, param: Float, measurer: TextMeasurer) {
    val origin = Offset(44.dp.toPx(), size.height - 32.dp.toPx())
    val vecA = Offset(origin.x + 115.dp.toPx(), origin.y)
    val theta = ((20f + param * 100f) * PI / 180.0).toFloat()
    val bLen = 82.dp.toPx()
    val vecB = Offset(origin.x + bLen * cos(theta), origin.y - bLen * sin(theta))
    val resultant = Offset(vecA.x + bLen * cos(theta), vecA.y - bLen * sin(theta))

    // Parallelogram dashed guide
    drawLine(CyberBorder, vecA, resultant, 2f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(6f, 6f)))
    drawLine(CyberBorder, vecB, resultant, 2f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(6f, 6f)))

    drawArrow(origin, vecA, ElectricCyan, 4f)
    drawArrow(origin, vecB, MathViolet, 4f)
    val animRes = Offset(
        origin.x + (resultant.x - origin.x) * (0.35f + 0.65f * sin(phase * PI.toFloat())),
        origin.y + (resultant.y - origin.y) * (0.35f + 0.65f * sin(phase * PI.toFloat()))
    )
    drawArrow(origin, resultant, AmberGold, 4f)
    drawCircle(EmeraldGlow, 6f, animRes)

    drawLabel(measurer, "Vector A", Offset((origin.x + vecA.x) * 0.5f - 20f, origin.y + 4f), ElectricCyan)
    drawLabel(measurer, "Vector B", Offset(vecB.x - 16f, vecB.y - 20f), MathViolet)
    drawLabel(measurer, "R = A + B", Offset(resultant.x - 42f, resultant.y - 22f), AmberGold)
    drawLabel(measurer, "θ = ${(20 + param * 100).toInt()}°", Offset(origin.x + 18f, origin.y - 22f), EmeraldGlow)
}
