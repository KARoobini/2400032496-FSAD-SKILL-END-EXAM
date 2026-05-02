package com.klef.fsad.exam.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.klef.fsad.exam.entity.Product;
import com.klef.fsad.exam.util.HibernateUtil;

public class ProductDAO {

    // INSERT
    public void insertProduct(Product p) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.save(p);

        tx.commit();
        session.close();
    }

    // UPDATE
    public void updateProduct(int id, String name, String status) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Product p = session.get(Product.class, id);

        if (p != null) {
            p.setName(name);
            p.setStatus(status);
            session.update(p);
        } else {
            System.out.println("Product not found");
        }

        tx.commit();
        session.close();
    }
}