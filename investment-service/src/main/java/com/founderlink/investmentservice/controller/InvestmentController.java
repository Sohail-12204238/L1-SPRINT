package com.founderlink.investmentservice.controller;


import com.founderlink.investmentservice.dto.*;
import com.founderlink.investmentservice.service.InvestmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/investments")
@RequiredArgsConstructor
public class InvestmentController {

    private final InvestmentService service;

    // CREATE INVESTMENT
    @PostMapping
    public ResponseEntity<InvestmentResponse> create(@RequestBody InvestmentRequest request) {
        return ResponseEntity.ok(service.createInvestment(request));
    }

    // GET BY STARTUP
    @GetMapping("/startup/{startupId}")
    public ResponseEntity<List<InvestmentResponse>> getByStartup(@PathVariable Long startupId) {
        return ResponseEntity.ok(service.getByStartup(startupId));
    }

    // GET BY INVESTOR
    @GetMapping("/investor/{investorId}")
    public ResponseEntity<List<InvestmentResponse>> getByInvestor(@PathVariable Long investorId) {
        return ResponseEntity.ok(service.getByInvestor(investorId));
    }
}
