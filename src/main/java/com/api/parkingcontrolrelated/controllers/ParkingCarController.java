package com.api.parkingcontrolrelated.controllers;

import com.api.parkingcontrolrelated.models.Car;
import com.api.parkingcontrolrelated.repositories.ParkingCarRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cars")
public class ParkingCarController {


    @Autowired
    private ParkingCarRepository parkingCarRepository;


    @GetMapping("/listar")
    public List<Car> listar() {
        return parkingCarRepository.findAll();
    }

    @PostMapping("/cadastrar")
    public Car cadastrar(@RequestBody Car obj) {

        return parkingCarRepository.save(obj);
    }


}


