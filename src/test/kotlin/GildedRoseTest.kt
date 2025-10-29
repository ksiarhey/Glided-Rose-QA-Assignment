package com.gildedrose

import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

internal class GildedRoseTest {

    @Nested
    inner class SellInValueDecrease {
        @Test
        fun foo() {
            val items = arrayOf(Item("foo", 2, 10))
            val app = GildedRose(items)
            app.updateQuality()

            assertEquals(1, app.items[0].sellIn)
        }

        @Test
        fun agedBrie() {
            val items = arrayOf(Item("Aged Brie", 2, 10))
            val app = GildedRose(items)
            app.updateQuality()

            assertEquals(1, app.items[0].sellIn)
        }

        @Test
        fun conjured() {
            val items = arrayOf(Item("Conjured", 2, 10))
            val app = GildedRose(items)
            app.updateQuality()

            assertEquals(1, app.items[0].sellIn)
        }

        @Test
        fun backstagePasses() {
            val items = arrayOf(Item("Backstage passes to a TAFKAL80ETC concert", 2, 10))
            val app = GildedRose(items)
            app.updateQuality()

            assertEquals(1, app.items[0].sellIn)
        }
    }

    @Test
    fun `quality value of normal items decreases`() {
        val items = arrayOf(Item("foo", 5, 1))
        val app = GildedRose(items)
        app.updateQuality()

        assertEquals(0, app.items[0].quality)
    }

    @Test
    fun `quality value of normal items decreases twice as fast when sellIn value is less then 0`() {
        val items = arrayOf(
            Item("foo", 2, 3),
            Item("foo", 1, 3),
            Item("foo", 0, 3)
        )
        val app = GildedRose(items)
        app.updateQuality()

        assertEquals(2, app.items[0].quality)
        assertEquals(2, app.items[1].quality)
        assertEquals(1, app.items[2].quality)
    }

    @Test
    fun `quality value is equal to or less than 50 and greater than or equal to 0`() {
        val items = arrayOf(
            Item("foo", 2, 52),
            Item("foo", 2, 51),
            Item("foo", 2, 50),

            Item("foo", 2, 19),

            Item("foo", 2, 2),
            Item("foo", 2, 1),
            Item("foo", 2, 0)
        )
        val app = GildedRose(items)
        app.updateQuality()

        assertEquals(50, app.items[0].quality)
        assertEquals(50, app.items[1].quality)
        assertEquals(49, app.items[2].quality)

        assertEquals(18, app.items[3].quality)

        assertEquals(1, app.items[4].quality)
        assertEquals(0, app.items[5].quality)
        assertEquals(0, app.items[6].quality)

    }

    @Test
    @Disabled("Blocked due to a bug in agedBrie test function")
    fun `quality value of aged brie increases`() {
        val items = arrayOf( Item("Aged Brie", 2, 3))
        val app = GildedRose(items)
        app.updateQuality()

        assertEquals(4, app.items[0].quality)
    }

    @Test
    fun `quality value for conjured items decreases twice as fast as for normal items`() {
        val items = arrayOf(
            Item("Conjured", 2, 50),
            Item("Conjured", -1, 50),
        )
        val app = GildedRose(items)
        app.updateQuality()

        assertEquals(48, app.items[0].quality)
        assertEquals(46, app.items[1].quality)
    }

    @Test
    fun `sellIn value of sulfuras remains tha same`() {
        val items = arrayOf(Item("Sulfuras, Hand of Ragnaros", 0, 80))
        val app = GildedRose(items)
        app.updateQuality()

        assertEquals(0, app.items[0].sellIn)
    }

    @Test
    fun `quality value of sulfuras is always 80`() {
        val items = arrayOf(
            Item("Sulfuras, Hand of Ragnaros", 0, 80),
            Item("Sulfuras, Hand of Ragnaros", 0, 50)

        )
        val app = GildedRose(items)
        app.updateQuality()

        assertEquals(80, app.items[0].quality)
        assertEquals(80, app.items[1].quality)
    }

    @Test
    fun `quality value of backstage passes increases`() {
        val items = arrayOf(Item("Backstage passes to a TAFKAL80ETC concert", 8, 21))
        val app = GildedRose(items)
        app.updateQuality()

        assertEquals(22, app.items[0].quality)
    }

    @Test
    @Disabled("Blocked due to a bug in `quality value of backstage passes increases` test function")
    fun `quality value of backstage passes increases by 2 when sellIn value is equal to or less than 10 and greater than or equal to 6`() {
        val items = arrayOf(
            Item("Backstage passes to a TAFKAL80ETC concert", 12, 2),
            Item("Backstage passes to a TAFKAL80ETC concert", 11, 2),
            Item("Backstage passes to a TAFKAL80ETC concert", 10, 2),

            Item("Backstage passes to a TAFKAL80ETC concert", 9, 2),

            Item("Backstage passes to a TAFKAL80ETC concert", 8, 2),
            Item("Backstage passes to a TAFKAL80ETC concert", 7, 2),
            Item("Backstage passes to a TAFKAL80ETC concert", 6, 2),
        )
        val app = GildedRose(items)
        app.updateQuality()

        assertEquals(3, app.items[0].quality)
        assertEquals(4, app.items[1].quality)
        assertEquals(4, app.items[2].quality)

        assertEquals(4, app.items[3].quality)

        assertEquals(4, app.items[4].quality)
        assertEquals(4, app.items[5].quality)
        assertEquals(5, app.items[6].quality)
    }

    @Test
    @Disabled("Blocked due to a bug in `quality value of backstage passes increases` test function")
    fun `quality value of backstage passes increases by 3 when sellIn value is equal to or less than 5 and greater than or equal to 0`() {
        val items = arrayOf(
            Item("Backstage passes to a TAFKAL80ETC concert", 7, 2),
            Item("Backstage passes to a TAFKAL80ETC concert", 6, 2),
            Item("Backstage passes to a TAFKAL80ETC concert", 5, 2),

            Item("Backstage passes to a TAFKAL80ETC concert", 4, 2),

            Item("Backstage passes to a TAFKAL80ETC concert", 2, 2),
            Item("Backstage passes to a TAFKAL80ETC concert", 1, 2),
            Item("Backstage passes to a TAFKAL80ETC concert", 0, 2),
        )
        val app = GildedRose(items)
        app.updateQuality()

        assertEquals(4, app.items[0].quality)
        assertEquals(5, app.items[1].quality)
        assertEquals(5, app.items[2].quality)

        assertEquals(5, app.items[3].quality)

        assertEquals(5, app.items[4].quality)
        assertEquals(5, app.items[5].quality)
        assertEquals(0, app.items[6].quality)
    }

    @Test
    @Disabled("Blocked due to a bug in `quality value of backstage passes increases` test function")
    fun `quality value of backstage passses drops to 0 when sellIn value is less than 0`() {
        val items = arrayOf(
            Item("Backstage passes to a TAFKAL80ETC concert", 2, 3),
            Item("Backstage passes to a TAFKAL80ETC concert", 1, 3),
            Item("Backstage passes to a TAFKAL80ETC concert", 0, 3)
        )
        val app = GildedRose(items)
        app.updateQuality()

        assertEquals(6, app.items[0].quality)
        assertEquals(6, app.items[1].quality)
        assertEquals(0, app.items[2].quality)
    }
}
