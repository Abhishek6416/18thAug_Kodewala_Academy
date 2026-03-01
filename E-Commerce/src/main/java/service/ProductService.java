package service;

import dao.ProductDAO;

public class ProductService {

    public ProductDAO productDAO = new ProductDAO();

    // ADD PRODUCT
    public void addProduct(String name, double price, int stock) {

        // Validation
        if (price <= 0) {
            System.out.println(" Price must be greater than 0");
            return;
        }

        if (stock < 0) {
            System.out.println(" Stock cannot be negative");
            return;
        }

        // Call DAO
        productDAO.addProduct(name, price, stock);
    }

    // VIEW PRODUCTS
    public void viewProducts(int page, int size) {
        productDAO.viewProducts(page, size);
    }

    // UPDATE PRODUCT
    public void updateProduct(int productId, double price, int stock) {

        // Validation
        if (price <= 0) {
            System.out.println(" Invalid price");
            return;
        }

        if (stock < 0) {
            System.out.println(" Invalid stock");
            return;
        }

        // Call DAO
        productDAO.updateProduct(productId, price, stock);
    }
}
