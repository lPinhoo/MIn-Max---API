package com.pinhoo.MinMaxQuest.domain;

import jakarta.persistence.*;

import java.util.UUID;

@Table(name = "score")
@Entity
public class Score {
    @Id
    @GeneratedValue
    private UUID id;

    int nr_score;

    @ManyToOne
    @JoinColumn(name = "registration_id")
    private Registration registration;

    @ManyToOne
    @JoinColumn(name = "task_id")
    private Task task;
}
