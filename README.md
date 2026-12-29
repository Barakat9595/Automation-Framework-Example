# Selenium UI Automation Framework

UI test automation for [SauceDemo](https://www.saucedemo.com/), built with Java, Selenium and TestNG using the Page Object Model.

## Tech Stack

| Tool | Version | Purpose |
|------|---------|---------|
| Java | 17 | Programming language |
| Selenium | 4.35.0 | Browser automation |
| TestNG | 7.10.2 | Test runner, assertions, data providers |
| Allure | 2.29.1 | Test reporting |
| Maven | - | Build and dependency management |

## Features

- **Page Object Model:** locators and actions are kept in page classes, separate from tests
- **Fluent methods:** page actions can be chained into readable test steps
- **Data-driven testing:** invalid login cases come from a TestNG `@DataProvider`
- **Parallel execution:** test groups run at the same time in Chrome and Edge
- **Browser selection:** Chrome, Edge or Firefox
- **Explicit waits:** shared wait methods in `Waits`
- **External configuration:** URLs and default browser in `config.properties`
- **Logging and reporting:** console logs and Allure steps for page actions

## Project Structure

```
src
├── main
│   ├── java/GUISearchTests/Pages
│   │   ├── HomePage.java          # Login page
│   │   ├── ProductsPage.java      # Sorting and adding to cart
│   │   ├── CartPage.java          # Cart and checkout
│   │   ├── SearchResultsPage.java # Search results (not used by current tests)
│   │   ├── Waits.java             # Explicit wait methods
│   │   └── ConfigManager.java     # Reads config.properties
│   └── resources
│       └── config.properties
└── test/java
    ├── DataSources/DataProviders.java
    └── GUITests/SearchTest
        ├── SettingUpTests.java    # Browser setup and teardown
        ├── LoginScenarios.java    # Invalid login tests
        └── E2EScenario.java       # Purchase flow test
testng.xml                         # Parallel suite
```

## Test Scenarios

### Invalid login (data-driven)

Each case checks the error message shown on the login page.

| Case | Expected result |
|------|-----------------|
| Locked-out user | User is locked out |
| Empty username | Username is required |
| Wrong password | Username and password do not match |
| Unknown user | Username and password do not match |

### End-to-end purchase

1. Log in as `standard_user`
2. Sort products by price, high to low
3. Add the two most expensive products to the cart
4. Open the cart and check out
5. Enter customer details
6. Verify the item total and the checkout page URL
7. Finish the order and verify the confirmation message

## Prerequisites

- JDK 17
- Maven (or IntelliJ IDEA with its bundled Maven)
- Google Chrome and Microsoft Edge (Firefox is optional)
- [Allure command line](https://allurereport.org/docs/install/), only to view reports

Selenium Manager downloads the browser drivers automatically.

## Configuration

`src/main/resources/config.properties`:

| Key | Description |
|-----|-------------|
| `URL` | Application under test |
| `browser` | Default browser: `chrome`, `edge` or `firefox` |
| `pageURL` | Expected URL of the checkout overview page |

A `browser` parameter in `testng.xml` overrides the value in this file.

## Running the Tests

Clone the project:

```bash
git clone https://github.com/Barakat9595/Automation-Framework-Example.git
cd Automation-Framework-Example
```

**From the command line:**

```bash
mvn clean test -Dsurefire.suiteXmlFiles=testng.xml
```

**From IntelliJ IDEA:** right-click `testng.xml` and choose **Run**.

Running a single test class uses the browser set in `config.properties`.

## Parallel Execution

`testng.xml` uses `parallel="tests"` with two threads:

| Test block | Browser | Test class |
|------------|---------|------------|
| Execute on Chrome | Chrome | `LoginScenarios` |
| Execute on Edge | Edge | `E2EScenario` |

To run a class in both browsers, add it to both test blocks.

Each test class opens one browser, returns to the home page after each test, and closes the browser when the class finishes.

## Reports

After a test run:

```bash
allure serve allure-results
```
