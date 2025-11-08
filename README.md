# Infrrd — Trainee QA Assignment (MakeMyTrip)
**Candidate:** P. Bhargav Chowdary

## Summary
This project is a Java + Maven + TestNG + Selenium automation framework following Page Object Model (POM). It automates flight search on **MakeMyTrip** and prints the cheapest and second cheapest flights. It also opens a new tab and navigates to Google as an additional scenario, and captures a screenshot of the results page.

## How to run
1. Install Java 11+ and Maven.
2. Clone the repo or unzip the provided project.
3. From the project root, run:
   ```bash
   mvn clean test
   ```
## Notes
- Default search uses: `Bengaluru` -> `Mumbai`, departure = 10th of next month. Change values in `FlightSearchTest`.
- Browser: Chrome (WebDriverManager will download the matching driver).
- If MakeMyTrip changes DOM, tweak selectors in page classes.
