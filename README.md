# IMEI Secure Mobile Payment Verifier

A complex Java payment security project that reduces fraudulent mobile transactions by combining:

- IMEI-based trusted device registration
- OTP challenge and verification
- mobile number matching
- fraud scoring before settlement

## Project idea

This system is designed for mobile payments where the user must verify an OTP received on the registered number, and that OTP is only accepted when it matches the expected IMEI-linked device context. The goal is to reduce fraudulent transactions caused by stolen OTPs, SIM misuse, or untrusted devices.

## Research note

A related paper for this project concept was published in **May 2022**. This repository is a present-day implementation of that core idea.

## Architecture

```text
imei-secure-mobile-payment-verifier
├── common
├── device-registry-service
├── api-gateway-service
├── payment-initiation-service
├── otp-verification-service
├── fraud-shield-service
├── settlement-orchestrator
└── docs
```

## Core modules

- `common`: shared records for device, payment, OTP, and verification outcome
- `device-registry-service`: stores trusted device profiles
- `payment-initiation-service`: creates payment requests
- `otp-verification-service`: issues and validates OTP challenges
- `fraud-shield-service`: scores transaction risk
- `settlement-orchestrator`: connects all services into one payment decision flow

## Verification logic

An OTP is considered valid only when all of these are true:

- the payment id exists
- the OTP is not expired
- the IMEI matches the registered device
- the mobile number matches the registered user profile
- the OTP code itself matches

This makes OTP theft by itself less useful to an attacker.

## Demo behavior

The orchestrator runs a sample payment for user `jeshwin`, using:

- trusted IMEI: `IMEI-490154203237518`
- trusted number: `+15551234567`
- merchant: `Travel Booking`
- amount: `1500.00 USD`

## Run guidance

This repo is organized as a Maven multi-module Java project.

Build:

```bash
mvn clean package
```

Run demo orchestrator:

```bash
java -cp settlement-orchestrator/target/classes:common/target/classes:device-registry-service/target/classes:payment-initiation-service/target/classes:otp-verification-service/target/classes:fraud-shield-service/target/classes com.jeshwin.payments.orchestrator.SecurePaymentOrchestrator
```

## Notes

- The current environment used to scaffold this repo did not have Maven installed, so I could not run a full build here.
- The OTP delivery is modeled in code for security-flow demonstration; real SMS gateway integration can be added later.
- If you want, this can be extended into Spring Boot microservices with REST APIs, Kafka events, and a database layer.
