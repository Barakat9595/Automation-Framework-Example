# UI and API Automation Framework

Test automation in Java with TestNG, covering:

- **UI tests** for [SauceDemo](https://www.saucedemo.com/), using Selenium and the Page Object Model
- **API tests** for the [Simple Books API](https://simple-books-api.click), using Rest Assured

## Tech Stack

| Tool | Version | Purpose |
|------|---------|---------|
| Java | 17 | Programming language |
| Selenium | 4.35.0 | Browser automation |
| Rest Assured | 5.5.0 | API testing |
| Commons IO | 2.21.0 | Saving API responses |
| TestNG | 7.10.2 | Test runner, assertions, data providers |
| Allure | 2.29.1 | Test reporting |
| Maven | - | Build and dependency management |

## Features

- **Page Object Model:** locators and actions are kept in page classes, separate from tests
- **Fluent methods:** page actions can be chained into readable test steps
- **Data-driven testing:** invalid login cases come from a TestNG `@DataProvider`
- **API order lifecycle:** register, then create, update and delete an order
- **Saved responses:** each API response is written to a JSON file
- **Parallel execution:** Chrome, Edge and API test blocks, two at a time
- **Browser selection:** Chrome, Edge or Firefox
- **Explicit waits:** shared wait methods in `Waits`
- **External configuration:** settings, API endpoints and request bodies are kept in separate files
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
│   │   └── ConfigManager.java     # Reads the properties files
│   └── resources
│       ├── config.properties
│       └── endpoints.properties
└── test
    ├── java
    │   ├── API/ReqResTest/BooksAPIE2E.java  # API tests
    │   ├── DataSources/DataProviders.java
    │   ├── GUITests/SearchTest
    │   │   ├── SettingUpTests.java    # Browser setup and teardown
    │   │   ├── LoginScenarios.java    # Invalid login tests
    │   │   └── E2EScenario.java       # Purchase flow test
    │   └── ProjectUtils               # JSON data helpers
    └── resources/RequestBodies        # API request bodies
testng.xml                             # Parallel suite
FINAL REPORT/                          # Saved Allure results
```

## UI Test Scenarios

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

## API Test Scenarios

`BooksAPIE2E` runs one order through its lifecycle. Each step depends on the one before, so a failure skips the rest.

| Step | Request | Expected status |
|------|---------|-----------------|
| Register a client | `POST /api-clients/` | 201, with an `accessToken` |
| Submit an order | `POST /orders` | 201 |
| Update the order | `PATCH /orders/{orderId}` | 204 |
| Delete the order | `DELETE /orders/{orderId}` | 204 |

Responses are saved in `target/responses/`, and later steps read the access token and order ID from those files.

> **Before each run:** change `clientEmail` in `RegisterClientBody.json`. The API rejects an email that is already registered.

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

API URLs are in `src/main/resources/endpoints.properties`, and request bodies are in `src/test/resources/RequestBodies/`.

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

Running a single UI test class uses the browser set in `config.properties`.

## Parallel Execution

`testng.xml` uses `parallel="tests"` with two threads:

| Test block | Browser | Test class |
|------------|---------|------------|
| Execute on Chrome | Chrome | `LoginScenarios` |
| Execute on Edge | Edge | `E2EScenario` |
| API | None | `BooksAPIE2E` |

To run a class in both browsers, add it to both test blocks.

Each UI test class opens one browser, returns to the home page after each test, and closes the browser when the class finishes.

## Reports

After a test run:

```bash
allure serve allure-results
```

To view the results saved in the repository:

```bash
allure serve "FINAL REPORT"
```
