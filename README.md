DemoQA Automation Testing Project
Project Overview

This project is an automated UI testing framework developed for the DemoQA website using Selenium WebDriver, TestNG, and Java.
The purpose of this project is to demonstrate automated testing concepts, logging, reporting, screenshot capturing, and proper test documentation as part of the assignment requirements.

The following functionalities are tested:

Text Box form submission

Buttons interactions

Browser Alerts handling

Technology Stack

Programming Language: Java

Automation Tool: Selenium WebDriver

Test Framework: TestNG

Build Tool: Maven

Logging Framework: Log4j2

Reporting Tool: Extent Reports

Browser: Google Chrome

Project Structure
src
 └── test
     ├── java
     │   ├── base
     │   │   └── BaseTest.java
     │   ├── tests
     │   │   ├── TextBoxTest.java
     │   │   ├── ButtonsTest.java
     │   │   └── AlertsTest.java
     │   └── utils
     │       ├── ExtentManager.java
     │       ├── LoggerUtil.java
     │       └── ScreenshotUtil.java
     └── resources
         ├── log4j2.xml
         └── testng.xml
logs
reports
screenshots
pom.xml
README.md

Setup Instructions
Prerequisites

Java JDK 11 or higher

Maven

Google Chrome browser

ChromeDriver compatible with the installed Chrome version

IDE (IntelliJ IDEA or Eclipse)

Project Setup

Clone the repository:

git clone <repository-link>


Navigate to the project directory:

cd Assignment5-DemoQA


Install dependencies:

mvn clean install

Test Execution

To execute all tests, run:

mvn test


Alternatively, tests can be executed using the testng.xml file directly from the IDE.

Test Cases
TextBoxTest

Opens the Text Box page

Enters user data into input fields

Submits the form

Verifies that the submitted data is displayed correctly

ButtonsTest

Performs double-click action

Performs right-click action

Performs dynamic click

Verifies that appropriate confirmation messages are displayed

AlertsTest

Handles simple alert

Handles confirmation alert

Handles prompt alert

Verifies alert handling results

Logging

Logging is implemented using Log4j2.

The following information is logged:

Test start and end

Main test execution steps

Errors and failures

Logs are written to a file located in the logs directory.

Screenshots

Screenshots are captured automatically when a test fails

Screenshots are saved in the screenshots directory

Screenshots are attached to the HTML test report

Test Report

An HTML test execution report is generated using Extent Reports.

The report includes:

Test execution summary (pass/fail)

Individual test case results

Expected vs actual results

Logs

Screenshots for failed tests

The report is located in the reports directory.