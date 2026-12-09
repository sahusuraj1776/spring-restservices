package com.restservices.demo.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.restservices.demo.entities.Order;
import com.restservices.demo.entities.User;
import com.restservices.demo.exceptions.UserNotFoundException;
import com.restservices.demo.repositories.OrderRepository;
import com.restservices.demo.repositories.UserRepository;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController 
@RequestMapping("/users")
public class OrderController {
    
    private final UserRepository userRepository;
    private final OrderRepository orderRepository;
    
    public OrderController(UserRepository userRepository, OrderRepository orderRepository) {
        this.userRepository = userRepository;
        this.orderRepository = orderRepository;
    }

    @GetMapping("/{userId}/orders")
    public List<Order> getAllOrdersForUser(@PathVariable Long userId) throws UserNotFoundException{
        Optional<User> userOptional = userRepository.findById(userId);
        if (!userOptional.isPresent()){
            throw new UserNotFoundException("User Not Found with id: "+userId);
        }
        return userOptional.get().getOrders();
    }

    @PostMapping("/{userId}/orders")
    public Order createOrder(@PathVariable Long userId,@RequestBody Order order) throws UserNotFoundException{
        Optional<User> userOptional = userRepository.findById(userId);
        if (!userOptional.isPresent()){
            throw new UserNotFoundException("User Not Found with id: "+userId);
        }
        User user = userOptional.get();
        order.setUser(user);
        return orderRepository.save(order);
    }
    
    @GetMapping("/{userId}/orders/{orderId}")
    public Order getOrderById(@PathVariable Long userId,@PathVariable Long orderId) throws UserNotFoundException{
        Optional<User> userOptional = userRepository.findById(userId);
        if (!userOptional.isPresent()){
            throw new UserNotFoundException("User Not Found with id: "+userId);
        }
        Optional<Order> orderOptional = orderRepository.findById(orderId);
        if (!orderOptional.isPresent()){
            throw new UserNotFoundException("Order Not Found with id: "+orderId);
        }
        Order order = orderOptional.get();
        if (!order.getUser().getId().equals(userId)){
            throw new UserNotFoundException("Order Not Found for user with id: "+userId);
        }
        return order;
    }

}
