package com.founderlink.userservice.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.founderlink.userservice.dto.UserRequest;
import com.founderlink.userservice.dto.UserResponse;
import com.founderlink.userservice.service.UserService;


@RestController
@RequestMapping("/users")
public class UserController {
	private final UserService userService;
	public UserController(UserService userService) {
		super();
		this.userService = userService;
	}
	
	@PostMapping
	public ResponseEntity<UserResponse> createProfile(@RequestBody UserRequest request){
		return ResponseEntity.ok(userService.createProfile(request));
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<UserResponse> updateProfile(@PathVariable Long id ,@RequestBody UserRequest request){
		return ResponseEntity.ok(userService.updateProfile(id,request));
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<UserResponse> viewProfile(@PathVariable Long id){
		return ResponseEntity.ok(userService.viewProfile(id));
	}
}
