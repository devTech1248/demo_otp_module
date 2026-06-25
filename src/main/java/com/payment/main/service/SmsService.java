package com.payment.main.service;

import com.payment.main.dto.SmsRequest;
import com.payment.main.exception.OtpException;
import com.payment.main.util.AppConstants;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class SmsService {
    @Autowired
    private RestTemplate restTemplate;
    public String sendOtpSms(String mobile, String otp) {
        try{

            String message = String.format(AppConstants.OTP_MESSAGE, otp);
            SmsRequest request = new SmsRequest();
            request.setApikey(AppConstants.API_KEY);
            request.setSenderid(AppConstants.SENDER_ID);
            request.setNumber(AppConstants.COUNTRY_CODE + mobile);
            request.setMessage(message);
            request.setFormat("json");

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<SmsRequest> entity = new HttpEntity<>(request, headers);
            ResponseEntity<String> response = restTemplate.exchange(AppConstants.SMS_URL,HttpMethod.POST,entity,String.class);
            return response.getBody();

        } catch (Exception ex) {
            throw new OtpException("SMS Sending Failed : " + ex.getMessage());
        }
    }
}