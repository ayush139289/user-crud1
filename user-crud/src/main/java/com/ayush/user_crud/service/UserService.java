package com.ayush.user_crud.service;

import com.ayush.user_crud.entity.User;
import com.ayush.user_crud.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class UserService {
    @Autowired
    private  UserRepository userRepository;

    // Create or Update User
    public void saveUser(User user) {
        userRepository.save(user);
    }

    // Read All Users
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // Read User by ID
    public User getUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    // Delete User
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

}
