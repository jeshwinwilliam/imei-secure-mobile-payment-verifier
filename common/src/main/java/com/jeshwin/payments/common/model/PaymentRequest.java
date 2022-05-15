package com.jeshwin.payments.common.model;

import java.math.BigDecimal;

public record PaymentRequest(
        String paymentId,
        String userId,
        String imei,
        String mobileNumber,
        String merchant,
        BigDecimal amount,
        String currency,
        String channel,
        String region
) {
}

