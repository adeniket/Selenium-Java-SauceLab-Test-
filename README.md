# SauceDemo Selenium Java & TestNG Framework

Automated UI test suite for [SauceDemo](https://www.saucedemo.com/) built with **Java**, **Maven**, **Selenium WebDriver 4**, **TestNG**, **Jackson** data-driven JSON fixtures, and **Surefire HTML reporting**, alongside API & functional test documentation.

---

## Test Architecture

```text
Selenium-Java-SauceLab-Test-/
├── .github/workflows/maven-tests.yml                  # Automated Maven + TestNG CI pipeline
├── Test Cases and Report/                             # API & Functional test cases and reports (PDF)
│   ├── API Test Cases and Report.pdf
│   ├── Functional Testing Report.docx.pdf
│   └── Test Scenario and Test Cases.docx.pdf
└── saucedemo-automation/
    ├── pom.xml                                        # Selenium 4.21, TestNG 7.10, Jackson 2.15
    ├── src/main/java/com/mynewterm/
    │   ├── pages/                                     # Page Object Model (LoginPage, ProductPage, CartPage, HamburgerPage)
    │   └── utils/LoginDataDto.java                    # JSON DTO for data-driven login fixtures
    └── src/test/
        ├── java/com/mynewterm/tests/
        │   ├── BaseTest.java                          # WebDriver setup (CI headless support) & teardown
        │   ├── LoginTest.java                         # Data-driven positive & negative login tests
        │   ├── ProductTest.java                       # Sorting & order-reset verification
        │   ├── AddCartTest.java                       # Cart badge, add-to-cart & post-logout state
        │   ├── RemoveCartTest.java                    # Removing items from cart
        │   └── HamburgerTest.java                     # Menu navigation, outside-click & Reset App State
        └── resources/testdata/loginData.json          # Valid/invalid user test dataset
```

---

## Positive & Negative Test Scenarios

| Test Class | Positive Scenarios | Negative / Edge Scenarios |
| :--- | :--- | :--- |
| `LoginTest` | Data-driven valid login via `loginData.json` (`LoginDataDto`) | Locked-out / invalid credential login scenarios from `loginData.json` |
| `ProductTest` | Alphabetical product sorting verification | Verifies product sort resets to default order after page refresh |
| `AddCartTest` | Add-to-cart button toggles to Remove and cart badge updates; cart state retention after re-login | `testCartPageAccessAfterLogout` — verifies cart access restriction after logout |
| `RemoveCartTest` | Removing product from cart updates cart state | — |
| `HamburgerTest` | Menu navigation, closing menu on outside click, Reset App State | — |

---

## Running Tests Locally

1. **Prerequisites:** Java JDK 8+ (or 17), Maven 3.8+, and Google Chrome.
2. **Execute the suite:**
   ```bash
   mvn -f saucedemo-automation/pom.xml test
   ```
3. **Headless mode (CI-compatible):**
   ```bash
   CI=true mvn -f saucedemo-automation/pom.xml test
   ```

---

## Automated Execution & Test Reports

- **CI Pipeline:** `.github/workflows/maven-tests.yml` runs `mvn test` on `ubuntu-latest` on every `push` and `pull_request` to `main`.
- **Surefire HTML Reports:** Generated at `saucedemo-automation/target/surefire-reports/emailable-report.html` and uploaded as the **`selenium-surefire-reports`** CI artifact.
- **API & Functional Reports:** See `Test Cases and Report/` for the accompanying API and functional test documentation.
