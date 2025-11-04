package com.cg.example.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cg.example.dto.ProductDTO;
import com.cg.example.model.Business;
import com.cg.example.model.Product;
import com.cg.example.repository.BusinessRepository;
import com.cg.example.repository.ProductRepository;

@Service
public class ProductService {

	@Autowired
	private ProductRepository productRepository;

	@Autowired
	private BusinessRepository businessRepository;

	public ProductDTO addProductToBusiness(Long businessId, Product product) {

		Business business = businessRepository.findById(businessId)
				.orElseThrow(() -> new RuntimeException("Business not found with id" + businessId));
		product.setBusiness(business);

		Product saved = productRepository.save(product);

		return mapToDTO(saved);

	}
	
	private ProductDTO mapToDTO(Product product) {
		return new ProductDTO(product.getId(), product.getProductName(), product.getPrice(), product.getDescription()

		);
	}

	public List<ProductDTO>  getProductsBybusinesses(Long businessid) {
		
		Business business = businessRepository.findById(businessid).orElseThrow(()->new RuntimeException("Business not found with id"+ businessid));
		
		
		return productRepository.findByBusiness(business).stream().map(this::mapToDTO).collect(Collectors.toList());
	}

}
