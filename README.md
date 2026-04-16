# Assignment 1 - Servlets + Dynamic Content + Request Parameters

## Student Information
- Name: `Pradeep Kumar Senthil Kumar`
- GitHub ID: `pradeeppk7`
- Course: `Advance Software Developement / ITMD 515-2`
- Assignment: `Assignment 1`

## Project Overview
This project is a Jakarta EE 10 Maven WAR web application deployed on Payara 6.

It demonstrates:
- Servlet registration using `@WebServlet` (no servlet mapping in `web.xml`)
- Dynamic server-side content (current date/time)
- Request parameter handling using `name` from query string
- Safe HTML output using an `escapeHtml()` helper (XSS prevention)

## Maven / Jakarta EE Configuration
- GroupId: `io.github.pradeeppk7`
- ArtifactId: `assignment_1`
- Packaging: `war`
- Java: `21`
- Jakarta EE API dependency:
  - `jakarta.platform:jakarta.jakartaee-web-api:10.0.0` with `provided` scope
- Context root standardization:
  - `<finalName>${project.artifactId}</finalName>`

## Servlet Details
- Class: `src/main/java/io/github/pradeeppk7/assignment_1/Assignment1Servlet.java`
- URL pattern: `/Assignment1`
- Example test URL:
  - `http://localhost:8080/assignment_1/Assignment1?name=Pradeep%20Kumar%20Senthil`

Behavior:
- If `name` is provided: displays the name safely in HTML.
- If `name` is missing/blank: displays `(name not provided)`.
- Displays current server date/time and updates on refresh.

## Security Note (XSS)
Raw request parameters should not be printed directly into HTML.

This project uses:
- `escapeHtml(String s)` to escape `&`, `<`, `>`, `"`, and `'`

Example bad input (as text):
- `<script>alert('xss')</script>`

Without escaping:
- Browser could interpret script/HTML content.

With escaping:
- The value is rendered as plain text, not executed.

## HTTP Note (Depth & Professionalism)
- The browser sends a GET request to `/assignment_1/Assignment1`.
- The servlet container maps that URL to `Assignment1Servlet` using `@WebServlet`.
- `doGet()` reads request parameters, generates HTML, and writes it to the HTTP response.
- `response.setContentType("text/html;charset=UTF-8")` tells the browser how to render the response body.

## Evidence Screenshots
![img.png](img.png)

What is shown:
- Browser screenshot: URL bar, servlet output, name, and date/time.
- Payara Admin Console screenshot: application entry and context root.

## Build and Run
1. Build:
   - `mvn clean package`
2. Deploy generated WAR to Payara 6 (or use IntelliJ Payara Run configuration).
3. Open:
   - `http://localhost:8080/assignment_1/Assignment1?name=Your%20Name`

## Troubleshooting
- `404 Not Found`:
  - Verify context root is `assignment_1` and servlet path is `/Assignment1`.
- `500 Internal Server Error`:
  - Check Payara/IntelliJ server logs for stack trace.
- Port conflict:
  - Ensure Payara is not started twice.

