package com.Icwd.user.service.UserService.services;

import java.util.List;

import com.Icwd.user.service.UserService.entities.User;
public interface UserService {

	
	//user operations
	
		//create 
		User saveUser(User user);

		
		
		
//		get all user
		List<User> getAllUser();
		
		
//		get single userId

		User getUser(String userId);
		
		
		//TODO delete user
		
		
		
	    //TODO:update	
	
	
	
}
