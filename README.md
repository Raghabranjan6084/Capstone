# Capstone Project – Selenium + TestNG + Cucumber (BDD)

This repository contains the **Capstone Project** built using:
- **Java 17**
- **Selenium 4**
- **TestNG 7**
- **Cucumber 7 (BDD)**
- **Maven** for build management
- **WebDriverManager** for driver binaries

The project automates the **SauceDemo** application workflows (login, inventory, cart, checkout, menu, and UI validations).

---

## 🗂 Project Structure
```
Capstone/
├── pom.xml                  # Maven dependencies & build plugins
├── testng.xml               # Entry suite for Cucumber + TestNG
├── src/
│   ├── main/java/utils/     # DriverFactory and utilities
│   └── test/
│       ├── java/pages/      # Page Object classes
│       ├── java/stepdefs/   # Step Definitions (BDD glue code)
│       ├── java/runners/    # TestNG Cucumber runner
│       └── resources/
│           ├── features/    # Feature files (BDD scenarios)
│           └── config.properties
```

---

## ⚙️ Setup Instructions

1. Clone this repository:
   ```bash
   git clone https://github.com/Raghabranjan6084/Capstone.git
   cd Capstone
   ```

2. Ensure you have installed:
   - Java 17+
   - Maven 3.9+
   - Git

3. Install dependencies:
   ```bash
   mvn clean compile
   ```

---

## ▶️ Running Tests

### Run all tests (default `@smoke` tag):
```bash
mvn clean test
```

### Run specific tags:
- **Smoke**:
  ```bash
  mvn clean test -Dcucumber.filter.tags="@smoke"
  ```
- **Sanity**:
  ```bash
  mvn clean test -Dcucumber.filter.tags="@sanity"
  ```
- **Regression**:
  ```bash
  mvn clean test -Dcucumber.filter.tags="@regression"
  ```

---

## 📊 Reports

- **Cucumber HTML**: `target/cucumber-report/index.html`
- **JUnit XML**: `target/cucumber-report/cucumber.xml`
- **TestNG Results**: `target/test-output/testng-results.xml`

For Jenkins:
- Use **Publish JUnit test report** on `**/target/cucumber-report/cucumber.xml`
- Or use **Publish TestNG results** on `**/target/test-output/testng-results.xml`

---

## 🧩 Features Implemented

- **Login** (valid/invalid, locked user, glitch user)
- **Inventory** (view, sort, add/remove multiple items)
- **Cart** (badge verification, navigation, continue shopping)
- **Checkout** (valid/invalid details, cancel, finish, success message)
- **Menu** (logout, about, reset app state)
- **UI** (logo, elements, footer links, back button after logout)

Scenarios are tagged as `@smoke`, `@sanity`, or `@regression` for flexible execution.

---

## 👤 Author
**Raghab Ranjan**
