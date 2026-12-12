package com.example.data.local

import com.example.data.story.StoryCatalog
import com.example.model.GameState
import com.example.model.GlitchCategory
import com.example.model.GlitchLogEntry
import com.example.model.TranscriptEntry
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.json.JSONArray
import org.json.JSONObject

class GameRepository(private val saveSlotDao: SaveSlotDao) {

    fun observeSaveSlots(): Flow<List<GameState>> =
        saveSlotDao.observeAllSlots().map { entities ->
            entities.mapNotNull { runCatching { it.toGameState() }.getOrNull() }
        }

    suspend fun loadSlot(slotId: Int): GameState? {
        val entity = saveSlotDao.getSlot(slotId) ?: return null
        return runCatching { entity.toGameState() }.getOrNull()
    }

    suspend fun saveGame(state: GameState) {
        val node = StoryCatalog.getNode(state.currentNodeId)
        val entity = SaveSlotEntity(
            slotId = state.slotId,
            slotLabel = state.slotLabel,
            chapterTitle = node.chapter.title,
            nodeTitle = node.title,
            currentNodeId = state.currentNodeId,
            awareness = state.awareness,
            composure = state.composure,
            suspicion = state.suspicion,
            truthScore = state.truthScore,
            isCompleted = state.isCompleted,
            endingTitle = state.endingTitle,
            payloadJson = encodePayload(state),
            updatedAtMillis = System.currentTimeMillis()
        )
        saveSlotDao.upsertSlot(entity)
    }

    suspend fun deleteSlot(slotId: Int) {
        saveSlotDao.deleteSlot(slotId)
    }

    private fun encodePayload(state: GameState): String {
        val root = JSONObject()
        root.put("characterTrust", JSONObject(state.characterTrust))
        root.put("characterAware", JSONObject(state.characterAware))

        val memoriesObj = JSONObject()
        state.characterMemories.forEach { (charId, list) ->
            memoriesObj.put(charId, JSONArray(list))
        }
        root.put("characterMemories", memoriesObj)
        root.put("inventory", JSONArray(state.inventory))
        root.put("flags", JSONArray(state.flags.toList()))
        root.put("visitedNodes", JSONArray(state.visitedNodes.toList()))

        val glitchArr = JSONArray()
        state.glitchLogs.forEach { entry ->
            glitchArr.put(
                JSONObject().apply {
                    put("anomalyId", entry.anomalyId)
                    put("anomalyTitle", entry.anomalyTitle)
                    put("signatureCode", entry.signatureCode)
                    put("actionTaken", entry.actionTaken.name)
                    put("outcomeSummary", entry.outcomeSummary)
                    put("chapterTitle", entry.chapterTitle)
                }
            )
        }
        root.put("glitchLogs", glitchArr)

        val historyArr = JSONArray()
        state.history.forEach { item ->
            historyArr.put(
                JSONObject().apply {
                    put("nodeId", item.nodeId)
                    put("nodeTitle", item.nodeTitle)
                    put("choiceLabel", item.choiceLabel)
                    if (item.glitchAction != null) {
                        put("glitchAction", item.glitchAction.name)
                    }
                }
            )
        }
        root.put("history", historyArr)
        return root.toString()
    }

    private fun SaveSlotEntity.toGameState(): GameState {
        val root = JSONObject(payloadJson)

        val trustMap = mutableMapOf<String, Int>()
        val trustObj = root.optJSONObject("characterTrust")
        if (trustObj != null) {
            val keys = trustObj.keys()
            while (keys.hasNext()) {
                val key = keys.next()
                trustMap[key] = trustObj.optInt(key, 50)
            }
        }

        val awareMap = mutableMapOf<String, Boolean>()
        val awareObj = root.optJSONObject("characterAware")
        if (awareObj != null) {
            val keys = awareObj.keys()
            while (keys.hasNext()) {
                val key = keys.next()
                awareMap[key] = awareObj.optBoolean(key, false)
            }
        }

        val memoriesMap = mutableMapOf<String, List<String>>()
        val memObj = root.optJSONObject("characterMemories")
        if (memObj != null) {
            val keys = memObj.keys()
            while (keys.hasNext()) {
                val key = keys.next()
                val arr = memObj.optJSONArray(key) ?: JSONArray()
                val items = (0 until arr.length()).mapNotNull { arr.optString(it).takeIf { s -> s.isNotBlank() } }
                memoriesMap[key] = items
            }
        }

        val inventoryArr = root.optJSONArray("inventory") ?: JSONArray()
        val inventory = (0 until inventoryArr.length()).mapNotNull { inventoryArr.optString(it).takeIf { s -> s.isNotBlank() } }

        val flagsArr = root.optJSONArray("flags") ?: JSONArray()
        val flags = (0 until flagsArr.length()).mapNotNull { flagsArr.optString(it).takeIf { s -> s.isNotBlank() } }.toSet()

        val visitedArr = root.optJSONArray("visitedNodes") ?: JSONArray()
        val visitedNodes = (0 until visitedArr.length()).mapNotNull { visitedArr.optString(it).takeIf { s -> s.isNotBlank() } }.toSet()

        val glitchArr = root.optJSONArray("glitchLogs") ?: JSONArray()
        val glitchLogs = (0 until glitchArr.length()).mapNotNull { idx ->
            val obj = glitchArr.optJSONObject(idx) ?: return@mapNotNull null
            val action = GlitchCategory.entries.firstOrNull { it.name == obj.optString("actionTaken") }
                ?: GlitchCategory.IGNORE
            GlitchLogEntry(
                anomalyId = obj.optString("anomalyId"),
                anomalyTitle = obj.optString("anomalyTitle"),
                signatureCode = obj.optString("signatureCode"),
                actionTaken = action,
                outcomeSummary = obj.optString("outcomeSummary"),
                chapterTitle = obj.optString("chapterTitle")
            )
        }

        val historyArr = root.optJSONArray("history") ?: JSONArray()
        val history = (0 until historyArr.length()).mapNotNull { idx ->
            val obj = historyArr.optJSONObject(idx) ?: return@mapNotNull null
            val glitchAction = GlitchCategory.entries.firstOrNull { it.name == obj.optString("glitchAction") }
            TranscriptEntry(
                nodeId = obj.optString("nodeId"),
                nodeTitle = obj.optString("nodeTitle"),
                choiceLabel = obj.optString("choiceLabel"),
                glitchAction = glitchAction
            )
        }

        return GameState(
            slotId = slotId,
            slotLabel = slotLabel,
            currentNodeId = currentNodeId,
            awareness = awareness,
            composure = composure,
            suspicion = suspicion,
            truthScore = truthScore,
            characterTrust = trustMap.ifEmpty { GameState().characterTrust },
            characterAware = awareMap.ifEmpty { GameState().characterAware },
            characterMemories = memoriesMap,
            inventory = inventory,
            flags = flags,
            glitchLogs = glitchLogs,
            history = history,
            visitedNodes = visitedNodes.ifEmpty { setOf(currentNodeId) },
            isCompleted = isCompleted,
            endingTitle = endingTitle,
            updatedAtMillis = updatedAtMillis
        )
    }
}
