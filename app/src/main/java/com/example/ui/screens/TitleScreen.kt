package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.RestartAlt
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import com.example.data.story.StoryCatalog
import com.example.model.GameState
import com.example.ui.components.GlitchScanlineOverlay
import com.example.ui.theme.ElevatedPanel
import com.example.ui.theme.GlassStroke
import com.example.ui.theme.GlitchCyan
import com.example.ui.theme.MidnightSlate
import com.example.ui.theme.NarrativeAmber
import com.example.ui.theme.ObsidianNight
import com.example.ui.theme.SignalCrimson
import com.example.ui.theme.TruthMint
import java.text.DateFormat
import java.util.Date

@Composable
fun TitleScreen(
    saveSlots: List<GameState>,
    timedChoicesEnabled: Boolean,
    onToggleTimedChoices: (Boolean) -> Unit,
    onContinueSlot: (GameState) -> Unit,
    onStartNewSlot: (Int) -> Unit,
    onDeleteSlot: (Int) -> Unit
) {
    val latestSave = saveSlots.maxByOrNull { it.updatedAtMillis }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(ObsidianNight)
    ) {
        // Atmospheric full-width top cover illustration
        Image(
            painter = painterResource(id = R.drawable.img_cover_awakening_1797047540344),
            contentDescription = "Evan looking out at a glitching wireframe city",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(340.dp)
        )

        // Cinematic dark gradient fade
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(360.dp)
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            ObsidianNight.copy(alpha = 0.25f),
                            ObsidianNight.copy(alpha = 0.72f),
                            ObsidianNight
                        )
                    )
                )
        )

        GlitchScanlineOverlay(intensity = 0.25f)

        Box(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding(),
            contentAlignment = Alignment.TopCenter
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 640.dp),
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    Spacer(modifier = Modifier.height(140.dp))
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .width(28.dp)
                                .height(3.dp)
                                .background(GlitchCyan)
                        )
                        Text(
                            text = "INTERACTIVE NARRATIVE RPG",
                            style = MaterialTheme.typography.labelMedium,
                            color = GlitchCyan
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = stringResource(R.string.app_name).uppercase(),
                        style = MaterialTheme.typography.displayLarge,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = stringResource(R.string.tagline),
                        style = MaterialTheme.typography.labelMedium,
                        color = NarrativeAmber
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "An ordinary archive clerk wakes up inside a glitching simulation. Inspect anomalies, mask your awareness, and decide who on Earth deserves the truth.",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                // Primary CTA
                item {
                    if (latestSave != null) {
                        val node = StoryCatalog.getNode(latestSave.currentNodeId)
                        Button(
                            onClick = { onContinueSlot(latestSave) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(56.dp)
                                .testTag("continue_story_button"),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = GlitchCyan,
                                contentColor = ObsidianNight
                            ),
                            shape = MaterialTheme.shapes.medium
                        ) {
                            Icon(
                                imageVector = Icons.Filled.PlayArrow,
                                contentDescription = "Continue story",
                                modifier = Modifier.size(22.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "CONTINUE • ${latestSave.slotLabel.uppercase()} (${node.chapter.title.substringBefore(":")})",
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    } else {
                        Button(
                            onClick = { onStartNewSlot(1) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(56.dp)
                                .testTag("start_new_story_button"),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = GlitchCyan,
                                contentColor = ObsidianNight
                            ),
                            shape = MaterialTheme.shapes.medium
                        ) {
                            Icon(
                                imageVector = Icons.Filled.PlayArrow,
                                contentDescription = "Begin story",
                                modifier = Modifier.size(22.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "BEGIN AWAKENING",
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                // Telltale Tension Timer setting
                item {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = MaterialTheme.shapes.medium,
                        color = MidnightSlate,
                        border = BorderStroke(1.dp, GlassStroke)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Timer,
                                contentDescription = "Timed decisions",
                                tint = NarrativeAmber,
                                modifier = Modifier.size(22.dp)
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = stringResource(R.string.tension_timer_label),
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = if (timedChoicesEnabled) {
                                        "15s countdown on pivotal confrontations"
                                    } else {
                                        "Relaxed reading mode — no choice timers"
                                    },
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Switch(
                                checked = timedChoicesEnabled,
                                onCheckedChange = onToggleTimedChoices,
                                modifier = Modifier.testTag("timed_choices_switch"),
                                colors = SwitchDefaults.colors(
                                    checkedThumbColor = ObsidianNight,
                                    checkedTrackColor = GlitchCyan
                                )
                            )
                        }
                    }
                }

                // 3 Local Save Slots
                item {
                    Text(
                        text = "LOCAL SAVE SLOTS",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                items(3) { index ->
                    val slotId = index + 1
                    val slotState = saveSlots.firstOrNull { it.slotId == slotId }
                    SaveSlotCard(
                        slotId = slotId,
                        slotState = slotState,
                        onResume = { if (slotState != null) onContinueSlot(slotState) },
                        onNewGame = { onStartNewSlot(slotId) },
                        onDelete = { onDeleteSlot(slotId) }
                    )
                }

                item {
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
    }
}

@Composable
private fun SaveSlotCard(
    slotId: Int,
    slotState: GameState?,
    onResume: () -> Unit,
    onNewGame: () -> Unit,
    onDelete: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("save_slot_card_$slotId"),
        shape = MaterialTheme.shapes.medium,
        color = ElevatedPanel,
        border = BorderStroke(
            width = 1.dp,
            color = if (slotState != null) GlitchCyan.copy(alpha = 0.45f) else GlassStroke
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(6.dp))
                        .background(
                            if (slotState != null) GlitchCyan.copy(alpha = 0.18f) else ObsidianNight
                        )
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = "SLOT 0$slotId",
                        style = MaterialTheme.typography.labelMedium,
                        color = if (slotState != null) GlitchCyan else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Spacer(modifier = Modifier.width(10.dp))
                if (slotState != null) {
                    val node = StoryCatalog.getNode(slotState.currentNodeId)
                    Text(
                        text = if (slotState.isCompleted) {
                            slotState.endingTitle ?: "Completed"
                        } else {
                            node.title
                        },
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.weight(1f)
                    )
                    IconButton(
                        onClick = onDelete,
                        modifier = Modifier
                            .size(48.dp)
                            .testTag("delete_slot_button_$slotId")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.DeleteOutline,
                            contentDescription = "Delete save slot $slotId",
                            tint = SignalCrimson
                        )
                    }
                } else {
                    Text(
                        text = "Empty Slot",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            if (slotState != null) {
                val node = StoryCatalog.getNode(slotState.currentNodeId)
                val formattedDate = DateFormat.getDateTimeInstance(DateFormat.SHORT, DateFormat.SHORT)
                    .format(Date(slotState.updatedAtMillis))
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "${node.chapter.title} • ${slotState.glitchLogs.size} Glitches Logged • ${slotState.truthStanceLabel}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = "Saved $formattedDate",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.outlineVariant
                )
                Spacer(modifier = Modifier.height(12.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Button(
                        onClick = onResume,
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("resume_slot_button_$slotId"),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = TruthMint,
                            contentColor = ObsidianNight
                        )
                    ) {
                        Icon(Icons.Filled.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Resume", style = MaterialTheme.typography.labelLarge)
                    }
                    OutlinedButton(
                        onClick = onNewGame,
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("restart_slot_button_$slotId"),
                        border = BorderStroke(1.dp, GlassStroke)
                    ) {
                        Icon(Icons.Filled.RestartAlt, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Restart", color = MaterialTheme.colorScheme.onSurface)
                    }
                }
            } else {
                Spacer(modifier = Modifier.height(10.dp))
                OutlinedButton(
                    onClick = onNewGame,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("new_game_slot_button_$slotId"),
                    border = BorderStroke(1.dp, GlitchCyan.copy(alpha = 0.5f))
                ) {
                    Text(
                        text = "Start New Awakening in Slot $slotId",
                        color = GlitchCyan,
                        style = MaterialTheme.typography.labelLarge
                    )
                }
            }
        }
    }
}
