package com.smartlearning.backend.dto;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JobPostingResponse {

    private Long id;

    private String companyName;

    private String jobTitle;

    private String description;

    private String location;

    private Double salary;

    private String jobType;

    private LocalDate applicationDeadline;

    private String recruiterName;

    private String recruiterEmail;

}