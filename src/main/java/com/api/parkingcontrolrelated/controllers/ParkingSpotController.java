package com.api.parkingcontrolrelated.controllers;

import com.api.parkingcontrolrelated.models.Spot;
import com.api.parkingcontrolrelated.repositories.ParkingSpotRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;

@RestController
@RequestMapping("/spots")
public class ParkingSpotController {

    @Autowired
    private ParkingSpotRepository parkingSpotRepository;

    @GetMapping("/listar")
    public List<Spot> listar() {
        return parkingSpotRepository.findAll();
    }

    @PostMapping("/cadastrar")
    public Spot cadastrar(@RequestBody Spot obj) {
        obj.setRegistrationDate(LocalDateTime.now(ZoneId.of("UTC")));
        return parkingSpotRepository.save(obj);
    }


}
