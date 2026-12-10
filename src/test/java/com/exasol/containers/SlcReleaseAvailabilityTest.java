package com.exasol.containers;

import org.junit.jupiter.api.Test;

class SlcReleaseAvailabilityTest {
    @Test
    void releaseCanBeDownloaded() {
        SlcTestFixture.assertReleaseAvailable();
    }
}
