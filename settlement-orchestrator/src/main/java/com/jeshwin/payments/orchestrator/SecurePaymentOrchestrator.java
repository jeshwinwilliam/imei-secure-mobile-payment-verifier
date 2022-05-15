package com.jeshwin.payments.orchestrator;

import com.jeshwin.payments.common.event.VerificationOutcome;
import com.jeshwin.payments.common.model.DeviceProfile;
import com.jeshwin.payments.common.model.OtpChallenge;
import com.jeshwin.payments.common.model.PaymentRequest;
import com.jeshwin.payments.device.DeviceRegistryService;
import com.jeshwin.payments.fraud.FraudShieldService;
import com.jeshwin.payments.initiation.PaymentInitiationService;
import com.jeshwin.payments.otp.OtpVerificationService;

import java.math.BigDecimal;

public class SecurePaymentOrchestrator {

    private final DeviceRegistryService deviceRegistryService = new DeviceRegistryService();
    private final PaymentInitiationService paymentInitiationService = new PaymentInitiationService();
    private final OtpVerificationService otpVerificationService = new OtpVerificationService();
    private final FraudShieldService fraudShieldService = new FraudShieldService();

    public VerificationOutcome executeDemoPayment() {
        DeviceProfile profile = deviceRegistryService.findByUserId("jeshwin")
                .orElseThrow(() -> new IllegalStateException("Trusted user profile not found"));

        PaymentRequest request = paymentInitiationService.createPayment(
                profile.userId(),
                profile.imei(),
                profile.mobileNumber(),
                "Travel Booking",
                new BigDecimal("1500.00"),
                "USD",
                "card-present-mobile",
                profile.trustedRegion()
        );

        OtpChallenge challenge = otpVerificationService.issueOtp(request);
        boolean trustedDevice = deviceRegistryService.matchesTrustedDevice(
                request.userId(),
                request.imei(),
                request.mobileNumber()
        );
        boolean otpVerified = otpVerificationService.verifyOtp(
                request.paymentId(),
                request.imei(),
                request.mobileNumber(),
                challenge.otpCode()
        );

        return fraudShieldService.assess(request, trustedDevice, otpVerified);
    }

    public static void main(String[] args) {
        VerificationOutcome outcome = new SecurePaymentOrchestrator().executeDemoPayment();
        System.out.println("Payment ID: " + outcome.paymentId());
        System.out.println("Approved: " + outcome.approved());
        System.out.println("Risk Score: " + outcome.riskScore());
        System.out.println("Details: " + outcome.details());
    }
}

