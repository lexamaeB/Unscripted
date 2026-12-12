package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BugReport
import androidx.compose.material.icons.filled.Memory
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.model.GlitchAnomaly
import com.example.ui.theme.ElevatedPanel
import com.example.ui.theme.GlassStroke
import com.example.ui.theme.GlitchCyan
import com.example.ui.theme.GlitchCyanDim
import com.example.ui.theme.MidnightSlate
import com.example.ui.theme.NarrativeAmber
import com.example.ui.theme.ObsidianNight
import com.example.ui.theme.SignalCrimson
import com.example.ui.theme.TruthMint

@Composable
fun GlitchScanlineOverlay(
    intensity: Float,
    modifier: Modifier = Modifier
) {
    val infiniteTransition = rememberInfiniteTransition(label = "scanline_pulse")
    val scanOffset by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 4500, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "scan_offset"
    )

    Canvas(modifier = modifier.fillMaxSize()) {
        val alphaBase = (0.04f + intensity * 0.08f).coerceIn(0.03f, 0.16f)
        val step = 18.dp.toPx()
        var y = 0f
        while (y < size.height) {
            drawLine(
                color = GlitchCyan.copy(alpha = alphaBase * 0.45f),
                start = Offset(0f, y),
                end = Offset(size.width, y),
                strokeWidth = 1f
            )
            y += step
        }
        val sweepY = size.height * scanOffset
        drawRect(
            brush = Brush.verticalGradient(
                colors = listOf(
                    Color.Transparent,
                    GlitchCyan.copy(alpha = alphaBase),
                    Color.Transparent
                ),
                startY = (sweepY - 40f).coerceAtLeast(0f),
                endY = sweepY + 40f
            )
        )
    }
}

@Composable
fun GlitchAnomalyCard(
    anomaly: GlitchAnomaly,
    modifier: Modifier = Modifier
) {
    val infiniteTransition = rememberInfiniteTransition(label = "anomaly_border")
    val pulse by infiniteTransition.animateFloat(
        initialValue = 0.45f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1100, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse"
    )

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .testTag("glitch_anomaly_card"),
        shape = MaterialTheme.shapes.medium,
        color = GlitchCyanDim.copy(alpha = 0.36f),
        border = BorderStroke(
            width = 1.5.dp,
            brush = Brush.horizontalGradient(
                listOf(
                    GlitchCyan.copy(alpha = pulse),
                    SignalCrimson.copy(alpha = pulse * 0.85f),
                    GlitchCyan.copy(alpha = pulse)
                )
            )
        )
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.BugReport,
                    contentDescription = "Reality glitch detected",
                    tint = GlitchCyan,
                    modifier = Modifier.size(18.dp)
                )
                Text(
                    text = "REALITY GLITCH DETECTED",
                    style = MaterialTheme.typography.labelMedium,
                    color = GlitchCyan,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.weight(1f))
                Text(
                    text = anomaly.signatureCode,
                    style = MaterialTheme.typography.labelSmall,
                    color = SignalCrimson
                )
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = anomaly.title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = anomaly.systemReadout,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun TelltaleNotificationBanner(
    message: String?,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier
) {
    AnimatedVisibility(
        visible = !message.isNullOrBlank(),
        enter = slideInVertically(initialOffsetY = { -it }) + fadeIn(),
        exit = slideOutVertically(targetOffsetY = { -it }) + fadeOut(),
        modifier = modifier
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp)
                .clickable { onDismiss() }
                .testTag("telltale_toast"),
            shape = RoundedCornerShape(12.dp),
            color = MidnightSlate.copy(alpha = 0.96f),
            border = BorderStroke(1.dp, NarrativeAmber.copy(alpha = 0.7f)),
            shadowElevation = 8.dp
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.Memory,
                    contentDescription = "Memory update",
                    tint = NarrativeAmber,
                    modifier = Modifier.size(18.dp)
                )
                Text(
                    text = message.orEmpty(),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
fun RpgStatBar(
    awareness: Int,
    composure: Int,
    suspicion: Int,
    truthLabel: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        color = ElevatedPanel.copy(alpha = 0.85f),
        border = BorderStroke(1.dp, GlassStroke)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            MiniStatMeter(
                label = "AWARE",
                value = awareness,
                accentColor = GlitchCyan,
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.width(8.dp))
            MiniStatMeter(
                label = "CALM",
                value = composure,
                accentColor = TruthMint,
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.width(8.dp))
            MiniStatMeter(
                label = "ALERT",
                value = suspicion,
                accentColor = if (suspicion >= 60) SignalCrimson else NarrativeAmber,
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.width(10.dp))
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(6.dp))
                    .background(ObsidianNight)
                    .padding(horizontal = 8.dp, vertical = 5.dp)
            ) {
                Text(
                    text = truthLabel.uppercase(),
                    style = MaterialTheme.typography.labelSmall,
                    color = NarrativeAmber
                )
            }
        }
    }
}

@Composable
private fun MiniStatMeter(
    label: String,
    value: Int,
    accentColor: Color,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = "$value",
                style = MaterialTheme.typography.labelSmall,
                color = accentColor,
                fontWeight = FontWeight.Bold
            )
        }
        Spacer(modifier = Modifier.height(4.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(4.dp)
                .clip(RoundedCornerShape(2.dp))
                .background(ObsidianNight)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(fraction = (value / 100f).coerceIn(0.03f, 1f))
                    .height(4.dp)
                    .background(accentColor)
            )
        }
    }
}

@Composable
fun SuspicionWarningPill(suspicion: Int) {
    if (suspicion >= 55) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            modifier = Modifier
                .clip(RoundedCornerShape(6.dp))
                .background(SignalCrimson.copy(alpha = 0.2f))
                .padding(horizontal = 8.dp, vertical = 4.dp)
        ) {
            Icon(
                imageVector = Icons.Filled.WarningAmber,
                contentDescription = "High system suspicion",
                tint = SignalCrimson,
                modifier = Modifier.size(14.dp)
            )
            Text(
                text = "WATCHERS ALERT",
                style = MaterialTheme.typography.labelSmall,
                color = SignalCrimson
            )
        }
    }
}
