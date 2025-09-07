package com.LoginRegister.example.svc;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.LoginRegister.example.entity.Users;
import com.LoginRegister.example.repo.UsersRepo;
import com.LoginRegister.example.requests.LoginReuest;

@Service
public class UserSvc {
	
	@Autowired
	UsersRepo userRepo;
	
	public Users adduser(Users user) {
		return userRepo.save(user);
	}
	
	public boolean login(LoginReuest loginRequest) {
		Optional<Users> user = userRepo.findById(loginRequest.getUserId());
		if(user==null) {
			return false;
		}
		Users user1 = user.get();
		if(!user1.getPassword().equals(loginRequest.getPassword())) {
			return false;
		}
		
		return true;
	}

}
