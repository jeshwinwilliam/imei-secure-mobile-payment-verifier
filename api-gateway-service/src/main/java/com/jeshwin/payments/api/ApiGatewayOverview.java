package com.jeshwin.payments.api;

public class ApiGatewayOverview {

    public String[] supportedEndpoints() {
        return new String[] {
                "POST /api/devices/register",
                "POST /api/payments/initiate",
                "POST /api/payments/verify-otp",
                "GET /api/payments/{paymentId}/status"
        };
    }
}

