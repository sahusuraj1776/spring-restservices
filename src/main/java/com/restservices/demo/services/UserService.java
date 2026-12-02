package com.restservices.demo.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

import com.restservices.demo.entities.User;
import com.restservices.demo.repositories.UserRepository;

@Service 
public class UserService {
    private final UserRepository userRepository;

    UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> getAllUsers(){
        return userRepository.findAll();
    }

    public User createUser(User user) {
        user.setId(null);
        return userRepository.save(user);
    }

    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    public Optional<User> updateUserById(User user,Long id) {
        User exUser = userRepository.findById(id).orElse(null);
        if(exUser != null) {
            exUser.setUsername(user.getUsername());
            exUser.setFirstName(user.getFirstName());
            exUser.setLastName(user.getLastName());
            exUser.setEmail(user.getEmail());
            exUser.setRole(user.getRole());
            exUser.setSsn(user.getSsn());
            userRepository.save(exUser);
        }
        return userRepository.findById(id);
    }

    public User deleteUserById(Long id){
        User exUser = userRepository.findById(id).orElse(null);
        if(exUser != null) {
            userRepository.deleteById(id);
        }
        return exUser;
    }

    public User getUserByUsername(@RequestParam String username){
        return userRepository.findByUsername(username);
    }
}
