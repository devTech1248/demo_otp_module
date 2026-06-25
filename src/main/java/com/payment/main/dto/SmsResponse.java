package com.payment.main.dto;

import com.payment.main.entity.SmsData;
import lombok.Data;
import java.util.List;
@Data
public class SmsResponse {
      private String status;
      private List<SmsData> data;
      private String msgid;
      private String message;
}