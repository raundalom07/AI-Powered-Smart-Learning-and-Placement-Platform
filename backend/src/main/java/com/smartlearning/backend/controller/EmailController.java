package com.smartlearning.backend.controller;

import com.smartlearning.backend.service.EmailService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/email")
@RequiredArgsConstructor
public class EmailController {

    private final EmailService emailService;

    @PostMapping("/test")
    public String sendTestEmail(@RequestParam String to) {

        emailService.sendEmail(
                to,
                "Smart Learning Platform - Test Email",
                "Congratulations! Your Email Service is working successfully."
        );

        return "Email sent successfully.";
    }
}