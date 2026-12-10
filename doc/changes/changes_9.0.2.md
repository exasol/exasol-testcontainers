# Test Containers for Exasol on Docker 9.0.2, released 2026-12-10

Code name: Yasson security finding

## Summary

This update fixes a resource exhaustion vulnerability in Yasson.

## Security

* Fixed CVE-2026-137408 (Resource exhaustion) in dependency `org.eclipse.yasson:yasson:jar:3.0.5:runtime`.

## Dependency Updates

### Compile Dependency Updates

* Updated `com.exasol:bucketfs-java:5.0.1` to `6.0.0`
* Updated `com.github.mwiede:jsch:2.28.8` to `2.28.9`

### Test Dependency Updates

* Updated `com.exasol:hamcrest-resultset-matcher:1.7.4` to `1.7.6`
