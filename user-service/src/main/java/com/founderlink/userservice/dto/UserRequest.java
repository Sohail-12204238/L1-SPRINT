package com.founderlink.userservice.dto;

import com.founderlink.userservice.entity.Role;

import lombok.Data;

@Data
public class UserRequest {
	private String name;
	private String skills;
	private String experience;
	private String bio;
	private String portfolioLinks;
	private Role role;
}
