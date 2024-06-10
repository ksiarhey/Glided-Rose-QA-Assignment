package com.gildedrose

class GildedRose(
    val items: Array<Item>,
) {

    fun updateQuality() {
        items.forEach { item ->
            val update = getUpdatedItem(item.asState())
            applyUpdate(item, update)
        }
    }

    private fun applyUpdate(item: Item, update: ItemState) {
        item.name = update.name
        item.sellIn = update.sellIn
        item.quality = update.quality
    }

    private fun getUpdatedItem(item: ItemState): ItemState {
        return getHandler(item).apply(item)
    }

    /** Fetching a [ItemHandler] for [item]. */
    private fun getHandler(item: ItemState): ItemHandler {
        val item = Item(item.name, item.sellIn, item.quality)

        return when {
            item.name.startsWith("Conjured") -> ConjuredItemHandler
            item.name == "Backstage passes to a TAFKAL80ETC concert" -> TicketItemHandler
            item.name == "Sulfuras, Hand of Ragnaros" -> LegendaryItemHandler
            item.name == "Aged Brie" -> AgedItemHandler
            else -> RegularItemHandler
        }
    }
}
