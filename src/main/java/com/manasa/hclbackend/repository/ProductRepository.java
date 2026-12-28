package com.manasa.hclbackend.repository;

import com.manasa.hclbackend.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Integer> {
}
