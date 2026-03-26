package com.klu.demo;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import com.klu.entity.Product;
import com.klu.util.HibernateUtil;

public class HQLDemo {
	
	public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        sortByPriceAsc(session);
        sortByQuantityDesc(session);
        firstThree(session);
        countProducts(session);
        minMaxPrice(session);

        session.close();
    }

    // Sort price ASC
    public static void sortByPriceAsc(Session session) {
        Query<Product> q = session.createQuery("FROM Product p ORDER BY p.price ASC", Product.class);
        List<Product> list = q.list();
        System.out.println("\n--- Price Ascending ---");
        list.forEach(System.out::println);
    }

    // Sort quantity DESC
    public static void sortByQuantityDesc(Session session) {
        Query<Product> q = session.createQuery("FROM Product p ORDER BY p.quantity DESC", Product.class);
        System.out.println("\n--- Quantity Descending ---");
        q.list().forEach(System.out::println);
    }

    // Pagination
    public static void firstThree(Session session) {
        Query<Product> q = session.createQuery("FROM Product", Product.class);
        q.setFirstResult(0);
        q.setMaxResults(3);
        System.out.println("\n--- First 3 Products ---");
        q.list().forEach(System.out::println);
    }

    // Count
    public static void countProducts(Session session) {
        Query<Long> q = session.createQuery("SELECT COUNT(p) FROM Product p", Long.class);
        System.out.println("\nTotal Products = " + q.uniqueResult());
    }

    // Min Max
    public static void minMaxPrice(Session session) {
        Query<Object[]> q = session.createQuery("SELECT MIN(p.price), MAX(p.price) FROM Product p", Object[].class);
        Object[] r = q.uniqueResult();
        System.out.println("\nMin Price = " + r[0]);
        System.out.println("Max Price = " + r[1]);
    }

}
