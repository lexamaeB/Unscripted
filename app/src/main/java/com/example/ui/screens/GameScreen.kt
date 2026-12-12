package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Backpack
import androidx.compose.material.icons.filled.BugReport
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.GameState
import com.example.model.GlitchCategory
import com.example.model.StoryChoice
import com.example.model.StoryNode
import com.example.ui.components.GlitchAnomalyCard
import com.example.ui.components.GlitchScanlineOverlay
import com.example.ui.components.RpgStatBar
import com.example.ui.components.SuspicionWarningPill
import com.example.ui.components.TelltaleNotificationBanner
import com.example.ui.theme.DimSlate
import com.example.ui.theme.ElevatedPanel
import com.example.ui.theme.GlassStroke
import com.example.ui.theme.GlitchCyan
import com.example.ui.theme.MidnightSlate
import com.example.ui.theme.NarrativeAmber
import com.example.ui.theme.ObsidianNight
import com.example.ui.theme.SignalCrimson
import com.example.ui.theme.TruthMint
import kotlinx.coroutines.delay

@Composable
fun GameScreen(
    gameState: GameState,
    currentNode: StoryNode,
    isTextRevealed: Boolean,
    timedChoicesEnabled: Boolean,
    timerSecondsLeft: Int?,
    timerTotalSeconds: Int?,
    telltaleToast: String?,
    onTextRevealed: () -> Unit,
    onSelectChoice: (StoryChoice) -> Unit,
    onDismissToast: () -> Unit,
    onBackToTitle: () -> Unit,
    onOpenDossier: () -> Unit,
    onOpenCodex: () -> Unit,
    onOpenStatus: () -> Unit,
    onOpenFinale: () -> Unit
) {
    val scrollState = rememberScrollState()
    val fullText = remember(currentNode.id) { currentNode.paragraphs.joinToString("\n\n") }
    var visibleChars by remember(currentNode.id) { mutableIntStateOf(0) }

    LaunchedEffect(currentNode.id) {
        scrollState.scrollTo(0)
        visibleChars = 0
        while (visibleChars < fullText.length) {
            delay(12L)
            visibleChars = (visibleChars + 3).coerceAtMost(fullText.length)
        }
        onTextRevealed()
    }

    val skipReveal: () -> Unit = {
        visibleChars = fullText.length
        onTextRevealed()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(ObsidianNight)
    ) {
        GlitchScanlineOverlay(
            intensity = if (currentNode.glitchAnomaly != null) 0.55f else (gameState.awareness / 220f)
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding(),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 660.dp)
            ) {
                // Top Bar
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = onBackToTitle,
                        modifier = Modifier
                            .size(48.dp)
                            .testTag("back_to_title_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Return to title screen",
                            tint = MaterialTheme.colorScheme.onBackground
                        )
                    }

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = currentNode.chapter.title.uppercase(),
                            style = MaterialTheme.typography.labelSmall,
                            color = GlitchCyan
                        )
                        Text(
                            text = currentNode.locationLabel,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    IconButton(
                        onClick = onOpenDossier,
                        modifier = Modifier
                            .size(48.dp)
                            .testTag("open_dossier_button")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Groups,
                            contentDescription = "Character dossier",
                            tint = NarrativeAmber
                        )
                    }

                    IconButton(
                        onClick = onOpenCodex,
                        modifier = Modifier
                            .size(48.dp)
                            .testTag("open_codex_button")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.BugReport,
                            contentDescription = "Glitch codex",
                            tint = GlitchCyan
                        )
                    }

                    IconButton(
                        onClick = onOpenStatus,
                        modifier = Modifier
                            .size(48.dp)
                            .testTag("open_status_button")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Backpack,
                            contentDescription = "Status and inventory",
                            tint = TruthMint
                        )
                    }
                }

                // Compact RPG HUD Strip
                RpgStatBar(
                    awareness = gameState.awareness,
                    composure = gameState.composure,
                    suspicion = gameState.suspicion,
                    truthLabel = gameState.truthStanceLabel,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )

                Spacer(modifier = Modifier.height(10.dp))

                // Scrollable Scene & Choices
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(scrollState)
                        .padding(horizontal = 16.dp)
                        .padding(bottom = 24.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    // Scene Illustration Card
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(175.dp)
                            .clip(MaterialTheme.shapes.large)
                    ) {
                        Image(
                            painter = painterResource(id = currentNode.artKey.drawableRes),
                            contentDescription = currentNode.title,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.verticalGradient(
                                        colors = listOf(
                                            Color.Transparent,
                                            ObsidianNight.copy(alpha = 0.88f)
                                        )
                                    )
                                )
                        )
                        Column(
                            modifier = Modifier
                                .align(Alignment.BottomStart)
                                .padding(14.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(4.dp))
                                        .background(GlitchCyan.copy(alpha = 0.2f))
                                        .padding(horizontal = 8.dp, vertical = 3.dp)
                                ) {
                                    Text(
                                        text = currentNode.speaker,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = GlitchCyan,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                SuspicionWarningPill(gameState.suspicion)
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = currentNode.title,
                                style = MaterialTheme.typography.headlineMedium,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                        }
                    }

                    // Active Reality Glitch Banner (if node has an anomaly)
                    if (currentNode.glitchAnomaly != null) {
                        GlitchAnomalyCard(anomaly = currentNode.glitchAnomaly)
                    }

                    // Narrative Text Panel (tap to reveal immediately)
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null,
                                onClick = skipReveal
                            )
                            .testTag("narrative_panel"),
                        shape = MaterialTheme.shapes.medium,
                        color = MidnightSlate,
                        border = BorderStroke(1.dp, GlassStroke)
                    ) {
                        Column(modifier = Modifier.padding(18.dp)) {
                            Text(
                                text = fullText.take(visibleChars),
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            if (!isTextRevealed) {
                                Spacer(modifier = Modifier.height(10.dp))
                                Text(
                                    text = stringResource(R.string.tap_to_reveal).uppercase(),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = GlitchCyan.copy(alpha = 0.8f)
                                )
                            }
                        }
                    }

                    // Telltale Timer Bar (when active)
                    if (isTextRevealed && timedChoicesEnabled && timerSecondsLeft != null && timerTotalSeconds != null && !currentNode.isEnding) {
                        val targetProgress = (timerSecondsLeft.toFloat() / timerTotalSeconds.toFloat()).coerceIn(0f, 1f)
                        val animatedProgress by animateFloatAsState(targetValue = targetProgress, label = "timer_progress")
                        val urgent = timerSecondsLeft <= 5

                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("telltale_timer_bar")
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Timer,
                                        contentDescription = "Decision timer",
                                        tint = if (urgent) SignalCrimson else NarrativeAmber,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Text(
                                        text = if (urgent) "DECIDE NOW" else "MOMENT OF TRUTH",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = if (urgent) SignalCrimson else NarrativeAmber
                                    )
                                }
                                Text(
                                    text = "${timerSecondsLeft}s",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = if (urgent) SignalCrimson else NarrativeAmber,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            LinearProgressIndicator(
                                progress = { animatedProgress },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(6.dp)
                                    .clip(RoundedCornerShape(3.dp)),
                                color = if (urgent) SignalCrimson else NarrativeAmber,
                                trackColor = ElevatedPanel
                            )
                        }
                    }

                    // Choices or Ending CTA
                    AnimatedVisibility(
                        visible = isTextRevealed,
                        enter = fadeIn() + slideInVertically { it / 4 }
                    ) {
                        if (currentNode.isEnding) {
                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                shape = MaterialTheme.shapes.medium,
                                color = ElevatedPanel,
                                border = BorderStroke(1.dp, GlitchCyan.copy(alpha = 0.6f))
                            ) {
                                Column(
                                    modifier = Modifier.padding(18.dp),
                                    verticalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Text(
                                        text = currentNode.endingCode ?: "EPISODE COMPLETE",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = GlitchCyan
                                    )
                                    Text(
                                        text = currentNode.endingTitle ?: currentNode.title,
                                        style = MaterialTheme.typography.headlineMedium,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Button(
                                        onClick = onOpenFinale,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(52.dp)
                                            .testTag("view_finale_button"),
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = GlitchCyan,
                                            contentColor = ObsidianNight
                                        )
                                    ) {
                                        Text(
                                            text = "VIEW EPISODE SUMMARY & CHOICES",
                                            style = MaterialTheme.typography.labelLarge,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }
                        } else {
                            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                currentNode.choices.forEach { choice ->
                                    val unlocked = gameState.meetsRequirement(choice.requirement)
                                    StoryChoiceCard(
                                        choice = choice,
                                        unlocked = unlocked,
                                        onClick = { onSelectChoice(choice) }
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // Telltale "Character will remember that" Floating Toast
        TelltaleNotificationBanner(
            message = telltaleToast,
            onDismiss = onDismissToast,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .statusBarsPadding()
                .padding(top = 54.dp)
                .widthIn(max = 580.dp)
        )
    }
}

@Composable
private fun StoryChoiceCard(
    choice: StoryChoice,
    unlocked: Boolean,
    onClick: () -> Unit
) {
    val accentColor = when (choice.glitchCategory) {
        GlitchCategory.ANALYZE -> GlitchCyan
        GlitchCategory.IGNORE -> NarrativeAmber
        GlitchCategory.HIDE -> TruthMint
        null -> if (unlocked) GlassStroke else DimSlate.copy(alpha = 0.4f)
    }

    val containerColor = when {
        !unlocked -> MidnightSlate.copy(alpha = 0.55f)
        choice.glitchCategory == GlitchCategory.ANALYZE -> GlitchCyan.copy(alpha = 0.10f)
        choice.glitchCategory == GlitchCategory.IGNORE -> NarrativeAmber.copy(alpha = 0.08f)
        choice.glitchCategory == GlitchCategory.HIDE -> TruthMint.copy(alpha = 0.10f)
        else -> ElevatedPanel
    }

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("choice_${choice.id}"),
        onClick = onClick,
        enabled = unlocked,
        shape = MaterialTheme.shapes.medium,
        color = containerColor,
        border = BorderStroke(
            width = if (choice.glitchCategory != null) 1.5.dp else 1.dp,
            color = if (unlocked) accentColor else DimSlate.copy(alpha = 0.35f)
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (choice.glitchCategory != null) {
                val icon = when (choice.glitchCategory) {
                    GlitchCategory.ANALYZE -> Icons.Filled.Search
                    GlitchCategory.IGNORE -> Icons.Filled.VisibilityOff
                    GlitchCategory.HIDE -> Icons.Filled.Shield
                }
                Box(
                    modifier = Modifier
                        .size(38.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(accentColor.copy(alpha = 0.18f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = choice.glitchCategory.badge,
                        tint = accentColor,
                        modifier = Modifier.size(20.dp)
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
            }

            Column(modifier = Modifier.weight(1f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    if (choice.glitchCategory != null) {
                        Text(
                            text = choice.glitchCategory.badge,
                            style = MaterialTheme.typography.labelSmall,
                            color = accentColor,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    if (choice.requirement != null) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            if (!unlocked) {
                                Icon(
                                    imageVector = Icons.Filled.Lock,
                                    contentDescription = "Locked choice",
                                    tint = SignalCrimson,
                                    modifier = Modifier.size(12.dp)
                                )
                            }
                            Text(
                                text = if (unlocked) {
                                    "[${choice.requirement.hintLabel}]"
                                } else {
                                    "LOCKED • ${choice.requirement.hintLabel}"
                                },
                                style = MaterialTheme.typography.labelSmall,
                                color = if (unlocked) TruthMint else SignalCrimson
                            )
                        }
                    } else if (!choice.toneTag.isNullOrBlank() && choice.glitchCategory == null) {
                        Text(
                            text = choice.toneTag.uppercase(),
                            style = MaterialTheme.typography.labelSmall,
                            color = NarrativeAmber
                        )
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = choice.label,
                    style = MaterialTheme.typography.titleMedium,
                    color = if (unlocked) {
                        MaterialTheme.colorScheme.onSurface
                    } else {
                        MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
                    }
                )
            }

            Spacer(modifier = Modifier.width(8.dp))
            Icon(
                imageVector = Icons.Filled.ChevronRight,
                contentDescription = null,
                tint = if (unlocked) accentColor else DimSlate
            )
        }
    }
}
