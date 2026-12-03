package com.gildedrose;

class GildedRose {

    Item[] items;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void updateQuality() {
        for (Item item : items) {

            // Sulfuras ne change jamais
            if (isSulfuras(item)) {
                continue;
            }

            // Appliquer les règles du produit
            if (isBackstagePass(item)) {
                updateBackstagePass(item);
            } else if (isAgedBrie(item)) {
                updateAgedBrie(item);
            } else if (isConjured(item)) {
                updateConjured(item);
            } else {
                updateNormalItem(item);
            }

            // Diminuer le nombre de jours restants
            item.sellIn--;

            // Limiter la qualité entre 0 et 50
            item.quality = Math.max(0, Math.min(50, item.quality));
        }
    }

    // Vérifier les types de produits

    private boolean isSulfuras(Item item) {
        return item.name.equals("Sulfuras, Hand of Ragnaros");
    }

    private boolean isAgedBrie(Item item) {
        return item.name.equals("Aged Brie");
    }

    private boolean isBackstagePass(Item item) {
        return item.name.equals(
            "Backstage passes to a TAFKAL80ETC concert"
        );
    }

    private boolean isConjured(Item item) {
        return item.name.startsWith("Conjured");
    }

    // Produit normal

    private void updateNormalItem(Item item) {
        int decrease = item.sellIn <= 0 ? 2 : 1;
        item.quality -= decrease;
    }

    // Aged Brie

    private void updateAgedBrie(Item item) {
        int increase = item.sellIn <= 0 ? 2 : 1;
        item.quality += increase;
    }

    // Backstage passes

    private void updateBackstagePass(Item item) {

        if (item.sellIn <= 0) {
            item.quality = 0;

        } else if (item.sellIn <= 5) {
            item.quality += 3;

        } else if (item.sellIn <= 10) {
            item.quality += 2;

        } else {
            item.quality += 1;
        }
    }

    // Conjured

    private void updateConjured(Item item) {
        int decrease = item.sellIn <= 0 ? 4 : 2;
        item.quality -= decrease;
    }
}
