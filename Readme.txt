# 🛒 Flipkart Automation Framework

A robust and scalable test automation framework for Flipkart built using **Java, Selenium WebDriver, TestNG, and Maven**. This project demonstrates real-world automation practices including parallel execution, dynamic UI handling, and advanced reporting.

---

## 🚀 Key Features

- ✅ **Page Object Model (POM)** for maintainable and reusable code
- ✅ **Data-Driven Testing** using TestNG DataProviders
- ✅ **Parallel Execution** using ThreadLocal WebDriver for thread safety
- ✅ **Smart Waits & Retry Mechanism** to handle dynamic UI and reduce flakiness
- ✅ **Dynamic Locator Handling** for real-world UI variations
- ✅ **Extent Reports Integration** with screenshots on failure
- ✅ **TestNG Listeners** for logging and reporting
- ✅ **Maven Integration** for CLI execution and CI/CD readiness

---

## 🧠 Framework Architecture

BaseTest → Driver Initialization (ThreadLocal)  
Test Layer → Test Scenarios  
Page Objects → UI Interaction Logic  
AbstractComponents → Reusable Utilities (waits, clicks, retries)  

---

## 🔄 Test Flow Covered

- Product Search
- Applying Filters (Availability, Sorting)
- Dynamic Product Selection
- Add to Cart Handling (multiple UI scenarios)
- Cart Validation

---

## ⚙️ Tech Stack

- Java
- Selenium WebDriver
- TestNG
- Maven
- Extent Reports

---

## ▶️ How to Run

```bash
mvn clean test


📊 Reports

After execution, open:

/reports/index.html

to view detailed test reports with logs and screenshots.

Built as part of hands-on learning and practice to simulate real-world SDET automation frameworks.