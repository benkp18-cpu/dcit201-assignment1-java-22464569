DCIT 201 ASSIGNMENT 1
Object-Oriented Programming Principles in Java

Full Name: Ben Kpodo
Student ID: 22464569
GitHub Repository: https://github.com/benkp18-cpu/dcit201-assignment1-java-22464569

QUESTION 1: ENCAPSULATION
How to run

Open the q1-encapsulation folder in the terminal.

Compile the program:
javac MoMoWallet.java WalletTest.java

Run the test program:
java WalletTest

Program Output

Valid deposit: true
Invalid deposit: false
Wrong PIN withdrawal: false
Successful withdrawal: true
Successful transfer: true
Withdrawal larger than balance: false
Transfer to null receiver: false
Transfer to same wallet: false
Withdrawal exceeding daily limit: false
PIN changed: true
Withdrawal using new PIN: true
Invalid phone number caught: Phone number must be 10 digits starting with 0.

Final Wallet Details:
Ama Mensah (024****567): GHS 6400.00
Kofi Mensah (020****543): GHS 500.00
Ama's transactions: 5
Kofi's transactions: 1
Answers to the README Questions
Why does the class have no setBalance() and no getPin()?

The class does not have a setBalance() method because the balance should only be changed through deposit(), withdraw() and transfer(). These methods check the rules before allowing any changes. It also has no getPin() method because the PIN is confidential and should not be accessible from outside the class.

What could go wrong if balance were public?

If balance were public, anyone using the class could directly change it without following the wallet rules. For example, someone could increase the balance without depositing money or set it to a negative value. This would compromise the security and reliability of the wallet. Keeping balance private ensures encapsulation. 

 Question 2: Inheritance
 How to Run

Open the terminal and navigate to the q2-inheritance folder. Run the following commands:


javac *.java
java VehicleTest


Class Hierarchy

Vehicle
|---Trotro
|---Taxi
└── IntercityBus
    |--- VipBus

Attempting to Override a Final Method

An attempt was made to override the getRegistrationNumber() method in the Taxi subclass.

Compiler Error:

getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
overridden method is final

Explanation

The error occurs because getRegistrationNumber()` was declared as finalVehicle class. In Java, a final method cannot be overridden by subclasses. This ensures that the method retains its original implementation in the parent  in all subclasses.

Program Output

Reg: GR-1234-24 | Capacity: 15 | Route: Madina to Circle
Fare for 20 km: GHS 21.00
--------------------------------
Reg: GR-5678-24 | Capacity: 4 | A/C: true
Fare for 20 km: GHS 48.00
--------------------------------
Reg: GR-9012-24 | Capacity: 50 | Company: STC
Fare for 20 km: GHS 50.00
--------------------------------
Reg: GR-3456-24 | Capacity: 40 | Company: VIP Jeoun | Wi-Fi: true
Fare for 20 km: GHS 90.00
--------------------------------

Answers to the README Questions

1. Class Hierarchy

Vehicle is the parent class. Trotro, Taxi and IntercityBus extend Vehicle. VipBus extends IntercityBus. This allows the subclasses to reuse properties and methods from their parent classes.

2. Why can't getRegistrationNumber() be overridden in Taxi?

The getRegistrationNumber() method in Vehicle is declared as final. This means that subclasses cannot override it. If I try to override this method in Taxi, the compiler reports an error because Java does not allow a final method to be overridden.

Question 3: Polymorphism

Compilation and Execution

Open the q3-polymorphism folder in the terminal.

Compile the Java files:

javac Employee.java HourlyEmployee.java CommissionEmployee.java Intern.java Payroll.java EmployeeTest.java

Run the program:

java EmployeeTest


Program Output

Staff ID: EMP001 | Name: Ama Mensah | Role: Salaried | Pay: GHS 5000.00
Ama Mensah is a salaried employee.
--------------------------------
Staff ID: EMP002 | Name: Kofi Asare | Role: Hourly | Pay: GHS 4750.00
Kofi Asare worked 180.0 hours.
--------------------------------
Staff ID: EMP003 | Name: Akosua Boateng | Role: Commission | Pay: GHS 2500.00
Akosua Boateng made sales worth GHS 10000.00.
--------------------------------
Staff ID: EMP004 | Name: Yaw Owusu | Role: Intern | Pay: GHS 1200.00
Yaw Owusu receives a fixed monthly stipend.
--------------------------------
Total Payroll: GHS 13450.00
10% Bonus for Ama Mensah: GHS 500.00
15% Bonus for Kofi Asare: GHS 712.50

Compile Time and RunvTime Polymorphism

Compile-time polymorphism is demonstrated through the overloaded 'calculateBonus()' methods in the 'Payroll' class. One method calculates a 10% bonus by default, while the other accepts a percentage supplied by the user

Run-time polymorphism is demonstrated through method overriding in the employee subclasses. Each subclass provides its own implementation of methods such as 'calculatePay()' and 'getRole()'

Use of the Employee Array

The 'Employee[]' array stores objects of different employee subclasses. Although each object is referenced using the parent 'Employee' type, Java uses the actual object's overridden methods when the program runs. This allows each employee's correct role and pay to be displayed


Question 4: Abstraction

Compilation and Execution

Open the q4-abstraction folder in the terminal.

Compile the Java files:

javac *.java
java NotificationTest

Run the program:

java NotificationTest


Program Output


SENDING NOTIFICATIONS
--------------------------------
Sent via SMS to 0241234567 | Message: Your account has been credited... | Cost: GHS 0.05
Sent via Email to student@example.com | Message: This is an email notification. | Cost: GHS 0.00
Sent via Push Notification to tok_123456789 | Message: You have received a new notifi... | Cost: GHS 0.00
Failed: Invalid recipient - 1234567890
Sent via SMS to 0201234567 | Message: This is a longer SMS message u... | Cost: GHS 0.10
--------------------------------
Total Notification Cost: GHS 0.15

SCHEDULING NOTIFICATIONS
--------------------------------
SMS scheduled for 2026-12-28 10:00
Email scheduled for 2026-12-28 10:00
SMS scheduled for 2026-12-28 10:00

Attempting to create an object directly from the abstract 'Notification' class produces a compilation error because abstract classes cannot be instantiated directly.

Compiler Error:

Notification is abstract; cannot be instantiated

Difference Between an Abstract Class and an Interface

The 'Notification' abstract class provides common fields and methods shared by notification types, while the 'Schedulable' interface defines the scheduling behaviour that eligible notification classes must implement.

AI Usage

I used ChatGPT as a support tool while working on this assignment. I wrote the Java code myself. I used AI to understand how to compile and run my programs, identify and troubleshoot compiler errors, and understand why certain parts of my code were not working. AI provided explanations and guided me through resolving these issues. The implementation of the code was done by me.