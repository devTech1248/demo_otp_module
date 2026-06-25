package com.payment.main.util;

public class AppConstants {
    private AppConstants() {
        // Prevent Instantiation
    }
  
    public static final String API_KEY = "6i9oFu74PR3tuSrs";

    public static final String SENDER_ID = "TRICS";

    public static final String SMS_URL = "https://msgn.mtalkz.com/api";

    public static final int OTP_LENGTH = 6;

    public static final int OTP_EXPIRY_MINUTES = 10;
    public static final String COUNTRY_CODE = "91";
    public static final String OTP_MESSAGE = "Your PortMyJob OTP is %s. Valid for 10 minutes. Do not share it with anyone.";
}
