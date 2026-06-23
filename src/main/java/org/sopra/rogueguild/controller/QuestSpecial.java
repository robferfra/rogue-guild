package org.sopra.rogueguild.controller;

import org.sopra.rogueguild.repository.model.ItemCategory;

public class QuestSpecial extends Quest {

    private int statRequiredAmount;
    private ItemCategory statRequiredCategory;

    public QuestSpecial(String description, int goldReward, ItemCategory[] requiredItemCategories,
            int statRequiredAmount, ItemCategory statRequiredCategory) {
        super(description, goldReward, requiredItemCategories);
        setStatRequiredAmount(statRequiredAmount);
        setStatRequiredCategory(statRequiredCategory);
    }

    public int getStatRequiredAmount() {
        return this.statRequiredAmount;
    }

    public void setStatRequiredAmount(int statRequired) {
        this.statRequiredAmount = statRequired;
    }

    public ItemCategory getStatRequiredCategory() {
        return this.statRequiredCategory;
    }

    public void setStatRequiredCategory(ItemCategory statRequiredCategory) {
        this.statRequiredCategory = statRequiredCategory;
    }
}
