package com.example.data.story

import com.example.model.CharacterId
import com.example.model.StoryNode

object StoryCatalog {
    private val allNodes: List<StoryNode> = StoryChapter1And2.nodes + StoryChapter3And4.nodes

    val nodeMap: Map<String, StoryNode> = allNodes.associateBy { it.id }

    val totalNodeCount: Int = allNodes.size
    val totalEndings: Int = allNodes.count { it.isEnding }
    val allCharacters: List<CharacterId> = CharacterId.entries

    fun getNode(nodeId: String): StoryNode {
        return nodeMap[nodeId] ?: nodeMap.getValue("ch1_morning_coffee")
    }
}
