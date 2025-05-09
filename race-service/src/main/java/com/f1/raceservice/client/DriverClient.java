package com.f1.raceservice.client;

import com.f1.raceservice.dto.DriverDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@FeignClient(name = "driver-service")
public interface DriverClient {

    @GetMapping("/drivers")
    List<DriverDTO> getAllDrivers();
}
