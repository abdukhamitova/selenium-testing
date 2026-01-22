# DemoQA Automation Testing - Assignment 5

## Project Overview
This project was developed as part of **Assignment 5 (TestNG Automation Testing)**.  
The goal is to demonstrate automated UI testing using **Selenium WebDriver**, **TestNG**, **Log4j**, and **Extent Reports** on the **DemoQA** web application.

The project includes:
- Test lifecycle management (setup & teardown)
- Automated test cases
- Logging to file
- HTML test execution report
- Automatic screenshots on failure

---

## Tested Application
**Website:** https://demoqa.com  
**Selected Modules:**
- Text Box
- Buttons
- Alerts

---

## Technologies Used
- **Java 17**
- **Maven**
- **Selenium WebDriver**
- **TestNG**
- **Log4j2**
- **Extent Reports**
- **ChromeDriver**

## Implemented Test Cases

### TC-01: Text Box Form Submission
**Steps:**
1. Open Text Box page
2. Fill all required fields
3. Click Submit button
4. Verify output data

**Expected Result:**  
Entered data is displayed correctly.

---

### TC-02: Buttons Interaction
**Steps:**
1. Open Buttons page
2. Perform double click
3. Perform right click
4. Perform dynamic click

**Expected Result:**  
Correct confirmation messages are displayed for each action.

---

### TC-03: Browser Alerts Handling
**Steps:**
1. Open Alerts page
2. Handle simple alert
3. Handle confirmation alert
4. Handle prompt alert

**Expected Result:**  
All alerts are handled successfully and prompt input is displayed.

---

## Screenshots & Reporting
- **Automatic screenshots** are captured on test failure
- Screenshots are attached to the **Extent HTML Report**
- Logs and failure details are included in the report

---

## Logging
Logging is implemented using **Log4j2**:
- Test start and end
- Main test steps
- Errors and failures
- Logs are written to `logs/test-execution.log`

---

## Test Report
After execution, an **HTML test report** is generated

The report includes:
- Test execution summary (Pass / Fail)
- Individual test case results
- Expected vs Actual results
- Logs
- Screenshots on failure

---

## How to Run the Tests

### Prerequisites
- Java 17 installed
- Maven installed
- Google Chrome installed

---

### Execution Steps
```bash
git clone https://github.com/Dinara231559/SQAT.-Assignment5.git
cd Assignment_5.Dinara
mvn clean test


