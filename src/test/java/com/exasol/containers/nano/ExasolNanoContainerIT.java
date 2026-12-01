package com.exasol.containers.nano;

import static com.exasol.containers.nano.ExasolNanoContainer.EXASOL_NANO_WEB_UI_PORT;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.greaterThan;
import static org.junit.jupiter.api.Assertions.assertAll;

import java.sql.*;
import java.util.concurrent.TimeUnit;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@Tag("slow")
class ExasolNanoContainerIT {
    @ParameterizedTest
    @ValueSource(longs = { 0, 3L * 1024 * 1024 * 1024 })
    @Timeout(value = 30, unit = TimeUnit.SECONDS)
    void startsAndProvidesJdbcConnection(final long customMemoryLimit) {
        try (final ExasolNanoContainer container = new ExasolNanoContainer()) {
            if (customMemoryLimit != 0) {
                container.withCreateContainerCmdModifier(cmd -> cmd.getHostConfig().withMemory(customMemoryLimit));
            }
            container.start();

            assertAll(
                    () -> assertThat(container.getDockerClient().inspectContainerCmd(container.getContainerId()).exec()
                            .getHostConfig().getMemory(),
                            equalTo(customMemoryLimit == 0
                                    ? ExasolNanoContainer.DEFAULT_MEMORY_LIMIT
                                    : customMemoryLimit)),
                    () -> assertThat(container.getMappedPort(EXASOL_NANO_WEB_UI_PORT), greaterThan(0)),
                    () -> verifyDefaultConnection(container),
                    () -> verifyDefaultConnectionWithArg(container));
        }
    }

    private void verifyDefaultConnection(final ExasolNanoContainer container) throws SQLException {
        try (final Connection connection = container.createConnection();
                final Statement statement = connection.createStatement();
                final ResultSet resultSet = statement.executeQuery("SELECT 1")) {
            assertThat(resultSet.next(), equalTo(true));
            assertThat(resultSet.getInt(1), equalTo(1));
        }
    }

    private void verifyDefaultConnectionWithArg(final ExasolNanoContainer container) throws SQLException {
        try (final Connection connection = container.createConnection(";autocommit=0");
                final Statement statement = connection.createStatement();
                final ResultSet resultSet = statement.executeQuery("SELECT 1")) {
            assertThat(resultSet.next(), equalTo(true));
            assertThat(resultSet.getInt(1), equalTo(1));
        }
    }
}
