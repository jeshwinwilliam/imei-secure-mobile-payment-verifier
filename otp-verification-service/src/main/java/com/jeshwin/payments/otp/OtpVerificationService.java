package com.jeshwin.payments.otp;

import com.jeshwin.payments.common.model.OtpChallenge;
import com.jeshwin.payments.common.model.PaymentRequest;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class OtpVerificationService {

    private final Map<String, OtpChallenge> challenges = new ConcurrentHashMap<>();

    public OtpChallenge issueOtp(PaymentRequest paymentRequest) {
        String deterministicOtp = paymentRequest.mobileNumber().endsWith("4567") ? "123456" : "654321";
        OtpChallenge challenge = new OtpChallenge(
                paymentRequest.paymentId(),
                paymentRequest.userId(),
                paymentRequest.mobileNumber(),
                paymentRequest.imei(),
                deterministicOtp,
                Instant.now().plus(5, ChronoUnit.MINUTES)
        );
        challenges.put(paymentRequest.paymentId(), challenge);
        return challenge;
    }

    public Optional<OtpChallenge> findChallenge(String paymentId) {
        return Optional.ofNullable(challenges.get(paymentId));
    }

    public boolean verifyOtp(String paymentId, String imei, String mobileNumber, String otp) {
        return findChallenge(paymentId)
                .filter(challenge -> Instant.now().isBefore(challenge.expiresAt()))
                .filter(challenge -> challenge.imei().equals(imei))
                .filter(challenge -> challenge.mobileNumber().equals(mobileNumber))
                .filter(challenge -> challenge.otpCode().equals(otp))
                .isPresent();
    }
}

