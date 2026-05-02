package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration().configure().buildSessionFactory();

        // I. Insert a new record
        Session session1 = factory.openSession();
        Transaction tx1 = session1.beginTransaction();

        Product p = new Product();
        p.setName("AC");
        p.setDescription("1.5 Ton Split Air Conditioner");
        p.setDate(new Date());
        p.setStatus("Available");
        p.setPrice(35000.00);
        p.setName("Mobile Phone");
        p.setDescription("Latest smartphone");
        p.setDate(new Date());
        p.setStatus("Available");
        p.setPrice(25000.00);


        session1.save(p);
        tx1.commit();
        session1.close();
        System.out.println("Product inserted with ID: " + p.getId());

        // II. Update Name and Status based on ID
        Session session2 = factory.openSession();
        Transaction tx2 = session2.beginTransaction();

        Product existing = session2.get(Product.class, p.getId());
        if (existing != null) {
            existing.setName("Gaming Laptop");
            existing.setStatus("Out of Stock");
            session2.update(existing);
            tx2.commit();
            System.out.println("Product updated successfully for ID: " + existing.getId());
        }
        session2.close();

        factory.close();
    }
}
