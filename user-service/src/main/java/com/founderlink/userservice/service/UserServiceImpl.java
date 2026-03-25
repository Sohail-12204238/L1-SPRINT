package com.founderlink.userservice.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.founderlink.userservice.dto.UserMapper;
import com.founderlink.userservice.dto.UserRequest;
import com.founderlink.userservice.dto.UserResponse;
import com.founderlink.userservice.entity.Role;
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
	public UserResponse createProfile(String email, UserRequest request) {
		
		if (userRepository.findByEmail(email).isPresent()) {
		    throw new RuntimeException("Profile already exists");
		}

	    User user = userMapper.toEntity(request);

	    user.setEmail(email); 
	    user.setCreatedAt(LocalDateTime.now());

	    return userMapper.toDTO(userRepository.save(user));
	}
	@Override
	public UserResponse updateProfile(Long id, String email, UserRequest request) {

	    User fetchedUser = userRepository.findById(id)
	            .orElseThrow(() -> new UserNotFoundException("User Not Found"));

	    // OWNERSHIP CHECK
	    if (!fetchedUser.getEmail().equals(email)) {
	        throw new RuntimeException("You can update only your profile");
	    }

	    fetchedUser.setName(request.getName());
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
	
	public List<UserResponse> getInvestors() {
	    return userRepository.findByRole(Role.ROLE_INVESTOR)
	            .stream()
	            .map(userMapper::toDTO)
	            .toList();
	}
	
}
