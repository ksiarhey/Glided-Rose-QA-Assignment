package com.gildedrose

/**
 * Given an [ItemState], mutate it and return a new [ItemState].
 */
interface ItemMutator {
    fun apply(item: ItemState): ItemState
}

/** Returns a new [ItemState] with an adjusted [ItemState.sellIn]. */
class SellInMutator(
    private val delta: Int,
) : ItemMutator {

    override fun apply(item: ItemState): ItemState {
        return item.copy(sellIn = item.sellIn + delta)
    }
}

/** Returns a new [ItemState] with an adjusted [ItemState.quality]. */
class QualityMutator(
    private val range: IntRange,
    val qualityDeltaProvider: (item: ItemState) -> Int
) : ItemMutator {

    override fun apply(item: ItemState): ItemState {
        val delta = qualityDeltaProvider(item)
        val newQuality = (item.quality + delta).coerceIn(range)
        return item.copy(quality = newQuality)
    }
}

/** Select between different [ItemMutator]s, based on an [ItemState]. */
class ConstantQualityMutator(
    private val constantQuality: Int
) : ItemMutator {

    override fun apply(item: ItemState): ItemState {
        return item.copy(quality = constantQuality)
    }
}
