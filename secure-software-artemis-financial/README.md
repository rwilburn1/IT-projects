# Secure Software: Artemis Financial

A security review of a Java REST API, followed by secure coding work, for **Artemis Financial**, a fictional financial-planning company. The project covers a manual code review, dependency scanning, a mitigation plan, SHA-256 checksums and HTTPS.

## Reports
| Report | Contents | View |
|---|---|---|
| Vulnerability Assessment | Threats and regulations, manual code review, OWASP Dependency-Check results and a prioritized mitigation plan | [PDF](docs/1-Vulnerability-Assessment-Report.pdf) · [Word](docs/1-Vulnerability-Assessment-Report.docx) |
| Practices for Secure Software | Algorithm choice, certificate generation, HTTPS setup, secondary scan and functional testing | [PDF](docs/2-Practices-for-Secure-Software-Report.pdf) · [Word](docs/2-Practices-for-Secure-Software-Report.docx) |

## Key findings
- **10 vulnerabilities found by manual review**, two of them critical: hard-coded database root credentials, and an API with no authentication, authorization or HTTPS
- **150 unique CVEs in 13 vulnerable dependencies**, found with OWASP Dependency-Check
- Each finding is matched to a fix and a priority in the mitigation plan

## Code: checksum server
[`checksum-server`](checksum-server) is a Spring Boot service from an earlier exercise in the same course. Its `/hash` route returns a string and its SHA-256 checksum over HTTPS. The second report builds on the same approach.

- Uses Java's built-in `MessageDigest` instead of custom cryptography
- Accepts GET requests only, and fails without exposing internal details
- Allows only TLS 1.2 and 1.3
- Reads the keystore password from an environment variable, and keeps keys out of the repository

### Run it
Requires Java 11 and Maven. From `checksum-server`, choose a password and create a local self-signed certificate:
```bash
export KEYSTORE_PASSWORD='choose-a-password'
keytool -genkeypair -alias selfsigned -keyalg RSA -keysize 2048 -validity 360 \
  -storetype PKCS12 -keystore src/main/resources/keystore.p12 \
  -storepass "$KEYSTORE_PASSWORD" -dname "CN=localhost" \
  -ext SAN=dns:localhost,ip:127.0.0.1
mvn spring-boot:run
```
Then open `https://localhost:8443/hash`. The browser warns about the certificate because it is self-signed.

> **Known limitation:** the course code base uses Spring Boot 2.2.4, which is out of support and has known vulnerabilities. This is a learning project and should not be deployed. Upgrading Spring Boot is the next step recommended in the reports.

## Skills demonstrated
Secure code review, OWASP Dependency-Check, CVE analysis, risk prioritization, TLS and certificates, SHA-256 hashing, Java and Spring Boot.

---
Completed for CS 305: Software Security at Southern New Hampshire University.
