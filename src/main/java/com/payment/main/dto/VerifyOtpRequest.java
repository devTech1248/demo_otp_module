package com.payment.main.dto;

import lombok.Data;

@Data
public class VerifyOtpRequest {
    private String mobile;
    private String otp;
}