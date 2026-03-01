package dao;

import java.io.BufferedReader;
import java.io.FileReader;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import util.DBConnection;

public class ProductDAO {

    // ADD SINGLE PRODUCT
    public void addProduct(String name, double price, int stock) {

        String sql = "INSERT INTO products (name, price, stock) VALUES (?, ?, ?)";

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setDouble(2, price);
            ps.setInt(3, stock);

            ps.executeUpdate();

           
            System.out.println(" Product added successfulllly");

        } catch (Exception e) {
            System.out.println(" Failed to add poduct");
        }
    }

    // VIEW PRODUCTS WITH PAGINATION
    public void viewProducts(int page, int size) {

        String sql = "SELECT * FROM products LIMIT ? OFFSET ?";
        int offset = (page - 1) * size;

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, size);
            ps.setInt(2, offset);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println(
                        rs.getInt("product_id") + " | " +
                        rs.getString("name") + " | ₹" +
                        rs.getDouble("price") + " | Stock: " +
                        rs.getInt("stock")
                );
            }

          

        } catch (Exception e) {
            System.out.println(" Unable to fetch products");
        }
    }

    // UPDATE PRODUCT PRICE & STOCK
    public void updateProduct(int productId, double price, int stock) {

        String sql = "UPDATE products SET price = ?, stock = ? WHERE product_id = ?";

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setDouble(1, price);
            ps.setInt(2, stock);
            ps.setInt(3, productId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println(" Product updated successfully");
            } else {
                System.out.println(" Product not found");
            }

           

        } catch (Exception e) {
            System.out.println(" Update failed");
        }
    }

    
    //  BULK UPLOAD PRODUCTS FROM CSV

    public void bulkUpload(String filePath) {

        String sql = "INSERT INTO products (name, price, stock) VALUES (?, ?, ?)";
        int batchSize = 20;
        int count = 0;

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            BufferedReader br = new BufferedReader(new FileReader(filePath))
        ) {

            con.setAutoCommit(false); // start transaction

            br.readLine(); // skip header line

            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");

                ps.setString(1, data[0]);
                ps.setDouble(2, Double.parseDouble(data[1]));
                ps.setInt(3, Integer.parseInt(data[2]));

                ps.addBatch();
                count++;

                // Execute batch after every 20 records
                if (count % batchSize == 0) {
                    ps.executeBatch();
                }
            }

            // Execute remaining records (if any)
            ps.executeBatch();
            con.commit();

            System.out.println("Products bulk uploaded successfully in batches of 20");

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Bulk upload failed");
        }
    }

}
