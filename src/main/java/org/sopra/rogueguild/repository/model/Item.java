package org.sopra.rogueguild.repository.model;

public abstract class Item {
    private String name;
    private int price;
    // Added basePrice attribute
    private final int basePrice;
    private ItemCategory category;

    public Item(String name, int price, ItemCategory category) {
        setName(name);
        setPrice(price);
        this.basePrice = this.price;
        setItemCategory(category);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public void setItemCategory(ItemCategory category) {
        this.category = category;
    }

    public ItemCategory getItemCategory() {
        return this.category;
    }

    public int getBasePrice() {
        return this.basePrice;
    }

    public String toString() {
        return name + " (" + price + " oro)";
    }
}
