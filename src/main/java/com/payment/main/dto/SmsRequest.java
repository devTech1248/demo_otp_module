package com.payment.main.dto;

import lombok.Data;

@Data
public class SmsRequest {
    private String apikey;
    private String senderid;
    private String number;
    private String message;
    private String format;


}