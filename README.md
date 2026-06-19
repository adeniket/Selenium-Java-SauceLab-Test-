# SauceDemo Automation

This repository contains Selenium + TestNG automation for the Sauce Demo application.

## Prerequisites

- Java 8 or newer installed
- Maven installed
- Chrome browser installed
- ChromeDriver available via Selenium Manager or on your PATH

## Project structure

- `pom.xml` - Maven configuration and dependencies
- `src/main/java` - Page object classes
- `src/test/java` - Test classes
- `src/test/resources` - Test data and resources

## Run tests

Open a terminal in `mynewterm\saucedemo-automation` and run:

```powershell
mvn test
```

### Run a single test class

```powershell
mvn -Dtest=HamburgerTest test
```

### Run a single test method

```powershell
mvn -Dtest=HamburgerTest#testResetAppState test
```

## Notes

- The tests use TestNG and ChromeDriver.
- If the browser version changes, ChromeDriver may need to be updated or Selenium Manager may need to download the matching driver.
- If any test fails, inspect the failure message in the terminal or the Maven surefire report under `target/surefire-reports`.

