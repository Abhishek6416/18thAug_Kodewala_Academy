package main;

import java.util.Scanner;

import service.UserService;
import service.ProductService;
import service.OrderService;

import dao.ProductDAO;
import dao.OrderDAO;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        UserService userService = new UserService();
        ProductService productService = new ProductService();
        OrderService orderService = new OrderService();

        ProductDAO productDAO = new ProductDAO();
        OrderDAO orderDAO = new OrderDAO();

        int userId = -1;

        while (true) {

            /* ================= NOT LOGGED IN ================= */
            if (userId == -1) {

                System.out.println("\n1. Register");
                System.out.println("2. Login");
                System.out.println("3. Exit");
                System.out.print("Choose: ");

                int ch = sc.nextInt();
                sc.nextLine();

                if (ch == 1) {
                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    System.out.print("Password: ");
                    String password = sc.nextLine();

                    userService.register(name, email, password);

                } else if (ch == 2) {
                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    System.out.print("Password: ");
                    String password = sc.nextLine();

                    userId = userService.login(email, password);

                    if (userId == -1) {
                        System.out.println("Login failed!");
                    } else {
                        System.out.println("Login successful!");
                    }

                } else {
                    System.out.println("Application closed.");
                    break;
                }
            }

            /* ================= LOGGED IN ================= */
            else {

                System.out.println("\n----- MAIN MENU -----");
                System.out.println("1. Add Product");
                System.out.println("2. View Products");
                System.out.println("3. Update Product");
                System.out.println("4. Bulk Upload Products");

                System.out.println("5. Add Product to Cart");
                System.out.println("6. View / Modify Cart");
                System.out.println("7. Checkout (Place Order)");
                System.out.println("8. Order History");

                System.out.println("9. Logout");
                System.out.print("Choose: ");

                int ch = sc.nextInt();
                sc.nextLine();

                switch (ch) {

                    /* -------- PRODUCT MANAGEMENT -------- */
                    case 1:
                        System.out.print("Product Name: ");
                        String name = sc.nextLine();

                        System.out.print("Price: ");
                        double price = sc.nextDouble();

                        System.out.print("Stock: ");
                        int stock = sc.nextInt();

                        productService.addProduct(name, price, stock);
                        break;

                    case 2:
                        System.out.print("Page No: ");
                        int page = sc.nextInt();

                        productService.viewProducts(page, 5);
                        break;

                    case 3:
                        System.out.print("Product ID: ");
                        int pid = sc.nextInt();

                        System.out.print("New Price: ");
                        double newPrice = sc.nextDouble();

                        System.out.print("New Stock: ");
                        int newStock = sc.nextInt();

                        productService.updateProduct(pid, newPrice, newStock);
                        break;

                    case 4:
                        productDAO.bulkUpload("product_bulk_upload.csv");
                        break;

                    /* -------- ORDER / CART -------- */
                    case 5:
                        System.out.print("Product ID: ");
                        int productId = sc.nextInt();

                        System.out.print("Quantity: ");
                        int qty = sc.nextInt();

                        // Ideally fetch product details from DB
                        orderService.addToCart(productId, "Product Item", 500.0, qty);
                        break;

                    case 6:
                        orderService.viewCart();
                        break;

                    case 7:
                        orderService.processCheckout(userId);
                        break;

                    case 8:
                        System.out.print("Page No: ");
                        int orderPage = sc.nextInt();

                        orderDAO.orderHistory(userId, orderPage, 5);
                        break;

                    case 9:
                        userId = -1;
                        System.out.println("Logged out successfully.");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }
            }
        }

        sc.close();
    }
}
