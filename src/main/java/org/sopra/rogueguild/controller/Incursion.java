package org.sopra.rogueguild.controller;

import java.util.Random;

import org.sopra.rogueguild.repository.model.Item;
import org.sopra.rogueguild.repository.model.ItemGenerator;
import org.sopra.rogueguild.view.utils.RounderFive;

public class Incursion {

    private Integer goldReward;
    private Item itemReward;
    private String description;
    private String shortName;

    static int incursionNumber = 1;

    public Incursion(int option) {
        switch (option) {
            case 1 -> setConquestIncursion();
            case 2 -> setLootingIncursion();
            case 3 -> setMinorIncursion();
        }
        setShortName("[i] Incursión " + incursionNumber);
        incursionNumber++;
        setDescription(incursionDescriptionGenerator(this.goldReward, this.itemReward));
    }

    public int getGoldReward() {
        return this.goldReward;
    }

    public void setGoldReward(int goldReward) {
        this.goldReward = goldReward;
    }

    public Item getItemReward() {
        return this.itemReward;
    }

    public void setItemReward(Item itemReward) {
        this.itemReward = itemReward;
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getShortName() {
        return this.shortName;
    }

    public void setShortName(String shortName) {
        this.shortName = shortName;
    }

    /**
     * Creates an Incursion class the reward of which is a small amount of gold (10
     * to 30, multiple of five) and an Item. If the generated item is not one of
     * these, generates another one. If the Item's price exceeds 50 of gold, it is
     * set to 50;
     */
    public void setMinorIncursion() {
        setGoldReward(RounderFive.roundToFive(new Random().nextInt(10, 31)));
        setItemReward(ItemGenerator.generateItem());
        if (this.itemReward.getPrice() > 50) {
            this.itemReward.setPrice(50);
        }
    }

    /**
     * Creates an Incursion class the reward of which is an Item, no gold.
     */
    public void setConquestIncursion() {
        setItemReward(ItemGenerator.generateItem());
    }

    /**
     * Creates an Incursion class the reward of which is a big amount of gold (100
     * to 300) and no items.
     */
    public void setLootingIncursion() {
        setGoldReward(new Random().nextInt(1, 4) * 100);
    }

    public boolean isSmallItem(Item item) {
        boolean isSmallItem = true;
        switch (item.getItemCategory()) {
            case ARMOR -> isSmallItem = false;
            case WEAPON -> isSmallItem = false;
            default -> isSmallItem = true;
        }
        return isSmallItem;
    }

    public String incursionDescriptionGenerator(Integer goldReward, Item itemReward) {
        String incursionDescription = "";
        if (itemReward == null) {
            incursionDescription = "[-] Consigue " + goldReward + " de ORO.";
        } else if (goldReward == null) {
            incursionDescription = "[-] Consigue este item: " + itemReward.getName() + ".";
        } else {
            incursionDescription = "[-] Consigue " + goldReward + " de ORO y este item: " + itemReward.getName() + ".";
        }
        return incursionDescription;
    }

    public static void incursionOptions() {
        System.out.println("       | ░    == INCURSIONES ==");
        System.out.println("       | ░    [1] Incursión de conquista\t(consigue un objeto)");
        System.out.println("       | ░    [2] Incursión de saqueo\t\t(consigue oro)");
        System.out.println("       | ░    [3] Incursión menor\t\t(consigue oro y un objeto)");
    }

    /**
     * Prints the result of a minor incursion.
     * 
     * @param gold Incursion's gold reward.
     * @param item Incursion's item reward.
     */
    public static void incursionResult(int gold, Item item) {
        System.out.println("       | ░    Has obtenido " + gold + " de oro y este objeto: " + item.getName() + ".");
    }

    /**
     * Prints the result of a looting incursion.
     * 
     * @param gold Incursion's gold reward.
     */
    public static void incursionResult(int gold) {
        System.out.println("       | ░    Has obtenido " + gold + " de oro.");
    }

    /**
     * Prints the result of a conquest incursion.
     * 
     * @param item Incursion's item reward.
     */
    public static void incursionResult(Item item) {
        System.out.println("       | ░    Has obtenido el objeto " + item.getName() + ".");
    }

}
