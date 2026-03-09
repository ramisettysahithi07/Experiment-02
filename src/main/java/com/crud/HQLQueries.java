package com.crud;

import com.crud.dao.ProductDAO;
import com.crud.entity.Product;
import org.hibernate.Session;
import org.hibernate.query.Query;
import java.util.List;

public class HQLQueries {
    
    public static void main(String[] args) {
        ProductDAO dao = new ProductDAO();
        
        // Add 5-8 additional products
        System.out.println("=== Adding Products ===");
        dao.save(new Product("Smartphone", "Electronics", 699.99, 25));
        dao.save(new Product("Tablet", "Electronics", 399.99, 15));
        dao.save(new Product("Headphones", "Electronics", 89.99, 40));
        dao.save(new Product("Smartwatch", "Electronics", 249.99, 20));
        dao.save(new Product("Speaker", "Electronics", 129.99, 0));
        dao.save(new Product("Camera", "Electronics", 899.99, 8));
        dao.save(new Product("Charger", "Accessories", 19.99, 100));
        dao.save(new Product("Cable", "Accessories", 9.99, 150));
        
        Session session = HibernateUtil.getSessionFactory().openSession();
        
        // 3a. Sort by price - Ascending
        System.out.println("\n=== Products Sorted by Price (Ascending) ===");
        Query<Product> q1 = session.createQuery("FROM Product ORDER BY price ASC", Product.class);
        q1.list().forEach(System.out::println);
        
        // 3b. Sort by price - Descending
        System.out.println("\n=== Products Sorted by Price (Descending) ===");
        Query<Product> q2 = session.createQuery("FROM Product ORDER BY price DESC", Product.class);
        q2.list().forEach(System.out::println);
        
        // 4. Sort by quantity (highest first)
        System.out.println("\n=== Products Sorted by Quantity (Highest First) ===");
        Query<Product> q3 = session.createQuery("FROM Product ORDER BY quantity DESC", Product.class);
        q3.list().forEach(System.out::println);
        
        // 5a. Pagination - First 3 products
        System.out.println("\n=== First 3 Products ===");
        Query<Product> q4 = session.createQuery("FROM Product", Product.class);
        q4.setFirstResult(0);
        q4.setMaxResults(3);
        q4.list().forEach(System.out::println);
        
        // 5b. Pagination - Next 3 products
        System.out.println("\n=== Next 3 Products ===");
        Query<Product> q5 = session.createQuery("FROM Product", Product.class);
        q5.setFirstResult(3);
        q5.setMaxResults(3);
        q5.list().forEach(System.out::println);
        
        // 6a. Count total products
        System.out.println("\n=== Total Product Count ===");
        Query<Long> q6 = session.createQuery("SELECT COUNT(p) FROM Product p", Long.class);
        System.out.println("Total: " + q6.uniqueResult());
        
        // 6b. Count products where quantity > 0
        System.out.println("\n=== Products with Quantity > 0 ===");
        Query<Long> q7 = session.createQuery("SELECT COUNT(p) FROM Product p WHERE p.quantity > 0", Long.class);
        System.out.println("Count: " + q7.uniqueResult());
        
        // 6c. Count products grouped by description
        System.out.println("\n=== Count by Description ===");
        Query<Object[]> q8 = session.createQuery("SELECT p.description, COUNT(p) FROM Product p GROUP BY p.description", Object[].class);
        q8.list().forEach(row -> System.out.println(row[0] + ": " + row[1]));
        
        // 6d. Min and Max price
        System.out.println("\n=== Min and Max Price ===");
        Query<Object[]> q9 = session.createQuery("SELECT MIN(p.price), MAX(p.price) FROM Product p", Object[].class);
        Object[] result = q9.uniqueResult();
        System.out.println("Min: " + result[0] + ", Max: " + result[1]);
        
        // 7. GROUP BY description
        System.out.println("\n=== Products Grouped by Description ===");
        Query<Object[]> q10 = session.createQuery("SELECT p.description, COUNT(p), AVG(p.price) FROM Product p GROUP BY p.description", Object[].class);
        q10.list().forEach(row -> System.out.println(row[0] + " - Count: " + row[1] + ", Avg Price: " + row[2]));
        
        // 8. WHERE - Price range
        System.out.println("\n=== Products in Price Range (50-500) ===");
        Query<Product> q11 = session.createQuery("FROM Product WHERE price BETWEEN 50 AND 500", Product.class);
        q11.list().forEach(System.out::println);
        
        // 9a. LIKE - Names starting with 'S'
        System.out.println("\n=== Names Starting with 'S' ===");
        Query<Product> q12 = session.createQuery("FROM Product WHERE name LIKE 'S%'", Product.class);
        q12.list().forEach(System.out::println);
        
        // 9b. LIKE - Names ending with 'r'
        System.out.println("\n=== Names Ending with 'r' ===");
        Query<Product> q13 = session.createQuery("FROM Product WHERE name LIKE '%r'", Product.class);
        q13.list().forEach(System.out::println);
        
        // 9c. LIKE - Names containing 'phone'
        System.out.println("\n=== Names Containing 'phone' ===");
        Query<Product> q14 = session.createQuery("FROM Product WHERE name LIKE '%phone%'", Product.class);
        q14.list().forEach(System.out::println);
        
        // 9d. LIKE - Names with exact length (6 characters)
        System.out.println("\n=== Names with 6 Characters ===");
        Query<Product> q15 = session.createQuery("FROM Product WHERE LENGTH(name) = 6", Product.class);
        q15.list().forEach(System.out::println);
        
        session.close();
        HibernateUtil.shutdown();
    }
}
