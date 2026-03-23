package com.founderlink.investmentservice.service;


import com.founderlink.investmentservice.dto.*;
import com.founderlink.investmentservice.entity.Investment;
import com.founderlink.investmentservice.event.InvestmentCreatedEvent;
import com.founderlink.investmentservice.publisher.InvestmentEventPublisher;
import com.founderlink.investmentservice.repository.InvestmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class InvestmentServiceImpl implements InvestmentService {

    private final InvestmentRepository repository;
    private final InvestmentMapper mapper;
    private final InvestmentEventPublisher publisher;

    @Override
    public InvestmentResponse createInvestment(InvestmentRequest request) {

        Investment investment = mapper.toEntity(request);
        investment.setCreatedAt(LocalDateTime.now());

        Investment saved = repository.save(investment);

        InvestmentCreatedEvent event = new InvestmentCreatedEvent(
                saved.getStartupId(),
                saved.getInvestorId(),
                saved.getAmount()
        );

        publisher.publishInvestmentEvent(event);

        return mapper.toDTO(saved);
    }

    @Override
    public List<InvestmentResponse> getByStartup(Long startupId) {
        return repository.findByStartupId(startupId)
                .stream()
                .map(mapper::toDTO)
                .toList();
    }

    @Override
    public List<InvestmentResponse> getByInvestor(Long investorId) {
        return repository.findByInvestorId(investorId)
                .stream()
                .map(mapper::toDTO)
                .toList();
    }
}
