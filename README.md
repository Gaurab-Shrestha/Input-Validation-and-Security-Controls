# Input Validation and Business Logic Security Controls

## Overview

This repository contains a security testing project developed for **CYOP 460**, focused on evaluating **input validation** and **business logic security controls** using the **OWASP Testing Guide**. The project demonstrates how common web application vulnerabilities can be identified, tested, and mitigated through structured testing methodologies.

The primary goal of this project is to illustrate practical security testing techniques for detecting client-side and server-side weaknesses, as well as logic flaws that could be exploited by attackers.

---

## Scope of Testing

The project covers the following OWASP testing categories:

### 1. Reflected Cross-Site Scripting (XSS) — OTG-INPVAL-001

* Testing XSS injection via:

  * URL parameters
  * HTTP headers (e.g., User-Agent)
  * Form input fields
  * Reflected error messages
* Demonstrates how unsanitized input can lead to script execution in a victim’s browser

### 2. Stored Cross-Site Scripting (XSS)

* Testing persistent XSS vulnerabilities through:

  * User profile fields
  * Comment and forum post submissions
* Explains how malicious scripts can be stored on the server and executed for multiple users

### 3. SQL Injection — OTG-INPVAL-005

* Identification of SQL injection risks caused by dynamic query construction
* Testing techniques include:

  * Tautology-based injection
  * Error-based injection
  * Union-based injection
* Demonstrates secure mitigation using **PreparedStatement** objects in Java

### 4. Business Logic Data Validation — OTG-BUSLOGIC-001

* Identification and correction of common logic and programming flaws, including:

  * Uninitialized variables
  * Improper loop and conditional syntax
  * Incorrect string comparison methods
  * Logical errors in mathematical formulas

### 5. Integrity Checks — OTG-BUSLOGIC-003

* Validation of data integrity and authorization rules
* Example scenarios include:

  * Preventing unauthorized modification of user data
  * Enforcing product quantity and stock limits in e-commerce workflows

### 6. Circumvention of Workflows — OTG-BUSLOGIC-006

* Testing for workflow bypass vulnerabilities such as:

  * Skipping payment or approval steps
  * Unauthorized privilege escalation
* Demonstrates manual and tool-assisted testing techniques

---

## Code Components

### SecureLogin.java

* Demonstrates secure database access using **JDBC PreparedStatement**
* Prevents SQL Injection by separating SQL logic from user input
* Queries student records using EMPLID and email parameters
* Illustrates best practices for parameterized queries and exception handling

### TestCases.java

* Contains interactive Java-based test cases to demonstrate fixes for common logic and validation errors
* Covers:

  * Uninitialized variables
  * Incorrect loop and conditional syntax
  * Proper string comparison using `.equals()`
  * Correct mathematical formulas (trapezoid area calculation)
* Allows users to select and execute test cases via console input

---

## Tools and Technologies

* Java (JDBC, PreparedStatement)
* OWASP Testing Guide v4
* Burp Suite
* OWASP ZAP
* MySQL (example database)
* Browser Developer Tools

---

## Learning Outcomes

* Understand how improper input validation leads to critical vulnerabilities
* Identify and test business logic flaws beyond traditional injection attacks
* Apply OWASP testing methodologies in real-world scenarios
* Implement secure coding practices to mitigate identified vulnerabilities

---

## Disclaimer

This project is intended for **educational purposes only**. All testing scenarios are conducted in controlled environments. Unauthorized testing against live systems without permission is illegal and unethical.

---

## Author

**Gaurab Shrestha**
CYOP 460 – University of Maryland Global Campus

---

## References

* OWASP Testing Guide v4
* PortSwigger Web Security Academy
* OWASP Web Security Documentation
