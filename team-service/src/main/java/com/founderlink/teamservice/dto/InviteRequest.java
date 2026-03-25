package com.founderlink.teamservice.dto;

import lombok.Data;

@Data
public class InviteRequest {

    private Long startupId;
    private String userEmail; 
    private String role;      
}