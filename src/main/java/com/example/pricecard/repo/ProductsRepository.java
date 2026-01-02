package com.example.pricecard.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.pricecard.model.Products;

public interface ProductsRepository extends JpaRepository<Products,Long> {

}
