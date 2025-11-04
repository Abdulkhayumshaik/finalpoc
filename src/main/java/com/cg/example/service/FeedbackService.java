package com.cg.example.service;

import org.springframework.stereotype.Service;

import com.cg.example.dto.FeedbackDTO;
import com.cg.example.model.AppUser;
import com.cg.example.model.Business;
import com.cg.example.model.FeedBack;
import com.cg.example.repository.BusinessRepository;
import com.cg.example.repository.FeedbackRepository;
import com.cg.example.repository.UserRepository;

@Service
public class FeedbackService {
	
	private final FeedbackRepository feedbackRepository;
	private final BusinessRepository businessRepository;
	private final UserRepository userRepository;
	
	public FeedbackService(FeedbackRepository feedbackRepository, BusinessRepository businessRepository,
			UserRepository userRepository) {
		super();
		this.feedbackRepository = feedbackRepository;
		this.businessRepository = businessRepository;
		this.userRepository = userRepository;
	}
	
	public FeedbackDTO addFeedback(Long businessId,Long reviewerId, FeedbackDTO feedbackDto) {
		Business bussiness = businessRepository.findById(businessId).orElseThrow(()->new RuntimeException("Business not found"));
		AppUser reviewer = userRepository.findById(reviewerId).orElseThrow(()->new RuntimeException("Reviewer not found"));
		
		FeedBack feedBack = FeedBack.builder()
				.comment(feedbackDto.getComment())
				.rating(feedbackDto.getRating())
				.business(bussiness)
				.likes(0)
				.user(reviewer)
				.dislikes(0)
				.build();
		
		feedbackRepository.save(feedBack);
		return mapDTO(feedBack);
	}
	
	public FeedbackDTO reactToFeedback(Long feedbackId, boolean like) {
		FeedBack feedBack= feedbackRepository.findById(feedbackId).orElseThrow(()->new RuntimeException("Feedback not found"));
		if(like) {
			feedBack.setLikes(feedBack.getLikes()+1);
			
		}else {
			feedBack .setDislikes(feedBack.getDislikes()+1);}
		feedbackRepository.save(feedBack);
		return mapDTO(feedBack);
	}
	
	private FeedbackDTO mapDTO(FeedBack feedBack) {
		return FeedbackDTO.builder().id(feedBack.getId())
				.comment(feedBack.getComment())
				.rating(feedBack.getRating())
				.likes(feedBack.getLikes())
				.dislikes(feedBack.getDislikes())
				.createdAt(feedBack.getCreatedAt())
				.reviewerId(feedBack.getUser().getId())
				.reviewerName(feedBack.getUser().getUserName())
				.build();
	}
	

}
