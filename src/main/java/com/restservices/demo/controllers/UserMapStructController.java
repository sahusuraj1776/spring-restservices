package com.restservices.demo.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.restservices.demo.dtos.UserMsDto;
import com.restservices.demo.mappers.UserMapper;
import com.restservices.demo.repositories.UserRepository;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;



@RestController
@RequestMapping("/mapstruct/users")
public class UserMapStructController {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    UserMapStructController(UserRepository userRepository,UserMapper userMapper){
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    @GetMapping("/")
    public List<UserMsDto> getAllUserMsDtos() {
        return userMapper.usersToUserDtos(userRepository.findAll());
    }
    
    @GetMapping("/{id}")
    public UserMsDto getUserById(@PathVariable Long id) {
        return userMapper.userToUserMsDto(userRepository.findById(id).orElseThrow());
    }
    
}
