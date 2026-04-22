# 🧪 Selenium Automation Framework – ExpandTesting Practice

## 📌 Overview

This project is a Selenium WebDriver automation framework built using Java + TestNG + Maven to automate UI scenarios from the ExpandTesting practice website.

It follows the Page Object Model (POM) design pattern and includes:

- Modular page classes
- Reusable base methods
- Retry mechanism
- Screenshot capture on failure
- Extent Reports for execution results
- TestNG listeners integration

---

## ⚙️ Tech Stack

- Java
- Selenium WebDriver
- TestNG
- Maven
- Extent Reports

---

## 🔁 Project Workflow

<img width="3750" height="3847" alt="Project9Workflow drawio" src="https://github.com/user-attachments/assets/51808f61-2455-4b02-8a15-db8fb6bb80f4" />

---

## 📁 Project Structure

```

ExpandTest/
│
├── src/main/java/
│ ├── base/
│ │ └── BasePage.java → Common reusable methods (click, type, wait, getText, etc.)
│ │
│ ├── pages/
│ │ ├── AlertsPage.java → Handles JS Alerts (alert, confirm, prompt)
│ │ ├── HomePage.java → Navigation methods to different modules
│ │ ├── InputsPage.java → Text fields, dropdowns, checkboxes interactions
│ │ ├── LoginPage.java → Login actions and validations
│ │ ├── NotesPage.java → Create note and validation handling
│ │ ├── RadioPage.java → Radio button interactions (color, sports)
│ │ └── RegisterPage.java → User registration form interactions
│ │
│ ├── utils/
│ │ ├── ConfigReader.java → Reads config.properties values
│ │ ├── ExcelUtil.java → Handles Excel data reading
│ │ ├── ExtentManager.java → Creates and manages Extent Report instance
│ │ └── ScreenshotUtil.java → Captures screenshots on failure
│
├── src/test/java/
│ ├── base/
│ │ └── BaseTest.java → WebDriver setup & teardown (before/after methods)
│ │
│ ├── listeners/
│ │ ├── RetryListener.java → Attaches retry logic to failed tests
│ │ └── TestListener.java → Captures test events (pass/fail, screenshots, reports)
│ │
│ ├── tests/
│ │ ├── AlertsTest.java → JS alert, confirm, prompt validations
│ │ ├── FormInteractionsTest.java → Inputs, dropdown, checkbox, radio tests
│ │ ├── FormValidationsTest.java → Form validation scenarios
│ │ ├── LoginTest.java → Login functionality tests
│ │ └── NotesTest.java → Notes module test cases
│ │
│ └── utils/
│       └── RetryAnalyzer.java → Retry failed test execution logic
│
├── src/test/resources/
│    ├── config.properties → Configuration file (URL, browser, etc.)
│    └── testdata/
│           └── LoginData.xlsx → Excel sheet for login
│ 
│
├── report/ → Extent Reports output folder
├── screenshot/ → Failure screenshots stored here
│
├── pom.xml → Maven dependencies & build config
└── testng.xml → Test suite configuration

```

---


---

## 🧪 Test Modules Covered

### 1. User Authentication
- Verify successful login with valid credentials  
- Verify login failure with wrong password  
- Verify login redirects to login page after logout  
- Verify login with empty fields

---

### 2. Notes Management
- Create a new note and verify it appears in list  
- Edit note title/description and verify changes  
- Delete a note and verify removal  
- Filter notes by category  

---

### 3. Form Interactions
- Enter values in input fields and verify  
- Select dropdown option and validate selection  
- Check/uncheck checkboxes and verify state  
- Select radio buttons and ensure only one is selected  

---

### 4. Alerts
- Trigger JS Alert → Accept and verify message  
- Trigger JS Confirm → Dismiss and verify result  
- Trigger JS Prompt → Enter text and validate output  

---

### 5. Form Validations
- Submit note with empty title → verify error  
- Submit registration with weak password → verify validation  
- Submit login with invalid email → verify error message  

---

## 🚀 How to Run

### Run using Maven
```bash
mvn test
```

### Using TestNG:
- Right click → `testng.xml` → Run

---

## 📊 Reports

After execution:

- `report/` → Extent HTML report  
- `screenshot/` → Screenshots for failed tests  

---

## 👩‍💻 Author

Vaishnavi

---

## 📌 Conclusion
This project demonstrates a automation framework built using Selenium, Java, and TestNG. It covers real-world testing scenarios including authentication, form interactions, validations, alerts, and CRUD operations on notes.
The framework is designed with scalability and maintainability using the Page Object Model (POM), reusable utilities, and TestNG listeners. Features like retry logic, screenshot capture, and Extent Reports make the framework robust.
