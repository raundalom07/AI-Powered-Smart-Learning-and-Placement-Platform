package com.smartlearning.backend.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class JobApplicationRequest {

    private Long jobId;

    private String coverLetter;

}