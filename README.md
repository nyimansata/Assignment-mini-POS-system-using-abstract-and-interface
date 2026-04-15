# Mini POS System

A mini Point-of-Sale (POS) system demonstrating Object-Oriented Programming principles using abstract classes and interfaces.

## Features

- **Multiple Payment Methods**: Cash, E-Wallet, Bank Transfer
- **Multiple Notification Types**: Email, SMS, Push Notification
- **Transaction History**: Track all transactions with status
- **Payment Status**: SUCCESS, FAILED, PENDING
- **Exception Handling**: Proper error handling for invalid payments
- **Polymorphism**: Payment methods and notifications use inheritance and interfaces

## Project Structure

```
src/main/java/minipos/
├── PaymentMethod.java          (Abstract class)
├── PaymentStatus.java          (Enum for payment status)
├── CashPayment.java            (Cash payment implementation)
├── EWalletPayment.java         (E-wallet payment implementation)
├── BankTransferPayment.java    (Bank transfer payment implementation)
├── Notification.java           (Interface for notifications)
├── EmailNotification.java       (Email notification implementation)
├── SMSNotification.java         (SMS notification implementation)
├── PushNotification.java        (Push notification implementation)
├── Transaction.java            (Transaction record)
├── POS.java                     (Main POS system)
└── Main.java                    (Demo application)
```

## How to Compile

```bash
cd src/main/java
javac minipos/*.java
```

## How to Run

```bash
cd src/main/java
java minipos.Main
```

## Technologies

- Java 8+
- Object-Oriented Programming (OOP)
- Abstract Classes & Interfaces
- Polymorphism
- Exception Handling
