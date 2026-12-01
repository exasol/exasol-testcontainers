package com.exasol.containers;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.not;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.net.InetAddress;
import java.net.UnknownHostException;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledOnOs;
import org.junit.jupiter.api.condition.OS;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

@Testcontainers
class HostIpDetectorIT {
    @Container
    @SuppressWarnings("resource") // Will be closed by @Testcontainers
    private static final ExasolContainer<? extends ExasolContainer<?>> EXASOL = new ExasolContainer<>().withReuse(true);

    // [itest->dsn~host-ip-address-detection~1]
    @Test
    @EnabledOnOs({ OS.LINUX })
    void testDetectorOnLinux() throws UnknownHostException {
        final String detectedIp = EXASOL.getHostIp();
        final String localhostIP = InetAddress.getLocalHost().getHostAddress();
        assertAll(() -> assertThat("Not localhost", detectedIp, not(localhostIP)),
                () -> assertFalse(InetAddress.getByName(detectedIp).isLoopbackAddress(),
                        "Detected IP is not a loopback address"));
    }
}
