package com.founderlink.investmentservice.service;


import com.founderlink.investmentservice.dto.InvestmentRequest;
import com.founderlink.investmentservice.dto.InvestmentResponse;

import java.util.List;

public interface InvestmentService {

    InvestmentResponse createInvestment(InvestmentRequest request);

    List<InvestmentResponse> getByStartup(Long startupId);

    List<InvestmentResponse> getByInvestor(Long investorId);
}
