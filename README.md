# DCIT 201 – Assignment 1 (Java OOP)

- **Name:** Opoku Sampene Douglas
- **Student ID:** 22465582
- **Repository:** https://github.com/Douge-1905/dcit201-assignment1-java-22465582

## How to run

You need **JDK 17 or later** (Q3 and Q4 use pattern matching with `instanceof`).
Each question compiles and runs on its own. From the top folder of the repository:

```
cd q1-encapsulation
javac *.java
java WalletTest
```

```
cd q2-inheritance
javac *.java
java VehicleTest
```

```
cd q3-polymorphism
javac *.java
java PayrollTest
```

```
cd q4-abstraction
javac *.java
java NotificationTest
```

---

## Question 1: Encapsulation (Mobile Money Wallet)

### Output

```
Created: Ama Mensah (024****567): GHS 0.00
Created: Kofi Boateng (020****543): GHS 0.00

--- Deposits ---
[PASS] Ama deposits GHS 8000 (valid) -> true
[PASS] Ama deposits GHS -50 (invalid) -> false
[PASS] Ama deposits GHS 0 (invalid) -> false

--- Withdrawals ---
[PASS] Ama withdraws GHS 100 with wrong PIN -> false
[PASS] Ama withdraws GHS 500 with correct PIN -> true
[PASS] Ama withdraws GHS 0 -> false

--- Transfers ---
[PASS] Ama transfers GHS 1500 to Kofi -> true
[PASS] Ama transfers to null receiver -> false
[PASS] Ama transfers to her own wallet -> false
Ama: Ama Mensah (024****567): GHS 6000.00
Kofi: Kofi Boateng (020****543): GHS 1500.00

--- Balance and daily limit ---
[PASS] Kofi withdraws GHS 5000 (more than his balance) -> false
[PASS] Ama withdraws GHS 3500 (breaks daily limit) -> false

--- PIN change ---
[PASS] Ama changes PIN with wrong old PIN -> false
[PASS] Ama changes PIN to 'abcd' (not 4 digits) -> false
[PASS] Ama changes PIN from 1234 to 5678 -> true
[PASS] Ama withdraws GHS 100 with old PIN -> false
[PASS] Ama withdraws GHS 100 with new PIN -> true

--- Invalid constructor arguments ---
[PASS] Caught invalid phone number: Invalid phone number: must be 10 digits starting with 0
[PASS] Caught invalid PIN: Invalid PIN: must be exactly 4 digits

--- Final wallets ---
Ama Mensah (024****567): GHS 5900.00 | transactions: 4
Kofi Boateng (020****543): GHS 1500.00 | transactions: 1
```

### Why there is no setBalance() and no getPin()

The balance should only change because of a real event: a deposit, a withdrawal
or a transfer. Each of those methods checks the rules first (positive amount,
correct PIN, enough money, daily limit) and records the transaction. A
`setBalance()` method would let any code set the balance to any value, skipping
all of those checks and leaving no transaction record.

There is no `getPin()` because the PIN is a secret. The wallet never needs to
reveal it: other code only needs to *ask* whether a PIN is correct, and that
check happens inside `withdraw()`, `transfer()` and `changePin()`. A `getPin()`
would let any part of the program read the PIN and use it to take money.

### What could go wrong if balance were public

Any code could write `wallet.balance = 1000000;` to create money from nothing,
or `wallet.balance = -500;` to make the balance negative. Money could be taken
without the PIN, the daily limit would mean nothing, and `transactionCount`
would no longer match the real activity on the account. Because the field is
private, the class itself is the only place that can change it, so the rules
always apply.

---

## Question 2: Inheritance (Transport Fares)

### Output

```
Reg: GR-1234-24 | Capacity: 15
  Fare for 20 km: GHS 35.00
Reg: GT-5678-23 | Capacity: 15 | Type: Trotro | Route: Madina - Circle
  Fare for 20 km: GHS 19.00
Reg: AS-1111-22 | Capacity: 4 | Type: Taxi | A/C: No
  Fare for 20 km: GHS 40.00
Reg: AS-2222-24 | Capacity: 4 | Type: Taxi | A/C: Yes
  Fare for 20 km: GHS 48.00
Reg: GE-3333-21 | Capacity: 50 | Type: Intercity Bus | Company: STC
  Fare for 20 km: GHS 50.00
Reg: GN-4444-24 | Capacity: 45 | Type: Intercity Bus | Company: Golden Express | VIP | Wi-Fi: Yes
  Fare for 20 km: GHS 90.00
```

### Class hierarchy

```
                 Vehicle
        /       |        \
     Trotro    Taxi    IntercityBus
                            |
                          VipBus
```

### Trying to override getRegistrationNumber() in Taxi

I added this method to `Taxi.java`:

```java
@Override
public String getRegistrationNumber() {
    return "TAXI-" + super.getRegistrationNumber();
}
```

Compiler error:

