# Population Reporting System

[![Master Build](https://img.shields.io/github/actions/workflow/status/Eithadarphyu2/Population-Report-System/main.yml?branch=master&label=master%20build)](https://github.com/Eithadarphyu2/Population-Report-System/actions/workflows/main.yml?query=branch%3Amaster)

[![Develop Build](https://img.shields.io/github/actions/workflow/status/Eithadarphyu2/Population-Report-System/main.yml?branch=develop&label=develop%20build)](https://github.com/Eithadarphyu2/Population-Report-System/actions/workflows/main.yml?query=branch%3Adevelop)

[![Coverage](https://codecov.io/gh/Eithadarphyu2/Population-Report-System/branch/master/graph/badge.svg)](https://codecov.io/gh/Eithadarphyu2/Population-Report-System)

[![Release](https://img.shields.io/github/v/release/Eithadarphyu2/Population-Report-System?include_prereleases)](https://github.com/Eithadarphyu2/Population-Report-System/releases)

[![License](https://img.shields.io/github/license/Eithadarphyu2/Population-Report-System)](LICENSE)

## Project Overview

This project is a population reporting system developed by Team 14.

The system uses the MySQL `world` database to provide population reports for countries, cities, capital cities, populations, and languages.

## Team Members

| Name | Role |
|---|---|
| Min Thu Myat | Product Owner |
| Ei Thadar Phyu | Scrum Master |
| Pai Thant Htoo | Team Member |
| Aung Kaung Myat | Team Member |
| Phyu Sin Theint | Team Member |
| Eaint Thazin Aung | Team Member |

## Technologies

- Java 21
- Maven
- MySQL 8
- JUnit 5 (unit and integration tests)
- JaCoCo and Codecov (code coverage)
- PMD (static code analysis)
- Git & GitHub (GitFlow)
- GitHub Actions
- Docker & Docker Compose
- Zube.io (Product Backlog, Kanban board and Sprints)

## Use-Case Diagram

The use-case diagram illustrates the main interactions between users and the Population Reporting System. The use cases are grouped by report type, and each use case description lists the individual reports it covers.

![Population Reporting System Use-Case Diagram](img/use-case/Population%20Report%20System%20Usecase%20Diagram.png)

| ID | Use case | Requirements covered |
|---|---|---|
| [UC-01](use-case/UC-01-CountryReport.md) | Country Reports | 1 - 6 |
| [UC-02](use-case/UC-02-CityReport.md) | City Reports | 7 - 16 |
| [UC-03](use-case/UC-03-CapitalCityReport.md) | Capital City Reports | 17 - 22 |
| [UC-04](use-case/UC-04-PopulationDistribution.md) | Population Reports | 23 - 25 |
| [UC-05](use-case/UC-05-TotalPopulation.md) | Total Population | 26 - 31 |
| [UC-06](use-case/UC-06-LanguagePopulationReport.md) | Language Report | 32 |

## Testing and Code Quality

| Level | Needs the database | What it checks | Command |
|---|---|---|---|
| Unit tests (`*Test`) | No | Display formatting, input checks, and the title, SQL and parameters of every report | `mvn test "-Dtest=!*IntegrationTest"` |
| Integration tests (`*IntegrationTest`) | Yes (MySQL in Docker) | The database classes, every report against the `world` data, and the whole application | `mvn test` |

- **Coverage:** JaCoCo measures the code covered by the tests, and Codecov shows the result in the coverage badge above.
- **Code quality:** the code is checked with PMD in IntelliJ (Tools, Run PMD, Pre Defined, bestpractices). Findings are fixed, or kept with a reason where they are intended (for example, console output is the purpose of the report display).

### PMD Analysis Examples

PMD results before the fixes. The `SystemPrintln` findings are kept on purpose, because the application prints its reports to the console.

![PMD results before the fixes](img/code-quality/pmd-bestpractices-before.png)

| Example | PMD rule | Problem | Fix |
|---|---|---|---|
| 1 | `LiteralsFirstInComparisons` | `method.getName().equals("getString")` throws an error if the name is null | `"getString".equals(method.getName())` returns false instead |
| 2 | `UseCollectionIsEmpty` | `assertTrue(populations.size() > 0)` is harder to read | `assertFalse(populations.isEmpty(), "The report should return at least one capital city")` |

PMD results after the fixes:

![PMD results after the fixes](img/code-quality/pmd-bestpractices-after.png)

## Continuous Integration

GitHub Actions runs three jobs on every push. Each job starts only when the previous one has passed.

| Job | What it does |
|---|---|
| Unit tests | Runs the unit tests without a database |
| Integration tests | Starts MySQL, waits until the data is loaded, runs all tests and uploads the coverage report |
| Build and Docker | Builds the self-contained JAR, then builds and runs the Docker image |

## Reporting Bugs

Found a problem? [Report a bug](https://github.com/Eithadarphyu2/Population-Report-System/issues/new?template=bug_report.md) using the bug report template. Please describe the steps to reproduce it, what you expected, and what happened.

## Requirements Met

32 requirements of 32 have been implemented, which is 100%.

### 1. Country Reports

| ID | Requirement | Status | Screenshot |
|---|---|---|---|
| 1 | All the countries in the world organised by largest population to smallest. | Yes | ![Requirement 1](img/country-reports/req-01.png) |
| 2 | All the countries in a continent organised by largest population to smallest. | Yes | ![Requirement 2](img/country-reports/req-02.png) |
| 3 | All the countries in a region organised by largest population to smallest. | Yes | ![Requirement 3](img/country-reports/req-03.png) |
| 4 | The top N populated countries in the world where N is provided by the user. | Yes | ![Requirement 4](img/country-reports/req-04.png) |
| 5 | The top N populated countries in a continent where N is provided by the user. | Yes | ![Requirement 5](img/country-reports/req-05.png) |
| 6 | The top N populated countries in a region where N is provided by the user. | Yes | ![Requirement 6](img/country-reports/req-06.png) |

### 2. City Reports

| ID | Requirement | Status | Screenshot |
|---|---|---|---|
| 7 | All the cities in the world organised by largest population to smallest. | Yes | ![Requirement 7](img/city-reports/req-07.png) |
| 8 | All the cities in a continent organised by largest population to smallest. | Yes | ![Requirement 8](img/city-reports/req-08.png) |
| 9 | All the cities in a region organised by largest population to smallest. | Yes | ![Requirement 9](img/city-reports/req-09.png) |
| 10 | All the cities in a country organised by largest population to smallest. | Yes | ![Requirement 10](img/city-reports/req-10.png) |
| 11 | All the cities in a district organised by largest population to smallest. | Yes | ![Requirement 11](img/city-reports/req-11.png) |
| 12 | The top N populated cities in the world where N is provided by the user. | Yes | ![Requirement 12](img/city-reports/req-12.png) |
| 13 | The top N populated cities in a continent where N is provided by the user. | Yes | ![Requirement 13](img/city-reports/req-13.png) |
| 14 | The top N populated cities in a region where N is provided by the user. | Yes | ![Requirement 14](img/city-reports/req-14.png) |
| 15 | The top N populated cities in a country where N is provided by the user. | Yes | ![Requirement 15](img/city-reports/req-15.png) |
| 16 | The top N populated cities in a district where N is provided by the user. | Yes | ![Requirement 16](img/city-reports/req-16.png) |

### 3. Capital City Reports

| ID | Requirement | Status | Screenshot |
|---|---|---|---|
| 17 | All capital cities in the world, ordered by population from largest to smallest. | Yes | ![Requirement 17](img/capital-city-reports/req-17.png) |
| 18 | All capital cities in a continent, ordered by population from largest to smallest. | Yes | ![Requirement 18](img/capital-city-reports/req-18.png) |
| 19 | All capital cities in a region, ordered by population from largest to smallest. | Yes | ![Requirement 19](img/capital-city-reports/req-19.png) |
| 20 | The top N most populated capital cities in the world, where N is provided by the user. | Yes | ![Requirement 20](img/capital-city-reports/req-20.png) |
| 21 | The top N most populated capital cities in a continent, where N is provided by the user. | Yes | ![Requirement 21](img/capital-city-reports/req-21.png) |
| 22 | The top N most populated capital cities in a region, where N is provided by the user. | Yes | ![Requirement 22](img/capital-city-reports/req-22.png) |

### 4. Population Reports

#### 4.1 Population Living in Cities and Outside Cities

| ID | Requirement | Status | Screenshot |
|---|---|---|---|
| 23 | The population of people, people living in cities, and people not living in cities in each continent. | Yes | ![Requirement 23](img/population-reports/req-23.png) |
| 24 | The population of people, people living in cities, and people not living in cities in each region. | Yes | ![Requirement 24](img/population-reports/req-24.png) |
| 25 | The population of people, people living in cities, and people not living in cities in each country. | Yes | ![Requirement 25](img/population-reports/req-25.png) |

#### 4.2 Total Population

| ID | Requirement | Status | Screenshot |
|---|---|---|---|
| 26 | The population of the world. | Yes | ![Requirement 26](img/population-reports/req-26.png) |
| 27 | The population of a continent. | Yes | ![Requirement 27](img/population-reports/req-27.png) |
| 28 | The population of a region. | Yes | ![Requirement 28](img/population-reports/req-28.png) |
| 29 | The population of a country. | Yes | ![Requirement 29](img/population-reports/req-29.png) |
| 30 | The population of a district. | Yes | ![Requirement 30](img/population-reports/req-30.png) |
| 31 | The population of a city. | Yes | ![Requirement 31](img/population-reports/req-31.png) |

### 5. Language Reports

| ID | Requirement | Status | Screenshot |
|---|---|---|---|
| 32 | The number of people who speak Chinese, English, Hindi, Spanish, and Arabic, ordered from greatest to smallest, including the percentage of the world population. | Yes | ![Requirement 32](img/language-report/req-32.png) |

## Project Management

The team follows Scrum. The Product Backlog, Kanban board and Sprints are managed in Zube.io, which is connected to this GitHub repository. Work is written as user stories in GitHub Issues.

- [Zube.io project board](https://zube.io/team14/population-report-system/w/workspace-1/kanban)
- [GitHub Issues](https://github.com/Eithadarphyu2/Population-Report-System/issues)

### Releases

All releases are listed on the [Releases page](https://github.com/Eithadarphyu2/Population-Report-System/releases).

### Branching Strategy (GitFlow)

| Branch | Purpose |
|---|---|
| `master` | Released, stable code. Every release is tagged. |
| `develop` | Integration branch for completed features. |
| `release` | Release preparation and final checks before merging to `master`. |
| `Report/<name>` | Feature branches for report development. |
| `use-case/<name>` | Feature branches for use case work. |
| `project-setup/<name>` | Feature branches for project set-up. |
| `feature/<name>` | Feature branches for tests and the pipeline. |
| `code-quality` | Code quality work, such as the PMD fixes. |

All changes reach `develop` and `master` through pull requests.

## Individual Contribution Spreadsheet

The following table records individual contributions. The team agreed the scores before submission.

| Matriculation Number | Code Review 1 | Code Review 2 |
|---|---:|--------------:|
| 40840502 | 16.73 |         16.67 |
| 40840476 | 16.73 |         16.67 |
| 40841070 | 16.37 |         16.67 |
| 40841079 | 16.73 |         16.67 |
| 40840491 | 16.73 |         16.67 |
| 40840485 | 16.73 |         16.67 |
| **Total** | **100** |       **100** |