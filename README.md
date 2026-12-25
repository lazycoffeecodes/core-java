# Core Java

**JavaSessions by LazyCoffeeCodes**

5 Sections • 36 Chapters • Project-Based Learning

---

## About This Course

A structured introduction to Java programming, covering the fundamentals of the language, object-oriented programming, string handling and the Java Collections Framework.

This repository contains the source code and practical examples accompanying the JavaSessions course by LazyCoffeeCodes.

Throughout the course, we explore how programming concepts translate into practical implementations, how different components of an application interact and how to approach problems through code.

No prior programming experience is required.

---

## What You'll Learn

- Understand the Java ecosystem and development environment.
- Translate requirements into programming logic.
- Work with variables, operators and control flow.
- Design applications using classes and objects.
- Apply object-oriented programming principles.
- Handle exceptions and unexpected application behaviour.
- Process and manipulate text.
- Organise and manage data using collections.
- Read, analyse and debug existing Java programs.
- Develop your own Java project.

---

## Course Roadmap

| Section | Topic | Chapters | Source Code |
|---------|-------|----------|-------------|
| 01 | A Beginner's Introduction to Java | 01–03 | Environment Setup |
| 02 | Java Basics | 04–12 | [Explore](./Section2_Java_Basics/) |
| 03 | Object-Oriented Programming | 13–27 | [Explore](./Section3_Object_Oriented_Programming/) |
| 04 | Java String Handling | 28–31 | [Explore](./Section4_Java_String_Handling/) |
| 05 | Java Collections Framework | 32–36 | [Explore](./Section5_Java_Collections_Framework/) |

---

## Course Curriculum

<details>
<summary><b>Section 01 — A Beginner's Introduction to Java</b></summary>

### Chapters 01–03

Understand Java, its ecosystem and the tools required to develop and execute Java applications.

| Chapter | Topic |
|---------|-------|
| 01 | What is Java? |
| 02 | Understanding Java Ecosystem — JDK, JRE & JVM |
| 03 | Setting Up Your Java Development Environment with IDEs |

</details>

<details>
<summary><b>Section 02 — Java Basics</b></summary>

### Chapters 04–12

Build a strong foundation in Java syntax, data representation, programming logic and execution flow.

| Chapter | Topic |
|---------|-------|
| 04 | Separators, Keywords & Escape Sequences |
| 05 | Data Types |
| 06 | Variables |
| 07 | Operators |
| 08 | Expressions |
| 09 | Conditional Statements |
| 10 | Looping Statements |
| 11 | Branching Statements |
| 12 | Arrays |

[View Source Code](./Section2_Java_Basics/)

</details>

<details>
<summary><b>Section 03 — Object-Oriented Programming</b></summary>

### Chapters 13–27

Explore how applications are structured using classes, objects and reusable components through practical banking examples.

| Chapter | Topic |
|---------|-------|
| 13 | Classes |
| 14 | Objects |
| 15 | Methods |
| 16 | Method Overloading |
| 17 | Constructors |
| 18 | Constructor Overloading |
| 19 | Inheritance |
| 20 | Method Overriding |
| 21 | Final Classes and Final Methods |
| 22 | Packages |
| 23 | Interfaces |
| 24 | Abstract Classes |
| 25 | Exception Handling |
| 26 | Enumerations |
| 27 | Type Wrappers, Autoboxing & Unboxing |

[View Source Code](./Section3_Object_Oriented_Programming/)

</details>

<details>
<summary><b>Section 04 — Java String Handling</b></summary>

### Chapters 28–31

Understand how Java represents, processes, manipulates and converts textual data.

| Chapter | Topic |
|---------|-------|
| 28 | Strings |
| 29 | Basic String Operations |
| 30 | StringBuilder and StringBuffer |
| 31 | String Conversion and String Encoding |

[View Source Code](./Section4_Java_String_Handling/)

</details>

<details>
<summary><b>Section 05 — Java Collections Framework</b></summary>

### Chapters 32–36

Learn how to organise, retrieve and process groups of objects using Java's Collections Framework.

