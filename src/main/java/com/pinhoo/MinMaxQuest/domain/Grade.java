package com.pinhoo.MinMaxQuest.domain;

import jakarta.persistence.*;

import java.util.UUID;

@Table(name = "grades")
@Entity
public class Grade {
    @Id
    @GeneratedValue
    private UUID id;

    float nr_grade;

    @ManyToOne
    @JoinColumn(name = "register")
    private Register register;

    @ManyToOne
    @JoinColumn(name = "task_id")
    private Task task;
}
