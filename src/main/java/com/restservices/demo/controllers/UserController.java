package com.restservices.demo.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.util.UriComponentsBuilder;

import com.restservices.demo.entities.User;
import com.restservices.demo.exceptions.UserExistsException;
import com.restservices.demo.exceptions.UserNameNotFoundException;
import com.restservices.demo.exceptions.UserNotFoundException;
import com.restservices.demo.services.UserService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping("/users")
@Validated 
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("")
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    @PostMapping("")
    public ResponseEntity<User> createUser(@Valid @RequestBody User user, UriComponentsBuilder builder)
            throws UserExistsException {
        User savedUser = userService.createUser(user);
        HttpHeaders headers = new HttpHeaders();
        headers.setLocation(builder.path("/users/{id}").buildAndExpand(savedUser.getId()).toUri());
        return new ResponseEntity<>(headers, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public Optional<User> getUserById(@PathVariable @Min(1) Long id) throws UserNotFoundException {
        return userService.getUserById(id);
    }

    @PutMapping("/{id}")
    public Optional<User> updateUserById(@PathVariable Long id, @Valid @RequestBody User user)
            throws UserNotFoundException {
        return userService.updateUserById(user, id);
    }

    @DeleteMapping("/{id}")
    public User deleteUserById(@PathVariable Long id) throws UserNotFoundException {
        return userService.deleteUserById(id);
    }

    @GetMapping("/username/{username}")
    public User getUserByUsername(@PathVariable String username) throws UserNameNotFoundException {
        User user = userService.getUserByUsername(username);
        if(user == null){
            throw new UserNameNotFoundException( "User Not Found with username: " + username);
        }
        return user;
    }

}
