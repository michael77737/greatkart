package com.greatlearnin.great_kart.repository;


import entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductRepository extends JpaRepository<Product, Long> {



    // Query methods
    Product findByName(String name);

    @Query
    Product someCustomQuery(@Param("name") String name, String price);
}