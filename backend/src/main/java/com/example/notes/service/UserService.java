package com.example.notes.service;

import com.example.notes.entity.User;

public interface UserService {
    User createUser(User user);
    User getUserById(int id);
}
