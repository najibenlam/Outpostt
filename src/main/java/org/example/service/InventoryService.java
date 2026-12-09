package org.example.service;

import org.example.model.Inventory;
import org.example.model.Item;

public class InventoryService {

    private Inventory inventory;

    public InventoryService() {
        inventory = new Inventory();
    }

    public boolean addItem(Item item) {
        return inventory.addItem(item);
    }

    public boolean removeItem(int id) {
        return inventory.removeItem(id);
    }

    public Inventory getInventory() {
        return inventory;
    }

    public boolean unlockSlots(int amount) {
        return inventory.unlockSlots(amount);
    }

    public int getCredits() {
        return inventory.getCredits();
    }

    public Item findItem(String name) {
        return inventory.findItem(name);
    }

    public int getUsedSlots() {
        return inventory.getUsedSlots();
    }

    public int getAvailableSlots() {
        return inventory.getAvailableSlots();
    }

    public void clearInventory() {
        inventory.clearItems();
    }

    public void addLoadedItem(Item item) {
        inventory.addLoadedItem(item);
    }

    public void sortByName() {
        inventory.sortByName();
    }

    public void sortByWeight() {
        inventory.sortByWeight();
    }

    public double getTotalWeight() {
        return inventory.getTotalWeight();
    }
}