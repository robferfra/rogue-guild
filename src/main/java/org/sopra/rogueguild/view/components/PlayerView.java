package org.sopra.rogueguild.view.components;

import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Map;

import static org.sopra.rogueguild.view.utils.Ansi.*;

import org.sopra.rogueguild.repository.model.Armor;
import org.sopra.rogueguild.repository.model.Item;
import org.sopra.rogueguild.repository.model.ItemCategory;
import org.sopra.rogueguild.repository.model.Player;
import org.sopra.rogueguild.repository.model.Weapon;

public class PlayerView {
    private final PrintStream out;

    public PlayerView(PrintStream out) {
        this.out = out;
    }

    public void playerStatus(Player player) {
        out.println();
        out.println("    +---------------------------------------------------+");
        out.println("    |                 " + c(GRAY, "ESTADO COMPRADOR") + "                  |");
        out.println("    +--+------------------------------------------------+");
        out.println("       | ░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░");
        out.println("       | ░    NOMBRE:        " + player.getName());
        out.println("       | ░    ORO:           " + player.getGold() + " monedas");
        out.println("\n       | ░    == INVENTARIO ==");
        listInventory(player);
        out.println("\n       | ░    == EQUIPADOS ==");
        listEquippedItems(player);
        out.println("\n       | ░    Pulsa [6] para equipar un objeto.");
        out.println("       | ░    Pulsa [7] para desequipar un objeto.");
        out.println();
    }

    /**
     * Calls method to print player's items on screen (or a message if there's
     * none).
     * 
     * @param player player whose items will be printed
     */
    public void listInventory(Player player) {
        if (player.getInventory().isEmpty()) {
            out.println("       | ░    Vacío    ");
        } else {
            listInventoryItems(player);
        }
    }

    /**
     * Prints player's inventory's item's ID and name on screen (or a message if
     * there's none).
     * 
     * @param player player whose items will be printed
     */
    public static void listInventoryItems(Player player) {
        if (player.getInventory().isEmpty()) {
            System.out.println("       | ░    Tu inventario está vacío.");
        } else {
            int itemID = 1;
            for (Item value : player.getInventory()) {
                if (value instanceof Weapon) {
                    System.out.println("       | ░    " + itemID + " || " + value.getName() + " (daño "
                            + ((Weapon) value).getDamage() + ")");
                } else if (value instanceof Armor) {
                    System.out.println("       | ░    " + itemID + " || " + value.getName() + " (armadura "
                            + ((Armor) value).getShield() + ")");
                } else {
                    System.out.println("       | ░    " + itemID + " || " + value.getName());
                }
                itemID++;
            }
        }
    }

    /**
     * Prints player's equipped items on screen (or a message if there's none).
     * 
     * @param player player whose items will be printed
     */
    public static void listEquippedItems(Player player) {
        if (player.getEquipedItems().isEmpty()) {
            System.out.println("       | ░    Vacío    ");
        } else {
            int itemID = 1;
            for (Map.Entry<ItemCategory, ArrayList<Item>> entry : player.getItemEquipped().entrySet()) {
                for (Item value : entry.getValue()) {

                    if (value instanceof Weapon) {
                        System.out.println("       | ░    " + itemID + " || " + value.getName() + " (daño "
                                + ((Weapon) value).getDamage() + ")");
                    } else if (value instanceof Armor) {
                        System.out.println("       | ░    " + itemID + " || " + value.getName() + " (armadura "
                                + ((Armor) value).getShield() + ")");
                    } else {
                        System.out.println("       | ░    " + itemID + " || " + value.getName());
                    }
                    itemID++;
                }
            }
        }
    }
}
