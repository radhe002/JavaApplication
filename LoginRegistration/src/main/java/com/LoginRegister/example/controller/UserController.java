package com.LoginRegister.example.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.LoginRegister.example.entity.Users;
import com.LoginRegister.example.requests.LoginReuest;
import com.LoginRegister.example.svc.UserSvc;

@RestController
public class UserController {

	@Autowired
	UserSvc userSvc;
	
	@PostMapping("/addUser")
	public Users addUser(@RequestBody Users user) {
		System.out.println("USER DATA");
		System.out.println("USER DATA");
		System.out.println("USER DATA");
		return userSvc.adduser(user);
	}
	@PostMapping("/login")
	public boolean login(@RequestBody LoginReuest loginRequest) {
		
		System.out.println("USER DATA");
		System.out.println("USER DATA");
		System.out.println("USER DATA");
		return userSvc.login(loginRequest);
	}
}
