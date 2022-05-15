package com.jeshwin.payments.fraud;

import com.jeshwin.payments.common.event.VerificationOutcome;
import com.jeshwin.payments.common.model.PaymentRequest;

import java.math.BigDecimal;
import java.util.Set;

public class FraudShieldService {

    private static final Set<String> HIGH_RISK_MERCHANTS = Set.of("Crypto Exchange", "Unknown Wallet Hub");

    public VerificationOutcome assess(PaymentRequest request,
                                      boolean trustedDeviceMatch,
                                      boolean otpVerified) {
        int riskScore = 0;

        if (!trustedDeviceMatch) {
            riskScore += 40;
        }
        if (!otpVerified) {
            riskScore += 50;
        }
        if (request.amount().compareTo(new BigDecimal("1000.00")) > 0) {
            riskScore += 15;
        }
        if (HIGH_RISK_MERCHANTS.contains(request.merchant())) {
            riskScore += 20;
        }
        if ("cross-border".equalsIgnoreCase(request.channel())) {
            riskScore += 10;
        }

        boolean approved = trustedDeviceMatch && otpVerified && riskScore < 70;
        String details = approved
                ? "Payment approved after IMEI-device match and OTP confirmation."
                : "Payment blocked because the device or OTP checks failed, or the fraud score exceeded the threshold.";

        return new VerificationOutcome(request.paymentId(), approved, riskScore, details);
    }
}

