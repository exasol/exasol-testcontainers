package com.exasol.drivers;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

@Tag("fast")
class JdbcDriverTest {
    @Test
    void testGetName() {
        assertThat(JdbcDriver.builder("the_name").prefix("jdbc:ignore").mainClass("ignore").build().getName(),
                equalTo("the_name"));
    }

    @Test
    void testGetPrefix() {
        assertThat(JdbcDriver.builder("ignore").prefix("jdbc:the_prefix").mainClass("ignore").build().getPrefix(),
                equalTo("jdbc:the_prefix"));
    }

    @Test
    void testHasSourceFileFalse() {
        assertThat(JdbcDriver.builder("ignore").prefix("jdbc:ignore").mainClass("ignore").build().hasSourceFile(),
                equalTo(false));
    }

    @Test
    void testHasSourceFileTrue() {
        assertThat(
                JdbcDriver.builder("ignore").prefix("jdbc:ignore").mainClass("ignore").sourceFile(Path.of("/any/path"))
                        .build().hasSourceFile(), //
                equalTo(true));
    }

    @Test
    void testGetSourcePath() {
        final Path expectedPath = Path.of("/the/path");
        assertThat(
                JdbcDriver.builder("ignore").prefix("jdbc:ignore").mainClass("ignore").sourceFile(expectedPath).build()
                        .getSourcePath(), //
                equalTo(expectedPath));
    }

    @Test
    void testGetFileName() {
        final Path expectedPath = Path.of("/the/path/driver_1.0.0.jar");
        assertThat(
                JdbcDriver.builder("ignore").prefix("jdbc:ignore").mainClass("ignore").sourceFile(expectedPath).build()
                        .getFileName(), //
                equalTo("driver_1.0.0.jar"));
    }

    @Test
    void testGetSecurityManagerEnabledByDefault() {
        assertThat(
                JdbcDriver.builder("ignore").prefix("jdbc:ignore").mainClass("ignore").build()
                        .isSecurityManagerEnabled(), //
                equalTo(true));
    }

    @Test
    void testSecurityManagerDisabled() {
        assertThat(
                JdbcDriver.builder("ignore").prefix("jdbc:ignore").mainClass("ignore").enableSecurityManager(false)
                        .build().isSecurityManagerEnabled(), //
                equalTo(false));
    }

    @Test
    void testToString() {
        assertThat(JdbcDriver //
                .builder("the_name") //
                .prefix("jdbc:the_prefix") //
                .mainClass("com.example.Driver") //
                .build()//
                .toString(), //
                equalTo("JDBC driver \"the_name\" (com.example.Driver)"));
    }

    @Test
    void testToStringWithSourceFile() {
        assertThat(JdbcDriver //
                .builder("the_name") //
                .prefix("jdbc:the_prefix") //
                .sourceFile(Path.of("/the/path")) //
                .mainClass("com.example.Driver") //
                .build() //
                .toString(), //
                equalTo("JDBC driver \"the_name\" (com.example.Driver), source: \"" //
                        + Paths.get("/the/path") + "\""));
    }

    @Test
    void testGetManifest() {
        assertThat(JdbcDriver //
                .builder("another_name") //
                .prefix("jdbc:another_prefix") //
                .sourceFile(Path.of("/another/path/driver-file.jar")) //
                .mainClass("org.example.Driver").build().getManifest(),
                equalTo("""
                        DRIVERNAME=another_name
                        JAR=driver-file.jar
                        DRIVERMAIN=org.example.Driver
                        PREFIX=jdbc:another_prefix
                        NOSECURITY=NO
                        FETCHSIZE=100000
                        INSERTSIZE=-1
                        """));
    }

    @Test
    void testGetManifestWithDisabledSecurityManager() {
        assertThat(JdbcDriver //
                .builder("another_name") //
                .prefix("jdbc:yet_another_prefix") //
                .sourceFile(Path.of("/another/path")) //
                .enableSecurityManager(false) //
                .mainClass("org.example.Driver") //
                .build().getManifest(), //
                containsString("NOSECURITY=YES"));
    }

