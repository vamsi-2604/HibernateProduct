package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {

        Configuration cfg = new Configuration();
        cfg.configure();

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        session.beginTransaction();

        // Insert Product
        Product p = new Product("Laptop", "Dell Laptop", new Date(), "Available");
        session.save(p);

        System.out.println("Product Inserted Successfully");

        // Update Product Status using ID
        Product prod = session.get(Product.class, 1);
        prod.setStatus("Sold");
        session.update(prod);

        System.out.println("Product Updated Successfully");

        session.getTransaction().commit();

        session.close();
        sf.close();
    }
}