# Practice Automation Framework
Java + Selenium + TestNG + Maven framework replicating a data-driven insurance testing project.
## Features
- Centralised locator class, functionality classes
- Test data fetched from SQL Server by test case number (JDBC)
- Test Manager Excel controls Execution/Reports flags (Apache POI)
- TestNG groups, priority, listener with HTML report per run + screenshots
- Screenshot on pass/fail controlled by config Y/N
- SonarQube for IDE code quality checks
## Run
mvn test
## Setup
Copy config-sample.properties to config.properties and fill DB details.