# Test Containers for Exasol on Docker 9.0.1, released 2026-12-06

Code name: Copy support package to host

## Summary

This release removes the deprecated filesystem bind used for support archive retrieval.

The support package feature allows users to create and read an Exasol support package archive, which is helpful for debugging problems with the underlying Exasol database.

## Refactoring

* #253: Copy support archives from the container to the configured host directory using the Testcontainers file-copy API.

## Security

* Upgrade test-only Apache Derby to 10.17.1.0 to address CVE-2022-46337. The project is built with JDK 21 while continuing to target Java 17.
## Dependency Updates

### Test Dependency Updates

* Updated `org.apache.derby:derbyclient:10.16.1.1` to `10.17.1.0`
* Updated `org.apache.derby:derbynet:10.16.1.1` to `10.17.1.0`
