package com.cg.example.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cg.example.model.AppUser;
import com.cg.example.model.Business;

@Repository
public interface BusinessRepository extends JpaRepository<Business, Long> {
	//find all businesses created by a specific uploader
	List<Business> findByUploaderUserName(String userName);
	//i want to get all business having produt name is shirt
	List<Business> findByProduct_ProductName(String productNames);
	//get business based on product and price and city
	List<Business> findByAddressAndProduct_ProductNameAndPriceBetween(String address, String productName, int p1, int p2);
	
	//get //localhost:8080/api/business/{address}/{productName}?p1=500&p2=1000
	
	//get //localhost:8080/api/business/Banglore/shirt?p1=500&p2=1000
	
	//get //localhost:8080/api/business/Hyderabad/camara?p1=500&p2=1000
	
}
