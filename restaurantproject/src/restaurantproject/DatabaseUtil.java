package restaurantproject;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DatabaseUtil {

    public static Connection getConnection() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/restaurantdb"; 
        String user = "root";
        String password = ""; 
        return DriverManager.getConnection(url, user, password);
    }

    

    
    public static void insertMenuItem(MenuItem item) {
        String sql = "INSERT INTO menu(id, name, price) VALUES(?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, item.getId());
            stmt.setString(2, item.getName());
            stmt.setDouble(3, item.getPrice());
            stmt.executeUpdate();
            System.out.println("✅ Item inserted: " + item.getName());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Update Menu Item Price
    public static void updateMenuItemPrice(int id, double price) {
        String sql = "UPDATE menu SET price=? WHERE id=?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setDouble(1, price);
            stmt.setInt(2, id);
            int rows = stmt.executeUpdate();
            if (rows > 0) System.out.println("Price updated for ID: " + id);
            else System.out.println("No item found with ID: " + id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    
    public static void deleteMenuItem(int id) {
        String sql = "DELETE FROM menu WHERE id=?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            int rows = stmt.executeUpdate();
            if (rows > 0) System.out.println("Item deleted (ID: " + id + ")");
            else System.out.println("No item found with ID: " + id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    
    public static List<MenuItem> getAllMenuItems() {
        List<MenuItem> list = new ArrayList<>();
        String sql = "SELECT * FROM menu";
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                double price = rs.getDouble("price");
                list.add(new MenuItem(id, name, price));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    

    
    public static void insertOrder(Order order) {
        String sql = "INSERT INTO orders(id, name, price, quantity) VALUES(?, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, order.getId());
            stmt.setString(2, order.getName());
            stmt.setDouble(3, order.getPrice());
            stmt.setInt(4, order.getQuantity());
            stmt.executeUpdate();
            System.out.println("✅ Order inserted: " + order.getName());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    
    public static void showAllOrders() {
        String sql = "SELECT * FROM orders";
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            System.out.println("\n📋 All Orders from DB:");
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                double price = rs.getDouble("price");
                int qty = rs.getInt("quantity");
                System.out.println("ID: " + id + ", Name: " + name + ", Price: " + price + ", Qty: " + qty);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    
    public static void searchOrderById(int id) {
        String sql = "SELECT * FROM orders WHERE id=?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                System.out.println(" Order Found: ID=" + rs.getInt("id") +
                                   ", Name=" + rs.getString("name") +
                                   ", Price=" + rs.getDouble("price") +
                                   ", Qty=" + rs.getInt("quantity"));
            } else {
                System.out.println("⚠ No order found with ID: " + id);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}