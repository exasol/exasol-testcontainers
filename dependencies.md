<!-- @formatter:off -->
# Dependencies

## Compile Dependencies

| Dependency                  | License                                      |
| --------------------------- | -------------------------------------------- |
| [Apache Commons Codec][0]   | [Apache-2.0][1]                              |
| [Testcontainers Core][2]    | [MIT][3]                                     |
| [Testcontainers :: JDBC][2] | [MIT][3]                                     |
| [JSch][4]                   | [Revised BSD][5]; [Revised BSD][6]; [ISC][7] |
| [database-cleaner][8]       | [MIT License][9]                             |
| [BucketFS Java][10]         | [MIT License][11]                            |

## Test Dependencies

| Dependency                                     | License                           |
| ---------------------------------------------- | --------------------------------- |
| [JUnit Jupiter (Aggregator)][12]               | [Eclipse Public License v2.0][13] |
| [Testcontainers :: JUnit Jupiter Extension][2] | [MIT][3]                          |
| [Hamcrest][14]                                 | [BSD-3-Clause][15]                |
| [mockito-junit-jupiter][16]                    | [MIT][17]                         |
| [junit-pioneer][18]                            | [Eclipse Public License v2.0][13] |
| [Apache Derby Network Server][19]              | [Apache 2][20]                    |
| [Apache Derby Client JDBC Driver][19]          | [Apache 2][20]                    |
| [Exasol UDF API for Java][21]                  | [MIT License][22]                 |
| [EqualsVerifier \| release normal jar][23]     | [Apache License, Version 2.0][1]  |
| [to-string-verifier][24]                       | [MIT License][25]                 |
| [Matcher for SQL Result Sets][26]              | [MIT License][27]                 |
| [SLF4J JDK14 Binding][28]                      | [MIT License][25]                 |

## Runtime Dependencies

| Dependency               | License                 |
| ------------------------ | ----------------------- |
| [Exasol JDBC Driver][29] | [EXAClient License][30] |

## Plugin Dependencies

| Dependency                                              | License                                        |
| ------------------------------------------------------- | ---------------------------------------------- |
| [SonarQube Scanner for Maven][31]                       | [GNU LGPL 3][32]                               |
| [Apache Maven Toolchains Plugin][33]                    | [Apache-2.0][1]                                |
| [Apache Maven Compiler Plugin][34]                      | [Apache-2.0][1]                                |
| [Apache Maven Enforcer Plugin][35]                      | [Apache-2.0][1]                                |
| [Maven Flatten Plugin][36]                              | [Apache Software License][1]                   |
| [org.sonatype.ossindex.maven:ossindex-maven-plugin][37] | [ASL2][20]                                     |
| [Maven Surefire Plugin][38]                             | [Apache-2.0][1]                                |
| [Project Keeper Maven plugin][39]                       | [The MIT License][40]                          |
| [OpenFastTrace Maven Plugin][41]                        | [GNU General Public License v3.0][42]          |
| [Versions Maven Plugin][43]                             | [Apache License, Version 2.0][1]               |
| [duplicate-finder-maven-plugin Maven Mojo][44]          | [Apache License 2.0][45]                       |
| [Apache Maven Artifact Plugin][46]                      | [Apache-2.0][1]                                |
| [Apache Maven Deploy Plugin][47]                        | [Apache-2.0][1]                                |
| [Apache Maven Source Plugin][48]                        | [Apache-2.0][1]                                |
| [Apache Maven Javadoc Plugin][49]                       | [Apache-2.0][1]                                |
| [spdx-maven-plugin Maven Plugin][50]                    | [The Apache Software License, Version 2.0][20] |
| [Build Helper Maven Plugin][51]                         | [The MIT License][52]                          |
| [Apache Maven GPG Plugin][53]                           | [Apache-2.0][1]                                |
| [Central Publishing Maven Plugin][54]                   | [The Apache License, Version 2.0][1]           |
| [Apache Maven Dependency Plugin][55]                    | [Apache-2.0][1]                                |
| [Maven Failsafe Plugin][56]                             | [Apache-2.0][1]                                |
| [JaCoCo :: Maven Plugin][57]                            | [EPL-2.0][58]                                  |
| [error-code-crawler-maven-plugin][59]                   | [MIT License][60]                              |
| [Git Commit Id Maven Plugin][61]                        | [GNU Lesser General Public License 3.0][62]    |
| [Apache Maven Clean Plugin][63]                         | [Apache-2.0][1]                                |
| [Apache Maven Resources Plugin][64]                     | [Apache-2.0][1]                                |
| [Apache Maven Install Plugin][65]                       | [Apache-2.0][1]                                |
| [Apache Maven Site Plugin][66]                          | [Apache-2.0][1]                                |

