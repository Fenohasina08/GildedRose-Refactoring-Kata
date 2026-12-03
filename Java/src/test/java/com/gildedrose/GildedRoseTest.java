package com.gildedrose;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GildedRoseTest {

    private Item createItem(String name, int sellIn, int quality) {
        return new Item(name, sellIn, quality);
    }

    private void update(Item item) {
        GildedRose app = new GildedRose(new Item[]{item});
        app.updateQuality();
    }

    @Test
    void normalItemLosesOneQualityPerDay() {
        Item item = createItem("Normal", 10, 20);

        update(item);

        assertEquals(19, item.quality);
        assertEquals(9, item.sellIn);
    }

    @Test
    void normalItemLosesTwoQualityAfterExpiration() {
        Item item = createItem("Normal", 0, 20);

        update(item);

        assertEquals(18, item.quality);
        assertEquals(-1, item.sellIn);
    }

    @Test
    void qualityCannotBecomeNegative() {
        Item item = createItem("Normal", 5, 0);

        update(item);

        assertEquals(0, item.quality);
    }

    @Test
    void agedBrieIncreasesQuality() {
        Item item = createItem("Aged Brie", 10, 20);

        update(item);

        assertEquals(21, item.quality);
    }

    @Test
    void agedBrieIncreasesTwiceAfterExpiration() {
        Item item = createItem("Aged Brie", 0, 20);

        update(item);

        assertEquals(22, item.quality);
    }

    @Test
    void qualityCannotExceedFifty() {
        Item item = createItem("Aged Brie", 10, 50);

        update(item);

        assertEquals(50, item.quality);
    }

    @Test
    void backstagePassIncreasesOneQualityWhenMoreThanTenDays() {
        Item item = createItem(
            "Backstage passes to a TAFKAL80ETC concert",
            15, 20
        );

        update(item);

        assertEquals(21, item.quality);
    }

    @Test
    void backstagePassIncreasesTwoQualityAtTenDays() {
        Item item = createItem(
            "Backstage passes to a TAFKAL80ETC concert",
            10, 20
        );

        update(item);

        assertEquals(22, item.quality);
    }

    @Test
    void backstagePassIncreasesThreeQualityAtFiveDays() {
        Item item = createItem(
            "Backstage passes to a TAFKAL80ETC concert",
            5, 20
        );

        update(item);

        assertEquals(23, item.quality);
    }

    @Test
    void backstagePassQualityBecomesZeroAfterConcert() {
        Item item = createItem(
            "Backstage passes to a TAFKAL80ETC concert",
            0, 40
        );

        update(item);

        assertEquals(0, item.quality);
    }

    @Test
    void backstagePassCannotExceedFifty() {
        Item item = createItem(
            "Backstage passes to a TAFKAL80ETC concert",
            5, 49
        );

        update(item);

        assertEquals(50, item.quality);
    }

    @Test
    void sulfurasNeverChanges() {
        Item item = createItem(
            "Sulfuras, Hand of Ragnaros",
            0, 80
        );

        update(item);

        assertEquals(80, item.quality);
        assertEquals(0, item.sellIn);
    }

    @Test
    void conjuredItemLosesTwoQualityPerDay() {
        Item item = createItem("Conjured Mana Cake", 10, 20);

        update(item);

        assertEquals(18, item.quality);
        assertEquals(9, item.sellIn);
    }

    @Test
    void conjuredItemLosesFourQualityAfterExpiration() {
        Item item = createItem("Conjured Mana Cake", 0, 20);

        update(item);

        assertEquals(16, item.quality);
    }

    @Test
    void conjuredQualityCannotBecomeNegative() {
        Item item = createItem("Conjured Mana Cake", 5, 1);

        update(item);

        assertEquals(0, item.quality);
    }
}
