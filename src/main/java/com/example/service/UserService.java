package com.example.service;


import com.example.entity.User;

import java.util.List;
import java.util.Optional;

public interface UserService
{
    public User createComplaint(User user);
    public List<User> getAllUsers();
    public Optional<User> getUserById(int id);
    public User updateUser(int id,User user);
    public String deleteUser(int id);
}
