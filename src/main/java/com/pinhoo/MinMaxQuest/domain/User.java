package com.pinhoo.MinMaxQuest.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.UUID;

@Table(name = "users")
@Entity
public class User {
    @Id
    @GeneratedValue
    private UUID id;

    private String nm_user;
    private String email;
    private Boolean fl_active;


    public User(String name, String email){
        this.nm_user = name;
        this.email = email;
    }

    //Getters
    public String getName() {
        return nm_user;
    }

    public String getEmail() {
        return email;
    }

    //Setters

    public void setName(String name) {
        this.nm_user = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }



}
