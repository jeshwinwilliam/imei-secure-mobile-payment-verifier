package com.jeshwin.payments.common.model;

import java.time.Instant;

public record OtpChallenge(
        String paymentId,
        String userId,
        String mobileNumber,
        String imei,
        String otpCode,
        Instant expiresAt
) {
}

