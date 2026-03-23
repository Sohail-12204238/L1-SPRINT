package com.founderlink.startupservice.service;

import java.util.List;

import com.founderlink.startupservice.dto.StartupRequest;
import com.founderlink.startupservice.dto.StartupResponse;

public interface StartupService {
	StartupResponse createStartup(Long founderId,StartupRequest request);
	StartupResponse getStartupById(Long id);
	StartupResponse updateStartupById(Long id,StartupRequest request);
	List<StartupResponse> getAllStartups();
	void deleteStartupById(Long id);
}
