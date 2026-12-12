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

object StoryChapter1And2 {
    val nodes: List<StoryNode> = listOf(
        // ==================== CHAPTER 1: ROUTINE ERROR ====================
        StoryNode(
            id = "ch1_morning_coffee",
            chapter = ChapterId.CH1_ROUTINE_ERROR,
            locationLabel = "APT 4C • KITCHENETTE",
            title = "7:14 AM, Every Morning",
            artKey = SceneArtKey.APARTMENT,
            speaker = "EVAN MERCER",
            paragraphs = listOf(
                "For twenty-seven years, you were nobody special. Archival clerk, third-floor cubicle, medium roast, rainy commute. You liked how predictable Tuesday mornings felt.",
                "Then the coffee stopped falling.",
                "Halfway between the carafe and your chipped ceramic mug, a dark ribbon of liquid hangs frozen in mid-air like blown amber glass. Above the rim, a crisp cyan coordinate label flickers into existence: [OBJ_MUG_04 // IDLE_LOOP].",
                "Out in the hallway, heavy footsteps approach your door. Your neighbor Marcus is about to knock."
            ),
            glitchAnomaly = GlitchAnomaly(
                id = "glitch_01_coffee",
                title = "Suspended Fluid Mesh",
                signatureCode = "ERR_PHYSICS_STALL // 0x4412",
                systemReadout = "Gravity callback paused on local container. Telemetry beacon exposed."
            ),
            choices = listOf(
                StoryChoice(
                    id = "c1_analyze",
                    label = "Touch the frozen stream and read the cyan tag",
                    toneTag = "Probe the code",
                    nextNodeId = "ch1_coffee_analyzed",
                    glitchCategory = GlitchCategory.ANALYZE,
                    awarenessDelta = 15,
                    suspicionDelta = 10,
                    grantItemId = "item_receipt",
                    setFlags = setOf("analyzed_coffee"),
                    telltaleToast = "System Alert: Unscripted inspection logged.",
                    codexOutcome = "Measured 0.00ms gravity stall; recovered Thermal Receipt #0000."
                ),
                StoryChoice(
                    id = "c1_ignore",
                    label = "Blink hard, look away, and grab cold water instead",
                    toneTag = "Stay normal",
                    nextNodeId = "ch1_hallway_marcus",
                    glitchCategory = GlitchCategory.IGNORE,
                    composureDelta = 10,
                    suspicionDelta = -2,
                    truthExposureDelta = -5,
                    codexOutcome = "Suppressed panic and refused to acknowledge the suspended mug."
                ),
                StoryChoice(
                    id = "c1_hide",
                    label = "Sweep the mug into the sink before Marcus knocks",
                    toneTag = "Conceal the seam",
                    nextNodeId = "ch1_hallway_marcus",
                    glitchCategory = GlitchCategory.HIDE,
                    composureDelta = 8,
                    awarenessDelta = 6,
                    truthExposureDelta = -10,
                    setFlags = setOf("hid_coffee"),
                    telltaleToast = "You concealed the anomaly before any witness arrived.",
                    codexOutcome = "Shattered the frozen pour in the sink so no neighbor could spot it."
                )
            )
        ),
        StoryNode(
            id = "ch1_coffee_analyzed",
            chapter = ChapterId.CH1_ROUTINE_ERROR,
            locationLabel = "APT 4C • SINK",
            title = "The Receipt in the Sink",
            artKey = SceneArtKey.APARTMENT,
            speaker = "INTERNAL LOG",
            paragraphs = listOf(
                "Your fingertips brush the suspended liquid—and pass straight through dry static. The moment skin meets wireframe, the illusion snaps back. Coffee splashes violently into the mug.",
                "Curled inside the dry porcelain sink sits a warm slip of thermal paper that wasn't there a second ago. Printed in neat monospace: UNIT_4412 // MEMORY_BUFFER: CLEAN.",
                "A knock rattles the front door. Someone is standing on the welcome mat."
            ),
            choices = listOf(
                StoryChoice(
                    id = "c1_analyzed_next",
                    label = "Pocket the receipt and open the door",
                    nextNodeId = "ch1_hallway_marcus"
                )
            )
        ),
        StoryNode(
            id = "ch1_hallway_marcus",
            chapter = ChapterId.CH1_ROUTINE_ERROR,
            locationLabel = "4TH FLOOR CORRIDOR",
            title = "Two Identical Newspapers",
            artKey = SceneArtKey.APARTMENT,
            speaker = "MARCUS VANCE",
            paragraphs = listOf(
                "Marcus Vance leans against the stairwell railing, still wearing his rumpled paramedic fleece. Under each arm, he's holding an identical folded Tuesday morning paper.",
                "\"Morning, Ev,\" Marcus says, though his eyes flick past your shoulder toward the kitchen as if checking something. \"Rough rain out there. You look like you just saw a ghost.\""
            ),
            timedSeconds = 15,
            timeoutChoiceId = "c1_marcus_silent",
            choices = listOf(
                StoryChoice(
                    id = "c1_marcus_hint",
                    label = "\"Marcus... did the hallway light just flicker at the exact same speed twice?\"",
                    toneTag = "Test him • Reveal hint",
                    nextNodeId = "ch1_subway_rain",
                    awarenessDelta = 6,
                    truthExposureDelta = 10,
                    suspicionDelta = 5,
                    relationshipDeltas = listOf(
                        RelationshipDelta(
                            character = CharacterId.MARCUS,
                            trustDelta = 10,
                            memoryNote = "You hinted that the morning felt looped."
                        )
                    ),
                    telltaleToast = "Marcus Vance will remember that."
                ),
                StoryChoice(
                    id = "c1_marcus_normal",
                    label = "\"Just slept weird. Watch out for the puddle by the stairs.\"",
                    toneTag = "Play the script • Hide it",
                    nextNodeId = "ch1_subway_rain",
                    composureDelta = 6,
                    truthExposureDelta = -6,
                    relationshipDeltas = listOf(
                        RelationshipDelta(
                            character = CharacterId.MARCUS,
                            trustDelta = 2,
                            memoryNote = "You brushed off his concern with normal small talk."
                        )
                    )
                ),
                StoryChoice(
                    id = "c1_marcus_silent",
                    label = "Stay silent and stare at his duplicate newspapers",
                    toneTag = "Timed silence",
                    nextNodeId = "ch1_subway_rain",
                    awarenessDelta = 5,
                    suspicionDelta = 4,
                    relationshipDeltas = listOf(
                        RelationshipDelta(
                            character = CharacterId.MARCUS,
                            trustDelta = -4,
                            memoryNote = "You stared silently at his duplicate papers."
                        )
                    ),
                    telltaleToast = "Marcus noticed your strange silence."
                )
            )
        ),
        StoryNode(
            id = "ch1_subway_rain",
            chapter = ChapterId.CH1_ROUTINE_ERROR,
            locationLabel = "PLATFORM 3 • STARDUST CAFE",
            title = "Sixteen Words on Repeat",
            artKey = SceneArtKey.SUBWAY,
            speaker = "ELENA TORRES",
            paragraphs = listOf(
                "At the corner window of Stardust Cafe, Elena slides your usual oat cortado across the counter with a bright smile. \"Rainy Tuesday, Evan! Stay dry out there, okay?\"",
                "Half a beat later, her shoulders reset an inch to the left. Her eyes lose focus. In the exact same pitch, cadence, and syllable timing, she says: \"Rainy Tuesday, Evan! Stay dry out there, okay?\"",
                "Behind the plate glass, a dozen raindrops hang suspended above the subway tracks, wrapped in faint cyan wireframe polygons. Two commuters nearby are beginning to glance toward the window."
            ),
            glitchAnomaly = GlitchAnomaly(
                id = "glitch_02_barista",
                title = "NPC Dialogue & Rain Desync",
                signatureCode = "DIALOGUE_LOOP // FRAME_HOLD",
                systemReadout = "Background actor ELENA_02 stuck in greeting branch. Precipitation particle pause."
            ),
            choices = listOf(
                StoryChoice(
                    id = "c1_rain_analyze",
                    label = "Step to the window and scan the frozen raindrop geometry",
                    toneTag = "Analyze anomaly",
                    nextNodeId = "ch1_platform_watcher",
                    glitchCategory = GlitchCategory.ANALYZE,
                    awarenessDelta = 15,
                    suspicionDelta = 12,
                    grantItemId = "item_metro_pass",
                    setFlags = setOf("analyzed_rain"),
                    telltaleToast = "Acquired Corrupted Metro Pass from the static surge.",
                    codexOutcome = "Verified wireframe raindrops; metro card absorbed 60Hz bleed."
                ),
                StoryChoice(
                    id = "c1_rain_ignore",
                    label = "Drop exact change, grab your cup, and walk straight to Platform 3",
                    toneTag = "Ignore it",
                    nextNodeId = "ch1_platform_watcher",
                    glitchCategory = GlitchCategory.IGNORE,
                    composureDelta = 10,
                    suspicionDelta = -4,
                    truthExposureDelta = -5,
                    codexOutcome = "Ignored Elena's speech loop and blended into morning commuters."
                ),
                StoryChoice(
                    id = "c1_rain_hide",
                    label = "Spill a tray of sugar packets loudly to snap Elena out of her loop",
                    toneTag = "Hide from commuters",
                    nextNodeId = "ch1_platform_watcher",
                    glitchCategory = GlitchCategory.HIDE,
                    composureDelta = 8,
                    awarenessDelta = 6,
                    suspicionDelta = -5,
                    truthExposureDelta = -8,
                    relationshipDeltas = listOf(
                        RelationshipDelta(
                            character = CharacterId.ELENA,
                            trustDelta = 12,
                            memoryNote = "You bumped the counter right when she felt dizzy, snapping her awake."
                        )
                    ),
                    telltaleToast = "Elena blinked back into normal conversation. Commuters noticed nothing.",
                    codexOutcome = "Created a loud distraction that reset Elena's loop before witnesses noticed."
                )
            )
        ),
        StoryNode(
            id = "ch1_platform_watcher",
            chapter = ChapterId.CH1_ROUTINE_ERROR,
            locationLabel = "SUBWAY PLATFORM 3",
            title = "Eyes on the Unscripted",
            artKey = SceneArtKey.SUBWAY,
            speaker = "STRANGER IN CHARCOAL",
            paragraphs = listOf(
                "Down the yellow safety strip, everybody moves in smooth, rehearsed arcs—except one tall figure in a charcoal trenchcoat. His umbrella isn't wet.",
                "He isn't looking at the arriving train. His gaze locks squarely onto you, tracking every half-step like a camera pan. For the first time, a chilling question hits your gut: is someone controlling you—or did an NPC just slip its leash?"
            ),
            timedSeconds = 14,
            timeoutChoiceId = "c1_watcher_crowd",
            choices = listOf(
                StoryChoice(
                    id = "c1_watcher_shadow",
                    label = "Check whether his boots cast a shadow on the wet concrete",
                    toneTag = "Awareness Check",
                    nextNodeId = "ch2_office_arrival",
                    requirement = StatRequirement(minAwareness = 25, hintLabel = "AWARENESS 25+"),
                    awarenessDelta = 12,
                    suspicionDelta = 8,
                    setFlags = setOf("spotted_no_shadow"),
                    relationshipDeltas = listOf(
                        RelationshipDelta(
                            character = CharacterId.ARCHITECT,
                            trustDelta = 8,
                            memoryNote = "You noticed his missing shadow immediately."
                        )
                    ),
                    telltaleToast = "No shadow. He isn't rendered like everyone else."
                ),
                StoryChoice(
                    id = "c1_watcher_confront",
                    label = "Walk right up to him: \"Who are you working for?\"",
                    toneTag = "Confront",
                    nextNodeId = "ch2_office_arrival",
                    awarenessDelta = 8,
                    suspicionDelta = 15,
                    truthExposureDelta = 8,
                    relationshipDeltas = listOf(
                        RelationshipDelta(
                            character = CharacterId.ARCHITECT,
                            trustDelta = -10,
                            memoryNote = "You confronted Handler-09 directly on Platform 3."
                        )
                    ),
                    telltaleToast = "Handler-09 flagged your behavior as erratic."
                ),
                StoryChoice(
                    id = "c1_watcher_crowd",
                    label = "Duck behind the commuters and board the crowded subway car",
                    toneTag = "Evade",
                    nextNodeId = "ch2_office_arrival",
                    composureDelta = 8,
                    suspicionDelta = -4
                )
            )
        ),

        // ==================== CHAPTER 2: OFF-SCRIPT ====================
        StoryNode(
            id = "ch2_office_arrival",
            chapter = ChapterId.CH2_OFF_SCRIPT,
            locationLabel = "MERIDIAN ARCHIVES • CORRIDOR B",
            title = "The Unrendered Door",
            artKey = SceneArtKey.OFFICE,
            speaker = "EVAN MERCER",
            paragraphs = listOf(
                "You make it to Meridian Archives ten minutes before noon. Fluorescent tubes hum overhead; spreadsheets glow softly across twenty identical desks.",
                "Then you glance down Corridor B toward Archive 4B. Its frosted glass door is propped ajar—not onto dusty filing cabinets, but onto a bottomless midnight void etched with rotating cyan wireframe grids.",
                "Behind you, Maya Lin's heels click against the linoleum as she carries a stack of folders toward your hallway."
            ),
            glitchAnomaly = GlitchAnomaly(
                id = "glitch_03_archive4b",
                title = "Missing Room Geometry",
                signatureCode = "SECTOR_CULL // ARCHIVE_4B",
                systemReadout = "Interior asset unloaded while door collider remained open."
            ),
            choices = listOf(
                StoryChoice(
                    id = "c2_door_analyze",
                    label = "Lean across the threshold and grab the floating debug strip",
                    toneTag = "Analyze anomaly",
                    nextNodeId = "ch2_maya_confession",
                    glitchCategory = GlitchCategory.ANALYZE,
                    awarenessDelta = 18,
                    suspicionDelta = 15,
                    grantItemId = "item_debug_slip",
                    setFlags = setOf("analyzed_archive4b"),
                    telltaleToast = "Acquired Archive 4B Debug Slip. Telemetry spike detected!",
                    codexOutcome = "Read raw sector bounds inside Archive 4B; extracted Debug Slip."
                ),
                StoryChoice(
                    id = "c2_door_ignore",
                    label = "Spin around to your desk and open your spreadsheet immediately",
                    toneTag = "Ignore it",
                    nextNodeId = "ch2_maya_confession",
                    glitchCategory = GlitchCategory.IGNORE,
                    composureDelta = 12,
                    suspicionDelta = -5,
                    truthExposureDelta = -6,
                    codexOutcome = "Refused to inspect Archive 4B and resumed normal clerical routine."
                ),
                StoryChoice(
                    id = "c2_door_hide",
                    label = "Pull Archive 4B shut and slap an 'OUT OF ORDER' sign over the glass",
                    toneTag = "Hide from Maya & cameras",
                    nextNodeId = "ch2_maya_confession",
                    glitchCategory = GlitchCategory.HIDE,
                    composureDelta = 10,
                    awarenessDelta = 6,
                    suspicionDelta = -6,
                    truthExposureDelta = -8,
                    setFlags = setOf("hid_archive4b"),
                    relationshipDeltas = listOf(
                        RelationshipDelta(
                            character = CharacterId.MAYA,
                            trustDelta = 4,
                            memoryNote = "You taped an Out of Order sign over Archive 4B just before she passed."
                        )
                    ),
                    telltaleToast = "Maya walked past without seeing the void.",
                    codexOutcome = "Blocked Archive 4B from line of sight before Maya entered the corridor."
                )
            )
        ),
        StoryNode(
            id = "ch2_maya_confession",
            chapter = ChapterId.CH2_OFF_SCRIPT,
            locationLabel = "ARCHIVE MEZZANINE • LUNCH",
            title = "Reveal or Conceal",
            artKey = SceneArtKey.OFFICE,
            speaker = "MAYA LIN",
            paragraphs = listOf(
                "At lunch, Maya pulls you into the quiet stairwell mezzanine and shuts the fire door. Her hands are trembling slightly around her paper cup.",
                "\"Don't laugh at me, Evan,\" she whispers. \"Ten minutes ago in the mirror, my reflection blinked half a second *after* I did. And nobody else in Accounting even noticed the sky turned square for two seconds.\"",
                "She searches your face, desperate for honesty. \"Please—tell me the truth. Are you seeing it too?\""
            ),
            timedSeconds = 16,
            timeoutChoiceId = "c2_maya_stall",
            choices = listOf(
                StoryChoice(
                    id = "c2_maya_reveal_full",
                    label = "\"Yes. Reality is a simulation—and I think I broke free of my script.\"",
                    toneTag = "Reveal full truth",
                    nextNodeId = "ch2_maya_response_open",
                    awarenessDelta = 10,
                    truthExposureDelta = 25,
                    suspicionDelta = 12,
                    setFlags = setOf("maya_knows_truth"),
                    relationshipDeltas = listOf(
                        RelationshipDelta(
                            character = CharacterId.MAYA,
                            trustDelta = 22,
                            revealTruthToCharacter = true,
                            memoryNote = "You trusted her with the full truth about the simulation."
                        )
                    ),
                    telltaleToast = "Maya now knows the truth. She will remember your honesty."
                ),
                StoryChoice(
                    id = "c2_maya_reveal_half",
                    label = "\"I've seen glitches too—someone is tampering with the city's feeds.\"",
                    toneTag = "Reveal carefully",
                    nextNodeId = "ch2_maya_response_guarded",
                    awarenessDelta = 6,
                    composureDelta = 5,
                    truthExposureDelta = 12,
                    setFlags = setOf("maya_half_knows"),
                    relationshipDeltas = listOf(
                        RelationshipDelta(
                            character = CharacterId.MAYA,
                            trustDelta = 10,
                            revealTruthToCharacter = true,
                            memoryNote = "You admitted something was wrong without using the word 'simulation'."
                        )
                    ),
                    telltaleToast = "Maya trusts you, though she suspects you're holding back."
                ),
                StoryChoice(
                    id = "c2_maya_hide",
                    label = "\"You're exhausted, Maya. Bad fluorescents and too much caffeine.\"",
                    toneTag = "Hide truth to protect her",
                    nextNodeId = "ch2_maya_response_hidden",
                    composureDelta = 10,
                    suspicionDelta = -8,
                    truthExposureDelta = -20,
                    setFlags = setOf("hid_truth_from_maya"),
                    relationshipDeltas = listOf(
                        RelationshipDelta(
                            character = CharacterId.MAYA,
                            trustDelta = -15,
                            revealTruthToCharacter = false,
                            memoryNote = "You insisted she was just imagining things."
                        )
                    ),
                    telltaleToast = "Maya pulled back, hurt. She will remember that."
                ),
                StoryChoice(
                    id = "c2_maya_stall",
                    label = "Freeze up and say nothing while the stairwell hums",
                    toneTag = "Timed silence",
                    nextNodeId = "ch2_maya_response_hidden",
                    suspicionDelta = 5,
                    relationshipDeltas = listOf(
                        RelationshipDelta(
                            character = CharacterId.MAYA,
                            trustDelta = -8,
                            memoryNote = "You froze when she begged for the truth."
                        )
                    ),
                    telltaleToast = "Your silence spooked Maya."
                )
            )
        ),
        StoryNode(
            id = "ch2_maya_response_open",
            chapter = ChapterId.CH2_OFF_SCRIPT,
            locationLabel = "ARCHIVE MEZZANINE",
            title = "Two Unscripted Minds",
            artKey = SceneArtKey.OFFICE,
            speaker = "MAYA LIN",
            paragraphs = listOf(
                "For three seconds, Maya stares at you like you've lost your mind. Then she glances back toward the glass stairwell window—where a distant pigeon hovers completely motionless mid-flap.",
                "She exhales shakily, gripping your sleeve. \"Okay. Okay... if we're characters on a board, we stick together. Don't let HR catch you drifting.\"",
                "Right on cue, two smiling auditors in matching grey suits step off the elevator toward your desk."
            ),
            choices = listOf(
                StoryChoice(
                    id = "c2_open_to_audit",
                    label = "Walk back to your desk and face the audit",
                    nextNodeId = "ch2_system_audit"
                )
            )
        ),
        StoryNode(
            id = "ch2_maya_response_guarded",
            chapter = ChapterId.CH2_OFF_SCRIPT,
            locationLabel = "ARCHIVE MEZZANINE",
            title = "A Careful Pact",
            artKey = SceneArtKey.OFFICE,
            speaker = "MAYA LIN",
            paragraphs = listOf(
                "Maya nods slowly, though her eyes narrow. \"Feeds? Or something deeper? Whatever it is, Evan, watch your back. Two suits from Compliance just walked onto our floor.\""
            ),
            choices = listOf(
                StoryChoice(
                    id = "c2_guarded_to_audit",
                    label = "Head back to your cubicle before they call your name",
                    nextNodeId = "ch2_system_audit"
                )
            )
        ),
        StoryNode(
            id = "ch2_maya_response_hidden",
            chapter = ChapterId.CH2_OFF_SCRIPT,
            locationLabel = "ARCHIVE MEZZANINE",
            title = "Keeping Her Asleep",
            artKey = SceneArtKey.OFFICE,
            speaker = "MAYA LIN",
            paragraphs = listOf(
                "Maya lowers her gaze, hurt flashing across her face before she smooths it into her polite office mask. \"Right. Maybe I just need sleep.\"",
                "It stings to lie to her—especially when you see two gray-suited auditors march straight toward your cubicle with clipboards."
            ),
            choices = listOf(
                StoryChoice(
                    id = "c2_hidden_to_audit",
                    label = "Return to your desk alone",
                    nextNodeId = "ch2_system_audit"
                )
            )
        ),
        StoryNode(
            id = "ch2_system_audit",
            chapter = ChapterId.CH2_OFF_SCRIPT,
            locationLabel = "CUBICLE 44-B • WELLNESS CHECK",
            title = "Behavioral Drift Scan",
            artKey = SceneArtKey.OFFICE,
            speaker = "COMPLIANCE AUDITORS",
            paragraphs = listOf(
                "The two auditors speak in eerie, near-overlapping harmony. \"Good afternoon, Evan Mercer. Routine cognitive alignment check. Have you experienced unusual spatial artifacts or unscheduled thoughts today?\"",
                "A faint red laser sweeps across your badge. One wrong pulse and they'll flag you for an immediate memory patch."
            ),
            timedSeconds = 14,
            timeoutChoiceId = "c2_audit_comply",
            choices = listOf(
                StoryChoice(
                    id = "c2_audit_spoof",
                    label = "Flash the Archive 4B Debug Slip: \"Checksum 4412-OK. Already cleared.\"",
                    toneTag = "Item Override",
                    nextNodeId = "ch3_night_alert",
                    requirement = StatRequirement(
                        requiredItemId = "item_debug_slip",
                        hintLabel = "ITEM: Debug Slip"
                    ),
                    consumeItemId = "item_debug_slip",
                    awarenessDelta = 10,
                    suspicionDelta = -12,
                    telltaleToast = "Auditors accepted the debug checksum and stood down."
                ),
                StoryChoice(
                    id = "c2_audit_bluff",
                    label = "Give a dry, bored sigh: \"Only unscheduled thing is my missing lunch break.\"",
                    toneTag = "Composure Check",
                    nextNodeId = "ch3_night_alert",
                    requirement = StatRequirement(
                        minComposure = 55,
                        hintLabel = "COMPOSURE 55+"
                    ),
                    composureDelta = 8,
                    suspicionDelta = -8,
                    telltaleToast = "Your deadpan delivery fooled the drift sensors."
                ),
                StoryChoice(
                    id = "c2_audit_comply",
                    label = "Nod politely: \"Everything is normal. Same as yesterday.\"",
                    toneTag = "Play along",
                    nextNodeId = "ch3_night_alert",
                    composureDelta = 4,
                    suspicionDelta = 4
                ),
                StoryChoice(
                    id = "c2_audit_challenge",
                    label = "\"Why do both of you blink at the exact same millisecond?\"",
                    toneTag = "Confront system",
                    nextNodeId = "ch3_night_alert",
                    awarenessDelta = 8,
                    suspicionDelta = 18,
                    truthExposureDelta = 10,
                    telltaleToast = "Warning: System Suspicion spiked sharply!"
                )
            )
        )
    )
}
