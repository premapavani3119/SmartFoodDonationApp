package com.vcube.myfoodapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vcube.myfoodapp.Repository.UserRepository;
import com.vcube.myfoodapp.model.User;

@Service
public class UserService {
	
	
	@Autowired
	private UserRepository userRepo;
	public User adduser(User u) {
	return userRepo.save(u);
	}
	
	
	

}