```
Taxi.java:31: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

**Explanation:** `getRegistrationNumber()` is declared `final` in `Vehicle`.
A `final` method cannot be overridden by any subclass, so the compiler refuses
to compile `Taxi`. This guarantees that every vehicle reports its real
registration number, and no subclass can change or fake it. I removed the
method again after testing.

---

## Question 3: Polymorphism (Staff Payroll)

### Output

```
--- Staff ---
S001 | Kwame Asare | Salaried | GHS 4500.00
H002 | Efua Owusu | Hourly | GHS 4750.00
C003 | Yaw Darko | Commission | GHS 3500.00
I004 | Akosua Frimpong | Intern | GHS 1200.00

--- Overtime check ---
100 hours (no overtime): H005 | Kojo Mensah | Hourly | GHS 2500.00
180 hours (20 overtime): H002 | Efua Owusu | Hourly | GHS 4750.00

Total payroll: GHS 13950.00

--- Bonuses for Efua Owusu ---
Default bonus (10%): GHS 475.00
Custom bonus (15%): GHS 712.50

--- describe() ---
Kwame Asare is on a fixed amount of GHS 4500.00
Efua Owusu worked 180.0 hours
Yaw Darko sold GHS 30000.00
Akosua Frimpong is on a fixed amount of GHS 1200.00
```

### Compile-time and run-time polymorphism

**Compile-time polymorphism (method overloading):** `Payroll` has two methods
named `calculateBonus`: `calculateBonus(Employee e)` and
`calculateBonus(Employee e, double percent)`. The compiler chooses which one to
call from the number and types of the arguments, before the program runs.

**Run-time polymorphism (method overriding):** `calculatePay()` is overridden in
`HourlyEmployee` and `CommissionEmployee`, and `getRole()` is overridden in all
three subclasses. When `toString()`, `Payroll.totalPayroll()` or
`Payroll.calculateBonus()` call `e.calculatePay()` or `getRole()`, Java decides
*while the program is running* which version to use, based on the real type of
the object.

### Why each employee prints the correct role

The array is declared as `Employee[]`, but each element holds an object of its
real class (`HourlyEmployee`, `Intern`, etc.). Java uses **dynamic method
dispatch**: when an overridden method is called, the JVM looks at the actual
object, not the variable type, and runs that class's version. `toString()` in
`Employee` calls `getRole()` and `calculatePay()` instead of reading the fields,
so for an `Intern` object it runs `Intern.getRole()` and prints "Intern".

---

## Question 4: Abstraction (Student Notification Service)

### Output

```
Long SMS length: 196 characters

--- sendAll() ---
SENT [SMS] to 0241234567: "Your DCIT 201 lecture has move..." (cost GHS 0.05)
SENT [SMS] to 0201112222: "Reminder: Assignment 1 is due ..." (cost GHS 0.10)
SENT [Email] to student@st.ug.edu.gh: "Exam timetable is now availabl..." (cost GHS 0.00)
SENT [Push] to tok_abc123xyz789: "New grade posted for DCIT 201." (cost GHS 0.00)
FAILED [SMS] invalid recipient: 12345
FAILED [Email] invalid recipient: student.ug.edu.gh
FAILED [Push] invalid recipient: tok_short
Total cost: GHS 0.15

--- scheduleAll() ---
SMS to 0241234567 scheduled for 2027-01-10 08:00
SMS to 0201112222 scheduled for 2027-01-10 08:00
Email to student@st.ug.edu.gh scheduled for 2027-01-10 08:00
Skipped [Push] tok_abc123xyz789: cannot be scheduled
Skipped [SMS] 12345: invalid recipient
Skipped [Email] student.ug.edu.gh: invalid recipient
Skipped [Push] tok_short: invalid recipient
```

### Trying new Notification(...)

I uncommented this line at the end of `main` in `NotificationTest.java`:

```java
Notification n = new Notification("0241234567", "Hi");
```

Compiler error:

```
NotificationTest.java:31: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hi");
                         ^
1 error
```

**Explanation:** `Notification` is declared `abstract`, and it has abstract
methods (`getChannel()`, `isValidRecipient()`, `getCost()`) with no body. If
Java allowed `new Notification(...)`, calling `send()` on it would try to run
methods that do not exist. So an abstract class can only be used as a type
(for example `List<Notification>`) or extended; you must create a concrete
subclass such as `SmsNotification`.

### Why Notification is an abstract class but Schedulable is an interface

`Notification` is the general idea of *what every notification is*. All of them
share real state (`recipient` and `message`) and real code (the constructor,
the getters and the `final send()` method). An abstract class can hold fields,
constructors and finished methods as well as abstract ones, so it fits here.

`Schedulable` is only an *extra ability* that some notifications have: SMS and
email can be scheduled, push cannot. It has no shared state, just one method
that any class can promise to provide. A Java class can extend only one class
but implement many interfaces, so making it an interface lets
`SmsNotification` extend `Notification` *and* be `Schedulable` at the same time.

---

## Use of AI tools

Our lecturer allowed the use of AI for this assignment because of the time
available. I used Claude (Anthropic) to generate the code for all four
questions and a draft of this README. Claude also compiled and ran the code
with JDK 21 to produce the output and compiler errors shown above. I have read
through all of the code and made sure I can explain every line.
