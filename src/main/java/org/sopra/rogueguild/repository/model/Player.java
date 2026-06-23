package org.sopra.rogueguild.repository.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.sopra.rogueguild.view.components.SellResultView;

public class Player {
    private String name;
    private int gold;
    private List<Item> inventory = new ArrayList<>();
    private HashMap<ItemCategory, ArrayList<Item>> itemEquipped = new HashMap<>();
    private ArrayList<Item> equipedItems = new ArrayList<>();
    private ArrayList<Item> armorSlots = new ArrayList<>();
    private ArrayList<Item> bootsSlots = new ArrayList<>();
    private ArrayList<Item> helmetSlots = new ArrayList<>();
    private ArrayList<Item> weaponSlots = new ArrayList<>();

    public Player(String name, int gold) {
        setName(name);
        setGold(gold);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getGold() {
        return gold;
    }

    public void setGold(int gold) {
        this.gold = gold;
    }

    public List<Item> getInventory() {
        return this.inventory;
    }

    public void setInventory(List<Item> inventory) {
        this.inventory = inventory;
    }

    public HashMap<ItemCategory, ArrayList<Item>> getItemEquipped() {
        return this.itemEquipped;
    }

    public void setItemEquipped(HashMap<ItemCategory, ArrayList<Item>> itemEquipped) {
        this.itemEquipped = itemEquipped;
    }

    public ArrayList<Item> getEquipedItems() {
        return this.equipedItems;
    }

    public void setEquipedItems(ArrayList<Item> equipedItems) {
        this.equipedItems = equipedItems;
    }

    /**
     * Sums the given amount of gold to the players' budget. If the amount exceeds
     * 500, it sets it at 500 and prints a message.
     * 
     * @param gold
     */
    public void sumGold(int gold) {
        this.gold += gold;
        if (this.gold > 500) {
            this.gold = 500;
            System.out.println("[!] Has acumulado el máximo de ORO permitido. Te quedas con 500.");
        }
    }

    public void buy(Item item) {
        this.gold -= item.getPrice();
        this.inventory.add(item);
    }

    /**
     * Adds the item's basePrice to player's gold (deducting a 20% commission and
     * rounding to the nearest multiple of 5) and removes the item from player's
     * inventory. Then it calls the method to show a message to the player.
     * 
     * @param item item to add
     */
    public void sell(Item item) {
        int soldPrice = (int) Math.round(item.getBasePrice() * 0.8 / 5.0) * 5;
        SellResultView.showSellSuccess(item.getName(), soldPrice);
        sumGold(soldPrice);
        removeItem(item);
    }

    public void addItemToInventory(Item item) {
        inventory.add(item);
    }

    /**
     * Deletes the first occurence of the selected item from player's inventory if
     * exists.
     * 
     * @param item item to delete
     */
    public void removeItem(Item item) {
        inventory.remove(item);
    }

    /**
     * Moves an item from the player's inventory to a list, ready to be equipped.
     * 
     * @param item item to equip
     */
    public void addItemEquipped(Item item) {
        switch (item.getItemCategory()) {
            case ARMOR:
                if (this.armorSlots.size() == 0) {
                    this.armorSlots.add(item);
                    this.inventory.remove(item);
                    printItemEquippedMessage(item);
                } else if (this.armorSlots.size() == 1) {
                    addItemToInventory(this.armorSlots.get(0));
                    this.armorSlots.set(0, item);
                    this.inventory.remove(item);
                    printItemEquippedMessage(item);
                } else {
                    printItemErrorMessage();
                }
                break;

            case BOOTS:
                if (this.bootsSlots.size() == 0) {
                    this.bootsSlots.add(item);
                    this.inventory.remove(item);
                    printItemEquippedMessage(item);
                } else if (this.bootsSlots.size() == 1) {
                    addItemToInventory(this.bootsSlots.get(0));
                    this.bootsSlots.set(0, item);
                    this.inventory.remove(item);
                    printItemEquippedMessage(item);
                } else {
                    printItemErrorMessage();
                }
                break;

            case HELMET:
                if (this.helmetSlots.size() == 0) {
                    this.helmetSlots.add(item);
                    this.inventory.remove(item);
                    printItemEquippedMessage(item);
                } else if (this.helmetSlots.size() == 1) {
                    addItemToInventory(this.helmetSlots.get(0));
                    this.helmetSlots.set(0, item);
                    this.inventory.remove(item);
                    printItemEquippedMessage(item);
                } else {
                    printItemErrorMessage();
                }
                break;

            case WEAPON:
                if (this.weaponSlots.size() == 0) {
                    this.weaponSlots.add(item);
                    this.inventory.remove(item);
                    printItemEquippedMessage(item);
                } else if (this.weaponSlots.size() == 1) {
                    this.weaponSlots.add(item);
                    this.inventory.remove(item);
                    printItemEquippedMessage(item);
                } else if (this.weaponSlots.size() == 2) {
                    if (((Weapon) this.weaponSlots.get(0)).getDamage() == ((Weapon) this.weaponSlots.get(1))
                            .getDamage()
                            || ((Weapon) this.weaponSlots.get(0)).getDamage() < ((Weapon) this.weaponSlots.get(1))
                                    .getDamage()) {
                        addItemToInventory(this.weaponSlots.get(0));
                        this.weaponSlots.set(0, item);
                        this.inventory.remove(item);
                        printItemEquippedMessage(item);
                    } else {
                        addItemToInventory(this.weaponSlots.get(1));
                        this.weaponSlots.set(1, item);
                        this.inventory.remove(item);
                        printItemEquippedMessage(item);
                    }
                } else {
                    printItemErrorMessage();
                }
                break;
            default:
                printItemErrorMessage();
                break;
        }
        loadEquippedItems();
    }

    /**
     * Prints player's equipped items list.
     */
    public void printEquippedItems() {
        if (getEquipedItems().isEmpty()) {
            System.out.println("       | ░    No tienes objetos equipados.");
        } else {
            System.out.println("       | ░    Selecciona un objeto para desequipar:\n");
            int itemID = 1;
            for (Item item : getEquipedItems()) {
                System.out.println("       | ░    " + itemID + " || " + item.getName());
                itemID++;
            }
        }
    }

    /**
     * Allows to unequip an item from player's equipped list.
     * 
     * @param itemID ID of the item to unequip
     */
    public void unequipItems(int itemID) {
        Item selectedItem = getEquipedItems().get(itemID - 1);
        addItemToInventory(selectedItem);
        equipedItems.remove(selectedItem);
        switch (selectedItem.getItemCategory()) {
            case ARMOR -> armorSlots.remove(selectedItem);
            case BOOTS -> bootsSlots.remove(selectedItem);
            case HELMET -> helmetSlots.remove(selectedItem);
            case WEAPON -> weaponSlots.remove(selectedItem);
            default -> System.out.println("       | ░    Categoría del objeto desconocida.\n");
        }
        loadEquippedItems();
        printItemUneqquipedMessage(selectedItem);
    }

    /**
     * Loads the items on the lists to the general equipped list and the HashMap
     * equipped list.
     */
    public void loadEquippedItems() {
        equipedItems.clear();
        for (Item item : armorSlots) {
            equipedItems.add(item);
        }
        for (Item item : bootsSlots) {
            equipedItems.add(item);
        }
        for (Item item : helmetSlots) {
            equipedItems.add(item);
        }
        for (Item item : weaponSlots) {
            equipedItems.add(item);
        }
        itemEquipped.put(ItemCategory.ARMOR, armorSlots);
        itemEquipped.put(ItemCategory.BOOTS, bootsSlots);
        itemEquipped.put(ItemCategory.HELMET, helmetSlots);
        itemEquipped.put(ItemCategory.WEAPON, weaponSlots);
    }

    /**
     * Prints a message after equipping an item successfully.
     * 
     * @param item item equipped
     */
    public void printItemEquippedMessage(Item item) {
        System.out.println("       | ░    Te has equipado con: " + item.getName());
    }

    /**
     * Prints a message after unequipping an item successfully.
     * 
     * @param item item unequipped
     */
    public void printItemUneqquipedMessage(Item item) {
        System.out.println("       | ░    Has desequipado: " + item.getName());
    }

    /**
     * Prints a message if an item could not be equipped.
     */
    public void printItemErrorMessage() {
        System.out.println("[!] No se ha podido equipar el objeto.");
    }

}
