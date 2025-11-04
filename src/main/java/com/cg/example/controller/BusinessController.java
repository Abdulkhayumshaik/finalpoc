package com.cg.example.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.cg.example.dto.BusinessDTO;
import com.cg.example.model.Business;
import com.cg.example.service.BusinessService;

@RestController
@RequestMapping("/business")
public class BusinessController {

	@Autowired
	private BusinessService businessService;
	
	//Create a new Business under specific uploader
	@PostMapping("/uploader/{uploaderId}")
	ResponseEntity<BusinessDTO> createBusiness(@PathVariable Long uploaderId,@RequestBody Business business){
		
		BusinessDTO created= businessService.createbusiness(uploaderId, business);
		return ResponseEntity.ok(created);
		
	}
	
	//Update Business
	
	@PutMapping("/{id}")
	public ResponseEntity<BusinessDTO> updateBusiness(@PathVariable Long id,@RequestBody Business updated){
		BusinessDTO updatedBusiness = businessService.updateBusiness(id, updated);
		
		return ResponseEntity.ok(updatedBusiness);
		
	}
	
	//GetBusiness by ProductName
	@GetMapping("/by-product")
    public ResponseEntity<List<Business>> getByProductName(@RequestParam String productName) {
        List<Business> businesses = businessService.getBusinessesByProductName(productName);
        return ResponseEntity.ok(businesses);
    }
	

	 @GetMapping("/filter")
	    public ResponseEntity<List<Business>> filterBusinesses(
	        @RequestParam String address,
	        @RequestParam String productName,
	        @RequestParam int minPrice,
	        @RequestParam int maxPrice
	    ) {
	        List<Business> result = businessService.getFilteredBusinesses(address, productName, minPrice, maxPrice);
	        return ResponseEntity.ok(result);
	    }


	
	//Delete Business
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteBusiness(@PathVariable Long id){
		businessService.deleteBusiness(id);
		return ResponseEntity.ok("Business Delete Successfully");
	}
	
	//Get BusinessById
	
	@GetMapping("/{id}")
	public ResponseEntity<BusinessDTO> getbusinessByid(@PathVariable Long id){
		return ResponseEntity.ok(businessService.getBusinessById(id));
	}
	
	//Get All businesses

	@GetMapping("/allBusinesses")
	public ResponseEntity<List<BusinessDTO>> getAllbusinesses(){
		return ResponseEntity.ok(businessService.getAllBusinesses());
	}
	
}
