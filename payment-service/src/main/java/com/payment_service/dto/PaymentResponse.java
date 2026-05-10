package com.payment_service.dto;

public class PaymentResponse {

    private String clientSecret;
    private String status;

    public PaymentResponse(String clientSecret, String status) {
        this.clientSecret = clientSecret;
        this.status = status;
    }

    public String getClientSecret() {
        return clientSecret;
    }

    public String getStatus() {
        return status;
    }
}