    @Test
    void additionalJarsAppearInManifestAndKeepTheirPaths() {
        final JdbcDriver driver = JdbcDriver.builder("Derby")
                .prefix("jdbc:derby:")
                .mainClass("org.example.Driver")
                .sourceFile(Path.of("/driver/client.jar"))
                .additionalSourceFile(Path.of("/lib/shared.jar"))
                .additionalSourceFile(Path.of("/other/tools.jar")).build();
        assertAll(
                () -> assertThat(driver.getAdditionalSourcePaths(), contains(Path.of("/lib/shared.jar"), Path.of("/other/tools.jar"))),
                () -> assertThat(driver.getManifest(), equalTo("""
                        DRIVERNAME=Derby
                        JAR=client.jar
                        JAR=shared.jar
                        JAR=tools.jar
                        DRIVERMAIN=org.example.Driver
                        PREFIX=jdbc:derby:
                        NOSECURITY=NO
                        FETCHSIZE=100000
                        INSERTSIZE=-1
                        """)));
    }

    @Test
    void builtDriverDoesNotChangeWhenBuilderIsReused() {
        final JdbcDriver.Builder builder = JdbcDriver.builder("Derby").prefix("jdbc:derby:")
                .mainClass("org.example.Driver").sourceFile(Path.of("client.jar"));
        final JdbcDriver first = builder.build();
        final JdbcDriver second = builder.additionalSourceFile(Path.of("shared.jar")).build();
        final List<Path> additionalPaths = second.getAdditionalSourcePaths();
        final Path otherJar = Path.of("other.jar");
        assertAll(() -> assertThat(first.getAdditionalSourcePaths(), empty()),
                () -> assertThat(second.getAdditionalSourcePaths(), contains(Path.of("shared.jar"))),
                () -> assertThrows(UnsupportedOperationException.class,
                        () -> additionalPaths.add(otherJar)));
    }

    @Test
    void rejectsNullAdditionalJar() {
        final JdbcDriver.Builder builder = JdbcDriver.builder("Derby");
        assertThrows(NullPointerException.class, () -> builder.additionalSourceFile(null));
    }

    @CsvSource({ //
            "          , jdbc:foo:, com.example.Driver, Empty or illegal driver name (null)", //
            "'  '      , jdbc:foo:, com.example.Driver, Empty or illegal driver name (  )", //
            "The driver, jdbc:foo:, com.example.Driver, Empty or illegal driver name (The driver)", //
            "_driver   , jdbc:foo:, com.example.Driver, Empty or illegal driver name (_driver)", //
            "4driver   , jdbc:foo:, com.example.Driver, Empty or illegal driver name (4driver)", //
            "The_driver,          , com.example.Driver, Empty or illegal JDBC URL prefix (null)", //
            "The_driver, '  '     , com.example.Driver, Empty or illegal JDBC URL prefix (  )", //
            "The_driver, jdbc     , com.example.Driver, Empty or illegal JDBC URL prefix (jdbc)", //
            "The_driver, jdbc/foo , com.example.Driver, Empty or illegal JDBC URL prefix (jdbc/foo)", //
            "The_driver, jdbc:foo:,                   , Empty or illegal main class (null)", //
            "The_driver, jdbc:foo:, '  '              , Empty or illegal main class (  )", //
            "The_driver, jdbc:foo:, 4class            , Empty or illegal main class (4class)", //
            "The_driver, jdbc:foo:, com..ex.Driver    , Empty or illegal main class (com..ex.Driver)", //
    })
    @ParameterizedTest
    void testMissingMainClassThrowsException(final String name, final String prefix, final String mainClass,
            final String expectedMessagePart) {
        final JdbcDriver.Builder builder = JdbcDriver.builder(name).prefix(prefix).mainClass(mainClass);
        assertBuilderValidationException(builder, expectedMessagePart);
    }

    private void assertBuilderValidationException(final JdbcDriver.Builder builder, final String expectedMessagePart) {
        final Throwable exception = assertThrows(IllegalStateException.class, builder::build);
        assertThat(exception.getMessage(), containsString(expectedMessagePart));
    }
}
