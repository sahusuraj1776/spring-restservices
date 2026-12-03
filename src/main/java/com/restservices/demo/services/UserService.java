package com.restservices.demo.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

import com.restservices.demo.entities.User;
import com.restservices.demo.exceptions.UserExistsException;
import com.restservices.demo.exceptions.UserNotFoundException;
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

    public User createUser(User user) throws UserExistsException {
        user.setId(null);
        User checkUser = userRepository.findByUsername(user.getUsername());
        User checkEmail = userRepository.findByEmail(user.getEmail());
        if(checkUser != null || checkEmail != null) {
            throw new UserExistsException("User Already Exists with username or email.");
        }
        return userRepository.save(user);
    }

    public Optional<User> getUserById(Long id) throws UserNotFoundException {
        Optional<User> user =  userRepository.findById(id);

        if(!user.isPresent()){
            throw new UserNotFoundException("User Not Found with id: "+id);
        }
        return user;

    }

    public Optional<User> updateUserById(User user,Long id) throws UserNotFoundException{
        User exUser = userRepository.findById(id).orElse(null);
        if(exUser == null) {
            throw new UserNotFoundException("User Not Found with id: "+id+" check the id and try again.");
        }
        exUser.setUsername(user.getUsername());
        exUser.setFirstName(user.getFirstName());
        exUser.setLastName(user.getLastName());
        exUser.setEmail(user.getEmail());
        exUser.setRole(user.getRole());
        exUser.setSsn(user.getSsn());
        userRepository.save(exUser);
        return userRepository.findById(id);
    }

    public User deleteUserById(Long id) throws UserNotFoundException{
        User exUser = userRepository.findById(id).orElse(null);
        if(exUser == null) {
            throw new UserNotFoundException("User Not Found with id: "+id+" check the id and try again.");
        }
userRepository.deleteById(id);
        return exUser;
    }

    public User getUserByUsername(@RequestParam String username){
        return userRepository.findByUsername(username);
    }
}
