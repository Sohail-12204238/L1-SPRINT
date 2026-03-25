package com.founderlink.teamservice.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.founderlink.teamservice.dto.*;
import com.founderlink.teamservice.entity.Team;
import com.founderlink.teamservice.entity.TeamStatus;
import com.founderlink.teamservice.repository.TeamRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TeamServiceImpl implements TeamService {

    private final TeamRepository repository;
    private final TeamMapper mapper;

    @Override
    public TeamResponse invite(String founderEmail, InviteRequest request) {

        if (repository.findByStartupIdAndUserEmail(
                request.getStartupId(),
                request.getUserEmail()).isPresent()) {

            throw new RuntimeException("User already invited or part of team");
        }

        Team team = mapper.toEntity(request);

        team.setStatus(TeamStatus.INVITED);
        team.setJoinedAt(null); // not joined yet

        return mapper.toDTO(repository.save(team));
    }

    @Override
    public TeamResponse join(String userEmail, JoinRequest request) {

        Team team = repository.findByStartupIdAndUserEmail(
                request.getStartupId(),
                userEmail)
                .orElseThrow(() -> new RuntimeException("Invitation not found"));

        if (team.getStatus() == TeamStatus.ACCEPTED) {
            throw new RuntimeException("Already part of team");
        }

        team.setStatus(TeamStatus.ACCEPTED);
        team.setJoinedAt(LocalDateTime.now());

        return mapper.toDTO(repository.save(team));
    }

    @Override
    public List<TeamResponse> getTeamByStartup(Long startupId) {

        return repository.findByStartupId(startupId)
                .stream()
                .map(mapper::toDTO)
                .toList();
    }

    @Override
    public List<TeamResponse> getMyTeams(String email) {

        return repository.findByUserEmail(email)
                .stream()
                .map(mapper::toDTO)
                .toList();
    }
}