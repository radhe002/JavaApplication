package com.Register.example.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.Register.example.entity.Users;
import com.Register.example.requests.LoginReuest;
import com.Register.example.svc.UserSvc;

@RestController
public class UserController {

	@Autowired
	UserSvc userSvc;
	
	@PostMapping("/addUser")
	@CrossOrigin(origins="http://localhost:3000")
	public Users addUser(@RequestBody Users user) {
		return userSvc.adduser(user);
	}
	@PostMapping("/login")
	@CrossOrigin(origins="http://localhost:3000")
	public boolean login(@RequestBody LoginReuest loginRequest) {
		return userSvc.login(loginRequest);
	}
}
