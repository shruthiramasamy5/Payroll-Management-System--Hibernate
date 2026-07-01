# Payroll System — Hibernate Edition

A web-based payroll pay slip generation and lookup system built using **Hibernate ORM** for persistence, **Java Servlets/JSP** for the web layer, and **Oracle Database** for storage.

## Features
- Generate employee pay slips by entering Basic, Commutation, and HR Allowance
- Auto-calculates Provident Fund (12% of Basic), Income Tax (slab-based), Total Salary, and Payable Amount
- View/search previously generated pay slips by Employee ID, Month, and Year
- Validation for missing/invalid input, duplicate records, and month/year mismatch

## Tech Stack
- Java 11
- Hibernate ORM 6.x (Jakarta Persistence)
- Jakarta Servlet API 6.0
- Oracle Database (XE)
- Apache Tomcat 10.1
- Maven

## Project Structure
com.wipro.payroll.bean       → Entity classes (PayslipBean, PayslipId)
com.wipro.payroll.dao        → Hibernate-based DAO layer (PayslipDAO)
com.wipro.payroll.service    → Business logic (Administrator)
com.wipro.payroll.servlets   → Controller (MainServlet)
com.wipro.payroll.util       → HibernateUtil, custom exceptions

## Calculation Logic
- **Provident Fund** = 12% of Basic Salary
- **Total Salary** = Basic + Commutation + HR Allowance + Provident Fund
- **Payable Amount** = Total Salary − Income Tax − Provident Fund

### Income Tax Slabs
| Basic Salary        | Tax Rate |
|----------------------|----------|
| Up to 21,000         | 0%       |
| 21,001 – 42,000      | 10%      |
| 42,001 – 84,000      | 20%      |
| Above 84,000         | 30%      |

## Database Setup

```sql
CREATE TABLE PAYSLIP_TB (
    EMPID           VARCHAR2(6)  NOT NULL,
    MONTH           VARCHAR2(3)  NOT NULL,
    YEAR            VARCHAR2(4)  NOT NULL,
    BASIC           NUMBER(10,2),
    COMMUTATION     NUMBER(10,2),
    HRALLOWANCE     NUMBER(10,2),
    PROVIDENTFUND   NUMBER(10,2),
    TOTAL_SALARY    NUMBER(10,2),
    INCOME_TAX      NUMBER(10,2),
    PAYABLE_AMOUNT  NUMBER(10,2),
    CONSTRAINT PK_PAYSLIP_TB PRIMARY KEY (EMPID, MONTH, YEAR)
);
```

## Setup & Run

1. Create the Oracle user and `PAYSLIP_TB` table (see above)
2. Update `src/main/resources/hibernate.cfg.xml` with your DB URL, username, and password
3. Build the project:mvn clean install
4. Deploy the generated WAR to Apache Tomcat 10.1
5. Open in browser:http://localhost:8080/payroll/menu.html

## Pages
| Page | Purpose |
|------|---------|
| `menu.html` | Landing page |
| `generatePayslip.jsp` | Form to create a pay slip |
| `viewPayslip.jsp` | Form to search a pay slip |
| `displayPayslip.jsp` | Shows search results |
| `success.html` | Shown on successful generation |
| `error.html` | Shown on failure |
