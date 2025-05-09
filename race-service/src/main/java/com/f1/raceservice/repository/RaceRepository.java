package com.f1.raceservice.repository;

import com.f1.raceservice.model.Race;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RaceRepository extends JpaRepository<Race, Long> {
    Race findTopByOrderByDateDesc(); // Для winner запроса
}
