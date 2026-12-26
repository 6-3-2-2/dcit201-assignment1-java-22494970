DCIT 201 Assignment 1

1. Student Details

- Full Name: Michelle Dzidzor Borlor-Boatrie
- Student ID: 22494970

2. Repository Information

- GitHub Repository: https://github.com/6-3-2-2/dcit201-assignment1-java-22494970

3. Execution Instructions

Each question is contained in a separate folder and can be compiled and executed independently.

Question 1: Encapsulation

cd q1-encapsulation
javac *.java
java WalletTest

Question 2: Inheritance

cd q2-inheritance
javac *.java
java VehicleTest

Question 3: Polymorphism

cd q3-polymorphism
javac *.java
java PayrollTest

Question 4: Abstraction

cd q4-abstraction
javac *.java
java NotificationTest

4. Terminal Output Logs

To be added after completing and testing all four questions.

````markdown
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
````

5. Theoretical Questions

Answers to the theoretical questions for each of the four questions will be added as the assignment progresses.

```markdown
Question 1: Encapsulation

1. Why are 'setBalance()' and 'getPin()' omitted from 'MoMoWallet'?
- 'setBalance()' is omitted because an account balance must only change through authorized, validated transactions ('deposit', 'withdraw', and 'transfer'). Allowing a setter would enable external code to overwrite the balance to any arbitrary value without checking daily limits or incrementing transaction logs.
- 'getPin()' is omitted to adhere to the principle of least privilege and information hiding. Authentication PINs should never be directly accessible; outside caller code only needs to submit a candidate PIN to boolean verification methods like 'withdraw()' or 'changePin()'.

2. What security and integrity risks would occur if the 'balance' field were declared 'public'?
- Loss of Data Integrity: Any external class could modify 'balance' directly, potentially setting it to negative amounts or wiping funds without validation.
- Bypassing Business Rules: Direct modifications would bypass daily withdrawal limits ('DAILY_LIMIT') and PIN checks.
- Audit Failure: Monetary changes would occur silently without updating 'transactionCount' or 'withdrawnToday'.
```

6. AI Tool Usage Declaration

I use ChatGPT and Notebook to clarify Java and Object-Oriented Programming concepts, understand compiler errors, and assist with conceptual questions. All Java code and test programs are written by me.