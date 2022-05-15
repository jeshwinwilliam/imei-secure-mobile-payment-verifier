# IMEI Secure Mobile Payment Verifier

This project models a secure mobile payment flow where device identity and OTP validation work together to reduce fraudulent transactions.

## Flow

1. A customer registers a device profile with IMEI, fingerprint, and mobile number.
2. A payment request is created from the mobile channel.
3. An OTP challenge is issued to the registered mobile number.
4. OTP verification validates three values together:
   - payment id
   - IMEI
   - mobile number
5. Fraud scoring combines OTP success, device trust match, amount, merchant risk, and channel profile.
6. The orchestrator approves or blocks settlement.

## Why IMEI matters

Fraudsters often intercept or socially engineer OTPs. Matching the OTP flow to the registered IMEI and mobile number adds a second identity layer so an OTP alone is not enough to authorize payment.

## Research context

The repository implementation is a modern reconstruction of the concept. A related paper on this idea was published in May 2022.

