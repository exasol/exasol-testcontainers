# Test Containers for Exasol on Docker 9.0.0, released 2026-12-02

Code name: Fix vulnerabilities

## Summary

This release updates Apache Commons Codec to address CVE-2026-119078, which corrects misleading Blake3 key-derivation documentation.

## Breaking Changes

* This release requires Java 17 for building and using.
* The default Docker-DB version was updated from 2026.1.1 to 2026.1.2.
* Exasol version 8.29.13 is not supported any more.
* `ExasolNanoContainer` now limits container memory to 2 GiB by default. Override the limit with a container command modifier if needed; see the [user guide](../user_guide/user_guide.md#using-exasol-nano).
* #306: Removed the following public APIs for unsupported older database releases:
  * `ExasolContainer.getExaOperation()`, `ExaOperation`, `ExaOperationEmulator`, `ExaOperationEmulatorException` and `com.exasol.exaoperation.plugin.Plugin`.
  * `Workaround`, `WorkaroundManager`, `WorkaroundException` and `LogRotationWorkaround` in `com.exasol.containers.workarounds`.
  * `UdfContainerWaitStrategy`, including its `SCRIPT_LANGUAGE_CONTAINER_READY_PATTERN` constant.
* `ExasolContainer` is not generic any more. Remove the type argument.

## Features

* Added support for installing JDBC drivers that require multiple JAR files using `JdbcDriver.Builder.additionalSourceFile`.

## Refactoring

* #306: Simplified legacy database-version paths for supported releases. ETC assumes UDF language containers are already extracted and no longer waits for their extraction. Image references without a detectable version use the standard exposed ports by default.
* #288: Remove generics from `ExasolContainer`.

## Security

* #303: Fixed CVE-2026-132043 in `org.eclipse:yasson:jar:3.0.4:runtime`
* #301: Fixed CVE-2026-119078 in `commons-codec:commons-codec:jar:1.19.0:compile`
* #299: Fixed CVE-2026-116486 in `org.objenesis:objenesis:jar:3.4:test`

## Dependency Updates

### Compile Dependency Updates

* Updated `com.exasol:bucketfs-java:5.0.0` to `5.0.1`
* Updated `com.exasol:database-cleaner:2.0.0` to `2.0.1`
* Updated `com.github.mwiede:jsch:2.28.7` to `2.28.8`
* Added `commons-codec:commons-codec:1.23.0`

### Runtime Dependency Updates

* Updated `com.exasol:exasol-jdbc:26.2.9` to `26.2.11`

### Test Dependency Updates

* Updated `com.exasol:hamcrest-resultset-matcher:1.7.3` to `1.7.4`
* Updated `com.exasol:udf-api-java:1.0.11` to `1.0.12`
* Updated `nl.jqno.equalsverifier:equalsverifier:3.19.4` to `4.5.2`
* Updated `org.apache.derby:derbyclient:10.14.2.0` to `10.16.1.1`
* Updated `org.apache.derby:derbynet:10.14.2.0` to `10.16.1.1`
* Removed `org.junit.jupiter:junit-jupiter-params:5.14.4`
* Added `org.junit.jupiter:junit-jupiter:6.1.3`
* Updated `org.mockito:mockito-junit-jupiter:5.23.0` to `5.25.0`

### Plugin Dependency Updates

* Updated `com.exasol:error-code-crawler-maven-plugin:2.1.1` to `2.1.3`
* Updated `com.exasol:project-keeper-maven-plugin:5.7.5` to `5.8.2`
* Updated `org.apache.maven.plugins:maven-artifact-plugin:3.6.1` to `3.7.0`
* Updated `org.apache.maven.plugins:maven-compiler-plugin:3.15.0` to `3.16.0`
* Added `org.apache.maven.plugins:maven-dependency-plugin:3.11.0`
* Updated `org.apache.maven.plugins:maven-deploy-plugin:3.1.4` to `3.2.0`
* Updated `org.apache.maven.plugins:maven-failsafe-plugin:3.5.6` to `3.6.1`
* Updated `org.apache.maven.plugins:maven-install-plugin:3.1.4` to `3.2.0`
* Updated `org.apache.maven.plugins:maven-surefire-plugin:3.5.6` to `3.6.1`
* Updated `org.codehaus.mojo:build-helper-maven-plugin:3.6.1` to `3.6.2`
* Updated `org.codehaus.mojo:versions-maven-plugin:2.21.0` to `2.23.0`
* Updated `org.itsallcode:openfasttrace-maven-plugin:2.3.1` to `3.2.0`
* Updated `org.jacoco:jacoco-maven-plugin:0.8.15` to `0.8.16`
* Updated `org.sonarsource.scanner.maven:sonar-maven-plugin:5.7.0.6970` to `5.8.0.7211`
* Updated `org.sonatype.central:central-publishing-maven-plugin:0.11.0` to `0.12.0`
