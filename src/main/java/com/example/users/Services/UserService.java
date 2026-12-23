package com.example.users.Services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.annotation.Secured;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.users.entities.User;
import com.example.users.repositories.UserRepository;

@Service

public class UserService {

    @Autowired
    private  UserRepository userRepository;

    @Secured("ROLE_ADMIN")
    public Page<User> getUsers(int page, int size){
        
        return userRepository.findAll(PageRequest.of(page, size));
    }

    public User getUserById(Integer userId){
        return userRepository.findById(userId).orElseThrow(()->new 
        ResponseStatusException(HttpStatus.NOT_FOUND, String.format("user %s not found", userId)));
        

    }

    @Cacheable("users")
    public User getUserByUsername(String username){

        return userRepository.findByUsername(username).orElseThrow(()->new 
        ResponseStatusException(HttpStatus.NOT_FOUND, String.format("user %s not found", username)));
        
    }

    public User getUserByUsernameAndPassword(String username, String password){

        return userRepository.findByUsernameAndPassword(username, password).orElseThrow(()->new 
        ResponseStatusException(HttpStatus.NOT_FOUND, String.format("user %s not found", username)));
        
    }

    
    public List<String> getUsernames(){

        return userRepository.findUsernames();
    }

    @CacheEvict("users")
    public void deleteUserByUsername(String username){
        User user = getUserByUsername(username);

        userRepository.delete(user);
    }



}
