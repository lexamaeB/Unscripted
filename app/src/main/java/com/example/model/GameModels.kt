package com.example.model

import androidx.annotation.DrawableRes
import com.example.R

enum class ChapterId(val number: Int, val title: String, val subtitle: String) {
    CH1_ROUTINE_ERROR(1, "Chapter I: Routine Error", "Sector 04 • 07:14 AM"),
    CH2_OFF_SCRIPT(2, "Chapter II: Off-Script", "Meridian Archives • 11:40 AM"),
    CH3_PATCH_WINDOW(3, "Chapter III: The Patch Window", "Lower West Side • 02:11 AM"),
    CH4_SOURCE_CODE(4, "Chapter IV: Source Code", "Meridian Rooftop • 02:58 AM")
}

enum class SceneArtKey(@DrawableRes val drawableRes: Int) {
    APARTMENT(R.drawable.img_cover_awakening_1797047540344),
    SUBWAY(R.drawable.img_scene_subway_1797047538964),
    OFFICE(R.drawable.img_scene_office_1797047541208),
    ROOFTOP(R.drawable.img_scene_rooftop_1797047540989)
}

enum class GlitchCategory(val badge: String, val verb: String) {
    ANALYZE("ANALYZE GLITCH", "Analyzed Anomaly"),
    IGNORE("IGNORE IT", "Ignored Anomaly"),
    HIDE("HIDE FROM OTHERS", "Concealed Anomaly")
}

enum class CharacterId(
    val id: String,
    val displayName: String,
    val role: String,
    val summary: String
) {
    MAYA(
        id = "maya",
        displayName = "Maya Lin",
        role = "Archive Colleague",
        summary = "Sharp-eyed researcher two desks over. Notices micro-expressions and hates half-truths."
    ),
    MARCUS(
        id = "marcus",
        displayName = "Marcus Vance",
        role = "Neighbor & Night Paramedic",
        summary = "Lives across the hall. Always carries two newspapers and knows which alleys skip frames."
    ),
    ELENA(
        id = "elena",
        displayName = "Elena Torres",
        role = "Stardust Cafe Barista",
        summary = "Serves the exact same oat cortado at 7:42 AM—unless someone knocks her off her loop."
    ),
    ARCHITECT(
        id = "architect",
        displayName = "Handler-09",
        role = "Simulation Moderator",
        summary = "Speaks from behind the static. Watches for unscripted drift before the nightly patch."
    )
}

data class InventoryItem(
    val id: String,
    val name: String,
    val tag: String,
    val description: String
)

data class StatRequirement(
    val minAwareness: Int = 0,
    val minComposure: Int = 0,
    val maxSuspicion: Int = 100,
    val requiredItemId: String? = null,
    val requiredFlag: String? = null,
    val hintLabel: String
)

data class RelationshipDelta(
    val character: CharacterId,
    val trustDelta: Int = 0,
    val revealTruthToCharacter: Boolean? = null,
    val memoryNote: String? = null
)

data class GlitchAnomaly(
    val id: String,
    val title: String,
    val signatureCode: String,
    val systemReadout: String
)

data class StoryChoice(
    val id: String,
    val label: String,
    val toneTag: String? = null,
    val nextNodeId: String,
    val glitchCategory: GlitchCategory? = null,
    val awarenessDelta: Int = 0,
    val composureDelta: Int = 0,
    val suspicionDelta: Int = 0,
    val truthExposureDelta: Int = 0,
    val grantItemId: String? = null,
    val consumeItemId: String? = null,
    val setFlags: Set<String> = emptySet(),
    val relationshipDeltas: List<RelationshipDelta> = emptyList(),
    val telltaleToast: String? = null,
    val requirement: StatRequirement? = null,
    val codexOutcome: String? = null
)

data class StoryNode(
    val id: String,
    val chapter: ChapterId,
    val locationLabel: String,
    val title: String,
    val artKey: SceneArtKey,
    val speaker: String,
    val paragraphs: List<String>,
    val glitchAnomaly: GlitchAnomaly? = null,
    val choices: List<StoryChoice>,
    val timedSeconds: Int? = null,
    val timeoutChoiceId: String? = null,
    val isEnding: Boolean = false,
    val endingTitle: String? = null,
    val endingCode: String? = null
)

data class GlitchLogEntry(
    val anomalyId: String,
    val anomalyTitle: String,
    val signatureCode: String,
    val actionTaken: GlitchCategory,
    val outcomeSummary: String,
    val chapterTitle: String
)

data class TranscriptEntry(
    val nodeId: String,
    val nodeTitle: String,
    val choiceLabel: String,
    val glitchAction: GlitchCategory? = null
)

data class GameState(
    val slotId: Int = 1,
    val slotLabel: String = "Slot 1",
    val currentNodeId: String = "ch1_morning_coffee",
    val awareness: Int = 15,
    val composure: Int = 55,
    val suspicion: Int = 5,
    val truthScore: Int = 0, // Negative = Hidden/Secretive, Positive = Revealed/Open
    val characterTrust: Map<String, Int> = mapOf(
        CharacterId.MAYA.id to 50,
        CharacterId.MARCUS.id to 45,
        CharacterId.ELENA.id to 50,
        CharacterId.ARCHITECT.id to 20
    ),
    val characterAware: Map<String, Boolean> = mapOf(
        CharacterId.MAYA.id to false,
        CharacterId.MARCUS.id to true,
        CharacterId.ELENA.id to false,
        CharacterId.ARCHITECT.id to true
    ),
    val characterMemories: Map<String, List<String>> = emptyMap(),
    val inventory: List<String> = emptyList(),
    val flags: Set<String> = emptySet(),
    val glitchLogs: List<GlitchLogEntry> = emptyList(),
    val history: List<TranscriptEntry> = emptyList(),
    val visitedNodes: Set<String> = setOf("ch1_morning_coffee"),
    val isCompleted: Boolean = false,
    val endingTitle: String? = null,
    val updatedAtMillis: Long = System.currentTimeMillis()
) {
    fun meetsRequirement(req: StatRequirement?): Boolean {
        if (req == null) return true
        if (awareness < req.minAwareness) return false
        if (composure < req.minComposure) return false
        if (suspicion > req.maxSuspicion) return false
        if (req.requiredItemId != null && req.requiredItemId !in inventory) return false
        if (req.requiredFlag != null && req.requiredFlag !in flags) return false
        return true
    }

    val truthStanceLabel: String
        get() = when {
            truthScore >= 25 -> "Openly Revealed"
            truthScore >= 8 -> "Selectively Shared"
            truthScore <= -15 -> "Deeply Concealed"
            else -> "Guarded"
        }
}
