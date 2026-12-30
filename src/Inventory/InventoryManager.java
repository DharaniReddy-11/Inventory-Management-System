
package Inventory;

public class InventoryManager {

    Product[] products = new Product[100];
    int totalProducts = 0;

    // Add Product
    public void addProduct(Product p) {
        if (totalProducts >= products.length) {
            System.out.println("Inventory is full");
            return;
        }

        if (searchProduct(p.pid) != null) {
            System.out.println("Duplicate Product ID");
            return;
        }

        products[totalProducts] = p;
        totalProducts++;

        System.out.println("Product added successfully");
    }

    // Search Product
    public Product searchProduct(int id) {
        for (int i = 0; i < totalProducts; i++) {
            if (products[i].pid == id) {
                return products[i];
            }
        }
        return null;
    }

    // View All Products
    public void viewProducts() {
        if (totalProducts == 0) {
            System.out.println("No products available");
            return;
        }

        for (int i = 0; i < totalProducts; i++) {
            displayProduct(products[i]);
        }
    }

    // Display One Product
    public void displayProduct(Product p) {
        System.out.println("ID: " + p.pid);
        System.out.println("Name: " + p.name);
        System.out.println("Price: " + p.price);
        System.out.println("Quantity: " + p.quantity);
        System.out.println("Product Value: " + (p.price * p.quantity));
        System.out.println("------------------------");
    }

    // Add Stock
    public void addStock(int id, int amount) {
        Product p = searchProduct(id);

        if (p == null) {
            System.out.println("Product not found");
        } else if (amount <= 0) {
            System.out.println("Invalid amount");
        } else {
            p.quantity += amount;
            System.out.println("Stock added successfully");
        }
    }

    // Sell Stock
    public void sellStock(int id, int amount) {
        Product p = searchProduct(id);

        if (p == null) {
            System.out.println("Product not found");
        } else if (amount <= 0) {
            System.out.println("Invalid amount");
        } else if (p.quantity >= amount) {
            p.quantity -= amount;
            System.out.println("Product sold successfully");
        } else {
            System.out.println("Insufficient stock");
        }
    }

    // Update Price
    public void updatePrice(int id, double newPrice) {
        Product p = searchProduct(id);

        if (p == null) {
            System.out.println("Product not found");
        } else if (newPrice <= 0) {
            System.out.println("Invalid price");
        } else {
            p.price = newPrice;
            System.out.println("Price updated successfully");
        }
    }

    // Update Product Name
    public void updateName(int id, String newName) {
        Product p = searchProduct(id);

        if (p == null) {
            System.out.println("Product not found");
        } else if (newName == null || newName.trim().isEmpty()) {
            System.out.println("Invalid product name");
        } else {
            p.name = newName;
            System.out.println("Name updated successfully");
        }
    }

    // Stock Status
    public void stockStatus(int id) {
        Product p = searchProduct(id);

        if (p == null) {
            System.out.println("Product not found");
        } else if (p.quantity == 0) {
            System.out.println("Out of Stock");
        } else if (p.quantity <= 5) {
            System.out.println("Low Stock");
        } else {
            System.out.println("Stock Available");
        }
    }

    // Total Inventory Value
    public double totalInventoryValue() {
        double total = 0;

        for (int i = 0; i < totalProducts; i++) {
            total += products[i].price * products[i].quantity;
        }

        return total;
    }

    // Low Stock Alert
    public void lowStockAlert() {
        boolean found = false;

        for (int i = 0; i < totalProducts; i++) {
            if (products[i].quantity <= 5) {
                displayProduct(products[i]);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No low-stock products");
        }
    }

    // Product Summary
    public void productSummary() {
        if (totalProducts == 0) {
            System.out.println("No products available");
            return;
        }

        for (int i = 0; i < totalProducts; i++) {
            Product p = products[i];

            System.out.println("ID: " + p.pid);
            System.out.println("Name: " + p.name);
            System.out.println("Price: " + p.price);
            System.out.println("Quantity: " + p.quantity);
            System.out.println("Value: " + (p.price * p.quantity));

            if (p.quantity == 0) {
                System.out.println("Status: Out of Stock");
            } else if (p.quantity <= 5) {
                System.out.println("Status: Low Stock");
            } else {
                System.out.println("Status: Available");
            }

            System.out.println("------------------------");
        }
    }

    // Total Product Count
    public int getTotalProducts() {
        return totalProducts;
    }
}

