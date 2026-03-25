package com.founderlink.investmentservice.dto;


import java.time.LocalDateTime;

import com.founderlink.investmentservice.entity.RequestStatus;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class InvestorRequestResponse {

    private Long id;

    private Long startupId;

    private String founderEmail;

    private String investorEmail;

    private Double proposedAmount;

    private RequestStatus status;

    private LocalDateTime createdAt;
}
