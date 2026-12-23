package com.pinhoo.MinMaxQuest.controller;

import com.pinhoo.MinMaxQuest.domain.User;
import com.pinhoo.MinMaxQuest.service.userService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v0.1/user")
public class userController {

    @Autowired
    private userService userService;

    @GetMapping("id")
    public String User(int id){
        return userService.getUserById(id);
    }

    @PostMapping("")
    public String UserPost(@RequestBody User body){
        return userService.createUser(body);
    }

    @PostMapping("/{id}")
    public String UserPostById(@PathVariable("id") String id, @RequestBody User body){
        return userService.createUser(body) + id;
    }

}
