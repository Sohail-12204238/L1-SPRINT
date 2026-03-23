package com.founderlink.userservice.service;


import com.founderlink.userservice.dto.UserRequest;
import com.founderlink.userservice.dto.UserResponse;

public interface UserService {
	
	UserResponse createProfile(UserRequest request);
	UserResponse updateProfile(Long id,UserRequest request);
	UserResponse viewProfile(Long id);
	
	
}
