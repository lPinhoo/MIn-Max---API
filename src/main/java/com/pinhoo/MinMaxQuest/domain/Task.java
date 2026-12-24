package com.pinhoo.MinMaxQuest.domain;

import jakarta.persistence.*;

import java.util.Date;
import java.util.UUID;

@Table(name = "tasks")
@Entity
public class Task {
    @Id
    @GeneratedValue
    private UUID id;

    private String title;
    private String txt_description;
    private String type;

    private Date dt_deadline;

    private float nr_weight_percent; //0 - 100
    private float nr_max_grades;

    @ManyToOne
    @JoinColumn(name = "subject_id")
    private Subject subject;
}
