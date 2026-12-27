package com.restservices.demo.controllers;

import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.restservices.demo.dtos.UserMmDto;
import com.restservices.demo.entities.User;
import com.restservices.demo.exceptions.UserNotFoundException;
import com.restservices.demo.services.UserService;

import jakarta.validation.constraints.Min;

@RestController
@RequestMapping("/modelmapper/users")
public class UserModelMapperController {
    private final UserService userService;
    private final ModelMapper modelMapper;

    public UserModelMapperController(UserService userService,ModelMapper modelMapper) {
        this.userService = userService;
        this.modelMapper = modelMapper;
    }

    @GetMapping("/{id}")
    public UserMmDto getUserById(@PathVariable @Min(1) Long id) throws UserNotFoundException {
        Optional<User> optionalUser =  userService.getUserById(id);
        User user = optionalUser.get();

        UserMmDto userMmDto = modelMapper.map(user, UserMmDto.class);
        return userMmDto;

    }
}
