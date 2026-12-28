# DCIT 201 Assignment 1 - Object-Oriented Programming Principles in Java

## 1. Student Details

- **Full Name:** Michelle Dzidzor Borlor-Boatrie
- **Student ID:** 22494970

## 2. Repository Information

This repository contains my solutions to the four questions in Assignment 1. Each question focuses on a different Object-Oriented Programming (OOP) concept in Java.

| Folder | OOP Concept | Main Test Class |
|---|---|---|
| `q1-encapsulation` | Encapsulation | `WalletTest` |
| `q2-inheritance` | Inheritance | `VehicleTest` |
| `q3-polymorphism` | Polymorphism | `PayrollTest` |
| `q4-abstraction` | Abstraction | `NotificationTest` |

## 3. How to Compile and Run the Programs

Make sure you have the Java Development Kit (JDK) installed.

Open Git Bash or a terminal in the repository's main folder and run the following commands:

**Question 1: Encapsulation**
```bash
cd q1-encapsulation
javac *.java
java WalletTest
```

**Question 2: Inheritance**

First, return to the main folder:
```bash
cd ..
cd q2-inheritance
javac *.java
java VehicleTest
```

**Question 3: Polymorphism**
```bash
cd ..
cd q3-polymorphism
javac *.java
java PayrollTest
```

**Question 4: Abstraction**
```bash
cd ..
cd q4-abstraction
javac *.java
java NotificationTest
```

## 4. Terminal Output Logs

### Question 1: Encapsulation

```text
=== QUESTION 1: MOMOWALLET ENCAPSULATION TEST ===

1. Deposit Tests:
   Deposit GHS 6000 into Ama: true
   Deposit GHS -50 into Ama: false

2. Wrong PIN Withdrawal Test:
   Withdraw GHS 100 (Wrong PIN 0000): false

3. Successful Withdrawal Test:
   Withdraw GHS 500 (Correct PIN 1234): true

4. Transfer Test:
   Transfer GHS 1000 from Ama to Kofi: true

5. Insufficient Balance Test:
   Withdraw GHS 10000 from Ama: false

6. Exceed Daily Limit Test:
   Withdraw GHS 4000 (Already used 1500 today): false

7. PIN Change Test:
   Change PIN from 1234 to 4321: true
   Withdraw GHS 100 using OLD PIN (1234): false
   Withdraw GHS 100 using NEW PIN (4321): true

8. Invalid Phone Number Constructor Test:
   Caught expected exception: Phone number must be exactly 10 digits starting with '0'.

9. Final Wallet States:
   Wallet 1: Ama Mensah (024****567): GH¢ 4400.00
   Wallet 2: Kofi Osei (055****543): GH¢ 1000.00
   Wallet 1 Transactions: 4
   Wallet 2 Transactions: 1
```

### Question 2: Inheritance

```text
=== QUESTION 2: VEHICLE INHERITANCE TEST ===

Reg: GR-1234-24 | Capacity: 15 | Base Fare: GHS 5.00 | Route: Madina - Circle
Fare for 20.0 km trip: GHS 21.00

Reg: GT-5678-24 | Capacity: 4 | Base Fare: GHS 10.00 | A/C: Yes
Fare for 20.0 km trip: GHS 48.00

Reg: GX-9012-24 | Capacity: 50 | Base Fare: GHS 30.00 | Company: STC
Fare for 20.0 km trip: GHS 60.00

Reg: GW-3456-24 | Capacity: 45 | Base Fare: GHS 40.00 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20.0 km trip: GHS 105.00
```

### Question 3: Polymorphism

```text
=== QUESTION 3: STAFF PAYROLL POLYMORPHISM TEST ===

--- 1. Polymorphic Staff Array & Run-Time Dispatch ---
ID: EMP-000 | Name: Generic Staff | Role: Generic Employee | Basic Salary: GHS 3000.00
   Calculated Pay (Generic Employee): GHS 3000.00

ID: LEC-101 | Name: Dr. Kwame Appiah | Role: Lecturer | Basic Salary: GHS 6000.00 | Dept: Computer Science | Publications: 5
   Calculated Pay (Lecturer): GHS 8500.00

ID: ADM-202 | Name: Abena Osei | Role: Administrator | Basic Salary: GHS 4500.00 | Office: Registry | Allowance: GHS 800.00
   Calculated Pay (Administrator): GHS 5300.00

--- 2. Compile-Time Polymorphism (Method Overloading) ---
Base Pay calculatePay(): GHS 3000.00
With Bonus calculatePay(500.0): GHS 3500.00
With Bonus & 15% Tax calculatePay(500.0, 0.15): GHS 2975.00
```

### Question 4: Abstraction