[0]: https://commons.apache.org/proper/commons-codec/
[1]: https://www.apache.org/licenses/LICENSE-2.0.txt
[2]: https://java.testcontainers.org
[3]: http://opensource.org/licenses/MIT
[4]: https://github.com/mwiede/jsch
[5]: https://github.com/mwiede/jsch/blob/master/LICENSE.txt
[6]: https://github.com/mwiede/jsch/blob/master/LICENSE.JZlib.txt
[7]: https://github.com/mwiede/jsch/blob/master/LICENSE.jBCrypt.txt
[8]: https://github.com/exasol/database-cleaner/
[9]: https://github.com/exasol/database-cleaner/blob/main/LICENSE
[10]: https://github.com/exasol/bucketfs-java/
[11]: https://github.com/exasol/bucketfs-java/blob/main/LICENSE
[12]: https://junit.org/
[13]: https://www.eclipse.org/legal/epl-v20.html
[14]: http://hamcrest.org/JavaHamcrest/
[15]: https://raw.githubusercontent.com/hamcrest/JavaHamcrest/master/LICENSE
[16]: https://github.com/mockito/mockito
[17]: https://opensource.org/licenses/MIT
[18]: https://junit-pioneer.org/
[19]: http://db.apache.org/derby/
[20]: http://www.apache.org/licenses/LICENSE-2.0.txt
[21]: https://github.com/exasol/udf-api-java/
[22]: https://github.com/exasol/udf-api-java/blob/main/LICENSE
[23]: https://www.jqno.nl/equalsverifier
[24]: https://github.com/jparams/to-string-verifier
[25]: http://www.opensource.org/licenses/mit-license.php
[26]: https://github.com/exasol/hamcrest-resultset-matcher/
[27]: https://github.com/exasol/hamcrest-resultset-matcher/blob/main/LICENSE
[28]: http://www.slf4j.org
[29]: https://www.exasol.com/
[30]: https://repo1.maven.org/maven2/com/exasol/exasol-jdbc/26.2.11/exasol-jdbc-26.2.11-license.txt
[31]: https://docs.sonarsource.com/sonarqube-server/latest/extension-guide/developing-a-plugin/plugin-basics/sonar-scanner-maven/sonar-maven-plugin/
[32]: http://www.gnu.org/licenses/lgpl.txt
[33]: https://maven.apache.org/plugins/maven-toolchains-plugin/
[34]: https://maven.apache.org/plugins/maven-compiler-plugin/
[35]: https://maven.apache.org/enforcer/maven-enforcer-plugin/
[36]: https://www.mojohaus.org/flatten-maven-plugin/
[37]: https://sonatype.github.io/ossindex-maven/maven-plugin/
[38]: https://maven.apache.org/surefire/maven-surefire-plugin/
[39]: https://github.com/exasol/project-keeper/
[40]: https://github.com/exasol/project-keeper/blob/main/LICENSE
[41]: https://github.com/itsallcode/openfasttrace-maven-plugin
[42]: https://www.gnu.org/licenses/gpl-3.0.html
[43]: https://www.mojohaus.org/versions/versions-maven-plugin/
[44]: https://basepom.github.io/duplicate-finder-maven-plugin
[45]: http://www.apache.org/licenses/LICENSE-2.0.html
[46]: https://maven.apache.org/plugins/maven-artifact-plugin/
[47]: https://maven.apache.org/plugins/maven-deploy-plugin/
[48]: https://maven.apache.org/plugins/maven-source-plugin/
[49]: https://maven.apache.org/plugins/maven-javadoc-plugin/
[50]: https://github.com/spdx/spdx-maven-plugin
[51]: https://www.mojohaus.org/build-helper-maven-plugin/
[52]: https://spdx.org/licenses/MIT.txt
[53]: https://maven.apache.org/plugins/maven-gpg-plugin/
[54]: https://central.sonatype.org
[55]: https://maven.apache.org/plugins/maven-dependency-plugin/
[56]: https://maven.apache.org/surefire/maven-failsafe-plugin/
[57]: https://www.jacoco.org/jacoco/trunk/doc/maven.html
[58]: https://www.eclipse.org/legal/epl-2.0/
[59]: https://github.com/exasol/error-code-crawler-maven-plugin/
[60]: https://github.com/exasol/error-code-crawler-maven-plugin/blob/main/LICENSE
[61]: https://github.com/git-commit-id/git-commit-id-maven-plugin
[62]: http://www.gnu.org/licenses/lgpl-3.0.txt
[63]: https://maven.apache.org/plugins/maven-clean-plugin/
[64]: https://maven.apache.org/plugins/maven-resources-plugin/
[65]: https://maven.apache.org/plugins/maven-install-plugin/
[66]: https://maven.apache.org/plugins/maven-site-plugin/
