package com.example.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.local.GameRepository
import com.example.data.story.StoryCatalog
import com.example.model.GameState
import com.example.model.GlitchLogEntry
import com.example.model.StoryChoice
import com.example.model.StoryNode
import com.example.model.TranscriptEntry
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class GameViewModel(
    private val repository: GameRepository
) : ViewModel() {

    val saveSlots: StateFlow<List<GameState>> = repository.observeSaveSlots()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000L),
            initialValue = emptyList()
        )

    private val _gameState = MutableStateFlow(GameState())
    val gameState: StateFlow<GameState> = _gameState.asStateFlow()

    val currentNode: StateFlow<StoryNode> = _gameState
        .map { StoryCatalog.getNode(it.currentNodeId) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.Eagerly,
            initialValue = StoryCatalog.getNode("ch1_morning_coffee")
        )

    private val _timedChoicesEnabled = MutableStateFlow(true)
    val timedChoicesEnabled: StateFlow<Boolean> = _timedChoicesEnabled.asStateFlow()

    private val _timerSecondsLeft = MutableStateFlow<Int?>(null)
    val timerSecondsLeft: StateFlow<Int?> = _timerSecondsLeft.asStateFlow()

    private val _timerTotalSeconds = MutableStateFlow<Int?>(null)
    val timerTotalSeconds: StateFlow<Int?> = _timerTotalSeconds.asStateFlow()

    private val _isTextRevealed = MutableStateFlow(false)
    val isTextRevealed: StateFlow<Boolean> = _isTextRevealed.asStateFlow()

    private val _telltaleToast = MutableStateFlow<String?>(null)
    val telltaleToast: StateFlow<String?> = _telltaleToast.asStateFlow()

    private val _isOverlayOpen = MutableStateFlow(false)

    private var timerJob: Job? = null
    private var toastJob: Job? = null

    fun setOverlayOpen(open: Boolean) {
        _isOverlayOpen.value = open
    }

    fun toggleTimedChoices(enabled: Boolean) {
        _timedChoicesEnabled.value = enabled
        if (!enabled) {
            timerJob?.cancel()
            _timerSecondsLeft.value = null
            _timerTotalSeconds.value = null
        } else {
            val node = currentNode.value
            if (_isTextRevealed.value && node.timedSeconds != null && !node.isEnding) {
                startTimerForNode(node)
            }
        }
    }

    fun markTextRevealed() {
        if (!_isTextRevealed.value) {
            _isTextRevealed.value = true
            val node = currentNode.value
            if (_timedChoicesEnabled.value && node.timedSeconds != null && !node.isEnding) {
                startTimerForNode(node)
            }
        }
    }

    fun startNewGame(slotId: Int) {
        timerJob?.cancel()
        _timerSecondsLeft.value = null
        _timerTotalSeconds.value = null
        _isTextRevealed.value = false
        val fresh = GameState(
            slotId = slotId,
            slotLabel = "Slot $slotId",
            updatedAtMillis = System.currentTimeMillis()
        )
        _gameState.value = fresh
        viewModelScope.launch {
            repository.saveGame(fresh)
        }
    }

    fun loadSlot(state: GameState) {
        timerJob?.cancel()
        _timerSecondsLeft.value = null
        _timerTotalSeconds.value = null
        _isTextRevealed.value = false
        _gameState.value = state
    }

    fun deleteSlot(slotId: Int) {
        viewModelScope.launch {
            repository.deleteSlot(slotId)
        }
    }

    fun selectChoice(choice: StoryChoice) {
        val current = _gameState.value
        val node = StoryCatalog.getNode(current.currentNodeId)
        if (!current.meetsRequirement(choice.requirement)) return

        timerJob?.cancel()
        _timerSecondsLeft.value = null
        _timerTotalSeconds.value = null

        val nextNode = StoryCatalog.getNode(choice.nextNodeId)

        val updatedInventory = current.inventory.toMutableList().apply {
            if (choice.consumeItemId != null) {
                remove(choice.consumeItemId)
            }
            if (choice.grantItemId != null && choice.grantItemId !in this) {
                add(choice.grantItemId)
            }
        }

        val updatedTrust = current.characterTrust.toMutableMap()
        val updatedAware = current.characterAware.toMutableMap()
        val updatedMemories = current.characterMemories.mapValues { it.value.toMutableList() }.toMutableMap()

        choice.relationshipDeltas.forEach { delta ->
            val charKey = delta.character.id
            val prevTrust = updatedTrust[charKey] ?: 50
            updatedTrust[charKey] = (prevTrust + delta.trustDelta).coerceIn(0, 100)
            if (delta.revealTruthToCharacter != null) {
                updatedAware[charKey] = delta.revealTruthToCharacter
            }
            if (!delta.memoryNote.isNullOrBlank()) {
                val list = updatedMemories.getOrPut(charKey) { mutableListOf() }
                list.add(delta.memoryNote)
            }
        }

        val updatedGlitchLogs = current.glitchLogs.toMutableList()
        if (node.glitchAnomaly != null && choice.glitchCategory != null) {
            updatedGlitchLogs.add(
                GlitchLogEntry(
                    anomalyId = node.glitchAnomaly.id,
                    anomalyTitle = node.glitchAnomaly.title,
                    signatureCode = node.glitchAnomaly.signatureCode,
                    actionTaken = choice.glitchCategory,
                    outcomeSummary = choice.codexOutcome ?: choice.label,
                    chapterTitle = node.chapter.title
                )
            )
        }

        val updatedHistory = current.history + TranscriptEntry(
            nodeId = node.id,
            nodeTitle = node.title,
            choiceLabel = choice.label,
            glitchAction = choice.glitchCategory
        )

        val nextState = current.copy(
            currentNodeId = nextNode.id,
            awareness = (current.awareness + choice.awarenessDelta).coerceIn(0, 100),
            composure = (current.composure + choice.composureDelta).coerceIn(0, 100),
            suspicion = (current.suspicion + choice.suspicionDelta).coerceIn(0, 100),
            truthScore = (current.truthScore + choice.truthExposureDelta).coerceIn(-100, 100),
            characterTrust = updatedTrust,
            characterAware = updatedAware,
            characterMemories = updatedMemories,
            inventory = updatedInventory,
            flags = current.flags + choice.setFlags,
            glitchLogs = updatedGlitchLogs,
            history = updatedHistory,
            visitedNodes = current.visitedNodes + nextNode.id,
            isCompleted = nextNode.isEnding,
            endingTitle = nextNode.endingTitle ?: current.endingTitle,
            updatedAtMillis = System.currentTimeMillis()
        )

        _isTextRevealed.value = false
        _gameState.value = nextState

        if (!choice.telltaleToast.isNullOrBlank()) {
            showToast(choice.telltaleToast)
        }

        viewModelScope.launch {
            repository.saveGame(nextState)
        }
    }

    fun dismissToast() {
        toastJob?.cancel()
        _telltaleToast.value = null
    }

    private fun showToast(message: String) {
        toastJob?.cancel()
        _telltaleToast.value = message
        toastJob = viewModelScope.launch {
            delay(3600L)
            _telltaleToast.value = null
        }
    }

    private fun startTimerForNode(node: StoryNode) {
        val total = node.timedSeconds ?: return
        timerJob?.cancel()
        _timerTotalSeconds.value = total
        _timerSecondsLeft.value = total

        timerJob = viewModelScope.launch {
            var remaining = total
            while (remaining > 0) {
                delay(1000L)
                if (!_isOverlayOpen.value) {
                    remaining -= 1
                    _timerSecondsLeft.value = remaining
                }
            }
            val fallbackChoice = node.choices.firstOrNull { it.id == node.timeoutChoiceId }
                ?: node.choices.lastOrNull()
            if (fallbackChoice != null && _gameState.value.currentNodeId == node.id) {
                selectChoice(fallbackChoice)
            }
        }
    }

    companion object {
        fun factory(repository: GameRepository): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return GameViewModel(repository) as T
                }
            }
    }
}
