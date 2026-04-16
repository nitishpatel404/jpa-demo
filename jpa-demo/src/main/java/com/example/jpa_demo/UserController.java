package com.example.jpa_demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    UserService userService;

    // ADD USER
    @PostMapping("/add")
    public String addUser(@RequestBody User user) {
        return userService.addUser(user);
    }

    // GET ALL USERS
    @GetMapping("/get-users")
    public List<User> getUsers() {
        return userService.getUsers();
    }

    // GET USER BY ROLL NO
    @GetMapping("/get-user/{rollNo}")
    public User getUserById(@PathVariable Integer rollNo) {
        return userService.getUserById(rollNo);
    }

    // DELETE ALL USERS
    @DeleteMapping("/delete-all")
    public String deleteAllUsers() {
        return userService.deleteAllUsers();
    }

    // DELETE BY ROLL NO
    @DeleteMapping("/delete/{rollNo}")
    public String deleteUserById(@PathVariable Integer rollNo) {
        return userService.deleteUserById(rollNo);
    }

    // UPDATE BY ROLL NO
    @PutMapping("/update/{rollNo}")
    public String updateUserById(
            @PathVariable Integer rollNo,
            @RequestBody User user) {

        return userService.updateUserById(rollNo, user);
    }
}