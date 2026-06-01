package com.nit.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nit.model.Product;

public interface ProductRepsitory extends JpaRepository<Product, Integer> {
	
	 public List<Product> findByPriceGreaterThan(double price);
	 
	 
	 public List<Product> findByNameContaining(String keyword);
	 
	 
	 
	 

}
