\# Casekaro E-Commerce Automation (Java + Playwright)



\## 📌 Overview

This project automates an end-to-end e-commerce flow on the \*\*Casekaro\*\* website using \*\*Java and Playwright\*\*.

The focus is not only UI automation, but also \*\*negative testing, cart validation, and business logic verification\*\*.

The project is executed completely via \*\*Command Prompt (CMD)\*\* using \*\*Maven\*\*.



---



\## 🛠️ Tech Stack

\- Java (JDK 17)

\- Playwright (Java)

\- Maven

\- Git \& GitHub

\- GitHub Actions (CI)



---



\## 📂 Project Structure

automation

│

├── pom.xml

└── src

└── main

└── java

└── com

└── casekaro

├── CasekaroTest.java

└── utils

└── PriceValidator.java







---



\## 🔄 Automated Test Flow

1\. Navigate to Casekaro website

2\. Click on \*\*Mobile Covers\*\*

3\. Search for \*\*Apple\*\*

4\. Validate other brands are NOT visible

5\. Select \*\*iPhone 16 Pro\*\*

6\. Choose first available case

7\. Add \*\*Hard, Soft, and Glass\*\* materials

8\. Open cart

9\. Validate \*\*3 items\*\* are added

10\. Print item details in console



---



\## ✅ Validations Implemented

\- Negative validation for incorrect brands

\- Cart item count validation

\- Price order validation (Glass > Soft > Hard)

\- Cart total validation



---



\## ▶️ How to Run (CMD)

```bash

mvn clean compile

mvn exec:java -Dexec.mainClass=com.casekaro.CasekaroTest



🚫 Constraints Followed



No try–catch blocks



Assertions used for validation



Java + Playwright only



🚀 Future Enhancements



API-level validation



Page Object Model (POM)



Parallel execution



CI/CD expansion



🧪 Test Execution Proof

This project was executed locally using Command Prompt (CMD) with Maven.

All validations were verified using assertions without try–catch blocks.



👤 Author



SAKSHI KUMARI









