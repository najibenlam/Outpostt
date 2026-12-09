package org.example.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Comparator;

public class Inventory {

    private static final double MAX_WEIGHT = 60.0;

    private int availableSlots = 40;

    private static final int MAX_SLOTS = 160;

    private int credits = 480;

    private List<Item> items;

    public Inventory() {
        items = new ArrayList<>();
    }

    public boolean addItem(Item item) {

        if (item instanceof Consumable newConsumable) {

            for (Item existingItem : items) {

                if (existingItem instanceof Consumable existingConsumable
                        && existingConsumable.getName()
                        .equalsIgnoreCase(newConsumable.getName())) {

                    existingConsumable.addQuantity(
                            newConsumable.getQuantity());

                    return true;
                }
            }
        }

        if (items.size() >= availableSlots) {
            return false;
        }

        if (getTotalWeight() + item.getWeight() > MAX_WEIGHT) {
            return false;
        }

        items.add(item);
        return true;
    }

    public int getCredits() {
        return credits;
    }

    public boolean removeItem(int id) {

        return items.removeIf(item -> item.getId() == id);
    }

    public boolean unlockSlots(int amount) {

        int cost = amount * 4;

        if (credits < cost) {
            return false;
        }

        if (availableSlots + amount > MAX_SLOTS) {
            return false;
        }

        credits -= cost;
        availableSlots += amount;

        return true;
    }

    public Item findItem(String name) {

        for (Item item : items) {

            if (item.getName().equalsIgnoreCase(name)) {
                return item;
            }
        }

        return null;
    }

    public void sortByName() {
        items.sort(Comparator.comparing(Item::getName));
    }

    public void clearItems() {
        items.clear();
    }

    public void addLoadedItem(Item item) {
        items.add(item);
    }

    public void sortByWeight() {
        items.sort(Comparator.comparing(Item::getWeight));
    }

    public int getUsedSlots() {
        return items.size();
    }

    public int getAvailableSlots() {
        return availableSlots;
    }

    public double getTotalWeight() {

        double total = 0;

        for(Item item : items) {
            total += item.getWeight();
        }

        return total;
    }

    public List<Item> getItems() {
        return items;
    }
}