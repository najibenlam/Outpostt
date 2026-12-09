package org.example.repository;

import org.example.model.*;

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
                (id, name, weight, category, item_type, quantity, equip_slot)
                VALUES (?, ?, ?, ?, ?, ?, ?)
                """;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, item.getId());
            stmt.setString(2, item.getName());
            stmt.setDouble(3, item.getWeight());
            stmt.setString(4, item.getCategory().name());

            if (item instanceof Equipment equipment) {

                stmt.setString(5, "Equipment");
                stmt.setNull(6, java.sql.Types.INTEGER);
                stmt.setString(7, equipment.getSlot().name());

            } else if (item instanceof Consumable consumable) {

                stmt.setString(5, "Consumable");
                stmt.setInt(6, consumable.getQuantity());
                stmt.setNull(7, java.sql.Types.VARCHAR);
            }

            stmt.executeUpdate();

            System.out.println(
                    item.getName() + " gemt i databasen."
            );

        } catch (SQLException e) {
            e.printStackTrace();
        }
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

