# Developer Guide

## Java build and tests

Install JDK 17 and JDK 21 and configure both as Maven toolchains in `~/.m2/toolchains.xml`. Maven uses JDK 21 to compile the project with `--release 17`; the main test suite runs on JDK 17 to verify the supported runtime.

Run the normal verification with `./mvnw verify -Pslow`. Derby 10.17 requires Java 21, so its driver integration test is skipped on Java 17. Run it separately with:

```sh
./mvnw verify -Pslow,derby-tests -Dit.test=ExasolDriverManagerIT#testInstallDerbyDriver
```

The Derby test starts a local Derby 10.17 server and installs the Java 17-compatible Derby 10.16 client and shared library in Exasol. The older client libraries do not contain the vulnerable Derby engine. The test requires Docker networking that lets the container connect to a server on the host.
