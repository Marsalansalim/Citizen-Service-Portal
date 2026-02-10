package com.csp.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.csp.entity.User;
import com.csp.repository.UserRepository;
import com.csp.service.UserService;


@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    
    @Override
    public void saveUser(User user) {
        userRepository.save(user);
    }

    
    @Override
    public boolean userExists(String username) {
        return userRepository.existsByUsername(username);
    }

    
    @Override
    public User getUserByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElse(null);
    }
}
