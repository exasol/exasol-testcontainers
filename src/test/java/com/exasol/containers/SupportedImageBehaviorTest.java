package com.exasol.containers;

import static com.exasol.containers.ExasolContainerConstants.*;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@Tag("fast")
class SupportedImageBehaviorTest {
    @ParameterizedTest
    @ValueSource(strings = { "2025.1.17", "2026.1.2" })
    void supportedImagesUseCurrentPortsAndAllowReuse(final String version) {
        try (final ExasolContainer<?> container = new ExasolContainer<>(version, false)) {
            assertThat(container.getDefaultInternalDatabasePort(), equalTo(DEFAULT_CONTAINER_INTERNAL_DATABASE_PORT_V7_AND_ABOVE));
            assertThat(container.getDefaultInternalBucketfsPort(), equalTo(DEFAULT_CONTAINER_INTERNAL_BUCKETFS_PORT_V8_29_AND_ABOVE));
            assertThat(container.withReuse(true).isShouldBeReused(), is(true));
            assertThat(container.withReuse(false).isShouldBeReused(), is(false));
        }
    }

    @Test
    void unknownImageRequiresExplicitBucketfsPortAndAllowsReuse() {
        try (final ExasolContainer<?> container = new ExasolContainer<>("unknown-image", false)) {
            assertThat(container.getDefaultInternalDatabasePort(), equalTo(DEFAULT_CONTAINER_INTERNAL_DATABASE_PORT_V7_AND_ABOVE));
            assertThrows(PortDetectionException.class, container::getDefaultInternalBucketfsPort);
            assertThat(container.getExposedPorts(), empty());
            assertThat(container.withReuse(true).isShouldBeReused(), is(true));
        }
    }

    @Test
    void shortenedVersionUsesCurrentBucketfsPort() {
        try (final ExasolContainer<?> container = new ExasolContainer<>("2025", false)) {
            assertThat(container.getDefaultInternalBucketfsPort(), equalTo(DEFAULT_CONTAINER_INTERNAL_BUCKETFS_PORT_V8_29_AND_ABOVE));
        }
    }
}
