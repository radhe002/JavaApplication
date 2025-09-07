package com.Register.example.svc;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Register.example.entity.Users;
import com.Register.example.repo.UsersRepo;
import com.Register.example.requests.LoginReuest;

@Service
public class UserSvc {
	
	@Autowired
	UsersRepo userRepo;
	
	public Users adduser(Users user) {
		return userRepo.save(user);
	}
	
	public boolean login(LoginReuest loginRequest) {
		Optional<Users> user = userRepo.findById(loginRequest.getUserId());
		if(user.isEmpty()) {
			return false;
		}
		Users user1 = user.get();
		if(!user1.getPassword().equals(loginRequest.getPassword())) {
			return false;
		}
		
		return true;
	}

}
