package com.gildedrose

/**
 * Defines how a specific instance of an [ItemState] should be handled.
 */
abstract class ItemHandler {
    abstract fun apply(item: ItemState): ItemState
}

/** Regular, non-legendary, items have a valid range of 0 to 50 (inclusive). */
private val regularItemValidRange = 0..50

/** > "Conjured" items degrade in Quality twice as fast as normal items */
object RegularItemHandler : ItemHandler() {

    private val sellInMutator = SellInMutator(-1)
    private val qualityMutator = QualityMutator(regularItemValidRange) { item ->
        if (item.isExpired) -2 else -1
    }

    override fun apply(item: ItemState): ItemState {
        return sellInMutator.apply(qualityMutator.apply(item))
    }
}


/** > "Conjured" items degrade in Quality twice as fast as normal items */
object AgedItemHandler : ItemHandler() {

    private val qualityMutator = QualityMutator(regularItemValidRange) { item ->
        if (item.isExpired) -4 else -2
    }

    override fun apply(item: ItemState): ItemState {
        return qualityMutator.apply(item)
    }
}


/** > "Conjured" items degrade in Quality twice as fast as normal items */
object ConjuredItemHandler : ItemHandler() {

    private val sellInMutator = SellInMutator(-1)
    private val qualityMutator = QualityMutator(regularItemValidRange) { item ->
        if (item.isExpired) -4 else -2
    }

    override fun apply(item: ItemState): ItemState {
        return sellInMutator.apply(qualityMutator.apply(item))
    }
}


/** > "Sulfuras", being a legendary item, never has to be sold or decreases in Quality */
object LegendaryItemHandler : ItemHandler() {

    private val qualityMutator = ConstantQualityMutator(80)

    override fun apply(item: ItemState): ItemState {
        return qualityMutator.apply(item)
    }
}


/**
 * > "Backstage passes", like aged brie, increases in Quality as its SellIn value approaches;
 * >
 * > Quality
 * > * increases by 2 when there are 10 days or less
 * > * and by 3 when there are 5 days or less
 * > * but drops to 0 after the concert
 *
 * Set quality to 0 if the item is expired, else it will mutate.
 */
object TicketItemHandler : ItemHandler() {

    private val sellInMutator = SellInMutator(-1)

    private val expiredMutator = ConstantQualityMutator(0)
    private val nonExpiredMutator = QualityMutator(regularItemValidRange) { item ->
        when {
            item.sellIn <= 5 -> 3
            item.sellIn <= 10 -> 1
            else -> 0
        }
    }

    override fun apply(item: ItemState): ItemState {

        if (item.isExpired) {
            expiredMutator.apply(item)
        } else {
            nonExpiredMutator.apply(item)
        }

        return sellInMutator.apply(item)
    }
}
