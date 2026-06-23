package org.sopra.rogueguild.controller;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Scanner;

import org.sopra.rogueguild.controller.dto.BuyResponse;
import org.sopra.rogueguild.repository.ShopRepository;
import org.sopra.rogueguild.repository.WorldEvent;
import org.sopra.rogueguild.repository.model.Item;
import org.sopra.rogueguild.repository.model.ItemCategory;
import org.sopra.rogueguild.repository.model.ItemGenerator;
import org.sopra.rogueguild.repository.model.Player;
import org.sopra.rogueguild.view.ViewDisplay;
import org.sopra.rogueguild.view.components.PlayerView;
import org.sopra.rogueguild.view.utils.RounderFive;

public class ShopController {
    private final Player player;
    private final ViewDisplay view;
    private final ShopRepository repository;
    private final Scanner sc;

    public ShopController(Player player, ViewDisplay view, ShopRepository repository) {
        this.player = player;
        this.view = view;
        this.repository = repository;
        this.sc = new Scanner(System.in);
    }

    public void start() {
        Quest[] initialQuests = { createDanceOfDeathQuest(), createPhoenixKnightQuest(), createDevilPathQuest(),
                createDragonFaithQuest()
        };
        int option;
        WorldEvent worldEvent = new WorldEvent();
        do {
            worldEventEffects(worldEvent);
            boolean stockAffectedByWorldEvent = stockAffectedByEvent(worldEvent);
            view.landingPage();
            if (stockAffectedByWorldEvent) {
                System.out.println(worldEvent.getDescription());
            }
            view.playerStatus(player);
            option = optionValidation();
            switch (option) {
                case 1:
                    view.displayStock(repository.getAllStock(), false);
                    break;
                case 2:
                    view.displayStock(repository.getAllStock(), true);
                    cancelOperationOption();
                    int itemId = optionValidation();
                    if (itemId != 0) {
                        BuyResponse buyResponse = buyProcess(itemId);
                        view.buyResult(buyResponse);
                    }
                    break;
                case 3:
                    System.out.println("       | ░    == VENTA DE OBJETOS ==");
                    PlayerView.listInventoryItems(player);
                    if (!player.getInventory().isEmpty()) {
                        cancelOperationOption();
                        boolean exit = false;
                        do {
                            int selectedId = optionValidation();
                            if (selectedId != 0 && playerHasItem(selectedId)) {
                                sellProcess(player.getInventory().get(selectedId - 1));
                                exit = true;
                            } else {
                                exit = true;
                            }
                        } while (!exit);
                    }
                    break;
                case 4:
                    Incursion newIncursion;
                    boolean exitIncursions = false;
                    do {
                        Incursion.incursionOptions();
                        cancelOperationOption();
                        int selectedId = optionValidation();
                        switch (selectedId) {
                            case 0 -> exitIncursions = true;
                            case 1 -> {
                                newIncursion = new Incursion(1);
                                Incursion.incursionResult(newIncursion.getItemReward());
                                this.player.addItemToInventory(newIncursion.getItemReward());
                                this.repository.reloadStock();
                                exitIncursions = true;
                            }
                            case 2 -> {
                                newIncursion = new Incursion(2);
                                Incursion.incursionResult(newIncursion.getGoldReward());
                                this.player.sumGold(newIncursion.getGoldReward());
                                this.repository.reloadStock();
                                exitIncursions = true;
                            }
                            case 3 -> {
                                newIncursion = new Incursion(3);
                                Incursion.incursionResult(newIncursion.getGoldReward(), newIncursion.getItemReward());
                                this.player.addItemToInventory(newIncursion.getItemReward());
                                this.player.sumGold(newIncursion.getGoldReward());
                                this.repository.reloadStock();
                                exitIncursions = true;
                            }
                            default -> printNotAvailableOption();
                        }
                    } while (!exitIncursions);
                    break;
                case 5:
                    if (checkAllQuestsCompleted(initialQuests)) {
                        System.out.println("       | ░    Se han completado todas las misiones.");
                    } else {
                        System.out.println("       | ░    == MISIONES ==");
                        boolean exitQuests = false;
                        do {
                            Quest selectedQuest = questSelector(initialQuests);
                            if (selectedQuest == null) {
                                exitQuests = true;
                            } else {
                                if (selectedQuest.checkRequirement(player)) {
                                    selectedQuest.setIsCompleted(true);
                                    selectedQuest.printQuestSuccessful();
                                    player.sumGold(selectedQuest.getGoldReward());
                                    exitQuests = true;
                                } else {
                                    selectedQuest.printQuestUnsuccessful(player);
                                }
                            }
                        } while (!exitQuests);
                    }
                    break;
                case 6:
                    PlayerView.listInventoryItems(player);
                    if (!player.getInventory().isEmpty()) {
                        cancelOperationOption();
                        boolean exit = false;
                        do {
                            int selectedId = optionValidation();
                            if (selectedId != 0 && playerHasItem(selectedId)) {
                                player.addItemEquipped(player.getInventory().get(selectedId - 1));
                                exit = true;
                            } else {
                                exit = true;
                            }
                        } while (!exit);
                    }
                    break;
                case 7:
                    if (!player.getEquipedItems().isEmpty()) {
                        boolean exit = false;
                        do {
                            player.printEquippedItems();
                            cancelOperationOption();
                            int selectedId = optionValidation();
                            if (selectedId == 0) {
                                exit = true;
                            } else if (playerHasItemEquiped(selectedId)) {
                                player.unequipItems(selectedId);
                                exit = true;
                            } else {
                                System.out.println("       | ░    No hay objetos equipados con ese ID.");
                            }
                        } while (!exit);
                    } else {
                        System.out.println("       | ░    No tienes objetos equipados.");
                    }
                    break;
                case 0:
                    view.quitMessage();
                    break;
                default:
                    printNotAvailableOption();
                    System.out.println("       | ░    Introduce un número de la lista.");
                    break;
            }
            view.pressKeyMessage();
            sc.nextLine();
            if (ItemGenerator.getCreatedNames().size() >= ItemGenerator.getPossibleCombinations()) {
                System.out.println("       | ░    ¡No quedan más objetos en este mundo! ¡Hasta la próxima!");
                option = 0;
            }
        } while (option != 0);
        sc.close();
    }

