package com.Icwd.rating.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Icwd.rating.entities.Rating;
import com.Icwd.rating.repository.RatingRepository;
import com.Icwd.rating.service.RatingService;



@Service
public class RatingServiveImpl implements RatingService {

	@Autowired
	private RatingRepository repository;
	
	@Override
	public Rating create(Rating rating) {
		// TODO Auto-generated method stub 
		rating.setRatingId(java.util.UUID.randomUUID().toString());
		return repository.save(rating);
		
	}
	@Override
	public List<Rating> getRatings() {
		// TODO Auto-generated method stub
		return repository.findAll();
	}

	@Override
	public List<Rating> getRatingsByUserId(String userId) {
		return repository.findByUserId(userId);
	}

	@Override
	public List<Rating> getRatingByHotelId(String hotelId) {
    return repository.findByHotelId(hotelId);
	}

	
	
	
	
	
}
