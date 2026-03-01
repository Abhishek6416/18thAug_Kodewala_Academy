//package dao;
//
//import java.sql.Connection;
//import java.sql.ResultSet;
//import java.sql.Statement;
//
//import util.DBConnection;
//
//public class OrderDAO {
//
//    public void orderHistory(int userId, int page, int size) {
//
//        try {
//            // 1. Get connection
//            Connection con = DBConnection.getConnection();
//
//            // 2. Create scrollable ResultSet
//            Statement st = con.createStatement(
//                    ResultSet.TYPE_SCROLL_INSENSITIVE, //allows the code to jump directly to any row like jumping to page 5
//                    ResultSet.CONCUR_READ_ONLY   //means we are only reading data, not changing it.
//            );
//
//            // 3. SQL query
//            String sql = "SELECT * FROM orders " +
//                         "WHERE user_id = " + userId +
//                         " ORDER BY order_date DESC";
//
//            ResultSet rs = st.executeQuery(sql);
//
//            // 4. Calculate starting row
//            int startRow = (page - 1) * size + 1;
//
//            // 5. Move cursor to starting row
//            if (!rs.absolute(startRow)) {
//                System.out.println("No more records");
//                return;
//            }
//
//            // 6. Print records
//            int count = 0;
//            do {
//                System.out.println(
//                        "Order ID: " + rs.getInt("order_id") +
//                        " | Amount: " + rs.getDouble("total_amount") +
//                        " | Date: " + rs.getTimestamp("order_date")
//                );
//                count++;
//            } while (rs.next() && count < size);
//
//           
//        } catch (Exception e) {
//            System.out.println(" Error fetching order history");
//            e.printStackTrace();
//        }
//    }
//}

package dao;

import java.sql.*;
import java.util.List;
import util.DBConnection; // [cite: 152]
import com.kodewala.model.Order; // [cite: 32]

public class OrderDAO {

    /**
     * Method to place an order using JDBC Transactions.
     * It inserts the order record and updates product stock simultaneously. [cite: 13]
     */
    public boolean placeOrder(int userId, List<Order> cartItems, double totalAmount) {
        Connection con = null;
        try {
            con = DBConnection.getConnection(); // [cite: 71, 154]
            con.setAutoCommit(false); // Start Transaction 

            // 1. Insert into orders table [cite: 56-62]
            
            String orderSql = "INSERT INTO orders (user_id, total_amount) VALUES (?, ?)";
            PreparedStatement psOrder = con.prepareStatement(orderSql);
            psOrder.setInt(1, userId);
            psOrder.setDouble(2, totalAmount);
            psOrder.executeUpdate();

            // 2. Update Stock using Batch Processing [cite: 12, 139]
            
            String stockSql = "UPDATE products SET stock = stock - ? WHERE product_id = ?";
            PreparedStatement psStock = con.prepareStatement(stockSql);
            
            for (Order item : cartItems) {
                psStock.setInt(1, item.getQuantity());
                psStock.setInt(2, item.getProductId());
                psStock.addBatch(); // 
            }
            psStock.executeBatch(); // [cite: 140]

            con.commit(); // Save all changes to the database [cite: 141]
            return true;
            
        } catch (Exception e) {
            try { 
                if (con != null) con.rollback(); // Undo changes if something goes wrong
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            e.printStackTrace();
            return false;
        } finally {
            try { 
                if (con != null) con.close(); 
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * Method to view order history with pagination using Scrollable ResultSet. [cite: 14, 154]
     */
    public void orderHistory(int userId, int page, int size) {
        try (Connection con = DBConnection.getConnection()) { // 
            
            // Create scrollable ResultSet 
            Statement st = con.createStatement(
                    ResultSet.TYPE_SCROLL_INSENSITIVE, // Jump directly to rows 
                    ResultSet.CONCUR_READ_ONLY // Read-only mode [cite: 156]
            );

            // SQL query to fetch orders for specific user [cite: 158]
            String sql = "SELECT * FROM orders WHERE user_id = " + userId + " ORDER BY order_date DESC";

            ResultSet rs = st.executeQuery(sql); // [cite: 157]

            // Calculate starting row for pagination [cite: 160]
            int startRow = (page - 1) * size + 1;

            // Move cursor to the starting row based on page number [cite: 162]
            if (!rs.absolute(startRow)) {
                System.out.println("No more records found.");
                return;
            }

            // Print records for the current page [cite: 166-173]
            int count = 0;
            System.out.println("\n--- Order History (Page " + page + ") ---");
            do {
                System.out.println(
                        "Order ID: " + rs.getInt("order_id") +
                        " | Amount: " + rs.getDouble("total_amount") +
                        " | Date: " + rs.getTimestamp("order_date")
                );
                count++;
            } while (rs.next() && count < size);

        } catch (Exception e) {
            System.out.println(" Error fetching order history"); 
            e.printStackTrace();
        }
    }
}
