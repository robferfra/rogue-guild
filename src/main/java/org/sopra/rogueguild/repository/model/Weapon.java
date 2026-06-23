package org.sopra.rogueguild.repository.model;

public class Weapon extends Item {

    private int damage;

    public Weapon(String name, int price, int damage) {
        super(name, price, ItemCategory.WEAPON);
        setDamage(damage);
    }

    public int getDamage() {
        return this.damage;
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }
}
