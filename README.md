Name : KELVIN TWENEBOAH KODUA AYIMADU
Student ID: 22489833
Repository:dcit201-assignment1-java-22489833(https://github.com/tweneboahkoduakelvin18-cloud/dcit201-assignment1-java-22489833)



 1. HOW TO RUN

Navigate into each question folder, compile the Java files, and run the corresponding test class.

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



 2. PROGRAM OUTPUTS

Question 1: Encapsulation — WalletTest

Valid Deposit:
true

Invalid Deposit:
false

Withdrawal with Wrong PIN:
PIN does not match
false

Successful Withdrawal:
true

Transfer Between Wallets:
true

Withdrawal Larger Than Balance:
false

Withdrawal Above Daily Limit:
false

PIN Change:
true

Invalid Phone Number:
Exception caught: Invalid phone number.

FINAL WALLET DETAILS
Ama Mensah (024****567):GHS 6200.00
John Mensah (055****567):GHS 300.00



Question 2: Inheritance — VehicleTest

Reg: GR-6747-27 | Capacity: 4.|
Fare for 20 km:GHS 40.0
------------------------------------------------------------------------------
Reg: GR-7577-25 | Capacity: 20.| Route: Madina - Adenta.
Fare for 20 km:GHS 28.0
------------------------------------------------------------------------------
Reg: GR-8776-26 | Capacity: 4.| Air Conditioned: true.
Fare for 20 km:GHS 54.0
------------------------------------------------------------------------------
Reg: GR-3218-26  | Capacity: 40.| Company: STC.
Fare for 20 km:GHS 50.0
------------------------------------------------------------------------------
Reg: GR-5355-26 | Capacity: 60.| Company: KTK Transports. | Wifi: true.
Fare for 20 km:GHS 120.0
------------------------------------------------------------------------------


Question 3: Polymorphism — PayrollTest


STAFF PAYROLL DETAILS
Staff ID: 22478738| Name: Kwame Excell| Role: Salaried| Pay: GHS 5000.00
---------------------------------------------------------------------
Staff ID: 22478739| Name: Ama Fosuwaa| Role: Hourly| Pay: GHS 15200.00
--------------------------------------------------------------------- 
Staff ID: 22478740| Name: Kofi Adu| Role: Commission| Pay: GHS 107000.00
---------------------------------------------------------------------
Staff ID: 22478741| Name: Akosua Mansah| Role: Intern| Pay: GHS 1200.00
---------------------------------------------------------------------
Total Payroll: GHS 128400.00

BONUS CALCULATIONS
10% Bonus: GHS 500.0
20% Bonus: GHS 1000.0

EMPLOYEE DESCRIPTIONS
Kwame Excell is on a fixed salary of GHS 5000.0
Ama Fosuwaa worked 180.0 hours
Kofi Adu sold GHS10.5
Akosua Mansah is on a fixed stipend of GHS 1200.0


 Question 4: Abstraction — NotificationTest


===== SENDING NOTIFICATIONS =====
Channel: SMS, Recipient: 0241234567, Message: Welcome to the University of G..., Cost: GHS 0.05
----------------------------------------------------------------------------------------------------------
Channel: SMS, Recipient: 0201234567, Message: Welcome to the University of G..., Cost: GHS 0.1
----------------------------------------------------------------------------------------------------------
Invalid recipient
----------------------------------------------------------------------------------------------------------
Invalid recipient
----------------------------------------------------------------------------------------------------------
Invalid recipient
----------------------------------------------------------------------------------------------------------

===== SCHEDULING NOTIFICATIONS =====
SMS scheduled for 2026-12-28 10:00
SMS scheduled for 2026-12-28 10:00
SMS scheduled for 2026-12-28 10:00
Email scheduled for 2026-12-28 10:00




3. ANSWERS TO THE "IN YOUR README" QUESTIONS

 QUESTION 1: ENCAPSULATION

 Why is there no setBalance() method?

The setBalance() method is intentionally omitted to protect the wallet balance from being changed directly. Instead, the balance can only be modified through controlled methods such as deposit(), withdraw(), and transfer().

These methods validate transactions before changing the balance. This ensures that the wallet's rules and restrictions are followed.

Why is there no getPin() method?

The getPin() method is omitted to protect the user's PIN from being exposed. External classes should not be able to read the actual PIN. They should only be able to verify whether a supplied PIN is correct through an appropriate validation method.

What could go wrong if balance were public?

If the balance were declared public, other classes could modify it directly without following the wallet's validation rules.

For example, external code could:

- Set the balance to a negative amount.
- Add money without making a valid deposit.
- Bypass PIN verification.
- Bypass the daily withdrawal limit.
- Modify the balance without updating the transaction count.

Keeping the balance private protects the integrity and security of the wallet.


QUESTION 2: INHERITANCE

Vehicle Inheritance Hierarchy

The inheritance structure in the assignment is represented as follows:


             Vehicle
          ┌─────┼───────────┐
          ▼     ▼           ▼
       Trotro  Taxi    IntercityBus
                            │
                            ▼
                          VipBus

The Vehicle class serves as the parent class. The other vehicle classes inherit its common properties and methods.

VipBus inherits from IntercityBus, allowing it to reuse the features of the intercity bus while introducing additional features.

Compiler Error: getRegistrationNumber() in Taxi

The compiler error occurs because Taxi attempts to override the getRegistrationNumber() method inherited from Vehicle.
The method is declared final in the parent class.

Example compiler error:

Taxi.java:18: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber()
                  ^
  overridden method is final

1 error

Why does this error occur?

In Java, a method declared with the final keyword cannot be overridden by a subclass.

Therefore, because getRegistrationNumber() is declared final in Vehicle, the Taxi class cannot provide its own implementation of that method.

This restriction ensures that subclasses use the original implementation provided by the parent class.


QUESTION 3: POLYMORPHISM

Compile-time and Run-time Polymorphism

Polymorphism allows objects to behave differently depending on the method being called and the actual object involved.

There are two forms of polymorphism demonstrated in this assignment:

1. Compile-time Polymorphism

Compile-time polymorphism is demonstrated through method overloading in the Payroll class.

The calculateBonus() methods have the same name but accept different parameters. Java determines which method to execute based on the arguments supplied during the method call.

For example, one method calculates the default bonus, while another accepts a custom bonus percentage.

2. Run-time Polymorphism

Run-time polymorphism is demonstrated through method overriding in the employee subclasses.

The different employee classes provide their own implementations of methods such as calculatePay() and getRole().

Java determines which overridden method to execute at runtime based on the actual object being referenced.

Why does each employee print the correct role even though the array type is Employee?

Although the array is declared as an Employee array, it stores objects belonging to different subclasses, such as SalariedEmployee, HourlyEmployee, CommissionEmployee, and Intern.

When a method such as getRole() is called on an employee object, Java uses dynamic method dispatch to execute the overridden method belonging to the actual object.

Therefore, each employee displays the correct role even though the reference type is Employee.



QUESTION 4: ABSTRACTION

Compiler Error: Instantiating Notification

The compiler produces an error when an attempt is made to create an object directly from the Notification abstract class.

Example:

Notification test = new Notification();


Compiler error:


NotificationTest.java:29: error: Notification is abstract; cannot be instantiated
Notification notification=new Notification();
                            ^
1 error


Why does this error occur?

Notification is declared as an abstract class. Abstract classes cannot be instantiated directly.

This is because an abstract class can contain abstract methods that do not have complete implementations. Subclasses are expected to provide implementations for those methods.

Therefore, objects should be created from concrete subclasses such as SmsNotification, EmailNotification, or PushNotification.

Why is Notification an abstract class while Schedulable is an interface?

Notification is an abstract class because all notification types share common properties and behaviour.

For example, they share:

- The recipient.
- The message.
- Common notification logic through the send() method.

Using an abstract class allows these shared properties and methods to be defined once and inherited by the different notification subclasses.

Schedulable, on the other hand, is an interface because scheduling is an optional capability rather than a feature required by every notification type.

Only notification classes that support scheduling, such as SmsNotification and EmailNotification, implement the Schedulable interface.

PushNotification does not implement it because it does not support the scheduling functionality in this assignment.


4. AI TOOL DISCLOSURE

I used AI tools as a learning guide throughout this assignment. They helped me understand the workflow of the assignment, interpret the basic requirements, and identify what needed to be implemented in each question.

I also used AI to clarify certain programming concepts and implementation requirements, such as setting limits, declaring the necessary variables, handling errors and exceptions, and validating user inputs. Additionally, I used AI to review and evaluate my code to help me determine whether I was following the requirements correctly and implementing the concepts appropriately.

However, I did not rely on AI to generate the entire assignment for me or simply copy and paste the solutions. I used it mainly as a guide to improve my understanding and problem-solving skills. I wrote, compiled, tested, and reviewed the Java programs myself.



ithub.com/tweneboahkoduakelvin18-cloud/dcit201-assignment1-java-22489833.git

