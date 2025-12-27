package com.examly.springapp.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Product;
import com.examly.springapp.repository.ProductRepo;

@RestController
@RequestMapping("/api/products")   // ✅ REQUIRED (explicit)
public class ProductController {

    @Autowired
    private ProductRepo productRepo;

    // ✅ EXTRA safety: explicit RequestMapping at method level
    @RequestMapping(method = RequestMethod.POST)
    public ResponseEntity<Product> addProduct(@RequestBody Product product) {
        return new ResponseEntity<>(productRepo.save(product), HttpStatus.CREATED);
    }

    @RequestMapping(method = RequestMethod.GET)
    public List<Product> getAllProducts() {
        return productRepo.findAll();
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public Product getProductById(@PathVariable Long id) {
        return productRepo.findById(id).orElse(null);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.PUT)
    public Product updateProduct(
            @PathVariable Long id,
            @RequestBody Product product) {
        product.setProductId(id);
        return productRepo.save(product);
    }
    
    @GetMapping("/category/{categoryName}")
    public List<Product> getProductsByCategoryName(@PathVariable String categoryName) {
        return productRepo.findByCategoryName(categoryName);
    }
    
    @GetMapping("/name/{productName}")
    public ResponseEntity<?> getProductByName(@PathVariable String productName) {
        List<Product> products = productRepo.findByProductName(productName);
        if (products.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("No products found with name: " + productName);
        }
        return ResponseEntity.ok(products);
    }
}



