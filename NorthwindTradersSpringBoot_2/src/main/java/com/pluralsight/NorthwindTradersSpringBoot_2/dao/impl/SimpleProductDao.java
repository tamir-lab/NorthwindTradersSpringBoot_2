package com.pluralsight.NorthwindTradersSpringBoot_2.dao.impl;

import com.pluralsight.NorthwindTradersSpringBoot_2.dao.interfaces.IProductDao;
import com.pluralsight.NorthwindTradersSpringBoot_2.models.Product;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
@Component
public class SimpleProductDao implements IProductDao {

    private List<Product> products;

    public SimpleProductDao(List<Product> products) {
        this.products = new ArrayList<>();

        products.add(new Product("pineapple",1,5.99));
        products.add(new Product("apple",2,0.99));
        products.add(new Product("grape",3,2.99));
        products.add(new Product("pomegranate",4,3.99));
        products.add(new Product("peach",5,1.99));
    }

    @Override
    public Product add(Product product) {
        int maxId = 0;
        for (Product t : products) {
            if (t.getProductId() > maxId) {
                maxId = t.getProductId();
            }
        }
        product.setProductId(maxId + 1); // Increment max ID by 1
        products.add(product);
        return product;
    }

    @Override
    public void update(int productId, Product product) {
        int index = getProductIndex(productId);
        if (index != -1) {
            products.set(index, product);
        }
    }

    @Override
    public void delete(int productId) {
        int index = getProductIndex(productId);
        if (index != -1) {
            products.remove(index);
        }
    }

    @Override
    public Product getProductById(int productId) {
        for (Product product : products) {
            if (product.getProductId() == productId) {
                return product;
            }
        }
        return null;
    }

    @Override
    public List<Product> getAll() {
        return products;
    }
    private int getProductIndex(int transactionId) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getProductId() == transactionId) {
                return i;
            }
        }
        return -1;
    }

}
