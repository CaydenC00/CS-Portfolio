# CS-Portfolio
CS Journal
# CS Program Portfolio - Sprint Review and Retrospective

## 1. Interpreting User Needs and Implementing Them
I interpret user needs by breaking down high-level requirements into clear, user-focused outcomes rather than relying on massive upfront documentation. In the SNHU Travel pilot, creating "user stories" (like filtering flight results by price) kept the focus entirely on the traveler's perspective. User stories help establish clear acceptance criteria early, allowing developers and testers to collaborate on the exact same day to ensure the implemented features match user expectations.

## 2. Program Development Approach
I approach program development using an iterative framework where the Software Development Life Cycle (SDLC) is compressed into short, manageable cycles. Instead of executing requirements, design, coding, and testing in long, separate phases over months, I implement a continuous lifecycle. This ensures that software increments are constantly delivered and tested, letting us catch technical bugs early and adapt to sudden changes—such as when we successfully absorbed GDPR data privacy compliance mid-development without stopping project momentum.

## 3. Future Agile Processes
In my future development work, I hope to fully incorporate digital visualization tools like **Jira Kanban boards** and key Scrum events including **15-minute Daily Scrums** and **Sprint Planning**. Using a Kanban board helps visually track progress from "To Do" to "Done," making bottlenecks easy to spot. Additionally, leveraging historical sprint velocity metrics ensures team commitments remain realistic and achievable.

## 4. Being a Good Software Team Member
Being a good team member in software development means removing departmental communication silos, focusing on collaboration rather than micromanagement, and maintaining supportive communication. Examples include proactively syncing with peers to clear technical blockers right after daily standups and building team confidence by encouraging peers to demo their working software directly to stakeholders to keep morale high.


## CS Program Portfolio - Data Structures and Algorithms

### 5. Data Structures and Algorithm Selection
The primary problem in these projects was figuring out how to efficiently store, look up, and sort a large list of Computer Science courses. I approached this by analyzing three different structures: Vectors, Hash Tables, and Binary Search Trees. Understanding data structures is critical because choosing the wrong one can cause a program to slow down significantly as more data is added. By evaluating these options, I learned how to choose the right tool to keep a program fast and responsive.

### 6. Troubleshooting and Code Optimization
While working through the activities and projects, I ran into typical roadblocks like syntax errors, parsing data from files correctly, and managing pointers for the tree structures. I overcame these challenges by slowing down, isolating difficult pieces of code into smaller functions, and using simple print statements to see exactly where the data was breaking. This taught me that troubleshooting is just a matter of breaking a big problem down into smaller, bite-sized pieces.

### 7. Software Maintenance and Adaptability
This work has completely changed how I think about designing software. Instead of just writing code until it barely works, I now focus on making my programs readable, clean, and organized from the start. Using clear variable names and keeping my functions modular ensures that if I—or another developer—have to open this file months from now to make changes or upgrades, the code will be easy to read and simple to maintain without breaking.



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



# CS 320 Portfolio Reflection: Software Testing and Quality Assurance

## 1. How can I ensure that my code, program, or software is functional and secure?
I validate every input before storing or updating it—checking for `null` values, length limits, regex rules like `!phone.matches("\\d{10}")`, and past dates—and use defensive copying (`new Date(appointmentDate.getTime())`) so outside code cannot alter stored dates later. In JUnit 5, I pair `assertEquals` with `assertThrows` across boundary cases (such as 10 vs. 11 characters and 50 vs. 51 characters) and try to break my own methods rather than only testing happy paths. Running EclEmma to hit over 90%–100% line and branch coverage confirms every `if` statement and exception branch actually runs.

## 2. How do I interpret user needs and incorporate them into a program?
I turn each customer requirement from Grand Strand Systems into exact rules inside the model classes—for example, locking `contactId` as `private final String contactId`, capping IDs and names at 10 characters, requiring 10-digit phone numbers, and capping addresses at 30 characters. From there, I map unit tests directly to both valid limits and invalid inputs so every requirement is backed by an automated check.

## 3. How do I approach designing software?
I split each feature (`Contact`, `Task`, and `Appointment`) into two layers: a model class that enforces field validation and a service class that manages in-memory `HashMap` storage for adding, deleting, updating, and blocking duplicate IDs. Pairing each class with its own test file (`ContactTest`, `ContactServiceTest`, etc.) and using `@BeforeEach` setup and small helper methods keeps the code modular, clean, and easy to maintain without building up technical debt.
