package com.jeshwin.payments.initiation;

import com.jeshwin.payments.common.model.PaymentRequest;

import java.math.BigDecimal;
import java.util.UUID;

public class PaymentInitiationService {

    public PaymentRequest createPayment(String userId,
                                        String imei,
                                        String mobileNumber,
                                        String merchant,
                                        BigDecimal amount,
                                        String currency,
                                        String channel,
                                        String region) {
        return new PaymentRequest(
                UUID.randomUUID().toString(),
                userId,
                imei,
                mobileNumber,
                merchant,
                amount,
                currency,
                channel,
                region
        );
    }
}

