# Test Containers for Exasol on Docker 10.0.0, released 2026-12-10

Code name: Yasson security finding

## Summary

This update fixes a resource exhaustion vulnerability in Yasson.

## Breaking Changes

* The default Python SLC entry point is now `/exaudf/exaudfclient`. For older SLCs that use `/exaudf/exaudfclient_py3`, call `.udfEntryPoint("/exaudf/exaudfclient_py3")` on the builder.

## Known Issues

* The internal SLC release URL used by `slcRelease()` is temporarily unavailable. Use `.url(...)` with the direct GitHub release asset URL and its SHA-512 checksum as a workaround. See [#312](https://github.com/exasol/exasol-testcontainers/issues/312).

## Security

* Fixed CVE-2026-137408 (Resource exhaustion) in dependency `org.eclipse.yasson:yasson:jar:3.0.5:runtime`.

## Dependency Updates

### Compile Dependency Updates

* Updated `com.exasol:bucketfs-java:5.0.1` to `6.0.0`
* Updated `com.github.mwiede:jsch:2.28.8` to `2.28.9`

### Test Dependency Updates

* Updated `com.exasol:hamcrest-resultset-matcher:1.7.4` to `1.7.6`

### Plugin Dependency Updates

* Added `com.diffplug.spotless:spotless-maven-plugin:3.12.0`
* Updated `com.exasol:project-keeper-maven-plugin:5.8.2` to `5.9.0`
* Updated `io.github.git-commit-id:git-commit-id-maven-plugin:10.0.1` to `10.0.2`
* Updated `org.apache.maven.plugins:maven-enforcer-plugin:3.6.3` to `3.7.0`
* Updated `org.codehaus.mojo:build-helper-maven-plugin:3.6.2` to `3.9.0`
* Updated `org.codehaus.mojo:flatten-maven-plugin:1.8.0` to `1.10.1`
* Updated `org.codehaus.mojo:versions-maven-plugin:2.23.0` to `2.26.0`
* Updated `org.sonarsource.scanner.maven:sonar-maven-plugin:5.8.0.7211` to `5.9.0.7382`
