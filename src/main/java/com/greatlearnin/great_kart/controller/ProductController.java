package com.greatlearnin.great_kart.controller;


import com.greatlearnin.great_kart.repository.ProductRepository;
import entity.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class ProductController {

    @Autowired
    private ProductRepository productRepository;

    @GetMapping("/products")
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }
    @PostMapping("/products")
    public Product addProduct(@RequestBody Product product) {
        return productRepository.save(product);
    }
    @GetMapping("/product/(id)")
    public ResponseEntity<?>  searchProduct(@PathVariable Long id) {
        Optional<Product> product = productRepository.findById(id);
 /*       if (product.isPresent()) {
            return ResponseEntity.ok(product.get());




        }
        return ResponseEntity.notFound().build();*/

      return productRepository.findById(id)
              .map(ResponseEntity::ok)
              .orElse(ResponseEntity.notFound().build());


    }
    // Get - Getting the resource
    // Post - Add new resource
    // Patch - Update existing resource
    // put - replace existing resource
    // Delete - Delete a resource

    @PatchMapping("/products")
    public Product updateProduct(@RequestBody Product product) {
        // Validate if product exist before doing save
        return productRepository.save(product);
    }
    @DeleteMapping("/products/id")
    public void delete(@PathVariable Long id) {
        productRepository.deleteById(id);
    }

    @GetMapping("/products")
    public Product searchByName(@RequestParam String name) {
        return productRepository.findByName(name);

    }
}
