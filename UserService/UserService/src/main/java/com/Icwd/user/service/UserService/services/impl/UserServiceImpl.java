package com.Icwd.user.service.UserService.services.impl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.Icwd.user.service.UserService.entities.Hotel;
import com.Icwd.user.service.UserService.entities.Rating;
import com.Icwd.user.service.UserService.entities.User;
import com.Icwd.user.service.UserService.exceptions.ResourceNotFoundException;
import com.Icwd.user.service.UserService.external.services.HotelService;
import com.Icwd.user.service.UserService.repositories.UserRepository;
import com.Icwd.user.service.UserService.services.UserService;
@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private UserRepository userRepository;
	@Autowired
	private RestTemplate restTemplate;
	
	@Autowired
	private HotelService hotelService;
	
		private static final Logger logger =
		        LoggerFactory.getLogger(UserServiceImpl.class);
	@Override
	public User saveUser(User user) {
		// generate unique user id
		String randomUserId = UUID.randomUUID().toString();
		user.setUserId(randomUserId);
		return userRepository.save(user);
	}

	@Override
	public List<User> getAllUser() {

	    return userRepository.findAll().stream().map(user -> {

	        Rating[] ratings =
	                restTemplate.getForObject(
	                        "http://RATING-SERVICE/ratings/users/" + user.getUserId(),
	                        Rating[].class
	                );

	        List<Rating> ratingOfUser = Arrays.asList(ratings);

	        user.setRatings(ratingOfUser);

	        return user;

	    }).toList();
	}

	@Override
	public User getUser(String userId) {

	    // 1️⃣ Fetch user from database
	    User user = userRepository.findById(userId)
	            .orElseThrow(() ->
	                    new ResourceNotFoundException(
	                            "User not found with id: " + userId));

	    // 2️⃣ Fetch ratings from Rating Service
	    Rating[] ratingsArray = restTemplate.getForObject(
	            "http://RATING-SERVICE/ratings/users/" + user.getUserId(),
	            Rating[].class
	    );

	    List<Rating> ratings = Arrays.asList(ratingsArray);

	    // 3️⃣ For each rating, fetch hotel details
	    ratings = ratings.stream().map(rating -> {

	    	//api calls to hotel service to get hotel details
//	        Hotel hotel = restTemplate.getForObject(
//	                "http://HOTEL-SERVICE/hotels/" + rating.getHotelId(),
//	                Hotel.class
//	        );
	    	Hotel hotel = hotelService.getHotel(rating.getHotelId());
//	    	logger.info("Hotel details: {}", hotel);
//set the hotel  to rating  
	        rating.setHotel(hotel);
//return new rating with hotel details
	        return rating;

	    }).toList();

	    // 4️⃣ Attach ratings to user
	    user.setRatings(ratings);

	    return user;
	}
}