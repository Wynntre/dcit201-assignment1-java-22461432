# dcit201-assignment1-java-22461432
# DCIT 201 Assignment 1

**Name:** Edem Wynn Ankora
**Student ID:** 22461432
**Repository:** https://github.com/Wynntre/dcit201-assignment1-java-22461432

## AI use
I used Claude (an AI tool) to help me debug the code specifically the polymorphismm files.

## Question 1

Run:

```
cd q1-encapsulation
javac *.java
java WalletTest
```

Output:

```
Valid deposit of 8000: true
Invalid deposit of -50: false
Withdraw with wrong PIN: false
Withdraw 500: true
Transfer 300 to Kofi: true
Transfer to null: false
Transfer to same wallet: false
Withdraw more than balance: false
Withdraw 4500 (breaks daily limit): false
Change PIN with wrong old PIN: false
Change PIN to 3 digits: false
Change PIN: true
Old PIN after change: false
New PIN after change: true
Caught: Phone number must be 10 digits starting with 0
Caught: PIN must be exactly 4 digits
Ama's transactions: 4
Ama Mensah (024****567): GHS 7190.00
Kofi Boateng (020****543): GHS 300.00
```

There is no `setBalance()` so the balance can only change through `deposit`, `withdraw` and `transfer`, which check the rules. There is no `getPin()` so other code cannot read the PIN; it can only be checked inside the class. If `balance` were public, any code could set it to any value, including a negative one, skipping the PIN check, daily limit and transaction count.

## Question 2

Run:

```
cd q2-inheritance
javac *.java
java VehicleTest
```

Output:

```
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Legon
Fare for 20 km: GHS 19.00
Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00
Reg: AS-2222-22 | Capacity: 50 | Company: STC
Fare for 20 km: GHS 70.00
Reg: GW-9999-25 | Capacity: 40 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 105.00
```

```
Vehicle
|-- Trotro
|-- Taxi
|-- IntercityBus
    |-- VipBus
```

Error when `Taxi` tries to override `getRegistrationNumber()`:

```
Taxi.java:22: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() { return "X"; }
                  ^
  overridden method is final
1 error
```

The method is declared `final` in `Vehicle`, so no subclass may override it.

## Question 3

Run:

```
cd q3-polymorphism
javac *.java
java PayrollTest
```

Output:

```
S001 | Akosua Owusu | Salaried | GHS 4000.00
H001 | Yaw Darko | Hourly | GHS 3500.00
C001 | Efua Sarpong | Commission | GHS 3000.00
I001 | Kwame Asante | Intern | GHS 1200.00
Total payroll: GHS 11700.00
Default bonus: GHS 400.00
15% bonus: GHS 600.00
Akosua Owusu is on a fixed amount
Yaw Darko worked 170.0 hours
Efua Sarpong sold GHS 30000.00
Kwame Asante is on a fixed amount
```

Compile-time polymorphism: the two overloaded `calculateBonus` methods. The compiler picks one from the arguments.

Run-time polymorphism: the overridden `calculatePay()` and `getRole()` methods. Java picks the version from the object's actual class while the program runs. So although the array type is `Employee[]`, calling `getRole()` in `toString()` on an `Intern` object runs `Intern`'s version.

## Question 4

Run:

```
cd q4-abstraction
javac *.java
java NotificationTest
```

Output:

```
SMS to 0241234567: Class is cancelled today. (GHS 0.05)
SMS to 0209876543: AAAAAAAAAAAAAAAAAAAAAAAAAAAAAA... (GHS 0.10)
Email to student@st.ug.edu.gh: Your DCIT 201 results have bee... (GHS 0.00)
Push to tok_abc12345: New notice from the faculty. (GHS 0.00)
FAILED: invalid Email recipient student.ug.edu.gh
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-11 08:00
SMS to 0209876543 scheduled for 2027-01-11 08:00
Email to student@st.ug.edu.gh scheduled for 2027-01-11 08:00
```

Error from `new Notification("a", "b")`:

```
NotificationTest.java:6: error: Notification is abstract; cannot be instantiated
        new Notification("a", "b");
        ^
1 error
```

`Notification` is abstract: some of its methods have no body, so Java does not allow an object of it.

`Notification` is an abstract class because all channels share fields, a constructor and the `send()` method. `Schedulable` is an interface because it only describes an ability that some channels have (SMS and email) and others do not (push).