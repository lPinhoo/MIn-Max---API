package com.pinhoo.MinMaxQuest.service;

import com.pinhoo.MinMaxQuest.domain.User;
import org.springframework.stereotype.Service;

@Service
public class userService {

    public String getUserById(int id){
        return "User " + id;
    }

    public String createUser(User body){
        return body.getName() + " - " + body.getEmail();
    }

}
