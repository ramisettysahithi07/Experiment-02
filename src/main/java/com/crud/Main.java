package com.crud;

import com.crud.dao.ProductDAO;
import com.crud.entity.Product;

public class Main {
    public static void main(String[] args) {
        ProductDAO dao = new ProductDAO();
        
        // CREATE - Insert multiple products
        System.out.println("=== Inserting Products ===");
        Product p1 = new Product("Laptop", "Dell XPS 15", 1200.00, 10);
        Product p2 = new Product("Mouse", "Wireless Mouse", 25.50, 50);
        Product p3 = new Product("Keyboard", "Mechanical Keyboard", 75.00, 30);
        Product p4 = new Product("Monitor", "27 inch 4K", 350.00, 15);
        
        dao.save(p1);
        dao.save(p2);
        dao.save(p3);
        dao.save(p4);
        System.out.println("Products inserted successfully!");
        
        // READ - Retrieve product by ID
        System.out.println("\n=== Retrieving Product by ID ===");
        Product retrieved = dao.getById(2L);
        System.out.println("Retrieved: " + retrieved);
        
        // UPDATE - Update price and quantity
        System.out.println("\n=== Updating Product ===");
        if (retrieved != null) {
            retrieved.setPrice(30.00);
            retrieved.setQuantity(45);
            dao.update(retrieved);
            System.out.println("Updated: " + dao.getById(2L));
        }
        
        // DELETE - Delete discontinued product
        System.out.println("\n=== Deleting Product ===");
        dao.delete(4L);
        System.out.println("Product with ID 4 deleted");
        Product deleted = dao.getById(4L);
        System.out.println("Verification (should be null): " + deleted);
        
        HibernateUtil.shutdown();
    }
}
