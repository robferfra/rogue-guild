package org.sopra.rogueguild.repository;

import java.util.Random;

import org.sopra.rogueguild.repository.model.ItemCategory;

public class WorldEvent {

    private ItemCategory eventCategory;
    private boolean isGlobalEvent;
    private boolean isDiscount;
    private int priceVariation;
    private String description;

    public WorldEvent() {
        setIsGlobalEvent(new Random().nextBoolean());
        setIsDiscount(new Random().nextBoolean());
        setPriceVariation(new Random().nextInt(3) * 10 + 10);
        if (this.isGlobalEvent) {
            this.eventCategory = null;
            setDescription(globalEventNameBuilder(this.isDiscount, this.priceVariation));
        } else {
            setEventCategory(eventCategorySelector());
            setDescription(categoryEventNameBuilder(this.eventCategory, this.isDiscount, this.priceVariation));
        }

    }

    public ItemCategory getEventCategory() {
        return this.eventCategory;
    }

    public void setEventCategory(ItemCategory itemCategory) {
        this.eventCategory = itemCategory;
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean getIsGlobalEvent() {
        return this.isGlobalEvent;
    }

    public void setIsGlobalEvent(boolean globalEvent) {
        this.isGlobalEvent = globalEvent;
    }

    public boolean getIsDiscount() {
        return this.isDiscount;
    }

    public void setIsDiscount(boolean discount) {
        this.isDiscount = discount;
    }

    public int getPriceVariation() {
        return this.priceVariation;
    }

    public void setPriceVariation(int priceVariation) {
        this.priceVariation = priceVariation;
    }

    /**
     * Returns a random ItemCategory from the existing ones.
     * 
     * @return an ItemCategory
     */
    public static ItemCategory eventCategorySelector() {

        Random randomIndex = new Random();
        int categoryIndex = randomIndex.nextInt((ItemCategory.values().length));

        ItemCategory categorySelected = ItemCategory.values()[categoryIndex];

        return categorySelected;
    }

    /**
     * Returns the description of a WorldEvent if it affects an items' category.
     * 
     * @param itemCategory  item category effected by the event
     * @param discount      true if shop prices go down, false if they go up
     * @param priceVaration percentage by which the items' price will
     *                      change
     * @return description of the WorldEvent's effect
     */
    public String categoryEventNameBuilder(ItemCategory itemCategory, boolean discount, int priceVaration) {

        switch (itemCategory) {
            case ARMOR -> {
                if (discount) {
                    return "[*] Las armaduras tienen un descuento del " + priceVaration + "%.";
                } else {
                    return "[!] Todas las armaduras han aumentado su precio un " + priceVaration + "%.";
                }
            }
            case BOOTS -> {
                if (discount) {
                    return "[*] Las botas tienen un descuento del " + priceVaration + "%.";
                } else {
                    return "[!] Todas las botas han aumentado su precio un " + priceVaration + "%.";
                }
            }
            case HELMET -> {
                if (discount) {
                    return "[*] Los yelmos tienen un descuento del " + priceVaration + "%.";
                } else {
                    return "[!] Todos los yelmos han aumentado su precio un " + priceVaration + "%.";
                }
            }
            case POTION -> {
                if (discount) {
                    return "[*] Las pociones tienen un descuento del " + priceVaration + "%.";
                } else {
                    return "[!] Todas las pociones han aumentado su precio un " + priceVaration + "%.";
                }
            }
            case WEAPON -> {
                if (discount) {
                    return "[*] Las armas tienen un descuento del " + priceVaration + "%.";
                } else {
                    return "[!] Todas las armas han aumentado su precio un " + priceVaration + "%.";
                }
            }
            case OTHERS -> {
                if (discount) {
                    return "[*] Los objetos especiales tienen un descuento del " + priceVaration + "%.";
                } else {
                    return "[!] Todos los objetos especiales han aumentado su precio un " + priceVaration + "%.";
                }
            }
            default -> {
                return "";
            }
        }

    }

    /**
     * Returns the description of a WorldEvent if it affects all shop's items.
     * 
     * @param discount      true if shop prices go down, false if they go up
     * @param priceVaration percentage by which the items' price will
     *                      change
     * @return description of the WorldEvent's effect
     */
    public String globalEventNameBuilder(boolean discount, int priceVaration) {

        if (discount) {
            return "[*] Los mercaderes están de oferta: toda la mercancía tiene un descuento del " + priceVaration
                    + "%.";
        } else {
            return "[!] Una plaga de dragones ha disparado el precio de toda la mercancía un " + priceVaration + "%.";
        }
    }

}