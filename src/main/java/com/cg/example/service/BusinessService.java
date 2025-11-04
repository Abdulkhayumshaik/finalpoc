package com.cg.example.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cg.example.dto.AppUserDTO;
import com.cg.example.dto.BusinessDTO;
import com.cg.example.dto.ProductDTO;
import com.cg.example.model.AppUser;
import com.cg.example.model.Business;
import com.cg.example.repository.BusinessRepository;
import com.cg.example.repository.UserRepository;

@Service
public class BusinessService {

	@Autowired
	private BusinessRepository businessRepository;

	@Autowired
	private UserRepository userRepository;

	// Create Business for an uploader with optional product list

	public BusinessDTO createbusiness(Long uploaderId, Business business) {
		AppUser uploader = userRepository.findById(uploaderId)
				.orElseThrow(() -> new RuntimeException("Uploader not found with id" + uploaderId));
		business.setUploader(uploader);

		business.getProducts().forEach(p -> p.setBusiness(business));// link products to business

		Business saved = businessRepository.save(business);

		return mapToDTO(saved);
	}

	// Update existing business

	public BusinessDTO updateBusiness(Long id, Business updatebusiness) {

		Business existing = businessRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Business not found with id" + id));

		existing.setName(updatebusiness.getName());
		existing.setDetails(updatebusiness.getDetails());
		existing.setAddress(updatebusiness.getAddress());

		Business saved = businessRepository.save(existing);

		return mapToDTO(saved);

	}
	

	public List<Business> getBusinessesByProductName(String productName) {
		return businessRepository.findByProduct_ProductName(productName);
	}

	public List<Business> getFilteredBusinesses(String address, String productName, int minPrice, int maxPrice) {
		return businessRepository.findByAddressAndProduct_ProductNameAndPriceBetween(address, productName, minPrice,
				maxPrice);
	}



	// Delete business

	public void deleteBusiness(Long id) {
		if (businessRepository.existsById(id)) {
			businessRepository.deleteById(id);
		} else {
			throw new RuntimeException("Business not found with id" + id);
		}
	}

	// GetBusiness by ID

	public BusinessDTO getBusinessById(Long id) {
		Business business = businessRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Business not found with id" + id));

		return mapToDTO(business);

	}

	// Get All Business

	public List<BusinessDTO> getAllBusinesses() {

		return businessRepository.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
	}

	private BusinessDTO mapToDTO(Business business) {
		AppUser uploader = business.getUploader();

		AppUserDTO uploaderDTO = new AppUserDTO(uploader.getId(), uploader.getUserName(), uploader.getRole(),
				uploader.getPassword()

		);

		List<ProductDTO> productDTOs = business.getProducts().stream()
				.map(p -> new ProductDTO(p.getId(), p.getProductName(), p.getPrice(), p.getDescription()))
				.collect(Collectors.toList());
		return new BusinessDTO(business.getId(), business.getName(), business.getDetails(), business.getAddress(),
				uploaderDTO, productDTOs

		);
	}

}
