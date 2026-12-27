# DCIT 201: Programming I - OOP in Java

- **Name:** Samuel osei
- **Student ID:** 22467897
- **Repository:** https://github.com/oseies3646-stack/dcit201-assignment1-java-22467897.git

## How to run each question

Each question is in its own folder. There are no `package` statements, so you can compile and run each one separately. I used JDK 21 (the `instanceof` pattern matching in Q3 and Q4 needs Java 16+).

| Question | Commands |
|---|---|
| Q1 Encapsulation | `cd q1-encapsulation` then `javac *.java` then `java WalletTest` |
| Q2 Inheritance | `cd q2-inheritance` then `javac *.java` then `java VehicleTest` |
| Q3 Polymorphism | `cd q3-polymorphism` then `javac *.java` then `java PayrollTest` |
| Q4 Abstraction | `cd q4-abstraction` then `javac *.java` then `java NotificationTest` |

---

## Question 1: Encapsulation (Mobile Money Wallet)

### Output

```text
Created: Abena Serwaa (024****567): GHS 0.00
Created: Kojo Danquah (055****543): GHS 0.00

--- Deposits ---
Deposit 8000 into Abena (valid): true
Deposit -50 into Abena (invalid): false
Deposit 0 into Abena (invalid): false
Abena balance: 8000.0

--- Withdrawals ---
Withdraw 100 with wrong PIN: false
Withdraw 500 with correct PIN: true
Withdraw 0 with correct PIN: false
Abena balance: 7500.0

--- Transfer ---
Abena -> Kojo 1000 (valid): true
Abena -> Kojo 100 with wrong PIN: false
Abena -> null: false
Abena -> Abena (same wallet): false
Abena: Abena Serwaa (024****567): GHS 6500.00
Kojo: Kojo Danquah (055****543): GHS 1000.00

--- Larger than balance ---
Kojo withdraws 5000 (balance is 1000): false

--- Daily limit (GHS 5000.0) ---
Withdraw 3000 (total 4500, allowed): true
Withdraw 600 (total 5100, breaks limit): false
Withdraw 500 (total 5000, exactly the limit): true
Withdraw 1 more (over the limit): false
Abena balance: 3000.0

--- PIN change ---
Change PIN with wrong old PIN: false
Change PIN to 'abcd' (not digits): false
Change PIN to '12' (too short): false
Change PIN 1234 -> 5678: true
Abena withdraws 10 with old PIN 1234: false
Abena transfers 10 to Kojo with old PIN: false
Abena transfers 10 to Kojo with new PIN: false (daily limit already used, so it fails)

--- Invalid wallets are rejected ---
Caught (phone=12345, pin=1234): Phone number must be 10 digits starting with 0.
Caught (phone=1234567890, pin=1234): Phone number must be 10 digits starting with 0.
Caught (phone=02412345ab, pin=1234): Phone number must be 10 digits starting with 0.
Caught (phone=0241234567, pin=12345): PIN must be exactly 4 digits.
Caught (phone=0241234567, pin=12a4): PIN must be exactly 4 digits.

--- Final state ---
Abena Serwaa (024****567): GHS 3000.00  | transactions: 5
Kojo Danquah (055****543): GHS 1000.00  | transactions: 1
```

### Why no `setBalance()` and no `getPin()`?

I did not add `setBalance()` because the balance should only change through methods that check the rules. If `setBalance()` existed, any class could call `wallet.setBalance(1000000)` and skip the PIN check, the daily limit, and even the check for a negative amount. Those methods also update the transaction count, so a setter could leave the count wrong.

I did not add `getPin()` because the PIN is private on purpose. If another class could read it, it could withdraw money or change the PIN without going through `pinMatches()` inside the class.

If `balance` were `public`, someone could just write `wallet.balance = 999999;` or `wallet.balance = -50;`. That would bypass all the checks in `deposit()`, `withdraw()` and `transfer()`. The wallet could end up with an invalid balance, and the transaction count would not match what really happened. So I only provide `getBalance()` for reading, and the balance changes only inside the class.

---

## Question 2: Inheritance (Transport Fares)

### Output

```text
Trip distance: 20.0 km

Vehicle
  Reg: GR-1234-24 | Capacity: 15
  Fare for 20 km: GHS 35.00

Trotro
  Reg: GW-5521-23 | Capacity: 18 | Route: Circle - Madina
  Fare for 20 km: GHS 19.00

Taxi
  Reg: GT-9087-22 | Capacity: 4 | A/C: No
  Fare for 20 km: GHS 40.00

Taxi
  Reg: GE-4410-25 | Capacity: 4 | A/C: Yes
  Fare for 20 km: GHS 48.00

IntercityBus
  Reg: AS-2210-24 | Capacity: 60 | Company: OA Travel
  Fare for 20 km: GHS 50.00

VipBus
  Reg: GN-7700-25 | Capacity: 45 | Company: VIP Jeoun | Wi-Fi: Yes
  Fare for 20 km: GHS 75.00

```

### Class hierarchy

```text
Vehicle
|-- Trotro
|-- Taxi
`-- IntercityBus
    `-- VipBus
```

