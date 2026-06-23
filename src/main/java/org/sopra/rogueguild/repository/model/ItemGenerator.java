package org.sopra.rogueguild.repository.model;

import java.util.ArrayList;
import java.util.Random;

import org.sopra.rogueguild.view.utils.RounderFive;

public class ItemGenerator {

    static final String[] weaponPrefixes = { "Espada", "Hacha", "Daga", "Lanza", "Mandoble", "Arco", "Maza", "Bastón" };
    static final String[] armorPrefixes = { "Armadura", "Cota", "Peto", "Coraza", "Malla" };
    static final String[] bootsPrefixes = { "Botas", "Grebas", "Sandalias", "Escarpines" };
    static final String[] helmetPrefixes = { "Yelmo", "Casco", "Celada", "Capucha", "Visera" };
    static final String[] potionPrefixes = { "Poción", "Elixir", "Brebaje", "Ungüento", "Tintura" };
    static final String[] othersPrefixes = { "Piedra preciosa", "Metal" };

    static final String[] sufixes = { "de fuego", "de hielo", "del rayo", "de la tormenta", "de la sombra", "de la luz",
            "de hierro", "de plata", "de obsidiana", "de acero rúnico", "de bronce antiguo", "del dragón",
            "del fénix", "del caos", "del vacío", "del alba", "de la luna", "del norte", "de las ruinas",
            "del bosque maldito", "de las profundidades", "de la montaña" };

    static ArrayList<String> createdNames = new ArrayList<>();
    static int possibleCombinations = ((weaponPrefixes.length + armorPrefixes.length + bootsPrefixes.length
            + helmetPrefixes.length + potionPrefixes.length + othersPrefixes.length) * sufixes.length);

    public static ArrayList<String> getCreatedNames() {
        return createdNames;
    }

    public void setCreatedNames(ArrayList<String> newCreatedNames) {
        createdNames = newCreatedNames;
    }

    public static int getPossibleCombinations() {
        return possibleCombinations;
    }

    /**
     * Returns a random Item based on each category's conditions.
     * 
     * @return an Item
     */
    public static Item generateItem() {
        ItemCategory itemCategory = ItemGenerator.itemCategorySelector();
        String itemName = itemNameGenerator(itemCategory);
        createdNames.add(itemName);

        int itemPrice = itemBasePriceGenerator(itemCategory);
        Item newItem;

        switch (itemCategory) {
            case ARMOR -> {
                newItem = new Armor(itemName, itemPrice, RounderFive.roundToFive(new Random().nextInt(5, 21)));
                return newItem;
            }
            case BOOTS -> {
                newItem = new Boots(itemName, itemPrice);
                return newItem;
            }
            case HELMET -> {
                newItem = new Helmet(itemName, itemPrice);
                return newItem;
            }
            case OTHERS -> {
                newItem = new Others(itemName, itemPrice);
                return newItem;
            }
            case POTION -> {
                newItem = new Potion(itemName, itemPrice);
                return newItem;
            }
            case WEAPON -> {
                newItem = new Weapon(itemName, itemPrice, RounderFive.roundToFive(new Random().nextInt(5, 21)));
                return newItem;
            }
            default -> {
                newItem = null;
                return newItem;
            }
        }
    }

    /**
     * Returns an Item from a chosen category.
     * 
     * @param itemCategorySelected category of the item we want to create
     * @return an Item
     */
    public static Item generateItem(ItemCategory itemCategorySelected) {
        ItemCategory itemCategory = itemCategorySelected;
        String itemName = itemNameGenerator(itemCategory);
        createdNames.add(itemName);
        int itemPrice = itemBasePriceGenerator(itemCategory);
        Item newItem;

        switch (itemCategory) {
            case ARMOR -> {
                newItem = new Armor(itemName, itemPrice, RounderFive.roundToFive(new Random().nextInt(5, 21)));
                return newItem;
            }
            case BOOTS -> {
                newItem = new Boots(itemName, itemPrice);
                return newItem;
            }
            case HELMET -> {
                newItem = new Helmet(itemName, itemPrice);
                return newItem;
            }
            case OTHERS -> {
                newItem = new Others(itemName, itemPrice);
                return newItem;
            }
            case POTION -> {
                newItem = new Potion(itemName, itemPrice);
                return newItem;
            }
            case WEAPON -> {
                newItem = new Weapon(itemName, itemPrice, RounderFive.roundToFive(new Random().nextInt(5, 21)));
                return newItem;
            }
            default -> {
                newItem = null;
                return newItem;
            }
        }
    }

    /**
     * Returns a random, valid name for an item.
     * 
     * @param itemCategory category to select the item's name prefix from
     * @return a random name for an item
     */
    public static String itemNameGenerator(ItemCategory itemCategory) {

        String[] itemPrefixes = { "" };
        String itemName = "";
        switch (itemCategory) {
            case ARMOR -> itemPrefixes = armorPrefixes;
            case BOOTS -> itemPrefixes = bootsPrefixes;
            case HELMET -> itemPrefixes = helmetPrefixes;
            case OTHERS -> itemPrefixes = othersPrefixes;
            case POTION -> itemPrefixes = potionPrefixes;
            case WEAPON -> itemPrefixes = weaponPrefixes;
        }

        int prefixIndex = new Random().nextInt(itemPrefixes.length);
        int sufixIndex = new Random().nextInt(sufixes.length);
        itemName = itemPrefixes[prefixIndex] + " " + sufixes[sufixIndex];

        if (createdNames.contains(itemName)) {
            return ItemGenerator.itemNameGenerator(itemCategory);
        }
        return itemName;
    }

    /**
     * Returns a random category to create an item. There's a 5% of chances the
     * category selected is OTHERS.
     * 
     * @return a random item category from the list
     */
    public static ItemCategory itemCategorySelector() {
        Random random = new Random();

        int chancesCategoryOthers = random.nextInt(1, 101);
        if (chancesCategoryOthers < 6) {
            return ItemCategory.OTHERS;
        }

        int categoryIndex = random.nextInt((ItemCategory.values().length) - 1);
        return ItemCategory.values()[categoryIndex];
    }

    /**
     * Returns a random price for an item based on the given ItemCategory. The price
     * is rounded to its closest multiple of 5. If the category is OTHERS, the price
     * remains 0.
     * 
     * @param itemCategory given category. The returned price will respect this
     *                     category's range.
     * @return a random price for an item
     */
    public static int itemBasePriceGenerator(ItemCategory itemCategory) {
        int priceRange;
        int itemBasePrice = 0;
        switch (itemCategory) {
            case ARMOR -> {
                priceRange = new Random().nextInt(50, 201);
                itemBasePrice = RounderFive.roundToFive(priceRange);
            }
            case BOOTS -> {
                priceRange = new Random().nextInt(20, 101);
                itemBasePrice = RounderFive.roundToFive(priceRange);
            }
            case HELMET -> {
                priceRange = new Random().nextInt(20, 151);
                itemBasePrice = RounderFive.roundToFive(priceRange);
            }
            case OTHERS -> {
                priceRange = new Random().nextInt(250, 301);
                itemBasePrice = RounderFive.roundToFive(priceRange);
            }
            case POTION -> {
                priceRange = new Random().nextInt(10, 41);
                itemBasePrice = RounderFive.roundToFive(priceRange);
            }
            case WEAPON -> {
                priceRange = new Random().nextInt(100, 301);
                itemBasePrice = RounderFive.roundToFive(priceRange);
            }
        }
        return itemBasePrice;
    }

}
