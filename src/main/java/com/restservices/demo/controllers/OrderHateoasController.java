package com.restservices.demo.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.hateoas.CollectionModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.restservices.demo.entities.Order;
import com.restservices.demo.entities.User;
import com.restservices.demo.exceptions.UserNotFoundException;
import com.restservices.demo.repositories.UserRepository;

@RestController
@RequestMapping("/hateoas/users")
public class OrderHateoasController {
    private final UserRepository userRepository;

    public OrderHateoasController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/{userId}/orders")
    public CollectionModel<Order> getAllOrdersForUser(@PathVariable Long userId) throws UserNotFoundException{
        Optional<User> userOptional = userRepository.findById(userId);
        if (!userOptional.isPresent()){
            throw new UserNotFoundException("User Not Found with id: "+userId);
        }
        List<Order> allOrders = userOptional.get().getOrders();
        CollectionModel<Order> orderResource = CollectionModel.of(allOrders);
        return orderResource;
    }

}
