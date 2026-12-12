package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Backpack
import androidx.compose.material.icons.filled.BugReport
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.story.StoryCatalog
import com.example.data.story.StoryItems
import com.example.model.GameState
import com.example.model.GlitchCategory
import com.example.ui.theme.ElevatedPanel
import com.example.ui.theme.GlassStroke
import com.example.ui.theme.GlitchCyan
import com.example.ui.theme.MidnightSlate
import com.example.ui.theme.NarrativeAmber
import com.example.ui.theme.ObsidianNight
import com.example.ui.theme.SignalCrimson
import com.example.ui.theme.TruthMint

@Composable
private fun SubScreenScaffold(
    title: String,
    subtitle: String,
    onBack: () -> Unit,
    content: @Composable () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(ObsidianNight)
            .statusBarsPadding()
            .navigationBarsPadding(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 660.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier
                        .size(48.dp)
                        .testTag("subscreen_back_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = MaterialTheme.colorScheme.onBackground
                    )
                }
                Spacer(modifier = Modifier.width(6.dp))
                Column {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.labelSmall,
                        color = GlitchCyan
                    )
                }
            }
            content()
        }
    }
}

@Composable
fun CharacterDossierScreen(
    gameState: GameState,
    onBack: () -> Unit
) {
    SubScreenScaffold(
        title = "Characters on Earth",
        subtitle = "RELATIONSHIPS • TRUST • TRUTH EXPOSURE",
        onBack = onBack
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(StoryCatalog.allCharacters) { character ->
                val trust = gameState.characterTrust[character.id] ?: 50
                val aware = gameState.characterAware[character.id] ?: false
                val memories = gameState.characterMemories[character.id].orEmpty()

                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("character_card_${character.id}"),
                    shape = MaterialTheme.shapes.medium,
                    color = ElevatedPanel,
                    border = BorderStroke(
                        1.dp,
                        if (aware) GlitchCyan.copy(alpha = 0.5f) else GlassStroke
                    )
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = character.displayName,
                                    style = MaterialTheme.typography.titleLarge,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = character.role,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = NarrativeAmber
                                )
                            }
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                modifier = Modifier
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(
                                        if (aware) GlitchCyan.copy(alpha = 0.16f) else ObsidianNight
                                    )
                                    .padding(horizontal = 10.dp, vertical = 6.dp)
                            ) {
                                Icon(
                                    imageVector = if (aware) Icons.Filled.Visibility else Icons.Filled.VisibilityOff,
                                    contentDescription = null,
                                    tint = if (aware) GlitchCyan else MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(14.dp)
                                )
                                Text(
                                    text = if (aware) "KNOWS TRUTH" else "UNAWARE",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (aware) GlitchCyan else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = character.summary,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        Spacer(modifier = Modifier.height(12.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "TRUST LEVEL",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = "$trust / 100",
                                style = MaterialTheme.typography.labelSmall,
                                color = TruthMint
                            )
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        LinearProgressIndicator(
                            progress = { (trust / 100f).coerceIn(0f, 1f) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(6.dp)
                                .clip(RoundedCornerShape(3.dp)),
                            color = TruthMint,
                            trackColor = ObsidianNight
                        )

                        if (memories.isNotEmpty()) {
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = "REMEMBERED MOMENTS",
                                style = MaterialTheme.typography.labelSmall,
                                color = NarrativeAmber
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            memories.forEach { note ->
                                Text(
                                    text = "• $note",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun GlitchCodexScreen(
    gameState: GameState,
    onBack: () -> Unit
) {
    SubScreenScaffold(
        title = "Glitch Codex",
        subtitle = "${gameState.glitchLogs.size} REALITY ANOMALIES RECORDED",
        onBack = onBack
    ) {
        if (gameState.glitchLogs.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(32.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        imageVector = Icons.Filled.BugReport,
                        contentDescription = null,
                        tint = GlitchCyan.copy(alpha = 0.5f),
                        modifier = Modifier.size(56.dp)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "No Anomalies Logged Yet",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "When Evan encounters reality glitches, choose to Analyze, Ignore, or Hide them to populate your Codex.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(gameState.glitchLogs) { log ->
                    val badgeColor = when (log.actionTaken) {
                        GlitchCategory.ANALYZE -> GlitchCyan
                        GlitchCategory.IGNORE -> NarrativeAmber
                        GlitchCategory.HIDE -> TruthMint
                    }
                    val icon = when (log.actionTaken) {
                        GlitchCategory.ANALYZE -> Icons.Filled.Search
                        GlitchCategory.IGNORE -> Icons.Filled.VisibilityOff
                        GlitchCategory.HIDE -> Icons.Filled.Shield
                    }
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = MaterialTheme.shapes.medium,
                        color = ElevatedPanel,
                        border = BorderStroke(1.dp, badgeColor.copy(alpha = 0.5f))
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = icon,
                                    contentDescription = log.actionTaken.verb,
                                    tint = badgeColor,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = log.actionTaken.verb.uppercase(),
                                    style = MaterialTheme.typography.labelMedium,
                                    color = badgeColor,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.weight(1f))
                                Text(
                                    text = log.signatureCode,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = SignalCrimson
                                )
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = log.anomalyTitle,
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = log.chapterTitle,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = log.outcomeSummary,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun RpgStatusScreen(
    gameState: GameState,
    onBack: () -> Unit
) {
    SubScreenScaffold(
        title = "Evan Mercer • Status",
        subtitle = "UNIT_4412 • ${gameState.truthStanceLabel.uppercase()}",
        onBack = onBack
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.medium,
                    color = ElevatedPanel,
                    border = BorderStroke(1.dp, GlassStroke)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Filled.Psychology,
                                contentDescription = null,
                                tint = GlitchCyan
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "COGNITIVE PROFILE",
                                style = MaterialTheme.typography.labelMedium,
                                color = GlitchCyan
                            )
                        }
                        StatDetailRow("Awareness", gameState.awareness, GlitchCyan, "Reveals hidden seams and simulation rules.")
                        StatDetailRow("Composure", gameState.composure, TruthMint, "Helps bluff auditors and stay calm under pressure.")
                        StatDetailRow("System Suspicion", gameState.suspicion, SignalCrimson, "Tracks how closely Watchers monitor Unit 4412.")
                    }
                }
            }

            item {
                Text(
                    text = "INVENTORY & EVIDENCE (${gameState.inventory.size})",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            if (gameState.inventory.isEmpty()) {
                item {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = MaterialTheme.shapes.medium,
                        color = MidnightSlate,
                        border = BorderStroke(1.dp, GlassStroke)
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Backpack,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Text(
                                text = "Your pockets are empty. Analyze anomalies to recover artifacts and credentials.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            } else {
                items(gameState.inventory) { itemId ->
                    val item = StoryItems.getItem(itemId)
                    if (item != null) {
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = MaterialTheme.shapes.medium,
                            color = ElevatedPanel,
                            border = BorderStroke(1.dp, TruthMint.copy(alpha = 0.45f))
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        text = item.name,
                                        style = MaterialTheme.typography.titleMedium,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier.weight(1f)
                                    )
                                    Text(
                                        text = item.tag,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = TruthMint
                                    )
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = item.description,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun StatDetailRow(
    label: String,
    value: Int,
    color: Color,
    description: String
) {
    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = label, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onSurface)
            Text(text = "$value / 100", style = MaterialTheme.typography.labelMedium, color = color)
        }
        Spacer(modifier = Modifier.height(4.dp))
        LinearProgressIndicator(
            progress = { (value / 100f).coerceIn(0f, 1f) },
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .clip(RoundedCornerShape(3.dp)),
            color = color,
            trackColor = ObsidianNight
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(text = description, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
fun EpisodeFinaleScreen(
    gameState: GameState,
    onReplaySameSlot: () -> Unit,
    onBackToTitle: () -> Unit
) {
    val endingNode = StoryCatalog.getNode(gameState.currentNodeId)
    val analyzedCount = gameState.glitchLogs.count { it.actionTaken == GlitchCategory.ANALYZE }
    val hiddenCount = gameState.glitchLogs.count { it.actionTaken == GlitchCategory.HIDE }
    val ignoredCount = gameState.glitchLogs.count { it.actionTaken == GlitchCategory.IGNORE }

    SubScreenScaffold(
        title = endingNode.endingTitle ?: "Episode Complete",
        subtitle = endingNode.endingCode ?: "EPISODE FINALE RECAP",
        onBack = onBackToTitle
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.medium,
                    color = ElevatedPanel,
                    border = BorderStroke(1.dp, GlitchCyan.copy(alpha = 0.55f))
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Filled.CheckCircle,
                                contentDescription = null,
                                tint = GlitchCyan
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "YOUR STORY SUMMARY",
                                style = MaterialTheme.typography.labelMedium,
                                color = GlitchCyan
                            )
                        }
                        Text(
                            text = "Truth Stance: ${gameState.truthStanceLabel}",
                            style = MaterialTheme.typography.titleMedium,
                            color = NarrativeAmber
                        )
                        Text(
                            text = "Anomalies Analyzed: $analyzedCount • Concealed: $hiddenCount • Ignored: $ignoredCount",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = "Final Awareness ${gameState.awareness} • Composure ${gameState.composure} • Suspicion ${gameState.suspicion}",
                            style = MaterialTheme.typography.labelMedium,
                            color = TruthMint
                        )
                    }
                }
            }

            item {
                Text(
                    text = "KEY CHOICES REMEMBERED",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            items(gameState.history) { entry ->
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.small,
                    color = MidnightSlate,
                    border = BorderStroke(1.dp, GlassStroke)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            text = entry.nodeTitle.uppercase(),
                            style = MaterialTheme.typography.labelSmall,
                            color = GlitchCyan
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = entry.choiceLabel,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(6.dp))
                Button(
                    onClick = onReplaySameSlot,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("replay_story_button"),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = GlitchCyan,
                        contentColor = ObsidianNight
                    )
                ) {
                    Text("REPLAY & EXPLORE OTHER BRANCHES", style = MaterialTheme.typography.labelLarge)
                }
                Spacer(modifier = Modifier.height(10.dp))
                OutlinedButton(
                    onClick = onBackToTitle,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("finale_title_button"),
                    border = BorderStroke(1.dp, GlassStroke)
                ) {
                    Text("RETURN TO TITLE SCREEN", color = MaterialTheme.colorScheme.onSurface)
                }
            }
        }
    }
}
