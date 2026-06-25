package com.payment.main.controller;

import com.payment.main.dto.OtpRequest;
import com.payment.main.dto.VerifyOtpRequest;
import com.payment.main.service.OtpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/otp")
public class OtpController {

    @Autowired
    private OtpService otpService;

    @PostMapping("/send")
    public String sendOtp(@RequestBody OtpRequest request) {

        return otpService.sendOtp(request.getMobile());
    }

    @PostMapping("/verify")
    public String verifyOtp(@RequestBody VerifyOtpRequest request) {

        return otpService.verifyOtp(request.getMobile(),request.getOtp());
    }
}