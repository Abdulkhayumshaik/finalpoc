package com.cg.example.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class FeedbackDTO {
	private Long id;
	private String comment;
	private int rating;
	private int likes;
	private int dislikes;
	private LocalDate createdAt;
	private Long reviewerId;
	private String reviewerName;
	

}
