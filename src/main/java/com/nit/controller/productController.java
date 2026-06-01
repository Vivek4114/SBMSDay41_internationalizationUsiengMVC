package com.nit.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.nit.model.Product;
import com.nit.service.ProductService;

@Controller
public class productController {

	@Autowired
	ProductService service;

//	public List<Product> findByPriceGreaterThan(double price) {
//	 
//	}
//
//	public List<Product> findByNameContaining(String keyword) {
//	}

	@GetMapping("/")
	public String displayPage() {
		return "form";
	}

	@PostMapping("/add")
	public String saveProduct(@ModelAttribute Product product, RedirectAttributes ra) {
		String saveProduct = service.saveProduct(product);
		// map.put("productSave", saveProduct);
		ra.addFlashAttribute("productSave", saveProduct);
		return "redirect:/list";
	}

	@GetMapping("/list")
	public String getAllProducts(Model ra) {
		List<Product> allProducts = service.getAllProducts();
		ra.addAttribute("allProd", allProducts);
		return "list";

	}

//	public Product findById(Integer id) {
//		 
//	}
//
//	public String deleteProdById(Integer id) {
//		 
//	}

}
