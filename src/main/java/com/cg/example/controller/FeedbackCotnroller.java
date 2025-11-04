package com.cg.example.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.cg.example.dto.FeedbackDTO;
import com.cg.example.service.FeedbackService;

@RestController
@RequestMapping("/feedback")
public class FeedbackCotnroller {
	
	@Autowired
	private FeedbackService feedbackService;
	
	@PostMapping("/business/{businessId}/reviewer/{reviewerId}")
	public FeedbackDTO addFeedback(@PathVariable Long businessId,@PathVariable Long reviewerId,@RequestBody FeedbackDTO feedbackDTO) {
		return feedbackService.addFeedback(businessId, reviewerId, feedbackDTO);
	}
	
	
	@PostMapping("/{feedbackId}/react")
	public FeedbackDTO reactFeedback(@PathVariable Long feedbackId, @RequestParam() boolean like) {
		return feedbackService.reactToFeedback(feedbackId,like);
	}

}
