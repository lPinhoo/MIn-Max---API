package com.pinhoo.MinMaxQuest.service;

import org.springframework.stereotype.Service;

@Service
public class healthService {

    public String health(String version){
        return "API no ar. v" + version;
    }

}
