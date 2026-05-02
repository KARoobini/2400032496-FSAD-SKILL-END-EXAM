package com.klef.fsad.exam.main;

import com.klef.fsad.exam.dao.ProductDAO;
import com.klef.fsad.exam.entity.Product;

import java.util.Date;

public class MainApp {
    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        // INSERT
        Product p = new Product("Mobile", "Samsung", new Date(), "Available");
        dao.insertProduct(p);

        // UPDATE (change ID accordingly)
        dao.updateProduct(1, "Smartphone", "Out of Stock");
    }
}