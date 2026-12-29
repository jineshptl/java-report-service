# Java Report Service

[![Security](https://github.com/jineshptl/java-report-service/actions/workflows/security.yml/badge.svg?branch=main)](https://github.com/jineshptl/java-report-service/actions/workflows/security.yml)

Checked by [security-platform](https://github.com/jineshptl/security-platform).

A small Java report for testing my security-platform. Uses fake data.
Needs Java 25 and Maven.

```bash
mvn -q compile dependency:copy-dependencies -DoutputDirectory=target/lib
java -cp 'target/classes:target/lib/*' Report
```
