package com.smartlearning.backend.service;

import com.smartlearning.backend.dto.ForgotPasswordRequest;
import com.smartlearning.backend.dto.ResetPasswordRequest;

public interface PasswordResetService {

    String forgotPassword(ForgotPasswordRequest request);

    String resetPassword(ResetPasswordRequest request);

}