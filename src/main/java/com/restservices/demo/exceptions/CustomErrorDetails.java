package com.restservices.demo.exceptions;

import java.time.LocalDateTime;

public class CustomErrorDetails {
    private LocalDateTime timestamp;
    private String message;
    private String errordetails;
    public CustomErrorDetails(LocalDateTime timestamp, String message, String errordetails) {
        super();
        this.timestamp = timestamp;
        this.message = message;
        this.errordetails = errordetails;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
    public String getMessage() {
        return message;
    }
    public String getErrordetails() {
        return errordetails;
    }

    
}
