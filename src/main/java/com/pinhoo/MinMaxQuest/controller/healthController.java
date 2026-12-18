package com.pinhoo.MinMaxQuest.controller;

import com.pinhoo.MinMaxQuest.service.healthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/health")
public class healthController {

    @Autowired
    private healthService healthService;

    @GetMapping
    public String health(){
        return healthService.health("0.1");
    }

}
