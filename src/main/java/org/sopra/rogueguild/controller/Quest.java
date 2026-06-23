package org.sopra.rogueguild.controller;

import java.util.ArrayList;
import java.util.List;

import org.sopra.rogueguild.repository.model.Armor;
import org.sopra.rogueguild.repository.model.Item;
import org.sopra.rogueguild.repository.model.ItemCategory;
import org.sopra.rogueguild.repository.model.Player;
import org.sopra.rogueguild.repository.model.Weapon;
import org.sopra.rogueguild.view.utils.RounderFive;

public class Quest {

    private String description;
    private int goldReward;
    private List<ItemCategory> requiredItems = new ArrayList<>();
    private boolean isCompleted = false;

    public Quest(String description, int goldReward, ItemCategory[] requiredItemCategories) {
        setDescription(description);
        setGoldReward(goldReward);
        setRequiredItemCategories(requiredItemCategories);
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getGoldReward() {
        return this.goldReward;
    }

    public void setGoldReward(int goldReward) {
        this.goldReward = RounderFive.roundToFive(goldReward);
    }

    public List<ItemCategory> getRequiredItems() {
        return this.requiredItems;
    }

    public void setRequiredItemCategories(ItemCategory[] requiredItemCategories) {
        for (ItemCategory itemCategory : requiredItemCategories) {
            this.requiredItems.add(itemCategory);
        }
    }

    public boolean getIsCompleted() {
        return this.isCompleted;
    }

    public void setIsCompleted(boolean isCompleted) {
        this.isCompleted = isCompleted;
    }

    /**
     * Checks wether a player has all the item categories required for a mission or
     * not. If the mission requires no Items, it returns true.
     * 
     * @param p player whose inventory will be checked
     * @return true if the player has the item categories required, false if not
     */
    public boolean checkRequirement(Player p) {

        if (this instanceof QuestSpecial) {
            ItemCategory categoryRequired = ((QuestSpecial) this).getStatRequiredCategory();
            int statRequired = ((QuestSpecial) this).getStatRequiredAmount();
            int statNow = 0;

            switch (categoryRequired) {
                case ARMOR:
                    for (Item item : p.getEquipedItems()) {
                        if (item.getItemCategory().equals(ItemCategory.ARMOR)) {
                            statNow += ((Armor) item).getShield();
                        }
                    }
                    break;
                case WEAPON:
                    for (Item item : p.getEquipedItems()) {
                        if (item.getItemCategory().equals(ItemCategory.WEAPON)) {
                            statNow += ((Weapon) item).getDamage();
                        }
                    }
                    break;
                default:
                    break;
            }

            if (statNow >= statRequired) {
                return true;
            } else {
                return false;
            }
        }

        boolean hasItems = true;

        int occurrencesArmorQuest = 0;
        int occurrencesBootsQuest = 0;
        int occurrencesHelmetQuest = 0;
        int occurrencesOthersQuest = 0;
        int occurrencesPotionQuest = 0;
        int occurrencesWeaponQuest = 0;

        for (ItemCategory category : requiredItems) {
            switch (category) {
                case ARMOR -> occurrencesArmorQuest++;
                case BOOTS -> occurrencesBootsQuest++;
                case HELMET -> occurrencesHelmetQuest++;
                case OTHERS -> occurrencesOthersQuest++;
                case POTION -> occurrencesPotionQuest++;
                case WEAPON -> occurrencesWeaponQuest++;
            }
        }

        int occurrencesArmorPlayer = 0;
        int occurrencesBootsPlayer = 0;
        int occurrencesHelmetPlayer = 0;
        int occurrencesOthersPlayer = 0;
        int occurrencesPotionPlayer = 0;
        int occurrencesWeaponPlayer = 0;

        for (Item item : p.getInventory()) {
            switch (item.getItemCategory()) {
                case ARMOR -> occurrencesArmorPlayer++;
                case BOOTS -> occurrencesBootsPlayer++;
                case HELMET -> occurrencesHelmetPlayer++;
                case OTHERS -> occurrencesOthersPlayer++;
                case POTION -> occurrencesPotionPlayer++;
                case WEAPON -> occurrencesWeaponPlayer++;
            }
        }

        int[] occurrencesQuest = { occurrencesArmorQuest, occurrencesBootsQuest, occurrencesHelmetQuest,
                occurrencesOthersQuest, occurrencesPotionQuest, occurrencesWeaponQuest };
        int[] occurrencesPlayer = { occurrencesArmorPlayer, occurrencesBootsPlayer, occurrencesHelmetPlayer,
                occurrencesOthersPlayer, occurrencesPotionPlayer, occurrencesWeaponPlayer };

        if (!this.requiredItems.isEmpty()) {
            for (int i = 0; i < occurrencesQuest.length; i++) {
                if (occurrencesQuest[i] > occurrencesPlayer[i]) {
                    hasItems = false;
                }
            }
        }
        return hasItems;
    }

    /**
     * Prints a message with the successful result of a quest.
     *
     */
    public void printQuestSuccessful() {
        System.out.println("       | ░    ¡Misión cumplida! Recibes " + getGoldReward() + " de ORO.");
    }

    /**
     * Prints a message with the unsuccessful result of a quest. Counts the
     * occurrences of each Item's category, both on the quest's requirements and the
     * player's inventory, and informs on which ones are missing to complete the
     * quest.
     * 
     * @param p player whose inventory will be compared with the quest's
     *          requirements
     */
    public void printQuestUnsuccessful(Player p) {

        if (this instanceof QuestSpecial) {

            System.out.println("       | ░    No puedes realizar esta misión, necesitas equiparte con:");

            switch (((QuestSpecial) this).getStatRequiredCategory()) {
                case ARMOR:
                    System.out.println(
                            "       | ░    - Nivel " + ((QuestSpecial) this).getStatRequiredAmount()
                                    + " de armadura total.");
                    break;

                case WEAPON:
                    System.out.println(
                            "       | ░    - Nivel " + ((QuestSpecial) this).getStatRequiredAmount()
                                    + " de daño total.");
                    break;

                default:
                    break;
            }

            System.out.println("\n       | ░    Elige otra misión:\n");

        } else {

            System.out
                    .println("       | ░    No puedes realizar esta misión, te faltan estos objetos en el inventario:");

            int occurrencesArmorQuest = 0;
            int occurrencesBootsQuest = 0;
            int occurrencesHelmetQuest = 0;
            int occurrencesOthersQuest = 0;
            int occurrencesPotionQuest = 0;
            int occurrencesWeaponQuest = 0;

            for (ItemCategory category : requiredItems) {
                switch (category) {
                    case ARMOR -> occurrencesArmorQuest++;
                    case BOOTS -> occurrencesBootsQuest++;
                    case HELMET -> occurrencesHelmetQuest++;
                    case OTHERS -> occurrencesOthersQuest++;
                    case POTION -> occurrencesPotionQuest++;
                    case WEAPON -> occurrencesWeaponQuest++;
                }
            }

            int occurrencesArmorPlayer = 0;
            int occurrencesBootsPlayer = 0;
            int occurrencesHelmetPlayer = 0;
            int occurrencesOthersPlayer = 0;
            int occurrencesPotionPlayer = 0;
            int occurrencesWeaponPlayer = 0;

            for (Item item : p.getInventory()) {
                switch (item.getItemCategory()) {
                    case ARMOR -> occurrencesArmorPlayer++;
                    case BOOTS -> occurrencesBootsPlayer++;
                    case HELMET -> occurrencesHelmetPlayer++;
                    case OTHERS -> occurrencesOthersPlayer++;
                    case POTION -> occurrencesPotionPlayer++;
                    case WEAPON -> occurrencesWeaponPlayer++;
                }
            }

            int[] occurrencesQuest = { occurrencesArmorQuest, occurrencesBootsQuest, occurrencesHelmetQuest,
                    occurrencesOthersQuest, occurrencesPotionQuest, occurrencesWeaponQuest };
            int[] occurrencesPlayer = { occurrencesArmorPlayer, occurrencesBootsPlayer, occurrencesHelmetPlayer,
                    occurrencesOthersPlayer, occurrencesPotionPlayer, occurrencesWeaponPlayer };

            for (int i = 0; i < occurrencesQuest.length; i++) {
                int difference = occurrencesQuest[i] - occurrencesPlayer[i];
                if (difference > 0) {
                    String itemCategoryName = "";
                    switch (i) {
                        case 0 -> itemCategoryName = "armaduras";
                        case 1 -> itemCategoryName = "botas";
                        case 2 -> itemCategoryName = "cascos";
                        case 3 -> itemCategoryName = "otros";
                        case 4 -> itemCategoryName = "pociones";
                        case 5 -> itemCategoryName = "armas";
                    }
                    System.out.println("       | ░    - " + difference + " " + itemCategoryName);
                }
            }
            System.out.println("\n       | ░    Elige otra misión:\n");
        }

    }

}
