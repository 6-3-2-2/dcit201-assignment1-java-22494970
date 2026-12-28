# DCIT 201 Assignment 1

## 1. Student Details

- **Full Name:** Michelle Dzidzor Borlor-Boatrie
- **Student ID:** 22494970

## 2. Repository Information

- **GitHub Repository:** https://github.com/6-3-2-2/dcit201-assignment1-java-22494970

## 3. Execution Instructions

Each question is contained in a separate folder and can be compiled and executed independently.

**Question 1: Encapsulation**
```bash
cd q1-encapsulation
javac *.java
java WalletTest
```

**Question 2: Inheritance**
```bash
cd q2-inheritance
javac *.java
java VehicleTest
```

**Question 3: Polymorphism**
```bash
cd q3-polymorphism
javac *.java
java PayrollTest
```

**Question 4: Abstraction**
```bash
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

### Questions 3 and 4

Terminal output logs will be added after completing and testing both questions.

## 5. Theoretical Questions

### Question 1: Encapsulation

**1. Why are `setBalance()` and `getPin()` omitted from `MoMoWallet`?**

- `setBalance()` is omitted because an account balance must only change through authorized, validated transactions (`deposit()`, `withdraw()`, and `transfer()`). Allowing a setter would enable external code to overwrite the balance to any arbitrary value without checking daily limits or incrementing transaction logs.
- `getPin()` is omitted to adhere to the principle of least privilege and information hiding. Authentication PINs should never be directly accessible; outside caller code only needs to submit a candidate PIN to boolean verification methods like `withdraw()` or `changePin()`.

**2. What security and integrity risks would occur if the `balance` field were declared `public`?**

- **Loss of Data Integrity:** Any external class could modify `balance` directly, potentially setting it to negative amounts or wiping funds without validation.
- **Bypassing Business Rules:** Direct modifications would bypass daily withdrawal limits (`DAILY_LIMIT`) and PIN checks.
- **Audit Failure:** Monetary changes would occur silently without updating `transactionCount` or `withdrawnToday`.

### Question 2: Inheritance

**1. Class Hierarchy Diagram**

```text
              Vehicle (Superclass)
             /        |        \
        Trotro      Taxi     IntercityBus
                                  |
                                VipBus
```

`Trotro`, `Taxi`, and `IntercityBus` are direct subclasses of `Vehicle`, while `VipBus` is an indirect subclass because it inherits from `IntercityBus`.

**2. Final Method Overriding Attempt and Explanation**

When attempting to override `getRegistrationNumber()` in `Taxi.java`, the following compilation error occurred:

```text
Taxi.java:25: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

**Explanation:**

Declaring `getRegistrationNumber()` as `final` in `Vehicle` forces all subclasses to inherit the exact implementation from the base class. Registration numbers are official, fixed vehicle identifiers; preventing method overriding guarantees that subclasses cannot alter, hide, or forge how vehicle registration data is retrieved.

### Questions 3 and 4

Theoretical answers for Polymorphism and Abstraction will be added as the assignment progresses.

## 6. AI Tool Usage Declaration

I use ChatGPT and Notebook to clarify Java and Object-Oriented Programming concepts, understand compiler errors, and assist with conceptual questions. All Java code and test programs are written by me.