| Chapter | Topic |
|---------|-------|
| 32 | Collections API |
| 33 | List Interface — ArrayList & LinkedList |
| 34 | Set Interface — HashSet & TreeSet |
| 35 | Map Interface — HashMap & TreeMap |
| 36 | Iterators and For-Each Loop |

[View Source Code](./Section5_Java_Collections_Framework/)

</details>

---

## Practical Project — Banking System

Throughout the course, we use a banking application to understand how individual Java concepts come together within a structured application.

As the requirements evolve, we introduce new features and explore the programming concepts required to implement them.

### Concepts in Practice

| Java Concept | Practical Application |
|--------------|-----------------------|
| Classes and Objects | Creating individual bank accounts |
| Methods | Deposits, withdrawals and balance enquiries |
| Method Overloading | Supporting different transaction inputs |
| Constructors | Initialising account information |
| Inheritance | Savings and checking accounts |
| Method Overriding | Account-specific behaviour |
| Packages | Organising application components |
| Interfaces | Payment processing services |
| Abstract Classes | Email and SMS notifications |
| Exception Handling | Handling insufficient funds |
| Enums | Defining transaction types |
| String Handling | Building transaction summaries |

### Project Extensions

Once you complete the course, try extending the banking application using the Collections Framework.

- **List** — Maintain transaction history.
- **Set** — Track unique account numbers.
- **Map** — Retrieve accounts using account numbers.
- **Iterator** — Traverse transaction records.
- **StringBuilder** — Generate account statements.

These examples are intended for educational purposes.

---

## Getting Started

### Prerequisites

- Java Development Kit (JDK)
- A Java-compatible IDE
- Git (optional)

### Development Environments

You can follow the course using any of the following:

- [IntelliJ IDEA](https://www.jetbrains.com/idea/)
- [Spring Tools for Eclipse](https://spring.io/tools)
- [Visual Studio Code](https://code.visualstudio.com/)
- [Eclipse IDE](https://www.eclipse.org/ide/)

### Step 1 — Download the Source Code

Select **Code → Download ZIP** from this repository.

Alternatively, copy the repository's HTTPS URL and clone it using Git.

### Step 2 — Verify Your Java Installation

Run the following commands in your terminal.

    java -version
    javac -version

### Step 3 — Open the Project

1. Open your preferred Java IDE.
2. Navigate to the relevant section.
3. Create or import the Java project.
4. Configure the JDK and source directory if required.
5. Locate the Java class containing the main method.
6. Run the program and review the output.

---

## How to Follow This Course

### 01 — Understand

Explore the concept, its purpose and the problem it helps solve.

### 02 — Observe

Follow the implementation and understand how each part of the code works.

### 03 — Implement

Write and execute the code independently.

### 04 — Experiment

Modify the inputs, change the requirements and observe the results.

### 05 — Analyse

Understand why the program behaves the way it does.

### 06 — Apply

Use the concepts you learn to develop your own Java project.

---

## Try It Yourself

Consider a bank account with the following information.

| Description | Amount |
|-------------|--------|
| Available Balance | 595 |
| Withdrawal Fee | 5 |
| Withdrawal Request A | 590 |
| Withdrawal Request B | 591 |

Assuming each request starts with the same available balance, which withdrawal will succeed?

<details>
<summary><b>Reveal the Answer</b></summary>

### Withdrawal Request A

- Requested Amount — 590
- Transaction Fee — 5
- Total Deduction — 595
- Remaining Balance — 0
- Status — Successful

### Withdrawal Request B

- Requested Amount — 591
- Transaction Fee — 5
- Total Required — 596
- Available Balance — 595
- Status — Insufficient Funds

The withdrawal amount and transaction fee must both be covered by the available balance.

</details>

---

## About LazyCoffeeCodes

LazyCoffeeCodes is a learning space dedicated to software development, programming concepts and practical implementations.

The objective is to make technical concepts easier to understand, encourage independent problem-solving and develop the ability to build applications from requirements.

Each session focuses on understanding a concept, exploring its implementation and applying it to a practical use case.

---

## Feedback and Suggestions

If you encounter an issue, notice an improvement or have a suggestion related to the examples, feel free to open an issue in this repository.

If you find this repository helpful, consider giving it a star.

---

**JavaSessions by LazyCoffeeCodes.**

*Keep learning. Keep growing.*