# DCIT 201 Assignment 1 – Java OOP

- **Name:** Prince Theophilus Sarfo
- **Student ID:** 22470813
- **Repository:** https://github.com/ptsarfo/dcit201-assignment1-java-22470813

Each question is in its own folder and compiles and runs on its own (no package statements). Compiled `.class` files are ignored by `.gitignore`.

| Question | Folder | Main class |
|---|---|---|
| Q1 Encapsulation (Mobile Money Wallet) | `q1-encapsulation` | `WalletTest` |
| Q2 Inheritance (Transport Fares) | `q2-inheritance` | `VehicleTest` |
| Q3 Polymorphism (Staff Payroll) | `q3-polymorphism` | `PayrollTest` |
| Q4 Abstraction (Student Notification Service) | `q4-abstraction` | `NotificationTest` |

---

## Question 1: Encapsulation (Mobile Money Wallet)

### How to run
```
cd q1-encapsulation
javac *.java
java WalletTest
```

### Output
```
1. Valid deposit (6000): true
2. Invalid deposit (-50): false
3. Withdraw with wrong PIN: false
4. Withdraw with correct PIN: true
5. Transfer 500 to Kofi: true
6. More than balance: false
7. Over daily limit: false
8a. Change PIN: true
8b. Withdraw with new Pin: true
9. Invalid phone caught: Phone number must be 10 digits and must start with a 0
Ama Mensah (024****567): GHS 2400.00
Kofi Adjei (059****245): GHS 500.00
```

### Why there is no setBalance() and no getPin(), and what could go wrong if balance were public

**No setBalance():** the balance should only change through `deposit()`, `withdraw()` and `transfer()`, because each one checks the rules first (the amount must be positive, the PIN must be correct, there must be enough money, and the 5000 daily limit). A `setBalance()` would let anyone change the balance directly and skip every one of those rules.

**No getPin():** if someone could read another person's PIN, they could withdraw or transfer money from that person's wallet, or change the PIN and lock the owner out. The class only checks the PIN inside `withdraw()` and `changePin()`; it never shows it.

**If balance were public:** any code could write `wallet.balance = 1000000`, so people could have balances without depositing, or `wallet.balance = -500`, giving a negative balance. None of the rules in `deposit()` or `withdraw()` would run.

---

## Question 2: Inheritance (Transport Fares)

### How to run
```
cd q2-inheritance
javac *.java
java VehicleTest
```

### Output
```
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 21.00
Reg: GT-5678-23 | Capacity: 4 | A/C: true
Fare for 20 km: GHS 48.00
Reg: GW-2468-22 | Capacity: 50 | Company: STC
Fare for 20 km: GHS 60.00
Reg: GN-1357-24 | Capacity: 40 | Company: VIP Jeoun | Wi-Fi: true
Fare for 20 km: GHS 135.00
```

### Class hierarchy
```
                Vehicle
             /     |      \
        Trotro   Taxi   IntercityBus
                              |
                            VipBus
```

### Trying to override getRegistrationNumber() in Taxi
Compiler error:
```
Taxi.java:29: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

`getRegistrationNumber()` is marked `final` in `Vehicle`. `final` means the method cannot be overridden: a subclass like `Taxi` inherits it and can call it, but cannot change how it works, so the compiler stops `Taxi` from rewriting it. The company wants this so that no vehicle type can return a different registration number or a different format; every vehicle reports its registration number the same way.

---

## Question 3: Polymorphism (Staff Payroll)

### How to run
```
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Output
```
Staff ID: S001 | Name: Ama Mensah | Role: Salaried | Pay: 4000.0
Staff ID: S002 | Name: Kojo Banku | Role: Hourly | Pay: 4450.0
Staff ID: S003 | Name: Kweku Adjei | Role: Commission | Pay: 2400.0
Staff ID: S004 | Name: Afia Amponsah | Role: Intern | Pay: 1200.0
Total payroll: GHS 12050.0
10% bonus for Ama Mensah: GHS 400.0
15% bonus for Ama Mensah: GHS 600.0
Ama Mensah is on a fixed amount
Kojo Banku worked 172.0 hours
Kweku Adjei sold GHS 20000.0
Afia Amponsah is on a fixed amount
```

### Compile-time and run-time polymorphism

**Compile-time polymorphism:** the two overloaded `calculateBonus` methods in `Payroll`, `calculateBonus(Employee e)` and `calculateBonus(Employee e, double percent)`. They have the same name but different parameters, and the compiler picks which one to use from the arguments I pass, for example `calculateBonus(staff[0], 15)` uses the second one.

**Run-time polymorphism:** `calculatePay()` and `getRole()`, which `HourlyEmployee` and `CommissionEmployee` override (`Intern` overrides `getRole()`). `totalPayroll()` and `toString()` call these methods without knowing which kind of employee they have.

**Why each employee prints the correct role:** even though the array type is `Employee[]`, Java decides which `getRole()` and `calculatePay()` to run based on the real type of each object, the type it was created as with `new`, and it decides this while the program is running. Kojo was created with `new HourlyEmployee(...)`, so when `toString()` calls `getRole()`, `HourlyEmployee`'s version runs and prints "Hourly".

---

## Question 4: Abstraction (Student Notification Service)

### How to run
```
cd q4-abstraction
javac *.java
java NotificationTest
```

### Output
```
SMS to 0241234567: DCIT 201 lab moved to Friday 2... | cost GHS 0.05
Email to ama@ug.edu.gh: Your DCIT 201 assignment grade... | cost GHS 0.0
Push to tok_ab12cd34ef: Exam timetable updated | cost GHS 0.0
FAILED (Email): Invalid recipient kofi.ug.edu
SMS to 0201234567: Reminder: Reminder: Reminder: ... | cost GHS 0.1
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-10 08:00
Email to ama@ug.edu.gh scheduled for 2027-01-10 08:00
SMS to 0201234567 scheduled for 2027-01-10 08:00
```

### Trying new Notification(...) in main
Compiler error:
```
NotificationTest.java:9: error: Notification is abstract; cannot be instantiated
        Notification test = new Notification("0241234567", "Hello");
                            ^
1 error
```

`Notification` is an abstract class, which means it cannot be instantiated with the keyword `new` to create an object. Java refuses because, if a `Notification` object could be created, there would be no code in methods like `getCost()` for that object to run. We can only use `new` on classes that are not abstract, so instead we create `SmsNotification`, `EmailNotification` and `PushNotification` objects, which give each method a body.

### Why Notification is an abstract class while Schedulable is an interface

`Notification` is an abstract class because it describes what all notifications are. SMS, Email and Push are all types of notification, so they all extend `Notification`. `Notification` also contains real code that every notification shares: the `recipient` and `message` fields, the constructor, the getters and the `send()` method, so it is written once in the parent class. `Schedulable` is an interface because it is only for a specific group of notifications (SMS and Email, not Push), and those classes implement it. It contains no fields and no code, only the `schedule()` method that each of those classes must write for itself.

---

## Use of AI tools

I wrote and typed all the code myself. I used Claude (an AI assistant) to explain concepts such as `super`, interfaces, abstract classes, extending and implementing in one class, and `substring`, and for debugging: it explained my compiler errors and pointed out mistakes in my code. When I was stuck on a few individual lines, for example the `super(...)` call with 0 in `HourlyEmployee` and some of the validity checks in Q4, it showed me the line and I typed it in. My README answers are my own, with the wording tidied by Claude.