    /**
     * Checks that the option introduced is an int. If not, returns -1.
     * 
     * @return option introduced
     */
    public int optionValidation() {
        int option;
        try {
            option = Integer.parseInt(sc.nextLine());

        } catch (NumberFormatException e) {
            option = -1;
        }
        return option;
    }

    /**
     * Prints a message showing the option to cancel the current operation.
     */
    public void cancelOperationOption() {
        System.out.println("\n       | ░    [>] Para cancelar, pulsa 0.");
    }

    /**
     * Prints a message if the option selected by the user is not available.
     */
    public void printNotAvailableOption() {
        System.out.println("       | ░    Opción no disponible.\n");
    }

    private BuyResponse buyProcess(int id) {
        Item item = repository.getItem(id);
        if (item == null) {
            return BuyResponse.notFound(id);
        }
        if (player.getGold() < item.getPrice()) {
            return BuyResponse.notEnoughGold(item, player.getGold());
        }
        player.buy(item);
        repository.removeItem(id);
        return BuyResponse.success(item);
    }

    /**
     * Calls the methods to add an item to the shop repository, delete it from
     * player's repository and add its value to player's gold.
     * 
     * @param item item to sell
     */
    private void sellProcess(Item item) {
        repository.addItem(item);
        player.sell(item);
    }

    /**
     * Returns true if the item with the selected ID exists on player's inventory.
     * 
     * @param ID ID of the item to check
     * @return boolean true if the item exists, false if not
     */
    private boolean playerHasItem(int ID) {
        try {
            player.getInventory().get(ID - 1);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("       | ░    No hay objetos con ese ID.");
            return false;
        }
        if (player.getInventory().get(ID - 1) != null) {
            return true;
        } else {
            System.out.println("       | ░    No hay objetos con ese ID.");
            return false;
        }
    }

    private boolean playerHasItemEquiped(int ID) {
        if (ID == -1) {
            return false;
        } else if (player.getEquipedItems().size() >= ID) {
            return true;
        } else {
            return false;
        }
    }

    /**
     * Modifies the current shop's repository's items prices based on the effects of
     * a WorldEvent
     * 
     * @param worldEvent WorldEvent the attributes of which will determine
     *                   how items' prices change
     */
    private void worldEventEffects(WorldEvent worldEvent) {
        if (worldEvent.getIsGlobalEvent()) {
            if (worldEvent.getIsDiscount()) {
                double discountApplied = (double) worldEvent.getPriceVariation() / 100.0;
                for (Entry<Integer, Item> entry : repository.getAllStock().entrySet()) {
                    double newPrice = (double) entry.getValue().getBasePrice() * (1 - discountApplied);
                    int newRoundedPrice = RounderFive.roundToFive((int) Math.round(newPrice));
                    entry.getValue().setPrice(newRoundedPrice);
                }
            } else {
                double surchargeApplied = (double) worldEvent.getPriceVariation() / 100.0;
                for (Entry<Integer, Item> entry : repository.getAllStock().entrySet()) {
                    double newPrice = (double) entry.getValue().getBasePrice() * (1 + surchargeApplied);
                    int newRoundedPrice = RounderFive.roundToFive((int) Math.round(newPrice));
                    entry.getValue().setPrice(newRoundedPrice);
                }
            }

        } else {
            ItemCategory categoryAffected;
            switch (worldEvent.getEventCategory()) {
                case ARMOR -> categoryAffected = ItemCategory.ARMOR;
                case BOOTS -> categoryAffected = ItemCategory.BOOTS;
                case HELMET -> categoryAffected = ItemCategory.HELMET;
                case POTION -> categoryAffected = ItemCategory.POTION;
                case WEAPON -> categoryAffected = ItemCategory.WEAPON;
                case OTHERS -> categoryAffected = ItemCategory.OTHERS;
                default -> categoryAffected = null;
            }
            if (worldEvent.getIsDiscount()) {
                double discountApplied = (double) worldEvent.getPriceVariation() / 100;
                for (Entry<Integer, Item> entry : repository.getAllStock().entrySet()) {
                    if (entry.getValue().getItemCategory().equals(categoryAffected)) {
                        double newPrice = (double) entry.getValue().getBasePrice() * (1 - discountApplied);
                        int newRoundedPrice = RounderFive.roundToFive((int) Math.round(newPrice));
                        entry.getValue().setPrice(newRoundedPrice);
                    }
                }
            } else {
                double surchargeApplied = (double) worldEvent.getPriceVariation() / 100;
                for (Entry<Integer, Item> entry : repository.getAllStock().entrySet()) {
                    if (entry.getValue().getItemCategory().equals(categoryAffected)) {
                        double newPrice = (double) entry.getValue().getBasePrice() * (1 + surchargeApplied);
                        int newRoundedPrice = RounderFive.roundToFive((int) Math.round(newPrice));
                        entry.getValue().setPrice(newRoundedPrice);
                    }
                }
            }
        }
    }

