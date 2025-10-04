package com.ashok.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ashok.dto.UserRequest;
import com.ashok.entity.User;
import com.ashok.repo.UserRepo;

@Service
public class UserService {

	@Autowired
	UserRepo userRepo;

	public List<User> getAllUsers() {
		return userRepo.findAll();
	}

	public User getUserById(int id) {
		return userRepo.findById(id).orElse(null);
	}

	public User saveUser(UserRequest request) {
		User user = new User();
		user.setAge(request.getAge());
		user.setEmail(request.getEmail());
		user.setMobile(request.getMobile());
		user.setName(request.getName());
		user.setGender(request.getGender());
		return userRepo.save(user);
	}

}
