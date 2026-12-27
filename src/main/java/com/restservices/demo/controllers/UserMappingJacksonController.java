package com.restservices.demo.controllers;

import java.io.StringBufferInputStream;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.json.MappingJacksonValue;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.restservices.demo.entities.User;
import com.restservices.demo.exceptions.UserNotFoundException;
import com.restservices.demo.services.UserService;

import jakarta.validation.constraints.Min;
import tools.jackson.databind.json.JsonMapper;
import tools.jackson.databind.ser.FilterProvider;
import tools.jackson.databind.ser.std.SimpleBeanPropertyFilter;
import tools.jackson.databind.ser.std.SimpleFilterProvider;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/jacksonfilter/users")
@Validated
public class UserMappingJacksonController {
    private final UserService userService;
    private final JsonMapper jsonMapper;

    // getUserById -- fields with id
    public UserMappingJacksonController(UserService userService, JsonMapper jsonMapper) {
        this.userService = userService;
        this.jsonMapper = jsonMapper;
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<String> getUserById(@PathVariable @Min(1) Long id) throws UserNotFoundException {
        Optional<User> optionalUser = userService.getUserById(id);
        User user = optionalUser.get();

        Set<String> fields = new HashSet<>();
        fields.add("id");
        fields.add("username");
        fields.add("ssn");
        fields.add("orders");

        FilterProvider filterProvider = new SimpleFilterProvider()
                .addFilter("userFilter", SimpleBeanPropertyFilter.filterOutAllExcept(fields));

        String filteredJson = jsonMapper.writer(filterProvider).writeValueAsString(user);

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(filteredJson);
    }

    // getUserById -- fields with RequestParams
    @GetMapping("/params/{id}")
    public ResponseEntity<String> getUserById2(@PathVariable @Min(1) Long id,@RequestParam Set<String> fields) throws UserNotFoundException {
        Optional<User> optionalUser = userService.getUserById(id);
        User user = optionalUser.get();

        FilterProvider filterProvider = new SimpleFilterProvider()
                .addFilter("userFilter", SimpleBeanPropertyFilter.filterOutAllExcept(fields));

        String filteredJson = jsonMapper.writer(filterProvider).writeValueAsString(user);

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(filteredJson);
    }
    
}