    /**
     * Returns a boolean stating if the current stock is affected by a WorldEvent or
     * not.
     * 
     * @param worldEvent WorldEvent currently applying.
     * @return true if the current stock if affected by a WorldEvent, false if not
     */
    public boolean stockAffectedByEvent(WorldEvent worldEvent) {
        boolean stockAffected = false;
        if (worldEvent.getIsGlobalEvent()) {
            stockAffected = true;
        } else {
            for (Entry<Integer, Item> entry : repository.getAllStock().entrySet()) {
                if (entry.getValue().getItemCategory().equals(worldEvent.getEventCategory())) {
                    stockAffected = true;
                }
            }
        }
        return stockAffected;
    }

    /**
     * Creates the Dance of the Death quest.
     * 
     * @return quest that meets the specified parameters
     */
    public Quest createDanceOfDeathQuest() {
        ItemCategory[] requiredItemCategories = { ItemCategory.WEAPON, ItemCategory.WEAPON };
        return new Quest("Danza de la muerte", 200, requiredItemCategories);
    }

    /**
     * Creates the Phoenix Knight quest.
     * 
     * @return quest that meets the specified parameters
     */
    public Quest createPhoenixKnightQuest() {
        ItemCategory[] requiredItems = { ItemCategory.WEAPON, ItemCategory.HELMET, ItemCategory.ARMOR,
                ItemCategory.BOOTS };
        return new Quest("Caballero del Fénix", 300, requiredItems);
    }

    /**
     * Creats the Dragon Faith special quest.
     * 
     * @return quest that meets the specified parameters
     */
    public Quest createDragonFaithQuest() {
        ItemCategory[] requiredItems = { ItemCategory.WEAPON };
        ItemCategory statRequiredCategory = ItemCategory.WEAPON;
        int damageRequired = 20;
        return new QuestSpecial("Esperanza del dragón", 400, requiredItems, damageRequired, statRequiredCategory);
    }

    /**
     * Creats the Devil's Path special quest.
     * 
     * @return quest that meets the specified parameters
     */
    public Quest createDevilPathQuest() {
        ItemCategory[] requiredItems = { ItemCategory.ARMOR };
        ItemCategory statRequiredCategory = ItemCategory.ARMOR;
        int armorRequired = 10;
        return new QuestSpecial("Senda del diablo", 350, requiredItems, armorRequired, statRequiredCategory);
    }

    /**
     * Checks all current quests and returns a boolean stating if all of them are
     * completed or not.
     * 
     * @param currentQuests list of current quests
     * @return true if all quests are completed, false if some are not
     */
    public boolean checkAllQuestsCompleted(Quest[] currentQuests) {
        boolean allCompleted = true;
        for (Quest quest : currentQuests) {
            if (!quest.getIsCompleted()) {
                allCompleted = false;
            }
        }
        return allCompleted;
    }

    /**
     * Prints the incompleted quests with an index number.
     * 
     * @param currentQuests list of current quests
     * @return selected quest
     */
    public Quest questSelector(Quest[] currentQuests) {
        HashMap<Integer, Quest> availableQuests = new HashMap<>();
        int questIndex = 1;
        for (Quest quest : currentQuests) {
            if (!quest.getIsCompleted()) {
                availableQuests.put(questIndex, quest);
                questIndex++;
            }
        }

        boolean exitLoop;
        int selectedIndex;
        do {
            for (Map.Entry<Integer, Quest> entry : availableQuests.entrySet()) {
                System.out.println("       | ░    [" + entry.getKey() + "] " + entry.getValue().getDescription()
                        + "\t (recibe " + entry.getValue().getGoldReward() + " de oro)");
            }
            cancelOperationOption();
            exitLoop = false;
            selectedIndex = optionValidation();
            if (availableQuests.containsKey(selectedIndex)) {
                return availableQuests.get(selectedIndex);
            } else if (selectedIndex == 0) {
                exitLoop = true;
            } else {
                printNotAvailableOption();

            }
        } while (!exitLoop);

        if (selectedIndex == 0) {
            return null;
        }
        return availableQuests.get(selectedIndex);
    }

}