```text
=== QUESTION 4: STUDENT NOTIFICATION ABSTRACTION TEST ===

--- 1. Broadcasting Notifications ---
Recipient: michelle@st.ug.edu.gh | Message: "DCIT 201 Assignment 1 is due next week." | Type: Email | Subject: Assignment Reminder
   [EMAIL SENT] To: michelle@st.ug.edu.gh | Subject: Assignment Reminder | Message: "DCIT 201 Assignment 1 is due next week."

Recipient: Kofi Mensah | Message: "Your library book is overdue." | Type: SMS | Phone: 0240001122
   [SMS SENT] To: Kofi Mensah (0240001122) | Message: "Your library book is overdue."

Recipient: Ama Osei | Message: "New grade posted for DCIT 201." | Type: App Push | Token: TOK-99887766
   [PUSH NOTIFICATION SENT] To: Ama Osei | Token: TOK-99887766 | Message: "New grade posted for DCIT 201."

--- 2. Scheduling Schedulable Notifications ---
   [EMAIL SCHEDULED] Email to michelle@st.ug.edu.gh scheduled for 2027-01-15 09:00 AM
   [SMS SCHEDULED] SMS to Kofi Mensah (0240001122) scheduled for 2027-01-15 09:00 AM
   [NOT SCHEDULABLE] AppPushNotification notification for Ama Osei does not support scheduling.
```

## 5. Theoretical Questions

### Question 1: Encapsulation

**1. Why did I not include `setBalance()` and `getPin()` methods in the MoMoWallet class?**

I did not include a `setBalance()` method because the balance should only change through methods such as `deposit()`, `withdraw()` and `transfer()`. These methods check whether a transaction is valid before changing the balance. A setter could allow someone to change the balance directly without following these checks.

I also left out `getPin()` because the PIN should remain private. Other classes do not need to see the actual PIN. They only need to provide a PIN for the wallet to check.

**2. What could happen if the `balance` field were public?**

If the balance were public, other classes could change it directly without using the wallet's methods. This could lead to incorrect balances, including negative balances. It could also allow users to bypass withdrawal limits and PIN checks. In addition, such changes would not be recorded in the transaction history.

### Question 2: Inheritance

**1. Draw the inheritance hierarchy for the vehicle classes.**

The inheritance structure is:

```text
              Vehicle (Superclass)
             /        |        \
        Trotro      Taxi     IntercityBus
                                  |
                                VipBus
```

`Trotro`, `Taxi` and `IntercityBus` inherit directly from `Vehicle`. `VipBus` inherits from `IntercityBus`, so it also indirectly inherits from `Vehicle`.

**2. What happened when I tried to override `getRegistrationNumber()` in `Taxi.java`? Why?**

The compiler produced an error because `getRegistrationNumber()` was declared as `final` in the `Vehicle` class.

In Java, a `final` method cannot be overridden by a subclass. This means that `Taxi` must use the method provided by `Vehicle` instead of creating its own version.

This helps keep the way vehicle registration numbers are accessed consistent across all vehicle types.

### Question 3: Polymorphism

**1. Explain the difference between compile-time and run-time polymorphism.**

Compile-time polymorphism happens through method overloading. In my `Employee` class, I created different versions of `calculatePay()` with different parameters. For example, one calculates the basic salary, another includes a bonus, and another also considers tax. Java determines which method to use based on the arguments provided.

Run-time polymorphism happens through method overriding. In my program, the `Employee` array contains different types of employees, including lecturers and administrators. Although they are stored as `Employee` references, Java calls the version of an overridden method that belongs to the actual object.

**2. Why does `getRole()` return a different role for each employee?**

This happens because of method overriding and run-time polymorphism. Each employee subclass provides its own version of `getRole()`. When the method is called, Java checks the actual type of the object and uses the corresponding method. That is why a lecturer returns "Lecturer" while an administrator returns "Administrator".

### Question 4: Abstraction

**1. What is the difference between an abstract class and an interface?**

An abstract class is useful when different classes share common properties and methods. In my program, the `Notification` class stores information such as the recipient and message. It also provides methods that its subclasses can use.

An interface describes a behaviour that a class agrees to provide. In my program, the `Schedulable` interface defines the `schedule()` method. Any class that implements it must provide its own version of that method.

Another difference is that a Java class can extend only one class, but it can implement multiple interfaces.

**2. Why does `AppPushNotification` not implement the `Schedulable` interface?**

I left out `Schedulable` from `AppPushNotification` because push notifications in my program are designed for immediate delivery and do not support scheduling.

Not every notification type needs to have the same abilities. By implementing `Schedulable` only in the classes that support scheduling, I can check which notifications have that ability before trying to schedule them.

## 6. AI Tool Usage Declaration

I used AI tools (ChatGPT and Gemini Notebook) to clarify Java and Object-Oriented Programming concepts, understand compiler error messages, and organise some of the theoretical explanations. I wrote and tested the Java source code and test classes myself.