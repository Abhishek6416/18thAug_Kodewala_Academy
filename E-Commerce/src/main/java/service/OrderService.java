package service;

import java.util.ArrayList;
import java.util.List;

import com.kodewala.model.Order;

import dao.OrderDAO;

public class OrderService {
	
	private List<Order> cart = new ArrayList<>(); // Your ArrayList Cart
    private OrderDAO orderDAO = new OrderDAO();

    public void addToCart(int id, String name, double price, int qty) {
        cart.add(new Order(id, name, price, qty));
        System.out.println("Item added to cart successfully!");
    }

    public void viewCart() {
        if (cart.isEmpty()) { System.out.println("Cart is empty!"); return; }
        System.out.println("--- Current Cart ---");
        cart.forEach(item -> System.out.println(item.getProductName() + " | Qty: " + item.getQuantity()));
    }

    public void processCheckout(int userId) {
        if (cart.isEmpty()) return;
        double total = cart.stream().mapToDouble(Order::getSubtotal).sum();
        if (orderDAO.placeOrder(userId, cart, total)) {
            System.out.println("Order Placed Successfully!");
            cart.clear(); // Empty cart after success
        } else {
            System.out.println("Order failed during transaction.");
        }
    }

}
