package com.cg.example.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cg.example.dto.ProductDTO;
import com.cg.example.model.Product;
import com.cg.example.service.ProductService;


@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/products")
public class ProductController {
	
	@Autowired
	private ProductService productService;
	
	//Add product to a business
	
	@PostMapping("/business/{businessId}")
	
	public ResponseEntity<ProductDTO> addproductToBusiness(@PathVariable Long businessId,@RequestBody Product product){
		ProductDTO saved = productService.addProductToBusiness(businessId, product);
		
		return ResponseEntity.ok(saved);
	}
	
	@GetMapping("/business/{businessId}")
	
	public ResponseEntity<List<ProductDTO>> getAllproductsBybusiness(@PathVariable Long businessId){
		return ResponseEntity.ok(productService.getProductsBybusinesses(businessId));
	}
	
	

}
