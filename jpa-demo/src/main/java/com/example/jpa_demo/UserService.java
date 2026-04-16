package com.example.jpa_demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    UserRepository userRepository;

    // ADD USER
    public String addUser(User user) {
        userRepository.save(user);
        return "User Added";
    }

    // GET ALL USERS
    public List<User> getUsers() {
        return userRepository.findAll();
    }

    // GET USER BY ID
    public User getUserById(Integer rollNo) {
        return userRepository.findById(rollNo).orElse(null);
    }

    // DELETE ALL USERS
    public String deleteAllUsers() {
        userRepository.deleteAll();
        return "All users deleted successfully";
    }

    // DELETE BY ID
    public String deleteUserById(Integer rollNo) {
        if (userRepository.existsById(rollNo)) {
            userRepository.deleteById(rollNo);
            return "User deleted successfully";
        } else {
            return "User not found";
        }
    }

    // UPDATE BY ID
    public String updateUserById(Integer rollNo, User updatedUser) {
        Optional<User> optionalUser = userRepository.findById(rollNo);

        if (optionalUser.isPresent()) {
            User existingUser = optionalUser.get();

            existingUser.setName(updatedUser.getName());
            existingUser.setMobileNo(updatedUser.getMobileNo());
            existingUser.setAge(updatedUser.getAge());

            userRepository.save(existingUser);
            return "User updated successfully";
        } else {
            return "User not found";
        }
    }
}