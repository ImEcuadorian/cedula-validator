# Ecuadorian ID Validator

![Java](https://img.shields.io/badge/Java-21-orange)
![Gradle](https://img.shields.io/badge/Gradle-9.9.4-02303A)
![JUnit](https://img.shields.io/badge/JUnit-6-25A162)
![Coverage](https://img.shields.io/badge/Coverage-100%25-brightgreen)
![Tests](https://img.shields.io/badge/Tests-28%20passed-brightgreen)
![TDD](https://img.shields.io/badge/Methodology-TDD-blue)

## Overview

A lightweight Ecuadorian national identification number validator implemented in pure Java using Test-Driven Development (TDD).

The project demonstrates incremental software development, automated unit testing, continuous integration, code coverage analysis, and quality gate enforcement without relying on application frameworks.

## Validation Rules

An identification number is considered valid when:

- It contains exactly 10 digits.
- It contains only numeric characters.
- Its province code is between 01 and 24, or equals 30.
- Its third digit is less than 6.
- Its verification digit satisfies the modulo 10 algorithm.

Null and malformed inputs are rejected safely.

## Technology Stack

| Technology | Purpose |
|---|---|
| Java | Core implementation |
| Gradle | Build automation |
| Kotlin DSL | Build configuration |
| JUnit 6 | Unit and parameterized testing |
| JaCoCo | Code coverage analysis |
| GitHub Actions | Continuous integration |
| Git | Version control |

## Project Structure

```text
cedula-validator/
├── .github/
│   └── workflows/
│       └── ci.yml
├── gradle/
│   └── wrapper/
├── src/
│   ├── main/java/
│   │   └── io/github/imecuadorian/validator/
│   │       └── CedulaValidator.java
│   └── test/java/
│       └── io/github/imecuadorian/validator/
│           └── CedulaValidatorTest.java
├── .gitignore
├── build.gradle.kts
├── settings.gradle.kts
├── gradlew
├── gradlew.bat
└── README.md
```

## Usage

```java
CedulaValidator validator = new CedulaValidator();

boolean valid = validator.isValid("1710034065");
boolean invalid = validator.isValid("1710034064");

System.out.println(valid);   // true
System.out.println(invalid); // false
```

## Modulo 10 Algorithm

The verification digit is calculated using the following procedure:

1. Extract the first nine digits.
2. Multiply each digit by alternating coefficients of 2 and 1.
3. Subtract 9 from any product greater than 9.
4. Sum all adjusted products.
5. Calculate the expected verification digit using `(10 - (sum % 10)) % 10`.
6. Compare the calculated digit with the tenth digit.

## Test-Driven Development

The implementation follows the Red-Green-Refactor methodology:

- **Red:** Write a failing test that defines the expected behavior.
- **Green:** Implement the minimum code required to pass the test.
- **Refactor:** Improve code structure while preserving behavior.

Each completed implementation cycle is recorded as a single Git commit.

### Development Cycles

| Cycle | Implementation |
|---|---|
| 01 | Identification length validation |
| 02 | Numeric character validation |
| 03 | Null input handling |
| 04 | Province code validation |
| 05 | Special province code 30 |
| 06 | Third digit validation |
| 07 | Modulo 10 checksum validation |
| 08 | Parameterized tests and edge cases |

The final cycle extends test coverage without introducing unnecessary production code changes.

## Running Tests

### Windows

```powershell
.\gradlew.bat clean test
```

### Linux and macOS

```bash
./gradlew clean test
```

## Building the Project

```bash
./gradlew clean build
```

The build compiles the source code, executes the unit tests, generates coverage reports, and verifies the configured quality gate.

## Code Coverage

The following results were obtained from the local JaCoCo report:

| Metric | Covered | Coverage |
|---|---:|---:|
| Instructions | 134/134 | 100% |
| Branches | 30/30 | 100% |
| Lines | 30/30 | 100% |
| Methods | 8/8 | 100% |
| Classes | 1/1 | 100% |

Total test executions: **28**

Failed tests: **0**

### Generate Coverage Report

```bash
./gradlew jacocoTestReport
```

The HTML report is available at:

`build/reports/jacoco/test/html/index.html`

## Quality Gate

The project enforces the following minimum coverage requirements:

- Line coverage: 100%
- Branch coverage: 100%

The Gradle build fails if these requirements are not satisfied.

## Continuous Integration

The GitHub Actions workflow is configured to automate:

- Java environment setup.
- Gradle dependency caching.
- Source code compilation.
- Unit test execution.
- JaCoCo coverage verification.
- Test and coverage report publication.

The workflow runs on pushes and pull requests targeting the main branch, with pushes also supported on other branches.

## Scope and Limitations

This project validates the structural and mathematical correctness of Ecuadorian identification numbers according to the exercise requirements.

It does not verify the existence, ownership, or official registration of an identification number.

## Development Principles

- Test-Driven Development
- Incremental implementation
- Separation of concerns
- Defensive programming
- Automated quality verification
- Conventional Commits
- Continuous Integration