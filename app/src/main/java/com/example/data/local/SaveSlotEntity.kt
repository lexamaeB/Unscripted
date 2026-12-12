package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "save_slots")
data class SaveSlotEntity(
    @PrimaryKey val slotId: Int,
    val slotLabel: String,
    val chapterTitle: String,
    val nodeTitle: String,
    val currentNodeId: String,
    val awareness: Int,
    val composure: Int,
    val suspicion: Int,
    val truthScore: Int,
    val isCompleted: Boolean,
    val endingTitle: String?,
    val payloadJson: String,
    val updatedAtMillis: Long
)
