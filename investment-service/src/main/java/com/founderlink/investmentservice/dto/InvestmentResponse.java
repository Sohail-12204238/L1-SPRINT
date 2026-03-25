package com.founderlink.investmentservice.dto;


import com.founderlink.investmentservice.entity.InvestmentStatus;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class InvestmentResponse {

    private Long id;
    private Long startupId;
    private String investorEmail;
    private Double amount;
    private InvestmentStatus status;
}
