package org.example.model;

public class Equipment extends Item {

    private EquipSlot slot;

    public Equipment(int id,
                     String name,
                     double weight,
                     ItemCategory category,
                     EquipSlot slot) {

        super(id, name, weight, category);
        this.slot = slot;
    }

    public EquipSlot getSlot() {
        return slot;
    }

    @Override
    public String toString() {
        return getId() + " | " + getName() + " | " + getCategory() + " | " + getWeight() + " kg | " + getSlot();
    }
}