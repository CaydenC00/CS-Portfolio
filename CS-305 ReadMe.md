# CS 305 Portfolio Reflection: Artemis Financial

## 1. Client Summary and Software Requirements
Artemis Financial is a financial services company handling sensitive retirement, investment, and insurance information. They needed me to fix two main weak spots in their web application: unencrypted web traffic and missing file verification so clients could confirm downloaded data had not been changed.

## 2. Finding Vulnerabilities and Why Secure Coding Matters
I did a good job following the assessment flow step by step—spotting weak points, planning fixes, updating the code, and testing the results. Coding securely matters because financial apps hold private client data that attackers want to steal or alter. Strong security stops fraud, helps the company follow privacy laws, avoids costly data breaches, and keeps customers trusting the business.

## 3. Challenging and Helpful Parts of the Vulnerability Assessment
The trickiest part at first was learning how certificates, HTTPS settings, and hash algorithms fit together, since I was new to them. The most helpful part was seeing the certificate details, the `https://localhost:8443/hash` browser page, and the OWASP Dependency-Check report directly on screen, which made each fix easy to confirm.

## 4. Adding Layers of Security and Future Assessments
I added layers of security by generating a self-signed certificate with Java Keytool (`artemis.cer`), updating `application.properties` to switch from HTTP to HTTPS (TLS 1.2 and 1.3) on port `8443`, and adding a `/hash` route in `SslServerApplication.java` that creates a SHA-256 checksum. In the future, I would run OWASP Dependency-Check scans and follow NIST standards to pick modern fixes over weak options like MD5, SHA-1, SSL, or DES.

## 5. Checking Functionality and Security After Refactoring
After editing the code, I ran `SslServerApplication` in Eclipse and opened `https://localhost:8443/hash` in my browser to confirm the server started cleanly on port `8443` and printed my name string, `SHA-256`, and the checksum value. To check for new issues after refactoring, I ran an OWASP Dependency-Check scan (`dependency-check:12.1.0:check`) and reviewed the HTML report.

## 6. Helpful Resources, Tools, and Practices
Using Eclipse, Java Keytool, `MessageDigest` with SHA-256, and OWASP Dependency-Check gave me practical tools I can reuse on future projects. Relying on Java's built-in security libraries instead of writing custom encryption, adding error handling, and avoiding outdated algorithms are habits I plan to keep.

## 7. What to Show Future Employers
I would show future employers my **Practices for Secure Software Report** for Artemis Financial along with the updated `SslServerApplication.java` code. Together, they show that I can configure HTTPS, generate SHA-256 checksums, run vulnerability scans, and explain security choices clearly.
