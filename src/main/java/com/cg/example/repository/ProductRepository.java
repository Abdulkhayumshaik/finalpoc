package com.cg.example.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cg.example.model.Business;
import com.cg.example.model.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
	
	//find the products belonging to a specific business
	
	List<Product> findByBusiness(Business business);

}
