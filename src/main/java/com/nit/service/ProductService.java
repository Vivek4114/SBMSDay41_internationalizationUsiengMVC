package com.nit.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nit.model.Product;
import com.nit.repository.ProductRepsitory;

@Service
public class ProductService {

	@Autowired
	ProductRepsitory repo;

	public List<Product> findByPriceGreaterThan(double price) {
		List<Product> byPriceGreaterThan = repo.findByPriceGreaterThan(price);
		return byPriceGreaterThan;
	}

	public List<Product> findByNameContaining(String prodName) {
		return repo.findByNameContaining(prodName);
	}

	public String saveProduct(Product product) {
		repo.save(product);
		return "Product is saved Successfully";
	}

	public List<Product> getAllProducts() {
		List<Product> all = repo.findAll();
		return all;
	}

	public Product findById(Integer id) {
		if (repo.findById(id).isPresent()) {
			return repo.findById(id).get();
		} else {
			throw new RuntimeException("id is not Present");
		}
	}

	public String deleteProdById(Integer id) {
		Optional<Product> byId = repo.findById(id);
		boolean present = byId.isPresent();
		if (present) {
			repo.deleteById(id);
			return "record is deleted Successfullly";
		} else {
			return "Record is not deleted Successfully";
		}
	}
}