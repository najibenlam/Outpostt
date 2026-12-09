package org.example.ui;
import org.example.repository.ItemRepository;
import org.example.repository.InventoryState;
import org.example.model.*;
import org.example.service.InventoryService;
import java.util.List;

import java.util.Scanner;
import org.example.util.InventoryException;

public class InventoryUI {

    private Scanner scanner;
    private InventoryService inventoryService;
    private ItemRepository itemRepository;

    public InventoryUI() {
        scanner = new Scanner(System.in);
        inventoryService = new InventoryService();
        itemRepository = new ItemRepository();

        loadInventory();
    }

    public void start() {

        boolean running = true;

        while (running) {

            System.out.println("\n=== OUTPOST MERIDIAN ===");
            System.out.println("1. Tilføj item");
            System.out.println("2. Vis inventory");
            System.out.println("3. Fjern item");
            System.out.println("4. Søg item");
            System.out.println("5. Sortér inventory");
            System.out.println("6. Lås slots op");
            System.out.println("7. Equip item");
            System.out.println("0. Afslut");

            System.out.print("Vælg: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 0:
                    running = false;
                    break;

                case 1:
                    addItem();
                    break;

                case 2:
                    showInventory();
                    break;

                case 3:
                    removeItem();
                    break;

                case 4:
                    searchItem();
                    break;

                case 5:
                    sortInventory();
                    break;

                case 6:
                    unlockSlots();
                    break;

                case 7:
                    equipItem();
                    break;


                default:
                    System.out.println("Ugyldigt valg");
            }
        }
    }

    private void addItem() {

        System.out.println("\nVælg item:");
        System.out.println("1. Laser Rifle");
        System.out.println("2. Explorer Helmet");
        System.out.println("3. Energy Cell");

        int choice = scanner.nextInt();

        Item item = null;

        switch (choice) {

            case 1:
                item = new Equipment(
                        0,
                        "Laser Rifle",
                        7.5,
                        ItemCategory.WEAPON,
                        EquipSlot.TWO_HANDED
                );
                break;

            case 2:
                item = new Equipment(
                       0,
                        "Explorer Helmet",
                        2.0,
                        ItemCategory.HELMET,
                        EquipSlot.HEAD
                );
                break;

            case 3:
                item = new Consumable(
                        0,
                        "Energy Cell",
                        0.5,
                        ItemCategory.CONSUMABLE,
                        10
                );
                break;
        }

        if (item != null) {
            boolean added = inventoryService.addItem(item);

            if (added) {

                saveInventory();
                loadInventory();
                System.out.println(item.getName() + " tilføjet.");

            } else {

                System.out.println("Kunne ikke tilføje item.");
            }
        }
    }

    private void equipItem() {

        System.out.println("\nVælg item-ID:");

        for (Item item :
                inventoryService.getInventory().getItems()) {

            if (item instanceof Equipment) {
                System.out.println(
                        item.getId() + " - "
                                + item.getName());
            }
        }

        int id = scanner.nextInt();
        scanner.nextLine();

        try {

            inventoryService.equipItem(id);

            System.out.println(
                    "Item udstyret."
            );

        } catch (InventoryException e) {

            System.out.println(
                    e.getMessage()
            );
        }
    }

    private void removeItem() {

        System.out.println("\nItems i inventory:");

        for (Item item : inventoryService.getInventory().getItems()) {
            System.out.println(
                    item.getId() + " - " +
                            item.getName()
            );
        }

        System.out.print("Indtast ID på item der skal fjernes: ");

        int id = scanner.nextInt();
        scanner.nextLine();

        boolean removed = inventoryService.removeItem(id);

        if (removed) {

            saveInventory();
            loadInventory();

            System.out.println("Item fjernet.");

        } else {

            System.out.println("Item ikke fundet.");
        }
    }

    private void saveInventory() {

        itemRepository.clearTable();

        for (Item item :
                inventoryService.getInventory().getItems()) {

            itemRepository.saveItem(item);
        }

        itemRepository.saveInventoryState(
                inventoryService.getAvailableSlots(),
                inventoryService.getCredits()
        );

        System.out.println("Inventory gemt.");

    }

    private void loadInventory() {

        InventoryState state = itemRepository.loadInventoryState();

        inventoryService.setAvailableSlots(state.availableSlots());
        inventoryService.setCredits(state.credits());

        List<Item> loadedItems =
                itemRepository.loadItems();

        inventoryService.clearInventory();

        for (Item item : loadedItems) {
            inventoryService.addLoadedItem(item);
        }

        System.out.println(
                loadedItems.size()
                        + " items indlæst fra databasen."
        );
    }

    private void unlockSlots() {

        System.out.println("\nCredits: "
                + inventoryService.getCredits());

        System.out.println("Pris pr. slot: 4 credits");

        System.out.print(
                "Hvor mange slots vil du købe? ");

        int amount = scanner.nextInt();
        scanner.nextLine();

        try {

            inventoryService.unlockSlots(amount);

            saveInventory();

            System.out.println("Slots købt!");

            System.out.println("Nye slots: "
                    + inventoryService.getAvailableSlots());

            System.out.println("Credits tilbage: "
                    + inventoryService.getCredits());

        } catch (InventoryException e) {

            System.out.println(
                    "Fejl: " + e.getMessage());
        }
    }

    private void searchItem() {

        System.out.print("Navn på item: ");

        String name = scanner.nextLine();

        Item item = inventoryService.findItem(name);

        if (item != null) {
            System.out.println("Fundet:");
            System.out.println(item);
        } else {
            System.out.println("Item ikke fundet.");
        }
    }
    private void sortInventory() {

        System.out.println("\nSortér efter:");
        System.out.println("1. Navn");
        System.out.println("2. Vægt");

        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {

            case 1:
                inventoryService.sortByName();
                System.out.println("Inventory sorteret efter navn.");
                break;

            case 2:
                inventoryService.sortByWeight();
                System.out.println("Inventory sorteret efter vægt.");
                break;

            default:
                System.out.println("Ugyldigt valg.");
        }
    }


    private void showInventory() {

        System.out.println("\n=== INVENTORY ===");

        for (Item item : inventoryService.getInventory().getItems()) {
            System.out.println(item);
        }

        System.out.println("------------------");

        System.out.println("Antal items: "
                + inventoryService.getUsedSlots());

        System.out.println("Brugte slots: "
                + inventoryService.getUsedSlots()
                + "/"
                + inventoryService.getAvailableSlots());

        System.out.println("Samlet vægt: "
                + inventoryService.getTotalWeight()
                + "/60.0 kg");

        System.out.println("\n=== EQUIPPED ===");

        System.out.println(
                "Main Hand: "
                        + inventoryService.getInventory()
                        .getMainHand());

        System.out.println(
                "Off Hand: "
                        + inventoryService.getInventory()
                        .getOffHand());

        System.out.println(
                "Two Handed: "
                        + inventoryService.getInventory()
                        .getTwoHanded());
    }

}
