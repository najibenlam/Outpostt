package org.example.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Comparator;
import org.example.util.InventoryException;

public class Inventory {

    private static final double MAX_WEIGHT = 60.0;

    private int availableSlots = 40;

    private static final int MAX_SLOTS = 160;

    private int credits = 480;

    private Equipment mainHand;

    private Equipment offHand;

    private Equipment twoHanded;

    private List<Item> items;

    public Equipment getMainHand() {
        return mainHand;
    }

    public Equipment getOffHand() {
        return offHand;
    }

    public Equipment getTwoHanded() {
        return twoHanded;
    }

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

    public void unlockSlots(int amount)
            throws InventoryException {

        if (amount <= 0) {
            throw new InventoryException(
                    "Antal slots skal være større end 0."
            );
        }

        int cost = amount * 4;

        if (credits < cost) {
            throw new InventoryException(
                    "Ikke nok credits."
            );
        }

        if (availableSlots + amount > MAX_SLOTS) {
            throw new InventoryException(
                    "Kan ikke overstige 160 slots."
            );
        }

        credits -= cost;
        availableSlots += amount;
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

    public void setAvailableSlots(int availableSlots) {
        this.availableSlots = availableSlots;
    }

    public void setCredits(int credits) {
        this.credits = credits;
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

    public void equipItem(int id)
            throws InventoryException {

        Equipment equipment = null;

        for (Item item : items) {

            if (item.getId() == id &&
                    item instanceof Equipment) {

                equipment = (Equipment) item;
                break;
            }
        }

        if (equipment == null) {
            throw new InventoryException(
                    "Equipment ikke fundet."
            );
        }

        EquipSlot slot = equipment.getSlot();

        if (slot == EquipSlot.TWO_HANDED) {

            if (mainHand != null || offHand != null) {
                throw new InventoryException(
                        "Fjern håndudstyr først."
                );
            }

            twoHanded = equipment;
            return;
        }

        if (twoHanded != null) {
            throw new InventoryException(
                    "Et tohåndsvåben er allerede udstyret."
            );
        }

        if (slot == EquipSlot.MAIN_HAND) {
            mainHand = equipment;
        }

        if (slot == EquipSlot.OFF_HAND) {
            offHand = equipment;
        }
    }

    public List<Item> getItems() {
        return items;
    }
}