package com.cg.example.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Builder
public class FeedBack {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String comment;
	private int rating;
	private int likes;
	private int dislikes;
	
	private LocalDate createdAt;
	
	//Each feed back is written by one business
	
	@ManyToOne
	@JoinColumn(name = "business_id",nullable = false)
	private Business business;
	
	//Each feedback is written by one Reviewer
	
	@ManyToOne
	@JoinColumn(name = "reviewer_id",nullable = false)
	private AppUser user;
	
	//Auomaticlly sets the timestamp
	@PrePersist
	public void prePersist() {
		createdAt = LocalDate.now();
	}

}
