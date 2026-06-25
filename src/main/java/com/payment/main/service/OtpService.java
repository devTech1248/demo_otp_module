package com.payment.main.service;


import com.payment.main.entity.OtpEntity;
import com.payment.main.exception.OtpException;
import com.payment.main.repository.OtpRepository;
import com.payment.main.util.AppConstants;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;


import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

@Service
public class OtpService {
    @Autowired
    private OtpRepository otpRepository;
    @Autowired
    private SmsService smsService;

    public String sendOtp(String mobile) {

        try {
          //  String otp = String.valueOf(100000 + new Random().nextInt(900000));
            String otp = String.valueOf(100000 + new Random().nextInt((int) Math.pow(10, AppConstants.OTP_LENGTH - 1) * 9));

            // Save OTP in Database
            OtpEntity otpEntity = new OtpEntity();
            otpEntity.setMobileNumber(mobile);
            otpEntity.setOtp(otp);
            otpEntity.setCreatedAt(LocalDateTime.now());
            otpEntity.setExpiryTime(LocalDateTime.now().plusMinutes(AppConstants.OTP_EXPIRY_MINUTES));
            otpEntity.setVerified(false);
            otpRepository.save(otpEntity);
            return smsService.sendOtpSms(mobile, otp);

        } catch (Exception ex) {
            throw new OtpException("Failed To Send OTP : " + ex.getMessage());
        }
    }

    public String verifyOtp(String mobile, String enteredOtp) {

        Optional<OtpEntity> optionalOtp =otpRepository.findTopByMobileNumberOrderByCreatedAtDesc(mobile);

        if (optionalOtp.isEmpty()) {
            throw new OtpException("OTP Not Found");
        }

        OtpEntity otpEntity = optionalOtp.get();

        if (Boolean.TRUE.equals(otpEntity.getVerified())) {
            throw new OtpException("OTP Already Verified");
        }

        if (LocalDateTime.now().isAfter(otpEntity.getExpiryTime())) {
            throw new OtpException("OTP Expired");
        }

        if (!otpEntity.getOtp().equals(enteredOtp)) {
            throw new OtpException("Invalid OTP");
        }

        otpEntity.setVerified(true);
        otpRepository.save(otpEntity);
        return "OTP Verified Successfully";
    }
}