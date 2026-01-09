package com.app.ecom;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {
    private List<User> userList = new ArrayList<>();
    private Long nextId = 1L;

    @GetMapping("/api/users")
    public List<User> fetchAllUsers(){
        return userList;
    }

    @PostMapping("/api/users")
    public void addUser(User user){
        user.setId(nextId++);
        userList.add(user);
//        return userList;
    }
}
