package com.gildedrose

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource

internal class GildedRoseTest {
    private fun runOneDay(item: Item): Item {
        val items = arrayOf(item)
        val app = GildedRose(items)
        app.updateQuality()
        return app.items[0]
    }

    private fun runDays(item: Item, days: Int): Item {
        val items = arrayOf(item)
        val app = GildedRose(items)
        repeat(days) { app.updateQuality() }
        return app.items[0]
    }

    // -------------------------
    // Core system rules
    // -------------------------

    @Test
    fun `sellIn decreases each day for regular items`() {
        val updated = runOneDay(Item("+5 Dexterity Vest", sellIn = 10, quality = 20))
        assertEquals(9, updated.sellIn)
    }

    @ParameterizedTest
    @CsvSource(
        "Elixir of the Mongoose, 5, 0",
        "Conjured Mana Cake, 3, 0",
        "Aged Brie, 2, 0",
        "Backstage passes to a TAFKAL80ETC concert, 15, 0",
    )
    fun `quality is never negative`(name: String, sellIn: Int, quality: Int) {
        val updated = runOneDay(Item(name, sellIn = sellIn, quality = quality))
        assertEquals(0, updated.quality)
    }

    @ParameterizedTest
    @CsvSource(
        "Elixir of the Mongoose, 5, 50",
        "Aged Brie, 2, 50",
        "Backstage passes to a TAFKAL80ETC concert, 10, 50",
    )
    fun `quality never exceeds fifty for non legendary items`(name: String, sellIn: Int, quality: Int) {
        val updated = runOneDay(Item(name, sellIn = sellIn, quality = quality))
        assertEquals(50, updated.quality)
    }

    @ParameterizedTest
    @CsvSource(
        "0, 80",
        "-1, 80",
        "10, 80",
    )
    fun `Sulfuras never changes in quality or sellIn`(sellIn: Int, quality: Int) {
        val updated = runOneDay(Item("Sulfuras, Hand of Ragnaros", sellIn = sellIn, quality = quality))
        assertEquals(sellIn, updated.sellIn)
        assertEquals(80, updated.quality)
        assertEquals("Sulfuras, Hand of Ragnaros", updated.name)
    }

    // -------------------------
    // Regular items
    // -------------------------

    @Test
    fun `regular items decrease in quality by one before sell date`() {
        val updated = runOneDay(Item("Elixir of the Mongoose", sellIn = 5, quality = 7))
        assertEquals(4, updated.sellIn)
        assertEquals(6, updated.quality)
    }

    @Test
    fun `regular items decrease in quality twice as fast after sell date`() {
        val updated = runOneDay(Item("Elixir of the Mongoose", sellIn = -1, quality = 7))
        assertEquals(-2, updated.sellIn)
        assertEquals(5, updated.quality)
    }

    // -------------------------
    // Aged Brie
    // -------------------------

    @Test
    fun `Aged Brie increases in quality over time`() {
        val updated = runOneDay(Item("Aged Brie", sellIn = 2, quality = 0))
        assertEquals(1, updated.sellIn)
        assertEquals(1, updated.quality)
    }

    @Test
    fun `Aged Brie increases in quality faster after sell date`() {
        val updated = runOneDay(Item("Aged Brie", sellIn = -1, quality = 10))
        assertEquals(-2, updated.sellIn)
        assertEquals(12, updated.quality)
    }

    // -------------------------
    // Backstage passes
    // -------------------------

    @Test
    fun `Backstage passes increase in quality when more than ten days remain`() {
        val updated = runOneDay(Item("Backstage passes to a TAFKAL80ETC concert", sellIn = 15, quality = 20))
        assertEquals(14, updated.sellIn)
        assertEquals(21, updated.quality)
    }

    @Test
    fun `Backstage passes increase in quality faster when ten days or less remain`() {
        val updated = runOneDay(Item("Backstage passes to a TAFKAL80ETC concert", sellIn = 10, quality = 20))
        assertEquals(9, updated.sellIn)
        assertEquals(22, updated.quality)
    }

    @Test
    fun `Backstage passes increase in quality fastest when five days or less remain`() {
        val updated = runOneDay(Item("Backstage passes to a TAFKAL80ETC concert", sellIn = 5, quality = 20))
        assertEquals(4, updated.sellIn)
        assertEquals(23, updated.quality)
    }

    @Test
    fun `Backstage passes drop to zero quality after the concert`() {
        val updated = runOneDay(Item("Backstage passes to a TAFKAL80ETC concert", sellIn = -1, quality = 20))
        assertEquals(-2, updated.sellIn)
        assertEquals(0, updated.quality)
    }

    @Test
    fun `Backstage passes never exceed maximum quality`() {
        val updated = runOneDay(
            Item("Backstage passes to a TAFKAL80ETC concert", sellIn = 10, quality = 49)
        )
        assertEquals(9, updated.sellIn)
        assertEquals(50, updated.quality)
    }

    // -------------------------
    // Conjured items
    // -------------------------

    @Test
    fun `conjured items degrade twice as fast before sell date`() {
        val updated = runOneDay(Item("Conjured Mana Cake", sellIn = 3, quality = 6))
        assertEquals(2, updated.sellIn)
        assertEquals(4, updated.quality)
    }

    @Test
    fun `conjured items degrade twice as fast after sell date`() {
        val updated = runOneDay(Item("Conjured Mana Cake", sellIn = -1, quality = 6))
        assertEquals(-2, updated.sellIn)
        assertEquals(2, updated.quality)
    }

    // -------------------------
    // Boundary semantics
    // -------------------------

    @Test
    fun `regular items use normal degradation rate on sell date`() {
        val updated = runOneDay(Item("Elixir of the Mongoose", sellIn = 0, quality = 7))
        assertEquals(-1, updated.sellIn)
        assertEquals(6, updated.quality)
    }

    @Test
    fun `conjured items use normal degradation rate on sell date`() {
        val updated = runOneDay(Item("Conjured Mana Cake", sellIn = 0, quality = 6))
        assertEquals(-1, updated.sellIn)
        assertEquals(4, updated.quality)
    }

    @Test
    fun `Aged Brie uses normal growth rate on sell date`() {
        val updated = runOneDay(Item("Aged Brie", sellIn = 0, quality = 10))
        assertEquals(-1, updated.sellIn)
        assertEquals(11, updated.quality)
    }

    // Small multi-day sanity check

    @Test
    fun `regular items degrade consistently across multiple days`() {
        val updated = runDays(Item("Elixir of the Mongoose", sellIn = 2, quality = 7), days = 2)
        assertEquals(0, updated.sellIn)
        assertEquals(5, updated.quality)
    }
}