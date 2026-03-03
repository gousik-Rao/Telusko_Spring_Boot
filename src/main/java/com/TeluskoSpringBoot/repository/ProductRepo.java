package com.TeluskoSpringBoot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.TeluskoSpringBoot.model.Product;

@Repository
public interface ProductRepo extends JpaRepository<Product, Integer>{

	
}
