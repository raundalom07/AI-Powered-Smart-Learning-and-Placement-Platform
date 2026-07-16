package com.smartlearning.backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "student_profiles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String college;

    private String branch;

    private Integer passingYear;

    private Double cgpa;

    private String skills;

    private String resumeUrl;

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;
}