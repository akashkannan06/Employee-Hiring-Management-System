package com.examly.springapp.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.User;
import com.examly.springapp.repository.UserRepository;
@Service
public class UserServiceImpl implements UserService {

    @Autowired
    UserRepository userRepository;

    private static final List<User> users = new ArrayList<>();
    private static long idCounter = 1;

    public User addUser(User user) {
        users.add(user);
        return userRepository.save(user);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User getUserById(Long id) {
        Optional<User> data = userRepository.findById(id);
        if (data.isEmpty()) {
            return null;
        }
        return data.get();
    }

    public User updateUser(Long id, User updated) {
        Optional<User> data = userRepository.findById(id);
        if (data.isEmpty()) {
            return null;
        }

        User u1 = data.get();
        u1.setUsername(updated.getUsername());
        u1.setEmail(updated.getEmail());
        u1.setPassword(updated.getPassword());
        u1.setRole(updated.getRole());
        u1.setPhoneNumber(updated.getPhoneNumber());

        return userRepository.save(u1);
    }
}
