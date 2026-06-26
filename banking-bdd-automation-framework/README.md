# Banking Hybrid BDD Automation Framework

Hybrid **Data-Driven + BDD** test automation framework for a banking web application covering registration, login, fund transfer flows, **REST Assured API** validation, and **JDBC** database assertions.

## Tech Stack

Java | Selenium WebDriver | Cucumber BDD | REST Assured | JDBC (H2) | Apache POI | TestNG | Maven | Jenkins | Allure

## Features

- **Cucumber BDD** with Gherkin scenarios
- **Hybrid framework** with Excel-driven test data (Apache POI)
- **Page Object Model** for UI modules
- **REST Assured** API tests with **500ms SLA** enforcement
- **JDBC assertions** on fund transfer records (H2 demo database)
- Screenshot capture on failure
- Jenkins CI/CD ready

## Run Tests

```bash
mvn clean test
mvn clean test -Dheadless=true
```

## Project Structure

```
src/test/java/com/sahil/banking/
├── api/       # REST Assured transaction API tests
├── db/        # JDBC helpers and DB assertions
├── hooks/     # Cucumber hooks
├── pages/     # POM classes
├── runners/   # TestNG runner
├── steps/     # Step definitions
└── utils/     # Driver, config, Excel reader
```

## Configuration

`src/test/resources/config.properties`

```properties
base.ui.url=https://parabank.parasoft.com/parabank/index.htm
base.api.url=https://reqres.in/api
api.sla.ms=500
```

> Demo URLs are used for portfolio purposes. Replace with your banking app endpoints in production.

## Author

**Sahil Hajare** — [GitHub](https://github.com/sahilh9)
