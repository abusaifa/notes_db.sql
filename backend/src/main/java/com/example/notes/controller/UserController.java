package com.example.notes.controller;

import com.example.notes.entity.User;
import com.example.notes.service.UserService;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/create")
    public User createUser(@RequestBody User user) {
        return userService.createUser(user);
    }

    @GetMapping("/get-user-by-id/{id}")
    public User getUserById(@PathVariable int id) {
        return userService.getUserById(id);
    }
}
