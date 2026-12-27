package com.restservices.demo.controllers;

import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.fasterxml.jackson.annotation.JsonView;
import com.restservices.demo.entities.User;
import com.restservices.demo.entities.Views;
import com.restservices.demo.exceptions.UserNotFoundException;
import com.restservices.demo.services.UserService;

import jakarta.validation.constraints.Min;

@RestController
@Validated
@RequestMapping("/jsonview/users")
public class UserJsonViewController {
    
    private final UserService userService;

    UserJsonViewController(UserService userService){
        this.userService = userService;
    }

    @GetMapping("/external/{id}")
    @JsonView(Views.External.class)
    public Optional<User> getUserById(@PathVariable("id") @Min(1) Long id){
        try {
            return userService.getUserById(id);
        } catch (UserNotFoundException ex) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,ex.getMessage());
        }
    }

    @GetMapping("/internal/{id}")
    @JsonView(Views.Internal.class)
    public Optional<User> getUserById2(@PathVariable("id") @Min(1) Long id){
        try {
            return userService.getUserById(id);
        } catch (UserNotFoundException ex) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,ex.getMessage());
        }
    }
}
