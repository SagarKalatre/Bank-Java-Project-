# Bank Account Management System (Java)

A simple Java application built to practice **Object-Oriented Programming (OOP)** concepts and **Exception Handling**. 

## Features
* **Encapsulation**: Manages private bank properties (`accountNumber`, `accountHolder`, `balance`, `pin`).
* **Constructors**: Includes both non-parameterized and parameterized constructors.
* **Transaction Management**: 
  * Deposit funds safely.
  * Withdraw funds with custom validation.
* **Custom Exception Handling**: Uses a custom `InsufficientBalanceException` to handle cases where a withdrawal amount exceeds the current balance.

## Project Structure
* `Bank.java`: Contains the main `Bank` class, properties, methods, and the custom exception.
* `BankMain.java`: Contains the `main` method to test account creation, deposits, withdrawals, and exceptions.