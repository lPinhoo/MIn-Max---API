package com.pinhoo.MinMaxQuest.domain;

import jakarta.persistence.*;

import java.util.UUID;

@Table(name = "classroom")
@Entity
public class Classroom {
    @Id
    @GeneratedValue
    private UUID id;

    private String nm_course;
    private String nm_title;
    private String txt_description;
    private String imgUrl;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User admin;
}
