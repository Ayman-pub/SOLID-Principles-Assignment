# SOLID Design Principles Practice - Assignment 2

**Student Name:** Ayman Rahman Bhuiyan  
**Student ID:** 2300421140  
**Program:** BSc in Software Engineering  
**Course Number:** SWE 4301  
**Course Name:** OOC II

A practice repository implementing SOLID principles with refactored code examples. Each module demonstrates proper application of a specific principle.

## SRP - Single Responsibility Principle

**Files:** AccountService.java, PrintStatementService.java, TransactionRepository.java, Clock.java, Console.java

**Implementation:** Separated account operations, statement printing, transaction storage, and output concerns into dedicated classes. Each class has one reason to change.

**Tests:** AccountServiceShould.java validates account functionality.

---

## OCP - Open/Closed Principle

**Files:** IPayAmount.java, Engineer.java, Manager.java, EmployeeShould.java

**Implementation:** Created IPayAmount interface for pay calculation. Engineer and Manager implement this interface with their specific logic. Adding new employee types requires no modification to existing code—only new class implementations.

**Tests:** Verify engineers receive salary only, managers receive salary + bonus.

---

## LSP - Liskov Substitution Principle

**Files:** Vehicle.java, PetrolCar.java, ElectricCar.java, FillingStation.java, VehicleShould.java, FillingStationShould.java

**Implementation:** Vehicle is an abstract base class with engine management methods and abstract ill(). Both PetrolCar and ElectricCar substitute seamlessly for Vehicle. FillingStation works with any Vehicle type without knowing specifics—true polymorphic behavior.

**Tests:** Verify engine control and that filling station can refuel both vehicle types interchangeably.

---

## ISP - Interface Segregation Principle

**Files:** Animal.java (anti-pattern example), Flyable.java, Barkable.java, Runnable.java, Bird.java, Dog.java, BirdShould.java, DogShould.java

**Implementation:** Demonstrates the problem of fat interfaces with the Animal interface containing fly(), run(), and bark() methods. The solution segregates these into smaller, focused interfaces: Flyable, Barkable, and Runnable. Bird implements Flyable and Runnable, while Dog implements Barkable and Runnable. Each class only depends on the methods it actually uses, avoiding forced implementation of irrelevant methods.

**Tests:** BirdShould and DogShould verify that each animal behaves correctly with only the capabilities they should have.

---

## DIP - Dependency Inversion Principle

**Files:** BirthdayGreeter.java, EmailSender.java, Email.java, Employee.java, EmployeeRepository.java, Clock.java, Sender.java, EmailService.java, ConsoleEmailService.java, BirthdayGreeterShould.java, EmployeeBuilder.java

**Implementation:** High-level BirthdayGreeter depends on abstractions (Sender, EmployeeRepository, Clock interfaces) rather than concrete classes. EmailSender delegates email sending to EmailService interface, allowing multiple implementations (ConsoleEmailService, SmtpEmailService, etc.). Dependencies injected via constructor, enabling easy testing and implementation switching.

**Tests:** BirthdayGreeterShould mocks all dependencies and verifies correct email service calls.
