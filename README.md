# DawgSpeakParser


## Supported build and dependency checks

The Maven POM is the build authority. Use Temurin Java 17.0.21.1+2 and Maven
3.10.3, then run `mvn --batch-mode verify`. A clean checkout resolves dependencies
from Maven Central instead of relying on copied JAR files or an IDE classpath.
The old binary copies remain available in Git history; source HTML and existing
input files are preserved. Unused legacy libraries are removed.

Hosted tests parse and write only synthetic temporary fixtures and load the
current JDBC driver without connecting. They never run the scraper main method,
read existing data files, connect to a database, scrape a website or write real
records. The workflow generates a complete CycloneDX inventory, including test
dependencies, then scans it with networking disabled and read-only source.
No code or dependency list is sent to an online scanner.

The current MySQL driver has newer server requirements than 5.1. See the
[official compatibility guide](https://dev.mysql.com/doc/connector-j/en/connector-j-versions.html).
Verify an intended server, credentials, transport security and schema separately
before any real use. No server upgrade, new credential, source-data processing,
installation or deployment occurs in this security change. Historical input
URLs and live database behavior are not product-verified by the synthetic tests.
