package com.founderlink.startupservice.dto;

import com.founderlink.startupservice.entity.StartupStage;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class StartupResponse {
	private Long id;
    private String name;
    private String description;
    private String industry;
    private String problemStatement;
    private String solution;
    private Double fundingGoal;
    private StartupStage stage;
    private String founderEmail;
}
