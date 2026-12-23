package com.pinhoo.MinMaxQuest.domain;

import jakarta.persistence.*;

import java.util.Date;
import java.util.UUID;

@Table(name = "subject")
@Entity
public class Subject {
    @Id
    @GeneratedValue
    private UUID id;

    private String nm_title;
    private String txt_description;
    private String img_url;

    private Date dt_start;
    private Date dt_end;

    private int nr_total_hour_count; //How many hours in total this subject have
    private int nr_default_class_hours; //How many hours one class have

    private Boolean fl_private_subject;

    @ManyToOne
    @JoinColumn(name = "classroom_id")
    private Classroom classroom;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User creator;
}
