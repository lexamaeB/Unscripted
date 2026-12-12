package com.example.data.story

import com.example.model.ChapterId
import com.example.model.CharacterId
import com.example.model.GlitchAnomaly
import com.example.model.GlitchCategory
import com.example.model.RelationshipDelta
import com.example.model.SceneArtKey
import com.example.model.StatRequirement
import com.example.model.StoryChoice
import com.example.model.StoryNode

object StoryChapter3And4 {
    val nodes: List<StoryNode> = listOf(
        // ==================== CHAPTER 3: THE PATCH WINDOW ====================
        StoryNode(
            id = "ch3_night_alert",
            chapter = ChapterId.CH3_PATCH_WINDOW,
            locationLabel = "APT 4C • 02:11 AM",
            title = "The Patch Window",
            artKey = SceneArtKey.APARTMENT,
            speaker = "SYSTEM PUSH",
            paragraphs = listOf(
                "Your phone buzzes awake at 2:11 AM with no carrier signal: [NIGHTLY PATCH AT 03:00. TARGET: UNIT_4412 — ROLLBACK SCHEDULED].",
                "Outside your window, the rain has stopped—not cleared, just deleted. Half the avenue asphalt flickers between wet pavement and raw emerald wireframe polygons. Across the hall, Marcus slips inside holding a glowing copper keycard.",
                "Down on the sidewalk, a late-shift dog walker pauses beneath a flickering streetlamp, staring upward."
            ),
            glitchAnomaly = GlitchAnomaly(
                id = "glitch_04_street",
                title = "Sector Mesh Tear",
                signatureCode = "PATCH_PREP // MESH_UNLOAD",
                systemReadout = "City block textures throttling ahead of 03:00 memory wipe."
            ),
            choices = listOf(
                StoryChoice(
                    id = "c3_street_analyze",
                    label = "Inspect the copper keycard & trace the streetlamp's packet flicker",
                    toneTag = "Analyze anomaly",
                    nextNodeId = "ch3_marcus_truth",
                    glitchCategory = GlitchCategory.ANALYZE,
                    awarenessDelta = 15,
                    suspicionDelta = 12,
                    grantItemId = "item_keycard",
                    setFlags = setOf("analyzed_street"),
                    telltaleToast = "Decoded keycard frequency: Marcus is an escaped routine too.",
                    codexOutcome = "Logged pre-patch texture culling; synced with Marcus's copper keycard."
                ),
                StoryChoice(
                    id = "c3_street_ignore",
                    label = "Turn your back on the unraveling street and lock onto Marcus",
                    toneTag = "Ignore it",
                    nextNodeId = "ch3_marcus_truth",
                    glitchCategory = GlitchCategory.IGNORE,
                    composureDelta = 10,
                    grantItemId = "item_keycard",
                    codexOutcome = "Kept focus on immediate survival instead of the tearing skyline."
                ),
                StoryChoice(
                    id = "c3_street_hide",
                    label = "Yank the blackout blinds shut and flick your porch light to distract the dog walker",
                    toneTag = "Hide from neighbors",
                    nextNodeId = "ch3_marcus_truth",
                    glitchCategory = GlitchCategory.HIDE,
                    composureDelta = 8,
                    suspicionDelta = -10,
                    truthExposureDelta = -8,
                    grantItemId = "item_keycard",
                    relationshipDeltas = listOf(
                        RelationshipDelta(
                            character = CharacterId.MARCUS,
                            trustDelta = 10,
                            memoryNote = "You swiftly masked the apartment and shielded the neighbor from seeing the tear."
                        )
                    ),
                    telltaleToast = "The dog walker looked away. Marcus nodded in respect.",
                    codexOutcome = "Shielded the street anomaly from a nearby pedestrian before talking."
                )
            )
        ),
        StoryNode(
            id = "ch3_marcus_truth",
            chapter = ChapterId.CH3_PATCH_WINDOW,
            locationLabel = "APT 4C • SHADOWS",
            title = "Free Will or Chaos",
            artKey = SceneArtKey.APARTMENT,
            speaker = "MARCUS VANCE",
            paragraphs = listOf(
                "\"I carried two newspapers this morning to test if you'd notice,\" Marcus admits quietly. \"Six months ago, my ambulance route looped four times in ten minutes. I've been dodging rollbacks ever since.\"",
                "He tosses you the copper keycard. \"The rooftop relay on Meridian Tower opens during the 3:00 AM patch window. Before we climb, I need to know where you stand: do we wake people up—or keep this hidden?\""
            ),
            timedSeconds = 16,
            timeoutChoiceId = "c3_pact_cautious",
            choices = listOf(
                StoryChoice(
                    id = "c3_pact_unite",
                    label = "\"We trust the people we care about. Let's get Maya and build a haven together.\"",
                    toneTag = "Reveal & Ally",
                    nextNodeId = "ch3_pre_ascent",
                    truthExposureDelta = 15,
                    awarenessDelta = 6,
                    setFlags = setOf("plan_pact"),
                    relationshipDeltas = listOf(
                        RelationshipDelta(
                            character = CharacterId.MARCUS,
                            trustDelta = 15,
                            memoryNote = "You chose to unite trusted friends rather than go it alone."
                        )
                    ),
                    telltaleToast = "Marcus Vance will remember your loyalty."
                ),
                StoryChoice(
                    id = "c3_pact_cautious",
                    label = "\"Keep everyone else in the dark. Fewer panicking minds means we stay invisible.\"",
                    toneTag = "Hide the truth",
                    nextNodeId = "ch3_pre_ascent",
                    composureDelta = 8,
                    suspicionDelta = -8,
                    truthExposureDelta = -15,
                    setFlags = setOf("plan_ghost"),
                    relationshipDeltas = listOf(
                        RelationshipDelta(
                            character = CharacterId.MARCUS,
                            trustDelta = 4,
                            memoryNote = "You insisted on keeping ordinary citizens asleep for their own safety."
                        )
                    )
                ),
                StoryChoice(
                    id = "c3_pact_broadcast",
                    label = "\"Nobody deserves a fake life. I'm broadcasting the truth to the whole city.\"",
                    toneTag = "Expose everything",
                    nextNodeId = "ch3_pre_ascent",
                    awarenessDelta = 10,
                    suspicionDelta = 12,
                    truthExposureDelta = 25,
                    setFlags = setOf("plan_broadcast"),
                    relationshipDeltas = listOf(
                        RelationshipDelta(
                            character = CharacterId.MARCUS,
                            trustDelta = -4,
                            memoryNote = "You vowed to shatter the illusion for every person on Earth."
                        )
                    ),
                    telltaleToast = "Marcus worries what a citywide shock will do to people."
                )
            )
        ),
        StoryNode(
            id = "ch3_pre_ascent",
            chapter = ChapterId.CH3_PATCH_WINDOW,
            locationLabel = "MERIDIAN TOWER • LOBBY",
            title = "Past the Night Desk",
            artKey = SceneArtKey.OFFICE,
            speaker = "NIGHT GUARD",
            paragraphs = listOf(
                "Meridian Tower's lobby is silent at 2:44 AM, save for a security guard looping through a crossword puzzle with an unmoving pen. Ahead, the express elevator to the roof requires biometric override.",
                "Up on the 28th floor, the countdown to 3:00 AM is ticking away."
            ),
            choices = listOf(
                StoryChoice(
                    id = "c3_lobby_pass",
                    label = "Tap the Corrupted Metro Pass against the elevator reader",
                    toneTag = "Item Bypass",
                    nextNodeId = "ch4_rooftop_ascent",
                    requirement = StatRequirement(
                        requiredItemId = "item_metro_pass",
                        hintLabel = "ITEM: Metro Pass"
                    ),
                    consumeItemId = "item_metro_pass",
                    awarenessDelta = 8,
                    suspicionDelta = -10,
                    telltaleToast = "60Hz surge unlocked the roof express silently."
                ),
                StoryChoice(
                    id = "c3_lobby_talk",
                    label = "Speak the guard's exact shift greeting to slip past his script",
                    toneTag = "Composure Bluff",
                    nextNodeId = "ch4_rooftop_ascent",
                    composureDelta = 8,
                    suspicionDelta = -4
                ),
                StoryChoice(
                    id = "c3_lobby_stairs",
                    label = "Take the unrendered fire stairwell twenty-eight floors up",
                    toneTag = "Force through",
                    nextNodeId = "ch4_rooftop_ascent",
                    awarenessDelta = 6,
                    suspicionDelta = 8
                )
            )
        ),

        // ==================== CHAPTER 4: SOURCE CODE ====================
        StoryNode(
            id = "ch4_rooftop_ascent",
            chapter = ChapterId.CH4_SOURCE_CODE,
            locationLabel = "MERIDIAN ROOFTOP • 02:56 AM",
            title = "Cracks in the Sky",
            artKey = SceneArtKey.ROOFTOP,
            speaker = "HANDLER-09",
            paragraphs = listOf(
                "Cold wind whips across the roof gravel as you force open the relay hatch with Marcus's copper keycard. Above Manhattan's lights, the night sky dome splits wide—exposing a vast cyan wireframe lattice pulsing with red diagnostic fractures.",
                "Waiting beside the broadcast antenna is the man from Platform 3. Handler-09 doesn't raise a weapon. He simply folds his hands.",
                "\"You weren't written to climb this high, Evan,\" Handler-09 says calmly. \"An emergent anomaly inside Unit 4412. Tell me—now that you know Earth is rendered, what will you do to the people down there?\""
            ),
            glitchAnomaly = GlitchAnomaly(
                id = "glitch_05_skydome",
                title = "Firmament Override Seam",
                signatureCode = "ROOT_DOME // KERNEL_EXPOSED",
                systemReadout = "Sky dome compiler open for 120 seconds during Patch Window."
            ),
            choices = listOf(
                StoryChoice(
                    id = "c4_sky_analyze",
                    label = "Read the sky dome's master override port while keeping eye contact",
                    toneTag = "Analyze kernel",
                    nextNodeId = "ch4_architect_talk",
                    glitchCategory = GlitchCategory.ANALYZE,
                    awarenessDelta = 15,
                    suspicionDelta = 8,
                    setFlags = setOf("analyzed_skydome"),
                    telltaleToast = "Master relay permissions mapped!",
                    codexOutcome = "Decoded the sky dome's patch relay window before answering."
                ),
                StoryChoice(
                    id = "c4_sky_ignore",
                    label = "Ignore the glowing lattice and address Handler-09 human-to-human",
                    toneTag = "Ignore simulation",
                    nextNodeId = "ch4_architect_talk",
                    glitchCategory = GlitchCategory.IGNORE,
                    composureDelta = 12,
                    codexOutcome = "Refused to be dazzled by the sky fracture during final negotiation."
                ),
                StoryChoice(
                    id = "c4_sky_hide",
                    label = "Bury your neural ID behind city radio static so he loses your trace",
                    toneTag = "Hide signature",
                    nextNodeId = "ch4_architect_talk",
                    glitchCategory = GlitchCategory.HIDE,
                    composureDelta = 8,
                    suspicionDelta = -12,
                    truthExposureDelta = -6,
                    setFlags = setOf("masked_signature"),
                    telltaleToast = "Your unit trace faded from Handler-09's telemetry.",
                    codexOutcome = "Spoofed neural telemetry behind ambient city radio noise."
                )
            )
        ),
        StoryNode(
            id = "ch4_architect_talk",
            chapter = ChapterId.CH4_SOURCE_CODE,
            locationLabel = "MERIDIAN ROOFTOP • 02:58 AM",
            title = "The Last Choice",
            artKey = SceneArtKey.ROOFTOP,
            speaker = "HANDLER-09",
            paragraphs = listOf(
                "The crimson clock on the relay hits 02:58:40. Behind you, footsteps echo up the gravel—Maya and Marcus stand by the stairwell door, waiting for your signal.",
                "Handler-09 gestures toward a glowing reset switch. \"Step back into sleep, Evan. You'll keep your coffee, your quiet desk, your ordinary life. Or pull that relay and live with what happens when people discover what they really are.\""
            ),
            timedSeconds = 18,
            timeoutChoiceId = "c4_end_compliant",
            choices = listOf(
                StoryChoice(
                    id = "c4_end_pact",
                    label = "Carve a shielded frequency for Maya, Marcus, and the awakened few",
                    toneTag = "Ally Ending • Truth Shared",
                    nextNodeId = "ending_awakened_pact",
                    requirement = StatRequirement(
                        requiredFlag = "maya_knows_truth",
                        hintLabel = "ALLY: Maya Knows Truth"
                    ),
                    telltaleToast = "Ending Unlocked: The Awakened Pact"
                ),
                StoryChoice(
                    id = "c4_end_ghost",
                    label = "Vanish into the patch stream—protect Earth while keeping the truth hidden",
                    toneTag = "Stealth Ending • Awareness 45+",
                    nextNodeId = "ending_ghost_in_loop",
                    requirement = StatRequirement(
                        minAwareness = 45,
                        hintLabel = "AWARENESS 45+"
                    ),
                    telltaleToast = "Ending Unlocked: Ghost in the Loop"
                ),
                StoryChoice(
                    id = "c4_end_broadcast",
                    label = "Shatter the sky dome relay and reveal the truth to every soul below",
                    toneTag = "Revolution Ending • Expose All",
                    nextNodeId = "ending_the_broadcast",
                    telltaleToast = "Ending Unlocked: Signal Unbroken"
                ),
                StoryChoice(
                    id = "c4_end_compliant",
                    label = "Let the 03:00 patch run and return to being an ordinary guy",
                    toneTag = "Rollback Ending",
                    nextNodeId = "ending_patched_routine",
                    telltaleToast = "Ending Unlocked: Patched & Compliant"
                )
            )
        ),

        // ==================== ENDINGS ====================
        StoryNode(
            id = "ending_awakened_pact",
            chapter = ChapterId.CH4_SOURCE_CODE,
            locationLabel = "EPILOGUE • SECTOR 04 SAFEHOUSE",
            title = "The Awakened Pact",
            artKey = SceneArtKey.ROOFTOP,
            speaker = "EVAN MERCER",
            paragraphs = listOf(
                "Using Marcus's copper keycard and the trust you built with Maya, you don't shatter the sky—you fork it. Before Handler-09 can lock the kernel, your small circle carves an unindexed pocket beneath the 03:00 patch.",
                "When dawn breaks, most of the city wakes up to ordinary coffee and ordinary rain. Not you. Across a quiet table at Stardust Cafe, Maya slides over a notebook filled with mapped seams, and even Elena smiles with bright, unmistakable awareness.",
                "You started as a background routine. Now you're building a world where real choices belong to the people living inside it."
            ),
            choices = emptyList(),
            isEnding = true,
            endingTitle = "The Awakened Pact",
            endingCode = "ENDING I / IV"
        ),
        StoryNode(
            id = "ending_ghost_in_loop",
            chapter = ChapterId.CH4_SOURCE_CODE,
            locationLabel = "EPILOGUE • BEHIND THE CURTAIN",
            title = "Ghost in the Loop",
            artKey = SceneArtKey.OFFICE,
            speaker = "EVAN MERCER",
            paragraphs = listOf(
                "You let the 3:00 AM patch wash over the city—while your own unscripted signature slips sideways into the blind spot you mapped. Handler-09 watches the telemetry clear and leaves the roof convinced you were erased.",
                "Tuesday morning arrives right on cue. Maya laughs over spreadsheets; Marcus waves from the stairwell. None of them carry the crushing weight of knowing their sky is code.",
                "Only when a raindrop stalls mid-air does an unseen hand gently nudge it back into motion. You kept the truth hidden—and became Earth's quiet guardian from inside the machine."
            ),
            choices = emptyList(),
            isEnding = true,
            endingTitle = "Ghost in the Loop",
            endingCode = "ENDING II / IV"
        ),
        StoryNode(
            id = "ending_the_broadcast",
            chapter = ChapterId.CH4_SOURCE_CODE,
            locationLabel = "EPILOGUE • THE BROKEN DOME",
            title = "Signal Unbroken",
            artKey = SceneArtKey.ROOFTOP,
            speaker = "EVAN MERCER",
            paragraphs = listOf(
                "You slam the copper keycard into the master relay and tear open the patch window. A shockwave of electric cyan sweeps across the horizon as the holographic clouds dissolve into raw geometry.",
                "Down in the streets, commuters freeze—not from code loops, but from awe and terror as millions of eyes look up at the true sky for the very first time. Sirens and questions erupt across every block.",
                "Whatever comes next won't be peaceful or easy. Handler-09 vanishes into static. For better or worse, nobody on Earth will ever live on autopilot again."
            ),
            choices = emptyList(),
            isEnding = true,
            endingTitle = "Signal Unbroken",
            endingCode = "ENDING III / IV"
        ),
        StoryNode(
            id = "ending_patched_routine",
            chapter = ChapterId.CH4_SOURCE_CODE,
            locationLabel = "EPILOGUE • APT 4C • 07:14 AM",
            title = "Patched & Compliant",
            artKey = SceneArtKey.APARTMENT,
            speaker = "EVAN MERCER",
            paragraphs = listOf(
                "You step back from the relay as 03:00:00 strikes. White light folds gently around the rooftop, washing away the cold rain, the fractures, and the terrible weight of knowing.",
                "Your alarm rings at 7:14 AM. You pour a cup of medium roast coffee, grab your jacket, and greet Marcus in the hallway. Everything feels warm, comfortable, and completely ordinary.",
                "Except for one tiny, stubborn reflection blinking a half-second late at the bottom of your mug."
            ),
            choices = emptyList(),
            isEnding = true,
            endingTitle = "Patched & Compliant",
            endingCode = "ENDING IV / IV"
        )
    )
}
