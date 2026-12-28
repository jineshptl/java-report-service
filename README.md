# Java Report Service

A small Java report for testing my security-platform. Uses fake data.
Needs Java 25 and Maven.

```bash
mvn -q compile dependency:copy-dependencies -DoutputDirectory=target/lib
java -cp 'target/classes:target/lib/*' Report
```
