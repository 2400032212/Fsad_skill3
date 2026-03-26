package com.klu.loader;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.klu.entity.Product;
import com.klu.util.HibernateUtil;

public class ProductDataLoader {

    public static void loadProducts() {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.save(new Product("Laptop", 50000, 10));
        session.save(new Product("Mobile", 20000, 20));
        session.save(new Product("Tablet", 15000, 15));
        session.save(new Product("Headphones", 2000, 50));
        session.save(new Product("Keyboard", 1000, 30));

        tx.commit();
        session.close();
    }
}