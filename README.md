# Resume Analyzer

A Spring Boot web application that reads PDF resumes, extracts their text, and checks them against a fixed list of skills. It shows matched skills, missing skills and a match percentage, and saves each result in a MySQL database.

This is a student project. The matching is simple keyword matching, and the "SELECTED / REJECTED" label is a basic percentage threshold, not a validated hiring decision.

## Features

- Upload PDF resumes (the API accepts one or several files in one request)
- Extract text from each PDF with Apache PDFBox
- Find the candidate's email address in the resume text
- Match the text against a fixed list of 12 skills using whole-word, case-insensitive matching ("Java" does not match inside "JavaScript")
- Calculate a match percentage and list the missing skills
- Label a resume SELECTED when the match is 80% or higher, otherwise REJECTED
- Save every result in MySQL and list all saved results
- Send a selection email to a SELECTED candidate (SMTP settings come from environment variables)
- Simple register, login and dashboard pages (HTML, CSS, JavaScript)

## Skills it checks

The list is in `src/main/resources/data/job_keywords.txt`:
C, Java, SQL, JavaScript, Git, GitHub, Spring Boot, HTML, CSS, Communication, Problem-Solving, Teamwork.

## Technologies

- Java 17, Spring Boot, Spring Data JPA, Spring Security, Spring Mail
- Apache PDFBox (PDF text extraction)
- MySQL 8
- Maven (with the Maven wrapper)
- HTML, CSS, JavaScript

## How it works

1. A PDF is uploaded through the dashboard or the `/api/resume/analyze` endpoint
2. The text is extracted with PDFBox
3. The candidate's email is extracted from the text
4. Each skill in the list is checked as a whole word
5. The match percentage and missing skills are calculated and the result is saved
6. Results can be listed, and a selection email can be sent for SELECTED resumes

## Project structure

- `controller` handles requests (`ResumeController`, `AuthController`, `PageController`)
- `service` holds the logic (`ResumeParser`, `SkillMatcher`, `ResumeService`, `EmailExtractor`, `EmailService`)
- `Entity`, `model`, `repository` hold the data classes and database access
- `config/SecurityConfig` holds the security settings
- `src/main/resources/static` holds the web pages

## Running it locally

Requirements: Java 17, MySQL 8.

1. Create a MySQL database named `resumedb`. The app expects MySQL on port 3310 (see `application.properties`).
2. Set these environment variables. Never put real values in the code or commit them:
   - `DB_USERNAME`, `DB_PASSWORD`
   - `MAIL_USERNAME`, `MAIL_PASSWORD`, `MAIL_FROM` (needed only to send email)
3. From the project folder, run:

```
.\mvnw.cmd spring-boot:run
```

4. Open http://localhost:8080

## Tests

`SkillMatcherTest` checks that "Java" does not match inside "JavaScript" and that the single letter "C" does not match inside other words. Run all tests with `.\mvnw.cmd test`.

## Known limitations

- The skills list is fixed. There is no job-description upload.
- Only PDF files with extractable text work. Scanned PDFs are not read.
- Keywords are exact words, so variants such as "JS" for JavaScript are missed.
- The percentage is keyword overlap. It does not measure skill level or job fit.
- Register and login pages exist, but the security configuration currently allows all requests, so the API endpoints are not protected yet. This needs fixing before any real use.
- The keyword file is read from a relative path, so the app must be started from the project folder.
- Uploaded files are not yet checked for type, so a non-PDF upload causes an error.

## Related project

I also turned the keyword-matching idea into a small, separate Python skill for AI agents, published free on Agensi.io: https://www.agensi.io/skills/resume-skill-matcher

It is a keyword matcher only (not an ATS score) and does not use this Java code.

## Author

Akhila Badiginchala (B.Tech CSE, 2026). GitHub: [Akhilab27](https://github.com/Akhilab27)
