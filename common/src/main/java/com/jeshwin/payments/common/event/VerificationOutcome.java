package com.jeshwin.payments.common.event;

public record VerificationOutcome(
        String paymentId,
        boolean approved,
        int riskScore,
        String details
) {
}

