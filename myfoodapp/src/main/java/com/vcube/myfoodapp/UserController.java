package com.vcube.myfoodapp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.myfoodapp.model.User;
import com.vcube.myfoodapp.service.UserService;


@RestController
@RequestMapping("user")
public class UserController {
	@Autowired
	UserService serviceRepo;
	
	@PostMapping("/adduser")
	public User insertuser(@RequestBody User u1) {
		System.out.println(u1); 
		return serviceRepo.adduser(u1);
	
	}

}
