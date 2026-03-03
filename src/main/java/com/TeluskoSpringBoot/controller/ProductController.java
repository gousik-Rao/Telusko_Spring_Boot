package com.TeluskoSpringBoot.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.TeluskoSpringBoot.model.Product;
import com.TeluskoSpringBoot.service.ProductService;

@RestController
public class ProductController {

	
	private ProductService prodService;
	
	public ProductController(ProductService service) { prodService = service; }
	
	@GetMapping("/products")
	public List<Product> getProducts() {
		return prodService.getProducts();
	}
	
	@GetMapping("/products/{prodId}")
	public Product getProductById(@PathVariable int prodId) {
		return prodService.getProductById(prodId);
	}
	
	@PostMapping("/products")
	public void addProduct(@RequestBody Product product) {
		prodService.addProduct(product);
	}
	
	@PutMapping("/products")
	public void updateProduct(@RequestBody Product prod) {
		prodService.updateProduct(prod);
	}
	
	@DeleteMapping("/products/{prodId}")
	public void deleteProduct(@PathVariable int prodId) {
		prodService.deleteProduct(prodId);
	}
}
