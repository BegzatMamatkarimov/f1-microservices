package com.f1.teamservice.controller;

import com.f1.teamservice.client.DriverClient;
import com.f1.teamservice.model.Team;
import com.f1.teamservice.repository.TeamRepository;
import com.f1.teamservice.model.Driver;
import org.springframework.web.bind.annotation.*;



import java.util.List;

@RestController
@RequestMapping("/teams")
public class TeamController {

    private final TeamRepository teamRepository;
    private final DriverClient driverClient;

    public TeamController(TeamRepository teamRepository, DriverClient driverClient) {
        this.teamRepository = teamRepository;
        this.driverClient = driverClient;
    }

    @PostMapping
    public Team createTeam(@RequestBody Team team) {
        return teamRepository.save(team);
    }

    @GetMapping
    public List<Team> getAllTeams() {
        return teamRepository.findAll();
    }

    @GetMapping("/{id}")
    public Team getTeamById(@PathVariable Long id) {
        Team team = teamRepository.findById(id).orElseThrow();
        team.setDrivers(driverClient.getAllDrivers()
                .stream()
                .filter(driver -> driver.getTeamName().equalsIgnoreCase(team.getName()))
                .toList());
        return team;
    }
}
