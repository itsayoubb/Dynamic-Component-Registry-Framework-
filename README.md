# Dynamic-Component-Registry-Framework

## Project Overview
The **Dynamic-Component-Registry-Framework** is a console-based Java application designed to simulate and manage distinct interactive components (entities) within a controlled runtime environment. This project serves as a comprehensive demonstration of core Object-Oriented Programming (OOP) principles, structured architecture, and robust runtime exception handling. 

Developed as a foundational computer science submission, the system utilizes an abstract architecture to register and manage diverse component sub-types (Warriors and Mages) uniformly through polymorphism, while maintaining strict data isolation through encapsulation.

---

## Technical Specifications & OOP Rubric Mapping

This project explicitly satisfies and demonstrates the following structural and algorithmic requirements:

| Objective / Topic | Implementation Details in Code |
| :--- | :--- |
| **📌 Abstraction** | Defined via the `GameCharacter` abstract class, which establishes the foundational blueprint and mandates the implementation of the abstract method `executeAction()`. |
| **📌 Encapsulation** | Enforced across all components using `private` state variables. Access and mutations are safely gated via public getter and setter methods containing validation logic. |
| **📌 Inheritance** | Demonstrated by the `Warrior` and `Mage` subclasses extending (`extends`) the core `GameCharacter` superclass. |
| **📌 Method Overriding** | Subclasses implement custom behaviors for the inherited `executeAction()` method, decorated with the `@Override` annotation. |
| **📌 Polymorphism** | Executed in the runtime engine by storing different subclass objects inside a unified parent-type collection and dynamically invoking overridden behavior at runtime. |
| **📌 Packages** | Explicitly decoupled into a logical three-tier architecture: `management.core`, `management.entities`, and `management.app`. |
| **📌 Access Modifiers** | Strategic implementation of `private` (internal state isolation), `protected` (subclass field access), and `public` (global interface visibility). |
| **📌 Collections (ArrayList)** | Utilizes a dynamic `ArrayList<GameCharacter>` to act as the primary, scalable registry for active components. |
| **📌 User Input (Scanner)** | Integrates `java.util.Scanner` to parse user choices through the command-line interface dynamically. |
| **📌 Exception Handling** | Wrapped in a robust `try-catch` block inside the application lifecycle loop to intercept and recover from `InputMismatchException` and `IndexOutOfBoundsException`. |

---

## Project Structure

```text
src/
└── management/
    ├── core/
    │   └── GameCharacter.java         # Abstract base class & state encapsulation
    ├── 
    │   ├── Warrior.java               # Inherited subclass overriding physical actions
    │   └── Mage.java                  # Inherited subclass overriding arcane actions
    └── 
        └── MainApplication.java       # Runtime registry engine, Scanner, & Try-Catch