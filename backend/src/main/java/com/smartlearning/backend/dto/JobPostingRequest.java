package com.smartlearning.backend.dto;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JobPostingRequest {

    private String companyName;

    private String jobTitle;

    private String description;

    private String location;

    private Double salary;

    private String jobType;

    private LocalDate applicationDeadline;

}