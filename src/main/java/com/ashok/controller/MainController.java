package com.ashok.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ashok.dto.UserRequest;
import com.ashok.entity.User;
import com.ashok.service.UserService;

import jakarta.validation.Valid;

@RestController
public class MainController {
	
	@Autowired
	UserService userService;

	@GetMapping
	public ResponseEntity<List<User>> getAllUsers() {
		return new ResponseEntity<List<User>>(userService.getAllUsers(), HttpStatus.OK);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<User> getUserById(@PathVariable int id) {
		return new ResponseEntity<User>(userService.getUserById(id), HttpStatus.OK);
	}
	
	@PostMapping("/save")
	public ResponseEntity<User> saveUser( @Valid @RequestBody UserRequest userRequest) {
		return new ResponseEntity<User>(userService.saveUser(userRequest), HttpStatus.CREATED);
	}
	
}
