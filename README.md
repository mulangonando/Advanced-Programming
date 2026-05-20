# Advanced-Programming
A Repository for Programming Exercises and Assignments in Advanced Programming 
# Advanced Programming Assignment 1

**Course:** object oriented programming 2 
**Name:** phillip kimonyi  
regno: SCT212-0057/2024
**Semester:** Sept–Dec 2024

This project implements a simple **Bank Transaction System** in Java to demonstrate key **Advanced Object-Oriented Programming** concepts including:
- ADT (Abstract Data Type) Design
- Interfaces
- Abstract Classes
- Inheritance
- Polymorphism
- Method Overriding
- Exception Handling
- Defensive Programming

The system processes financial transactions such as:

- Deposits
- Withdrawals
- Reversible Withdrawals

---
## Folder Structure
src/
│
├── Lecture1_adt/
│       Transaction1.java
│       Transaction2.java
│       Transaction3.java
│       Transaction4.java
│
├── Lecture2_adt_specification/
│       Transaction4.java
│
├── Lecture4_interfaces_abstract_classes/
│       TransactionInterface.java
│       BaseTransaction.java
│       BankAccount.java
│       DepositTrasaction.java
│       WithdrawalTransaction.java
│       InsufficientFundsException.java
│
└── Main.java

## Concepts Implemented
### 1. Interface Implementation

`TransactionInterface` defines the transaction contract.

Required methods:
java
getAmount()
getDate()
getTransactionID()

### 2. Abstract Class Design

`BaseTransaction`:
- Implements `TransactionInterface`
- Stores common transaction fields:
    - amount
    - date
    - transactionID
- Defines shared transaction behaviour.
### 3. Inheritance and Method Overriding

Derived classes:

- `DepositTrasaction`
- `WithdrawalTransaction`

Override:

```java
apply()
printTransactionDetails()

to provide specialized behavior.

### 4. Polymorphism

Demonstrated using superclass references:

```java
BaseTransaction bt =
        new DepositTrasaction(250,date);
```

Late binding ensures the correct subclass implementation of `apply()` executes.

---

### 5. Exception Handling

Custom exception class:

```java
InsufficientFundsException
```

Features implemented:

- `throws`
- `try{ } catch{ } finally{ }`

Used to safely handle withdrawal failures.

---

### 6. Withdrawal Reversal

Unlike deposits, withdrawals are reversible.

Implemented through:

```java
reverse()
```

The method restores the original bank account balance.

---

### 7. Partial Withdrawal Mode

Implemented through overloaded method:

```java
apply(BankAccount ba,
      boolean availableBalanceMode)
```

Behavior:

If:

```plaintext
0 < balance < withdrawal amount
```

the system:

- withdraws all available funds
- stores remaining unpaid amount
- records `amountNotWithdrawn`

---

## Running the Project

Compile:

```bash
javac Main.java
```

Run:

```bash
java Main
```

---

## Sample Output

```plaintext
Initial Balance: 1000

Deposit Transaction
Balance After Deposit: 1500

Withdrawal Transaction
Balance After Withdrawal: 1200

Withdrawal Reversed: true
Balance After Reversal: 1500

Exception Test:
Insufficient account balance.

Partial withdrawal completed.
Amount not withdrawn: 500
```

---

## Assignment Requirements Covered

✔ Interface implementation

✔ Abstract class inheritance

✔ Method overriding

✔ Polymorphism

✔ Exception handling

✔ Reversible withdrawals

✔ Overloaded methods

✔ Client code testing

---

## Author

Student Assignment Submission  
Advanced Programming — Assignment One
