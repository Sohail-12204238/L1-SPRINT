package com.founderlink.userservice.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.founderlink.userservice.dto.UserMapper;
import com.founderlink.userservice.dto.UserRequest;
import com.founderlink.userservice.dto.UserResponse;
import com.founderlink.userservice.entity.User;
import com.founderlink.userservice.exception.UserNotFoundException;
import com.founderlink.userservice.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService{
	private final UserRepository userRepository;
	private final UserMapper userMapper;
	public UserServiceImpl(UserRepository userRepository, UserMapper userMapper) {
		this.userRepository = userRepository;
		this.userMapper = userMapper;
	}
	
	@Override
	public UserResponse createProfile(UserRequest request) {
		User user = userMapper.toEntity(request);
        user.setCreatedAt(LocalDateTime.now());

        return userMapper.toDTO(userRepository.save(user));
	}
	@Override
	public UserResponse updateProfile(Long id, UserRequest request) {
		User fetchedUser = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("User Not Found"));
		fetchedUser.setName(request.getName());
		fetchedUser.setEmail(request.getEmail());
		fetchedUser.setSkills(request.getSkills());
		fetchedUser.setExperience(request.getExperience());
		fetchedUser.setBio(request.getBio());
		fetchedUser.setPortfolioLinks(request.getPortfolioLinks());
		return userMapper.toDTO(userRepository.save(fetchedUser));
	}
	@Override
	public UserResponse viewProfile(Long id) {
		return userMapper.toDTO(userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("User Not Found")));
	}
	
	
	
}
