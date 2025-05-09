package com.f1.raceservice.controller;

import com.f1.raceservice.client.DriverClient;
import com.f1.raceservice.dto.DriverDTO;
import com.f1.raceservice.model.Race;
import com.f1.raceservice.model.RaceResult;
import com.f1.raceservice.repository.RaceRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/races")
public class RaceController {

    private final RaceRepository raceRepository;
    private final DriverClient driverClient;

    public RaceController(RaceRepository raceRepository, DriverClient driverClient) {
        this.raceRepository = raceRepository;
        this.driverClient = driverClient;
    }

    @PostMapping
    public Race createRace(@RequestBody Race race) {
        race.getResults().forEach(result -> result.setRace(race));
        return raceRepository.save(race);
    }

    @GetMapping("/{id}")
    public Optional<Race> getRaceById(@PathVariable Long id) {
        return raceRepository.findById(id);
    }

    @GetMapping("/winner")
    public String getLastRaceWinner() {
        Race lastRace = raceRepository.findTopByOrderByDateDesc();
        if (lastRace == null || lastRace.getResults().isEmpty()) return "No race data";

        RaceResult winnerResult = lastRace.getResults().stream()
                .filter(r -> r.getPosition() == 1)
                .findFirst()
                .orElse(null);

        if (winnerResult == null) return "No winner found";

        List<DriverDTO> allDrivers = driverClient.getAllDrivers();
        return allDrivers.stream()
                .filter(driver -> driver.getId().equals(winnerResult.getDriverId()))
                .map(DriverDTO::getName)
                .findFirst()
                .orElse("Driver not found");
    }
}
