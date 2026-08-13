# Bank Management System

A desktop-based Bank Management System developed using **Java Swing, JDBC, and MySQL**. The application provides a graphical interface for managing customer accounts and performing common banking operations such as deposits, withdrawals, balance enquiries, PIN changes, and transaction history.

## Features

### Customer Registration
- New customer registration through a multi-step form.
- Captures personal, identification, address, and account-related information.
- Supports account type selection.
- Generates customer/account-related details required for banking operations.

### Login / Authentication
- Customer login using card/account credentials and PIN.
- Validates login details against the database.
- Provides access to banking operations after successful authentication.

### Banking Operations
- **Deposit** – Add money to the customer's account.
- **Cash Withdrawal** – Withdraw a specified amount.
- **Fast Cash** – Quickly withdraw predefined amounts.
- **Balance Enquiry** – Check the current account balance.
- **Mini Statement** – View recent account transactions.
- **PIN Change** – Change the customer's banking PIN.

### Account Types
The registration process supports different account types and stores the selected account information in the database.

### Database Management
The application uses MySQL to store:
- Customer information
- Account details
- Login credentials
- Transaction records
- Banking operation data

## Technology Stack

| Technology | Purpose |
|---|---|
| Java | Application development |
| Java Swing | Graphical User Interface |
| JDBC | Java–MySQL database connectivity |
| MySQL | Data storage and management |
| NetBeans | Development environment |
| SQL | Database queries |

## Project Structure

```text
Bank-Management-System/
│
├── src/
│   └── bank/management/system/
│       ├── Conn.java
│       ├── Login.java
│       ├── Signup.java
│       ├── Signup2.java
│       ├── Signup3.java
│       ├── Transactions.java
│       ├── Deposit.java
│       ├── Withdrawl.java
│       ├── FastCash.java
│       ├── BalanceEnquiry.java
│       ├── MiniStatement.java
│       └── PinChange.java
│
├── icons/
│   └── Application images and UI resources
│
└── README.md
```

> The exact file names and package structure may vary depending on the current version of the project.

## Application Flow

```text
Start Application
       |
       v
     Login
       |
       +------------------+
       |                  |
   New Customer      Existing Customer
       |                  |
       v                  v
   Registration       Authentication
       |                  |
       +---------> Transactions <---------+
                       |
          +------------+------------+
          |      |      |     |     |
       Deposit Withdraw Fast  Balance Mini
                Cash    Cash  Enquiry Statement
                                  |
                              PIN Change
```

## Database

The application uses **MySQL** as its relational database.

The database stores information required for customer registration, authentication, accounts, and transactions. JDBC is used to establish the connection between the Java application and MySQL.

## Requirements

Before running the application, make sure the following are installed:

- Java JDK
- MySQL Server
- MySQL JDBC Driver
- NetBeans IDE or another Java IDE

## How to Run

1. Clone or download the repository.
2. Open the project in NetBeans or another Java IDE.
3. Configure the MySQL database.
4. Create the required database tables using the SQL/database configuration included with the project.
5. Update the database connection details in the connection class.
6. Add the MySQL JDBC driver if it is not already included.
7. Build and run the project.
8. Start with the login/registration screen.

## Main Banking Operations

| Operation | Description |
|---|---|
| Registration | Creates a new customer/account record |
| Login | Authenticates an existing customer |
| Deposit | Adds funds to an account |
| Withdrawal | Withdraws funds from an account |
| Fast Cash | Performs a predefined cash withdrawal |
| Balance Enquiry | Displays the current balance |
| Mini Statement | Displays transaction history |
| PIN Change | Updates the customer's PIN |

## Concepts Demonstrated

This project demonstrates practical use of:

- Java OOP
- Java Swing GUI development
- Event-driven programming
- JDBC
- MySQL database connectivity
- SQL queries
- CRUD operations
- Form handling and validation
- Exception handling
- Transaction-based application logic
- Multi-screen desktop application design

## Screens / Modules

The application contains separate screens for:

- Login
- Customer Registration
- Account Details
- Transaction Menu
- Deposit
- Withdrawal
- Fast Cash
- Balance Enquiry
- Mini Statement
- PIN Change

## Author

**Ayushlal Prusty**

B.Tech – Computer Science & Engineering (AI/ML)

## Project Type

Academic / Personal Java Desktop Application
