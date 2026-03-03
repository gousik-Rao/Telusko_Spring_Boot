package com.TeluskoSpringBoot.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @NoArgsConstructor
@AllArgsConstructor
@Entity
public class Product {

	@Id
	private int prodId;
	private String prodName;
	private int price;
}
