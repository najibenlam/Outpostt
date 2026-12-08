package org.example.model;

public class Consumable extends Item {

    private int quantity;

    public Consumable(int id,
                      String name,
                      double weight,
                      ItemCategory category,
                      int quantity) {

        super(id, name, weight, category);
        this.quantity = quantity;
    }

    public int getQuantity() {
        return quantity;
    }

    public void addQuantity(int amount) {
        quantity += amount;
    }

    public void removeQuantity(int amount) {
        quantity -= amount;
    }

    @Override
    public String toString() {
        return getId() + " | " + getName() + " x" + quantity + " | " + getWeight() + " kg";
    }
}