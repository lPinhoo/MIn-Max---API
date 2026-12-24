package com.pinhoo.MinMaxQuest.domain;

import jakarta.persistence.*;
import java.util.UUID;

@Table(name = "registers")
@Entity
public class Register {
    @Id
    @GeneratedValue
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "role_id")
    private Role role;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "subject_id")
    private Subject subject;
}
