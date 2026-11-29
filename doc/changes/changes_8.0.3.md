# Test Containers for Exasol on Docker 8.0.3, released 2026-??-??

Code name: Fixed vulnerability CVE-2026-132043 in org.eclipse:yasson:jar:3.0.4:runtime

## Summary

This release fixes the following vulnerability:

### CVE-2026-132043 (CWE-362) in dependency `org.eclipse:yasson:jar:3.0.4:runtime`
In Eclipse Yasson versions 3.0 to 3.0.5, a race condition (CWE-362) exists in the handling of @JsonbNumberFormat. Yasson creates one java.text.NumberFormat instance per annotated property and shares it across all threads that use the same Jsonb instance. NumberFormat is not thread-safe, and the deserializer called parse() on it without synchronization. When multiple threads deserialize concurrently, a thread can receive a numeric value that belongs to another thread's input, receive an incorrect value, or fail with an exception. A remote attacker who can send concurrent requests to an application that deserializes untrusted JSON this way may cause incorrect data to be processed or cause another user's value to be returned. Exploitation requires that the application use @JsonbNumberFormat with a shared Jsonb instance and that the attacker win a timing race. This issue is fixed in version 3.0.6 by synchronizing access to the shared NumberFormat instances.
#### References
* https://guide.sonatype.com/vulnerability/CVE-2026-132043?component-type=maven&component-name=org.eclipse%2Fyasson&utm_source=ossindex-client&utm_medium=integration&utm_content=1.8.1
* http://web.nvd.nist.gov/view/vuln/detail?vulnId=CVE-2026-132043
* https://gitlab.eclipse.org/security/vulnerability-reports/-/work_items/1356

## Security

* #303: Fixed vulnerability CVE-2026-132043 in dependency `org.eclipse:yasson:jar:3.0.4:runtime`

## Dependency Updates

### Compile Dependency Updates

* Updated `com.exasol:bucketfs-java:5.0.0` to `5.0.1`
* Updated `com.exasol:database-cleaner:2.0.0` to `2.0.1`
* Updated `com.github.mwiede:jsch:2.28.7` to `2.28.8`

### Runtime Dependency Updates

* Updated `com.exasol:exasol-jdbc:26.2.9` to `26.2.11`

### Test Dependency Updates

* Updated `com.exasol:hamcrest-resultset-matcher:1.7.3` to `1.7.4`
* Updated `com.exasol:udf-api-java:1.0.11` to `1.0.12`
* Updated `nl.jqno.equalsverifier:equalsverifier:3.19.4` to `4.5.2`
* Updated `org.junit.jupiter:junit-jupiter-params:5.14.4` to `6.1.3`
* Updated `org.mockito:mockito-junit-jupiter:5.23.0` to `5.25.0`

### Plugin Dependency Updates

* Updated `com.exasol:project-keeper-maven-plugin:5.7.5` to `5.8.2`
