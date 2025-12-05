package com.pluralsight.NorthwindTradersSpringBoot_2.dao.interfaces;

import com.pluralsight.NorthwindTradersSpringBoot_2.models.Product;
import org.springframework.stereotype.Component;

import java.util.List;
@Component
public interface IProductDao {
    Product add(Product product);
    void update(int productId, Product product);
    void delete(int transactionId);
    Product getProductById(int transactionId);
    List<Product> getAll();

}
