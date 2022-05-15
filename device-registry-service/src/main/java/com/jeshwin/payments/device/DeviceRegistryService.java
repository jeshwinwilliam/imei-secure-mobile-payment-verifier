package com.jeshwin.payments.device;

import com.jeshwin.payments.common.model.DeviceProfile;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class DeviceRegistryService {

    private final Map<String, DeviceProfile> profiles = new ConcurrentHashMap<>();

    public DeviceRegistryService() {
        register(new DeviceProfile(
                "jeshwin",
                "IMEI-490154203237518",
                "PIXEL8-ANDROID15",
                "+15551234567",
                "Oklahoma City",
                true
        ));
    }

    public void register(DeviceProfile profile) {
        profiles.put(profile.userId(), profile);
    }

    public Optional<DeviceProfile> findByUserId(String userId) {
        return Optional.ofNullable(profiles.get(userId));
    }

    public boolean matchesTrustedDevice(String userId, String imei, String mobileNumber) {
        return findByUserId(userId)
                .filter(DeviceProfile::active)
                .filter(profile -> profile.imei().equals(imei))
                .filter(profile -> profile.mobileNumber().equals(mobileNumber))
                .isPresent();
    }
}

