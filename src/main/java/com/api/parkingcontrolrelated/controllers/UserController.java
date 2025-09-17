package com.api.parkingcontrolrelated.controllers;

import com.api.parkingcontrolrelated.exception.ResourceNotFoundException;
import com.api.parkingcontrolrelated.models.Spot;
import com.api.parkingcontrolrelated.models.User;
import com.api.parkingcontrolrelated.repositories.RoleRepository;
import com.api.parkingcontrolrelated.repositories.UserRepository;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.config.ConfigDataResourceNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.function.Function;


@CrossOrigin(origins = "http://localhost:8081")
@RestController
@RequestMapping("/apiUser")
public class UserController {

    @Autowired
    private UserRepository userRepository;


    @PostMapping("/create")
    public ResponseEntity<User> createUser(@RequestBody User user) {
        User _user = userRepository.save(user);

        return new ResponseEntity<>(_user, HttpStatus.CREATED);
    }

    @GetMapping("/allUsers")
    public ResponseEntity<List<User>> getAllUser(@RequestParam(required = false) String name) {
        List<User> users = new ArrayList<User>();
        if (name == null)
            users.addAll(userRepository.findAll());
        else
            userRepository.findUsersByUserName(name).forEach(users::add);

        if (users.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT); //Código 204 No Content
        }

        return new ResponseEntity<>(users, HttpStatus.OK);
    }


    @GetMapping("/user/{id}")
    public ResponseEntity<Object> getUserById(@PathVariable("id") UUID id) {
        Optional<User> user = userRepository.findById(id);

        return user.<ResponseEntity<Object>>map(usuario ->
                ResponseEntity.status(HttpStatus.OK).body(usuario)).orElseGet(() ->
                ResponseEntity.status(HttpStatus.NOT_FOUND).body("User Not Found."));

//        return user.<ResponseEntity<Object>>map(new Function<User, ResponseEntity<Object>>() {
//            @Override
//            public ResponseEntity<Object> apply(User usuario) {
//                return ResponseEntity.status(HttpStatus.OK).body(usuario);
//            }
//        }).orElseGet(() ->
//                ResponseEntity.status(HttpStatus.NOT_FOUND).body("User Not Found."));
    }

    @PutMapping("user/{id}")
    public ResponseEntity<Object> updateUser(@PathVariable("id") UUID id, @RequestBody User user) {
        Optional<User> userOptional = userRepository.findById(id);

        if (userOptional.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Parking Spot Not Found.");
        }

        var _user = userOptional.get();
        _user.setUserName(user.getUserName());
        _user.setPassword(user.getPassword());

        return ResponseEntity.status(HttpStatus.OK).body(userRepository.save(_user));
    }


    @DeleteMapping("/user/{id}")
    public ResponseEntity<HttpStatus> deleteUser(@PathVariable("id") UUID id) {
        userRepository.deleteById(id);

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }


    @DeleteMapping("/allUsers")
    public ResponseEntity<HttpStatus> deleteAllUsers() {
        userRepository.deleteAll();

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping("/users/{userName}")
    public ResponseEntity<List<User>> findByPublished(@PathVariable("userName") String name) {
        List<User> _users = userRepository.findUsersByUserName(name);

        if (_users.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }

        return new ResponseEntity<>(_users, HttpStatus.OK);
    }


}
