package com.pinhoo.MinMaxQuest.domain;

import jakarta.persistence.*;

import java.util.UUID;

@Table(name = "absences")
@Entity
public class Absense {
    @Id
    @GeneratedValue
    private UUID id;

    private int nr_hours;

    @ManyToOne
    @JoinColumn(name = "register_id")
    private Register register;

}
