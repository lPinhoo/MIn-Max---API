package com.pinhoo.MinMaxQuest.domain;

import jakarta.persistence.*;

import java.util.UUID;

@Table(name = "classrooms")
@Entity
public class Classroom {
    @Id
    @GeneratedValue
    private UUID id;

    private String nm_course;
    private String title;
    private String txt_description;
    private String img_url;

    @ManyToOne
    @JoinColumn(name = "creator_id")
    private User creator;
}
