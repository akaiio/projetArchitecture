package com.architecture.userservice.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class Professeur {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;
    private String lastName;
    private String email;
    private String password;

    private String phone;
    private String specialization;
    @Enumerated(EnumType.STRING)
    private ProfesseurStatus status; // ACTIVE, INACTIVE, ON_LEAVE

    @Temporal(TemporalType.TIMESTAMP)
    private Date hireDate;
}
