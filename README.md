# Serenity BDD – SauceDemo Test Automation

This project automates the SauceDemo web application using **Serenity BDD**, **Screenplay**, **Cucumber/Gherkin**, **Selenium WebDriver**, and **Maven**. Test data is read from an external CSV file.

## 1. Prerequisites

- Java Development Kit (JDK) 17.
- Apache Maven 3.8 or later.
- IntelliJ IDEA (Community or Ultimate) or another Java IDE.
- Google Chrome installed.
- Internet access to reach `https://www.saucedemo.com/` and download the compatible ChromeDriver through WebDriverManager/Serenity driver management.

Verify the local setup:

```bash
java -version
mvn -version
```

## 2. Main dependencies

Dependencies are managed in `pom.xml`:

- Serenity BDD 4.3.4 (`serenity-core`, `serenity-screenplay`, `serenity-screenplay-webdriver`, `serenity-cucumber`, `serenity-junit`).
- Selenium WebDriver, provided transitively by Serenity.
- Cucumber for Gherkin scenarios and step definitions.
- JUnit for test runners.
- Apache Commons CSV 1.11.0 for external test data.
- Apache PDFBox 2.0.31 for reading generated PDF files.
- SLF4J Simple 2.0.16 for test logging.

## 3. Project architecture

```text
src/test/java
├── runner/                         # Cucumber/Serenity test runners
├── serenity/
│   ├── global/
│   │   ├── data/                   # CSV reader and test-data model
│   │   └── web/                    # Shared browser utilities and download/PDF tasks
│   └── saucedemo/
│       ├── pageobjects/            # UI locators (Targets)
│       ├── questions/              # Screenplay questions and UI queries
│       └── tasks/                  # Screenplay business actions
└── stepdefinitions/                # Cucumber glue code

src/test/resources
├── data/data.csv                   # External test data
├── feature/                        # Gherkin feature files
├── serenity.conf                   # WebDriver and Chrome configuration
└── serenity.properties             # Serenity base properties

downloads/                          # PDF files generated during test execution
```

### Screenplay responsibilities

- **PageObjects:** define UI elements and locators using Serenity `Target` objects.
- **Tasks:** perform user actions, such as login, adding products, checkout, sorting, and logout.
- **Questions:** retrieve information from the application, such as cart contents, item count, prices, subtotal, and validation messages.
- **Step Definitions:** connect Gherkin steps to Tasks and Questions.
- **Runners:** configure the feature file and Cucumber glue package to execute.
- **ExternalTestData:** loads a row from `data/data.csv` by its unique `id`.

## 4. External test data (CSV)

The file `src/test/resources/data/data.csv` contains the test records. Its header is:

```csv
id,username,password,firstName,lastName,postalCode,product1,product2
```

Each test refers to a record by its `id` (for example, `purchase01`). Negative checkout records intentionally leave one required field empty. Keep the CSV column names synchronized with `ExternalTestData` because the reader accesses columns by header name.

## 5. Configuration

- `src/test/resources/serenity.conf` configures Chrome, download preferences, waits, and Serenity reporting.
- `src/test/resources/serenity.properties` defines `webdriver.base.url`.
- PDF downloads are configured to use the project's `downloads/` directory.

If Chrome or Java is updated, verify the browser/driver compatibility and rerun the suite.

## 6. Execution commands

Run all runners and generate the aggregated Serenity report:

```bash
mvn clean verify
```

Run the smoke suite (scenarios tagged `@smoke`):

```bash
mvn clean verify -Dcucumber.filter.tags="@smoke"
```

Run the regression suite (scenarios tagged `@regression`):

```bash
mvn clean verify -Dcucumber.filter.tags="@regression"
```

Run a specific feature using its runner:

```bash
mvn clean verify -Dit.test=CheckoutNegativeRunner
mvn clean verify -Dit.test=CartRunner
mvn clean verify -Dit.test=LoginRunner
mvn clean verify -Dit.test=LogoutRunner
mvn clean verify -Dit.test=ProductSortingRunner
```

Run a specific scenario by combining its runner with the Cucumber scenario-name filter:

```bash
mvn clean verify -Dit.test=CheckoutNegativeRunner -Dcucumber.filter.name="Validate required checkout fields"
```

Run a single tagged scenario (example):

```bash
mvn clean verify -Dit.test=LoginRunner -Dcucumber.filter.tags="@smoke"
```

You can also execute an individual runner from IntelliJ IDEA by opening the corresponding `*Runner.java` class and selecting **Run**.

## 7. Serenity report and evidence

After a successful Maven execution, open:

```text
target/site/serenity/index.html
```

The report contains the executed features and scenarios, pass/fail status, execution details, and screenshots when enabled. To provide delivery evidence, capture:

1. The Serenity overview showing the total scenarios and pass/fail counts.
2. The detailed result of each feature.
3. The detailed steps and screenshots for at least one successful and one negative scenario.

The report is generated by the Serenity Maven plugin during the Maven `verify` lifecycle. A report can only be considered execution evidence after the tests have actually run.

## 8. Assumptions and technical decisions

- The target application is the public SauceDemo demo site.
- Tests use the `standard_user` account and other credentials explicitly defined in the CSV or feature examples.
- Test records are selected by a unique CSV `id`, keeping data separate from Gherkin and Java code.
- Screenplay is used to separate user actions (Tasks), UI queries (Questions), locators (PageObjects), and BDD glue (Step Definitions).
- Chrome is the selected browser for the current implementation.
- The project uses Java 17 and Maven for reproducible execution.
- Download validation waits until Chrome finishes writing the file; PDF content is read with PDFBox.
- The `@smoke` tag identifies the critical successful-login scenario. The `@regression` tag identifies the broader functional suite.
- The test environment requires access to SauceDemo and a writable project directory for generated downloads and reports.

## 9. Troubleshooting

- **No scenarios are executed:** check the runner's `features` path, `glue` package (`stepdefinitions`), and Failsafe include pattern in `pom.xml`.
- **CSV record not found:** verify the `id`, CSV headers, file path, and UTF-8 encoding.
- **Chrome download is not detected:** confirm that Chrome's `download.default_directory` points to the project's `downloads/` folder and that the folder is writable.
- **Element not found:** inspect the current page state and verify the corresponding `Target` locator.
- **Report not generated:** execute the build through `mvn clean verify` so the Failsafe and Serenity aggregation phases run.

---

**Project:** Serenity BDD – SauceDemo Test Automation  
**Language:** Java 17  
**Build tool:** Maven  
**Automation pattern:** Screenplay + Cucumber  
