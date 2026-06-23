package org.sopra.rogueguild.repository.model;

public class Armor extends Item {

  private int shield;

  public Armor(String name, int price, int shield) {
    super(name, price, ItemCategory.ARMOR);
    setShield(shield);
  }

  public int getShield() {
    return this.shield;
  }

  public void setShield(int shield) {
    this.shield = shield;
  }
}
