package com.Icwd.user.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.ResponseEntity;

import com.Icwd.user.service.UserService.entities.Rating;
import com.Icwd.user.service.UserService.external.services.RatingService;

@SpringBootTest
class UserServiceApplicationTests {

	@Test
	void contextLoads() {
	}   

	@Autowired
	private RatingService ratingservice;
 
//	@Test
//	void createRating() {
//		Rating rating = Rating.builder().rating(10).userId("").hotelId("")
//			.feedback("this is created using feign client").build();
//ResponseEntity<Rating> ratingResponseEntity = ratingservice.createRating(rating);
//ratingResponseEntity.getStatusCodeValue();
//
//		
////		System.out.println(",,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,"+ratingResponseEntity);
//	}
}
