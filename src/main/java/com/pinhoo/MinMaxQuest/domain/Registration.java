package com.pinhoo.MinMaxQuest.domain;

import jakarta.persistence.*;
import java.util.UUID;

@Table(name = "registration")
@Entity
public class Registration {
    @Id
    @GeneratedValue
    private UUID id;

    private String nm_title;
    private String txt_description;
    private String img_url;
    private String nm_role;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "subject_id")
    private Subject subject;
}
