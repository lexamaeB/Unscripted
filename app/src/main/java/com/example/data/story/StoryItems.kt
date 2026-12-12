package com.example.data.story

import com.example.model.InventoryItem

object StoryItems {
    val allItems: Map<String, InventoryItem> = listOf(
        InventoryItem(
            id = "item_receipt",
            name = "Thermal Receipt #0000",
            tag = "ARTIFACT",
            description = "A warm receipt printed inside your kitchen sink. Lists your morning thoughts as 'RENDERED_OK'."
        ),
        InventoryItem(
            id = "item_metro_pass",
            name = "Corrupted Metro Pass",
            tag = "HARDWARE",
            description = "A transit card humming at 60Hz after passing through frozen rain. Bypasses electronic locks."
        ),
        InventoryItem(
            id = "item_debug_slip",
            name = "Archive 4B Debug Slip",
            tag = "CREDENTIAL",
            description = "A translucent diagnostic strip stamped UNIT_4412 // CHECKSUM VALID. Useful during system audits."
        ),
        InventoryItem(
            id = "item_keycard",
            name = "Marcus's Copper Keycard",
            tag = "ACCESS",
            description = "An unindexed maintenance key that opens Meridian Tower's restricted roof relay."
        )
    ).associateBy { it.id }

    fun getItem(id: String): InventoryItem? = allItems[id]
}
