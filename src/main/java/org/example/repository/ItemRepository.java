package org.example.repository;

import org.example.config.DatabaseConnection;
import org.example.model.*;
import org.example.repository.InventoryState;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;


public class ItemRepository {

    public void saveItem(Item item) {

        String sql = """
                INSERT INTO items
                (name, weight, category, item_type, quantity, equip_slot)
                VALUES (?, ?, ?, ?, ?, ?)
                """;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, item.getName());
            stmt.setDouble(2, item.getWeight());
            stmt.setString(3, item.getCategory().name());

            if (item instanceof Equipment equipment) {

                stmt.setString(4, "Equipment");
                stmt.setNull(5, java.sql.Types.INTEGER);
                stmt.setString(6, equipment.getSlot().name());

            } else if (item instanceof Consumable consumable) {

                stmt.setString(4, "Consumable");
                stmt.setInt(5, consumable.getQuantity());
                stmt.setNull(6, java.sql.Types.VARCHAR);
            }
            stmt.executeUpdate();

            System.out.println(
                    item.getName() + " gemt i databasen."
            );

        } catch (SQLException e) {
            e.printStackTrace();
        }
        }

    public void saveInventoryState(int availableSlots, int credits) {
        String sql = """
            UPDATE inventory_state
            SET available_slots = ?, credits = ?
            WHERE id = 1
            """;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, availableSlots);
            stmt.setInt(2, credits);
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public InventoryState loadInventoryState() {
        String sql = """
            SELECT available_slots, credits
            FROM inventory_state
            WHERE id = 1
            """;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            if (rs.next()) {
                return new InventoryState(
                        rs.getInt("available_slots"),
                        rs.getInt("credits")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return new InventoryState(40, 480);
    }

    public void clearTable() {

        String sql = "DELETE FROM items";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
        public List<Item> loadItems() {

            List<Item> items = new ArrayList<>();

            String sql = "SELECT * FROM items";

            try (Connection conn = DatabaseConnection.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(sql);
                 ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {

                    String itemType = rs.getString("item_type");

                    if (itemType.equals("Equipment")) {

                        Equipment equipment =
                                new Equipment(
                                        rs.getInt("id"),
                                        rs.getString("name"),
                                        rs.getDouble("weight"),
                                        ItemCategory.valueOf(
                                                rs.getString("category")),
                                        EquipSlot.valueOf(
                                                rs.getString("equip_slot"))
                                );

                        items.add(equipment);

                    } else if (itemType.equals("Consumable")) {

                        Consumable consumable =
                                new Consumable(
                                        rs.getInt("id"),
                                        rs.getString("name"),
                                        rs.getDouble("weight"),
                                        ItemCategory.valueOf(
                                                rs.getString("category")),
                                        rs.getInt("quantity")
                                );

                        items.add(consumable);
                    }
                }

            } catch (SQLException e) {
                e.printStackTrace();
            }

            return items;
        }
    }

