
package Inventory;

import java.util.Scanner;

public class InventoryManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ProductDAO dao = new ProductDAO();

        int choice;

        do {
            System.out.println("\n===== INVENTORY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Product");
            System.out.println("2. View All Products");
            System.out.println("3. Update Product");
            System.out.println("4. Delete Product");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");

            try {
                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        System.out.print("Enter Product ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Product Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Price: ");
                        double price = sc.nextDouble();

                        System.out.print("Enter Quantity: ");
                        int quantity = sc.nextInt();

                        if (id <= 0 || name.trim().isEmpty()
                                || price <= 0 || quantity < 0) {
                            System.out.println("Invalid product details!");
                        } else {
                            Product p = new Product(id, name, price, quantity);
                            dao.insertProduct(p);
                        }
                        break;

                    case 2:
                        dao.viewProducts();
                        break;

                    case 3:
                        System.out.print("Enter Product ID to update: ");
                        int updateId = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter New Product Name: ");
                        String newName = sc.nextLine();

                        System.out.print("Enter New Price: ");
                        double newPrice = sc.nextDouble();

                        System.out.print("Enter New Quantity: ");
                        int newQuantity = sc.nextInt();

                        if (newName.trim().isEmpty()
                                || newPrice <= 0 || newQuantity < 0) {
                            System.out.println("Invalid product details!");
                        } else {
                            dao.updateProduct(updateId, newName,
                                    newPrice, newQuantity);
                        }
                        break;

                    case 4:
                        System.out.print("Enter Product ID to delete: ");
                        int deleteId = sc.nextInt();

                        dao.deleteProduct(deleteId);
                        break;

                    case 5:
                        System.out.println("Thank you for using Inventory Management System!");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (java.util.InputMismatchException e) {
                System.out.println("Invalid input! Please enter the correct data type.");
                sc.nextLine();
                choice = 0;
            }

        } while (choice != 5);

        sc.close();
    }
}
