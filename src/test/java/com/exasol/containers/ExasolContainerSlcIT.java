package com.exasol.containers;

import static com.exasol.matcher.ResultSetStructureMatcher.table;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.sql.*;
import java.time.Duration;
import java.time.Instant;

import org.junit.jupiter.api.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testcontainers.containers.ContainerLaunchException;

import com.exasol.containers.slc.ScriptLanguageContainer;

@Tag("slow")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class ExasolContainerSlcIT {
    private static final Logger LOGGER = LoggerFactory.getLogger(ExasolContainerSlcIT.class);
    private static final long TIMESTAMP = System.currentTimeMillis();

    @BeforeAll
    static void verifySlcUrl() {
        SlcTestFixture.assertReleaseAvailable();
    }

    @Test
    void installSlcFailsIfNoBucketFSPortExposed() {
        try (final ExasolContainer container = new ExasolContainer()) {
            final ScriptLanguageContainer slc = SlcTestFixture.createSlc();
            container.withExposedPorts(8563).withScriptLanguageContainer(slc);
            final ContainerLaunchException exception = assertThrows(ContainerLaunchException.class, container::start);
            assertThat(exception.getMessage(), startsWith("E-ETC-43"));
        }
    }

    @Test
    @Order(1)
    // [itest->dsn~install-custom-slc~1]
    // [itest->dsn~install-custom-slc.url~1]
    // [itest->dsn~install-custom-slc.verify-checksum~1]
    void installSlc() {
        try (final ExasolContainer container = new ExasolContainer()) {
            final ScriptLanguageContainer slc = SlcTestFixture.createSlc();
            container.withReuse(true).withScriptLanguageContainer(slc);
            final Duration startupDuration = measureDuration(container::start);
            LOGGER.info("First startup took {}", startupDuration);
            assertAll(() -> assertThat("First startup duration [s]", startupDuration.toSeconds(), greaterThan(10L)),
                    () -> assertPython312Slc(container, slc));
        }
    }

    @Test
    @Order(2)
    // [itest->dsn~install-custom-slc.only-if-required~1]
    void installationSkippedWhenAlreadyInstalled() {
        try (final ExasolContainer container = new ExasolContainer()) {
            final ScriptLanguageContainer slc = SlcTestFixture.createSlc();
            container.withReuse(true).withScriptLanguageContainer(slc);
            final Duration startupDuration = measureDuration(container::start);
            LOGGER.info("Second startup took {}", startupDuration);
            assertAll(() -> assertThat("Second startup duration [s]", startupDuration.toSeconds(), lessThan(5L)),
                    () -> assertPython312Slc(container, slc));
        }
    }

    Duration measureDuration(final Runnable runnable) {
        final Instant start = Instant.now();
        runnable.run();
        return Duration.between(start, Instant.now());
    }

    private void assertPython312Slc(final ExasolContainer container, final ScriptLanguageContainer slc) throws SQLException {
        try (final Connection connection = container.createConnection();
                Statement statement = connection.createStatement()) {
            final String schemaName = "TEST_" + TIMESTAMP;
            statement.execute("create schema " + schemaName);
            final String udf = String.format("""
                    CREATE \
                    %s\
                     SCALAR SCRIPT \
                    %s\
                    .get_python_version()
                    RETURNS VARCHAR(2000) AS
                    import sys
                    def run(ctx):
                      return f"{sys.version_info.major}.{sys.version_info.minor}"
                    /""", slc.getAlias(), schemaName);
            statement.execute(udf);
            assertThat(statement.executeQuery("select " + schemaName + ".get_python_version()"),
                    table().row("3.12").matches());
        }
    }
}
