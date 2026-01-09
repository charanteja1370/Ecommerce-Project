package com.app.ecom;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequiredArgsConstructor
public class UserController {

//    @Autowired
//    private UserService userService;

//    public UserController(UserService userService){
//        this.userService = userService;
//    }

    private final UserService userService;

    @GetMapping("/api/users")
    public List<User> getAllUsers() {
        //return userList;
        return userService.fetchAllUsers();
    }


    @PostMapping("/api/users")
//    public List<User> createUser(@RequestBody User user){
//        //userList.add(user);
//        //return userList;
//        userService.addUser(user);
//        return userService.fetchAllUsers();
//    }

    public String createUser(@RequestBody User user){
        userService.addUser(user);
        return "User added successfully!";
    }
}
