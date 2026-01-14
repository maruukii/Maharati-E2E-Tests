# Maharati E-Learning Platform – Selenium & Cucumber Test Automation

This repository contains an **automated testing project** for **Maharati**, an existing e-learning platform available on GitHub.  
The purpose of this project is to ensure the **quality, reliability, and stability** of the Maharati platform through **end-to-end automated tests** using **Selenium WebDriver** and **Cucumber (BDD)**.

> ⚠️ **Note:** This repository is **only for testing**. The Maharati application itself is maintained in a separate, official repository.

---

## 📌 Project Objectives

- Automate end-to-end testing of the Maharati e-learning platform
- Validate core user journeys (authentication, course access, learning flow, etc.)
- Use **Behavior-Driven Development (BDD)** to make test scenarios readable and maintainable
- Improve regression testing efficiency and reduce manual testing effort

---

## 🧰 Tech Stack

- **Java**
- **Selenium WebDriver**
- **Cucumber (BDD)**
- **JUnit**
- **Maven**
- **Gherkin (Feature files)**

---

## 📁 Project Structure

```text
Maharati-E2E-Tests
├── pom.xml                     # Maven configuration and dependencies
├── .vscode/
│   └── settings.json           # VS Code project settings
│
├── src/
│   ├── main/
│   │   └── java/com/example/Pages/
│   │       ├── LoginPage.java
│   │       ├── LogoutPage.java
│   │       ├── EventCreationPage.java
│   │       └── ProfileEditPage.java
│   │
│   └── test/
│       ├── java/com/example/
│       │   ├── CucumberRunner.java      # Cucumber test runner
│       │   │
│       │   ├── Base/
│       │   │   └── TestBase.java        # WebDriver setup & teardown
│       │   │
│       │   ├── ExtentReport/
│       │   │   └── ExtentManager.java   # Extent report configuration
│       │   │
│       │   └── StepDefinitions/
│       │       ├── LoginSteps.java
│       │       ├── LogoutStep.java
│       │       ├── EventCreationSteps.java
│       │       ├── ProfileEditSteps.java
│       │       └── Hooks.java            # Screenshot hooks
│       │
│       └── resources/
│           ├── cucumber.properties
│           ├── extent.properties
│           └── features/
│               ├── 01_login.feature
│               ├── 02_logout.feature
│               ├── 03_create_event.feature
│               └── 04_edit_profile.feature
│
└── target/
    ├── cucumber-reports/        # Generated Cucumber reports
    ├── extent-reports/          # HTML Extent test reports
    ├── screenshots/             # Screenshots captured on test execution
    └── surefire-reports/        # Maven Surefire test results
```

---

## 🧪 Testing Approach

This project follows the **BDD (Behavior-Driven Development)** approach:

- Test scenarios are written in **Gherkin**
- Each scenario represents a **real user behavior**
- Business-readable tests improve collaboration between technical and non-technical stakeholders

### Example Feature

```gherkin
@LoginTests
Feature: Authentication

  @ValidCredentials
  Scenario Outline: Successful login
    Given the user is on the login page
    When the user enters a username as "<username>"
    And the user enters a password as "<password>"
    And clicks on the login button
    Then the user should see a successful login message

    Examples:
      | username | password    |
      | 20526895 | mohamed1234 |
      | 12345678 | wrongpass   |
```

---

## 🚀 Getting Started

### Prerequisites

- Java 17
- Maven
- Chrome browser
- WebDriver (managed automatically or manually)

---

### Installation

1. Clone the repository:

   ```bash
   git clone https://github.com/maruukii/Maharati-E2E-Tests.git
   ```

2. Navigate to the project directory:

   ```bash
   cd Maharati-E2E-Tests
   ```

3. Install dependencies:
   ```bash
   mvn clean install
   ```

---

## ▶️ Running Tests

Run all tests:

```bash
mvn test
```

Run a specific test:

```bash
mvn test "-Dcucumber.filter.tags=@LoginTests"

```

---

## 📊 Test Reports

- Cucumber HTML reports are generated after execution
- Reports help track:
  - Passed / failed scenarios
  - Execution time
  - Error details

---

## 🔗 Related Repositories

- **Maharati Platform (Main Project):**  
  👉 https://github.com/maruukii/Maharati

---

## 🤝 Contribution

Contributions are welcome:

- Improve test coverage
- Add new scenarios
- Refactor step definitions

Please ensure all tests pass before submitting a pull request.

---

## 📄 License

This project is intended for **testing and educational purposes** related to the Maharati e-learning platform.

---

## ✨ Author

Automated testing project for **Maharati**  
Built using **Selenium & Cucumber**
