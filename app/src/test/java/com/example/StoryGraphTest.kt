package com.example

import com.example.data.story.StoryCatalog
import com.example.model.GlitchCategory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class StoryGraphTest {
    @Test
    fun allChoiceTargetsAndTimeoutsExistInCatalog() {
        val nodes = StoryCatalog.nodeMap
        assertTrue("Expected at least 15 story nodes", nodes.size >= 15)
        assertEquals(4, StoryCatalog.totalEndings)

        nodes.values.forEach { node ->
            node.choices.forEach { choice ->
                assertNotNull(
                    "Broken nextNodeId '${choice.nextNodeId}' on node '${node.id}'",
                    nodes[choice.nextNodeId]
                )
            }
            if (node.timeoutChoiceId != null) {
                assertTrue(
                    "Broken timeoutChoiceId '${node.timeoutChoiceId}' on node '${node.id}'",
                    node.choices.any { it.id == node.timeoutChoiceId }
                )
            }
            if (node.glitchAnomaly != null) {
                val categories = node.choices.mapNotNull { it.glitchCategory }.toSet()
                assertTrue(
                    "Glitch node '${node.id}' must present ANALYZE, IGNORE, and HIDE options",
                    categories.containsAll(
                        setOf(GlitchCategory.ANALYZE, GlitchCategory.IGNORE, GlitchCategory.HIDE)
                    )
                )
            }
        }
    }
}
