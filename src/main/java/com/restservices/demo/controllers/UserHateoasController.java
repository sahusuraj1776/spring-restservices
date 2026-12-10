package com.restservices.demo.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.Link;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.restservices.demo.entities.Order;
import com.restservices.demo.entities.User;
import com.restservices.demo.exceptions.UserNotFoundException;
import com.restservices.demo.services.UserService;

import jakarta.validation.constraints.Min;

@RestController
@RequestMapping("/hateoas/users")
public class UserHateoasController {
    private final UserService userService;

    public UserHateoasController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("")
    public CollectionModel<User> getAllUsers() throws UserNotFoundException {
        List<User> allUsers = userService.getAllUsers();
        for(User user:allUsers){
            // Self link for each user
            Link selfLink = linkTo(this.getClass()).slash(user.getId()).withSelfRel();
            user.add(selfLink);

            // Link to get all orders for each user
            CollectionModel<Order> allOrders = methodOn(OrderHateoasController.class).getAllOrdersForUser(user.getId());
            Link ordersLink = linkTo(allOrders).withRel("all-orders");
            user.add(ordersLink);
        }
        // Self link for the collection of users
        Link selfLinkForAll = linkTo(this.getClass()).withSelfRel();
        return CollectionModel.of(allUsers, selfLinkForAll);
    }

    @GetMapping("/{id}")
    public EntityModel<User> getUserById(@PathVariable @Min(1) Long id) throws UserNotFoundException {
        Optional<User> userOptional =  userService.getUserById(id);
        if(!userOptional.isPresent()){
            throw new UserNotFoundException("User Not Found with id: "+id);
        }
        User user = userOptional.get();
        Link selfLink = linkTo(this.getClass()).slash(user.getId()).withSelfRel();
        user.add(selfLink);
        EntityModel<User> finalResource = EntityModel.of(user);
        return finalResource;
    }
}
