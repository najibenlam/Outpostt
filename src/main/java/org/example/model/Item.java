package org.example.model;

public abstract class Item {

    private int id;
    private String name;
    private double weight;
    private ItemCategory category;

    public Item(int id, String name, double weight, ItemCategory category) {
        this.id = id;
        this.name = name;
        this.weight = weight;
        this.category = category;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getWeight() {
        return weight;
    }

    public ItemCategory getCategory() {
        return category;
    }

    @Override
    public String toString() {
        return name + " (" + weight + " kg)";
    }
}