### Overriding `getRegistrationNumber()` in `Taxi`

I added this to `Taxi` in a temporary copy (not in the submitted code):

```java
@Override
public String getRegistrationNumber() {
    return "FAKE";
}
```

Compiler error:

```text
Taxi.java:19: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

**Explanation:** I declared `getRegistrationNumber()` as `final` in `Vehicle`. That stops any subclass from overriding it, so the compiler gives the error above. I did this because a vehicle's registration number should never change.

---

## Question 3: Polymorphism (Staff Payroll)

### Output

```text
=== Staff ===
[S001] Dr. Afia Boateng | Role: Salaried | Pay: GHS 6000.00
[H002] Kofi Mensah | Role: Hourly | Pay: GHS 4750.00
[C003] Adjoa Owusu | Role: Commission | Pay: GHS 4500.00
[I004] Kwesi Osei | Role: Intern | Pay: GHS 1200.00

=== Total payroll: GHS 16450.00 ===

=== Bonus for Kofi Mensah ===
Default bonus (10%): GHS 475.00
Bonus at 15%:        GHS 712.50

=== describe() ===
Dr. Afia Boateng is on a fixed amount.
Kofi Mensah worked 180.0 hours.
Adjoa Owusu sold GHS 50000.00.
Kwesi Osei is on a fixed amount.

=== Extra check: exactly 160 hours ===
[H099] Boundary Case | Role: Hourly | Pay: GHS 4000.00
```

### Compile-time vs run-time polymorphism

**Compile-time polymorphism (overloading):** In `Payroll` I wrote two `calculateBonus` methods with the same name but different parameters: `calculateBonus(Employee e)` and `calculateBonus(Employee e, double percent)`. The compiler picks the right one from the arguments I pass.

**Run-time polymorphism (overriding):** `calculatePay()` and `getRole()` are overridden in the subclasses. When `totalPayroll()` or `toString()` calls `e.calculatePay()` or `e.getRole()`, Java checks the real object inside `e` at run time and runs that subclass's version.

`describe()` is not an override. I use `instanceof` pattern matching there because I need data that only some subclasses have, such as hours worked or sales total.

**Why each employee prints the correct role with `Employee[]`:** The array is declared as `Employee[]`, but each slot holds an actual subclass object, like `HourlyEmployee` or `Intern`. When `getRole()` is called, Java looks at the object's real class, not the array's type. That is why the output shows Salaried, Hourly, Commission and Intern.

---

## Question 4: Abstraction (Student Notification Service)

### Output

```text
Long SMS length: 321 characters

=== sendAll() ===
SENT [SMS] to 0241234567 | "Lectures resume on Monday." | Cost: GHS 0.05
SENT [SMS] to 0551112222 | "Dear student, the end of semes..." | Cost: GHS 0.15
FAILED [SMS]: invalid recipient '12345'
SENT [Email] to student@ug.edu.gh | "Your results are ready." | Cost: GHS 0.00
FAILED [Email]: invalid recipient 'student-at-ug'
SENT [Push] to tok_abc123xyz789 | "Class moved to Room 4." | Cost: GHS 0.00
FAILED [Push]: invalid recipient 'tok_short'

Total cost of valid notifications: GHS 0.20

=== scheduleAll("2026-12-22 08:00") ===
SMS to 0241234567 scheduled for 2026-12-22 08:00
SMS to 0551112222 scheduled for 2026-12-22 08:00
Skipped SMS to 12345 (invalid recipient)
Email to student@ug.edu.gh scheduled for 2026-12-22 08:00
Skipped Email to student-at-ug (invalid recipient)
Skipped Push to tok_abc123xyz789 (not schedulable)
Skipped Push to tok_short (invalid recipient)
Scheduled: 3
```

### Trying `new Notification(...)`

I tried this in `main` in a temporary test file (not in the submitted code):

```java
Notification n = new Notification("0241234567", "Hello");
```

Compiler error:

```text
BadTest.java:3: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hello");
                         ^
1 error
```

**Explanation:** `Notification` is abstract and has abstract methods with no bodies, so it is incomplete. Java will not let me create an object from it. I can only create objects of the concrete subclasses `SmsNotification`, `EmailNotification` and `PushNotification`. I can still use `Notification` as a type, which is how `NotificationService` keeps all three in one `List<Notification>`.

### Why `Notification` is an abstract class and `Schedulable` is an interface

I made `Notification` an abstract class because every notification shares the same data (`recipient` and `message`) and the same `send()` method. Only `getChannel()`, `isValidRecipient()` and `getCost()` are different for each channel, so I left those abstract for the subclasses to fill in.

I made `Schedulable` an interface because it only describes one ability: being able to be scheduled. It does not need fields or shared code. A class can only extend one class, but it can implement an interface, so `SmsNotification` and `EmailNotification` can implement `Schedulable` while `PushNotification` does not.

---

## Use of AI tools

I used Claude to help me understand some errors, check my work against the assignment requirements, and simplify some parts of the code and README. I still reviewed the code and made sure I understood what it does before submitting it.
