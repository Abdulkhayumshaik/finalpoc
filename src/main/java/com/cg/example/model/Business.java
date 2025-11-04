package com.cg.example.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "businesses")
public class Business {
	 @Id
	 @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;
	    private String name;
	    private String details;
	    private String address;
	  

	    //Each Business Belongs to one uploader(User)
	    @ManyToOne
	    @JoinColumn(name = "uploader_id",nullable = false)
	    private AppUser uploader;
	    
	    //One Business can have multiple products

	    @OneToMany(mappedBy = "business",cascade = CascadeType.ALL)
	    private List<Product> products = new ArrayList<>();

}
