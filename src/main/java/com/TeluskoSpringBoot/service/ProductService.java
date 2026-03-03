package com.TeluskoSpringBoot.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.TeluskoSpringBoot.model.Product;
import com.TeluskoSpringBoot.repository.ProductRepo;

@Service
public class ProductService {
	
	ProductRepo productRepo;
	
	public ProductService(ProductRepo repo) {
		productRepo = repo;
	}

//	List<Product> products = new ArrayList<>(Arrays.asList(
//			new Product(101, "Mobile", 1000),
//			new Product(102, "Laptop", 5000)));
	
	public List<Product> getProducts(){
		return productRepo.findAll();
	}

	public Product getProductById(int prodId) {
		return productRepo.findById(prodId).orElse(new Product());
	}
	
	public void addProduct(Product product) {
		productRepo.save(product);
	}
	
	public void updateProduct(Product prod) {
		productRepo.save(prod);
	}

	public void deleteProduct(int prodId) {
		productRepo.deleteById(prodId);
	}
}
