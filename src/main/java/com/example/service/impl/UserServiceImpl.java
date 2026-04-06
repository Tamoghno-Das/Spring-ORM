package com.example.service.impl;

import com.example.entity.User;
import com.example.repository.UserRepository;
import com.example.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    @Override
    public User createComplaint(User user) {
        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public Optional<User> getUserById(int id) {
        return userRepository.findById(id);
    }

    @Override
    public User updateUser(int id, User user) {
        User u1 = userRepository.findById(id).orElseThrow(()-> new RuntimeException("User Not Found"));
        u1.setUserName(user.getUserName());
        u1.setEmail(user.getEmail());
        return userRepository.save(u1);

    }

    @Override
    public String deleteUser(int id) {
        userRepository.deleteById(id);
        return "The User is Successfully Deleted";
    }
}
