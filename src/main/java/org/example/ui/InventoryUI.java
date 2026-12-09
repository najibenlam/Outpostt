package org.example.ui;
import org.example.repository.ItemRepository;
import org.example.model.*;
import org.example.service.InventoryService;
import java.util.List;

import java.util.Scanner;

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
                        1,
                        "Laser Rifle",
                        7.5,
                        ItemCategory.WEAPON,
                        EquipSlot.TWO_HANDED
                );
                break;

            case 2:
                item = new Equipment(
                        2,
                        "Explorer Helmet",
                        2.0,
                        ItemCategory.HELMET,
                        EquipSlot.HEAD
                );
                break;

            case 3:
                item = new Consumable(
                        3,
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

                System.out.println(item.getName() + " tilføjet.");

            } else {

                System.out.println("Kunne ikke tilføje item.");
            }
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

        System.out.println("Inventory gemt.");
    }

    private void loadInventory() {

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

        System.out.print("Hvor mange slots vil du købe? ");

        int amount = scanner.nextInt();
        scanner.nextLine();

        boolean success =
                inventoryService.unlockSlots(amount);

        if (success) {

            System.out.println("Slots købt!");

            System.out.println("Nye slots: "
                    + inventoryService.getAvailableSlots());

            System.out.println("Credits tilbage: "
                    + inventoryService.getCredits());

        } else {

            System.out.println(
                    "Ikke nok credits eller for mange slots.");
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
    }
}
