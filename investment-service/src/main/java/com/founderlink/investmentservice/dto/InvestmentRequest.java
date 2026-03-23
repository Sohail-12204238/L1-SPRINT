package com.founderlink.investmentservice.dto;


import lombok.Data;

@Data
public class InvestmentRequest {

    private Long startupId;
    private Long investorId;
    private Double amount;
}
