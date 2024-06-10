package com.gildedrose

data class Item(
    @JvmField
    var name: String,
    @JvmField
    var sellIn: Int,
    @JvmField
    var quality: Int
) {
    fun asState(): ItemState = ItemState(this)

    fun isExpired(): Boolean = sellIn <= 0

    override fun toString(): String {
        return "Item(name='$name', sellIn=$sellIn, quality=$quality)"
    }
}
