package com.founderlink.startupservice.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.founderlink.startupservice.dto.StartupRequest;
import com.founderlink.startupservice.dto.StartupResponse;
import com.founderlink.startupservice.service.StartupService;

@RestController
@RequestMapping("/startups")
public class StartupController {
	private final StartupService service;
	public StartupController(StartupService service) {
		this.service = service;
	}
	
	@PostMapping("/{founderId}")
    public ResponseEntity<StartupResponse> createStartup(
            @PathVariable Long founderId,
            @RequestBody StartupRequest request) {

        return ResponseEntity.ok(service.createStartup(founderId, request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<StartupResponse> getStartup(@PathVariable Long id) {
        return ResponseEntity.ok(service.getStartupById(id));
    }

    @GetMapping
    public ResponseEntity<List<StartupResponse>> getAll() {
        return ResponseEntity.ok(service.getAllStartups());
    }

    @PutMapping("/{id}")
    public ResponseEntity<StartupResponse> update(
            @PathVariable Long id,
            @RequestBody StartupRequest request) {

        return ResponseEntity.ok(service.updateStartupById(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        service.deleteStartupById(id);
        return ResponseEntity.ok("Deleted successfully");
    }
	
}
