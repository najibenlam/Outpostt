package org.example.service;

import org.example.model.Inventory;
import org.example.model.Item;
import org.example.util.InventoryException;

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

    public void unlockSlots(int amount)
            throws InventoryException {

        inventory.unlockSlots(amount);
    }

    public void setAvailableSlots(int availableSlots) {
        inventory.setAvailableSlots(availableSlots);
    }

    public void setCredits(int credits) {
        inventory.setCredits(credits);
    }

    public void equipItem(int id)
            throws InventoryException {

        inventory.equipItem(id);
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