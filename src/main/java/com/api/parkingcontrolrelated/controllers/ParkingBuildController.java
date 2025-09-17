package com.api.parkingcontrolrelated.controllers;

import com.api.parkingcontrolrelated.models.Build;
import com.api.parkingcontrolrelated.repositories.ParkingBuildRepository;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/builds")
public class ParkingBuildController {

    @Autowired
    private ParkingBuildRepository parkingBuildRepository;

    @GetMapping("/listar")
    public List<Build> listar() {
        return parkingBuildRepository.findAll();
    }

    @PostMapping("/cadastrar")
    public Build cadastrar(@RequestBody Build obj){
        return parkingBuildRepository.save(obj);
    }
}
