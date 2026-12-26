# DCIT 201 Assignment 1 - Java

- Name: DJANGMATEY RAPHAEL KOFI
- Student ID: 22446517
- Repository: https://github.com/classic-rd/dcit201-assignment1-java-22446517

## Question 1

Run:

```
cd q1-encapsulation
javac *.java
java WalletTest
```

Output:

```
Deposit 10000: true
Deposit -50: false
Withdraw with wrong PIN: false
Withdraw 500: true
Transfer 1000 to Kofi: true
Transfer to null: false
Transfer to same wallet: false
Kofi withdraws more than balance: false
Ama breaks daily limit (4000 more): false
Change PIN with wrong old PIN: false
Change PIN to 12: false
Change PIN to 4321: true
Invalid phone caught: Phone number must be 10 digits starting with 0
Invalid PIN caught: PIN must be exactly 4 digits
Ama transactions: 3
Ama Mensah (024****567): GHS 8500.00
Kofi Boateng (020****543): GHS 1000.00
```

### In your README
There is no setBalance() because the balance should only change through deposit(), withdraw() and transfer(), which check the rules. There is no getPin() because the PIN is secret; the class only needs to check whether a given PIN matches. If balance were public, any code could set it to any value, including a negative one, skipping the PIN check, the daily limit and the transaction count.

## Question 2

Run:

```
cd q2-inheritance
javac *.java
java VehicleTest
```

Output:

```
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 19.00
Reg: GW-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00
Reg: AS-2222-22 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 50.00
Reg: GT-9999-25 | Capacity: 40 | Company: VIP | Wi-Fi: Yes
Fare for 20 km: GHS 75.00
```

### Class hierarchy
```
Vehicle
|-- Trotro
|-- Taxi
|-- IntercityBus
    |-- VipBus
```

### Overriding getRegistrationNumber() in Taxi
```
Taxi.java:24: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```
getRegistrationNumber() is declared final in Vehicle, so no subclass is allowed to replace it. This guarantees every vehicle reports its registration number the same way. I removed the method after testing.

## Question 3

Run:

```
cd q3-polymorphism
javac *.java
java PayrollTest
```

Output:

```
E001 | Akosua Owusu | Salaried | GHS 4000.00
E002 | Yaw Darko | Hourly | GHS 4375.00
E003 | Efua Asante | Commission | GHS 3500.00
E004 | Kwame Nti | Intern | GHS 1200.00
Total payroll: GHS 13075.00
Default bonus: GHS 400.00
15% bonus: GHS 600.00
Akosua Owusu is on a fixed amount
Yaw Darko worked 170.0 hours
Efua Asante sold GHS 30000.00
Kwame Nti is on a fixed amount
```

### In your README
Compile-time polymorphism: the two overloaded calculateBonus methods in Payroll. The compiler picks one based on the arguments.

Run-time polymorphism: the overridden calculatePay() and getRole() methods, called in toString() and totalPayroll().

The array type is Employee[], but each element is still an object of its own class. Java chooses the overridden method using the actual object while the program runs, so each employee shows the correct role.

## Question 4

Run:

```
cd q4-abstraction
javac *.java
java NotificationTest
```

Output:

```
SMS to 0241234567: Lectures start on Monday. (cost GHS 0.05)
SMS to 0209876543: Reminder: Reminder: Reminder: ... (cost GHS 0.10)
Email to ama@st.ug.edu.gh: Your results are now available... (cost GHS 0.00)
Push to tok_abc12345: New notice from the faculty. (cost GHS 0.00)
FAILED: invalid Email recipient kofi.example.com
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-11 08:00
SMS to 0209876543 scheduled for 2027-01-11 08:00
Email to ama@st.ug.edu.gh scheduled for 2027-01-11 08:00
```

### Trying new Notification(...)
```
NotificationTest.java:4: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("a", "b");
                         ^
1 error
```
Notification is abstract: it has methods with no body (getChannel, isValidRecipient, getCost), so Java does not allow an object to be made from it directly. I removed the line after testing.

### Abstract class or interface?
Notification is an abstract class because all notifications share fields, a constructor, getters and the same send() method. Schedulable is an interface because it only describes an ability that some notifications have (SMS and email) and others do not (push).

## Use of AI
I used Claude to help me write and understand a good portion the Java code, the test programs, the draft answers in this README and gave me the GitHub steps. TO ADD: I ran the almost all programs myself and reproduced both compiler errors.