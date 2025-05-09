package com.f1.teamservice.client;

import com.f1.teamservice.model.Driver;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@FeignClient(name = "driver-service")
public interface DriverClient {

    @GetMapping("/drivers")
    List<Driver> getAllDrivers();
}
