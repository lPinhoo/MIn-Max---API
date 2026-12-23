package com.pinhoo.MinMaxQuest.domain;

import jakarta.persistence.*;

import java.util.UUID;

@Table(name = "absense")
@Entity
public class Absense {
    @Id
    @GeneratedValue
    private UUID id;

    private int nr_hours;

    @ManyToOne
    @JoinColumn(name = "registration_id")
    private Registration registration;

}
