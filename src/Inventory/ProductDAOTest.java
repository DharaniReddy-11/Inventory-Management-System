
package Inventory;

public class ProductDAOTest {

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        // CREATE
        System.out.println("\n--- CREATE ---");

        Product p = new Product(106, "Tablet", 25000, 10);
        dao.insertProduct(p);

        // READ
        System.out.println("\n--- READ ---");

        dao.viewProducts();

        // UPDATE
        System.out.println("\n--- UPDATE ---");

        dao.updateProduct(106, "Samsung Tablet", 28000, 15);

        // READ AFTER UPDATE
        dao.viewProducts();

        // DELETE
        System.out.println("\n--- DELETE ---");

        dao.deleteProduct(106);

        // READ AFTER DELETE
        dao.viewProducts();
    }
}
