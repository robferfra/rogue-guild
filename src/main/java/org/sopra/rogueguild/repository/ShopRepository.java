package org.sopra.rogueguild.repository;

import java.util.LinkedHashMap;
import java.util.Map;

import org.sopra.rogueguild.repository.model.Item;
import org.sopra.rogueguild.repository.model.ItemGenerator;

public class ShopRepository {
    private Map<Integer, Item> stock;

    public ShopRepository() {
        stock = new LinkedHashMap<>();
        loadInitialStock();
    }

    private void loadInitialStock() {
        for (int i = 1; i < 4; i++) {
            if (ItemGenerator.getCreatedNames().size() >= ItemGenerator.getPossibleCombinations()) {
                i = 4;
            }
            stock.put(i, ItemGenerator.generateItem());
        }
    }

    /**
     * Reloads the current stock.
     */
    public void reloadStock() {
        this.stock.clear();
        loadInitialStock();
    }

    public Item getItem(int id) {
        return stock.get(id);
    }

    public void removeItem(int id) {
        stock.remove(id);
    }

    public Map<Integer, Item> getAllStock() {
        return stock;
    }

    /**
     * Adds an item to the ShopRepository
     * 
     * @param item item to add
     */
    public void addItem(Item item) {
        stock.put(createValidItemID(), item);
    }

    /**
     * Returns a valid ID to an item that is being sold by checking the existing IDs
     * in the ShopRepository.
     * 
     * @return a valid ID to add an item to the ShopRepository
     */
    public Integer createValidItemID() {
        int validID = 1;
        boolean exit = false;
        do {
            if (!stock.containsKey(validID)) {
                exit = true;
            } else {
                validID++;
            }
        } while (!exit);
        return validID;
    }
}