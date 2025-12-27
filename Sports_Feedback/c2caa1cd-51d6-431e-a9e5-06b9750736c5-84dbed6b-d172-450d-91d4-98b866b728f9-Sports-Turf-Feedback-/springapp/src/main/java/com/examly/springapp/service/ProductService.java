package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.Product;

public interface ProductService {

    Product add(Product product);

    List<Product> getAll();

    Product getById(Long id);

    Product update(Long id, Product product);
}



