package com.gucardev.postsharingbe.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.gucardev.postsharingbe.model.User;
import com.gucardev.postsharingbe.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;
    
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // get one user by user name
    public User getUserByUsername(String username) {
        return userRepository.findUserByUsername(username)
                .orElseThrow(() -> new RuntimeException("user not found!"));
    }

    // get user by id
    public User getUserById(String id) {
        return userRepository.findUserById(id)
                .orElseThrow(() -> new RuntimeException("user not found!"));
    }

    // verify a users in a list
    protected boolean isUserContains(final List<User> list, final String username) {
        return list.stream().anyMatch(o -> o.getUsername().equals(username));
    }

}
