package com.himanshu.controller;

import com.himanshu.model.User;
import com.himanshu.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;
import java.util.stream.Collectors;

@RestController
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/users")
    public ResponseEntity<?> getUsers(@RequestParam(required = false) String fields) {
        List<User> users = userService.fetchUsers();
        // validation for just fetching userName
        if ("username".equalsIgnoreCase(fields)){
           return ResponseEntity.ok(users.stream().map(User::getUsername).toList());
        }
        else if ("email".equalsIgnoreCase(fields)){
            return  ResponseEntity.ok (users.stream().map(User::getEmail).toList());
        }
        return ResponseEntity.ok(users);
    }


}
