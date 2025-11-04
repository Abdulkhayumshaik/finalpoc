package com.cg.example.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BusinessDTO {

	    private Long id;
	    private String name;
	    private String details;
	    private String address;
	    
	    private AppUserDTO uploader;
	    private List<ProductDTO> products;
}
