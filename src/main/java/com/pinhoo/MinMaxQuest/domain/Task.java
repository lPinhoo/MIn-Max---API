package com.pinhoo.MinMaxQuest.domain;

import jakarta.persistence.*;

import java.util.Date;
import java.util.UUID;

@Table(name = "task")
@Entity
public class Task {
    @Id
    @GeneratedValue
    private UUID id;

    private String nm_title;
    private String txt_description;
    private String type;

    private Date dt_deadline;

    private int nr_weight_percent; //0 - 100
    private int nr_max_score;

    @ManyToOne
    @JoinColumn(name = "subject_id")
    private Subject subject;
}
