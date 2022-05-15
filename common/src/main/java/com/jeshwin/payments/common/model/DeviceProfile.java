package com.jeshwin.payments.common.model;

public record DeviceProfile(
        String userId,
        String imei,
        String deviceFingerprint,
        String mobileNumber,
        String trustedRegion,
        boolean active
) {
}

