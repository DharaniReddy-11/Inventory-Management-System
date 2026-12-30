
package Inventory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ProductDAO {

    // 1. CREATE - Insert Product
    public void insertProduct(Product p) {

        String sql = "INSERT INTO products (pid, name, price, quantity) VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) return;

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, p.pid);
                ps.setString(2, p.name);
                ps.setDouble(3, p.price);
                ps.setInt(4, p.quantity);

                int rows = ps.executeUpdate();

                if (rows > 0) {
                    System.out.println("Product inserted successfully!");
                }
            }

        } catch (SQLException e) {

            if (e instanceof java.sql.SQLIntegrityConstraintViolationException) {
                System.out.println("Product ID already exists!");
            } else {
                System.out.println("Error inserting product!");
                e.printStackTrace();
            }
        }
    }

    // 2. READ - View All Products
    public void viewProducts() {

        String sql = "SELECT * FROM products";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) return;

            try (PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                System.out.println("\n----- PRODUCT DETAILS -----");

                while (rs.next()) {

                    System.out.println("Product ID: " + rs.getInt("pid"));
                    System.out.println("Name: " + rs.getString("name"));
                    System.out.println("Price: " + rs.getDouble("price"));
                    System.out.println("Quantity: " + rs.getInt("quantity"));

                    System.out.println("--------------------------");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error viewing products!");
            e.printStackTrace();
        }
    }

    // 3. UPDATE - Update Product
    public void updateProduct(int id, String name, double price, int quantity) {

        String sql = "UPDATE products SET name = ?, price = ?, quantity = ? WHERE pid = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) return;

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, name);
                ps.setDouble(2, price);
                ps.setInt(3, quantity);
                ps.setInt(4, id);

                int rows = ps.executeUpdate();

                if (rows > 0) {
                    System.out.println("Product updated successfully!");
                } else {
                    System.out.println("Product not found!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error updating product!");
            e.printStackTrace();
        }
    }

    // 4. DELETE - Delete Product
    public void deleteProduct(int id) {

        String sql = "DELETE FROM products WHERE pid = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) return;

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, id);

                int rows = ps.executeUpdate();

                if (rows > 0) {
                    System.out.println("Product deleted successfully!");
                } else {
                    System.out.println("Product not found!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error deleting product!");
            e.printStackTrace();
        }
    }
}
