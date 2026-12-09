package org.example;
import java.util.List;
import org.example.model.*;
import org.example.repository.ItemRepository;


public class Main {

    public static void main(String[] args) {

        ItemRepository repository =
                new ItemRepository();

        List<Item> items =
                repository.loadItems();

        for (Item item : items) {

            System.out.println(item);
        }
    }
}