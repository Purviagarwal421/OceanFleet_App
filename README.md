# OceanFleet App

## Project Overview

OceanFleet is a Java-based vessel performance tracking
application developed as part of the BridgeLabz Training Program.

The application demonstrates Object-Oriented Programming
principles and Java Collections through a use-case-driven
development approach.

## Objectives

- Store and manage vessel performance records.
- Retrieve vessel details using a unique vessel ID.
- Identify vessels with the highest average speed.
- Handle multiple vessels sharing the highest speed.
- Implement a modular and reusable application using OOPS.

## Repository Structure

| Branch | Description |
| --- | --- |
| `main` | Project documentation |
| `develop` | Complete integrated application |
| `feature/uc1-create-vessel-model` | Vessel model class |
| `feature/uc2-store-vessel-records-using-list` | Store vessel records using List |
| `feature/uc3-retrieve-vessel-by-id` | Retrieve vessel details using ID |
| `feature/uc4-identify-high-performance-vessels` | Identify vessels with maximum speed |
| `feature/uc5-console-user-interface` | Console-based user interaction |
| `feature/uc6-refactor-using-oops` | Refactoring using OOPS principles |

## Use Cases Implemented

### UC1: Create Vessel Model

- Created the Vessel class with four private attributes.
- Implemented no-argument and parameterized constructors.
- Provided getters and setters.
- Applied encapsulation and JavaBeans conventions.

### UC2: Store Vessel Records Using List

- Created the VesselUtil class.
- Used List and ArrayList to store Vessel objects.
- Implemented addVesselPerformance().
- Maintained records in insertion order.

### UC3: Retrieve Vessel by ID

- Implemented getVesselById().
- Used linear search to retrieve vessel records.
- Implemented case-sensitive vessel ID comparison.
- Returned null when a vessel was not found.

### UC4: Identify High-Performance Vessels

- Implemented getHighPerformanceVessels().
- Identified the highest average speed.
- Returned all vessels sharing the maximum speed.
- Handled empty lists.

### UC5: Console User Interface

- Created the UserInterface class.
- Accepted vessel records using Scanner.
- Parsed colon-separated input using split().
- Retrieved vessel details and displayed high-performance vessels.

### UC6: Refactor Using OOPS Principles

- Separated model, utility and user interface responsibilities.
- Divided console operations into reusable methods.
- Applied abstraction, encapsulation and modularity.
- Improved readability and maintainability.
- Used try-with-resources for Scanner.

## Project Structure

```text
OceanFleet_App/
├── .gitignore
├── README.md
└── OceanFleet_app/
    └── src/
        └── main/
            └── java/
                ├── Vessel.java
                ├── VesselUtil.java
                └── UserInterface.java
```

The Java source files are available on the develop branch.

## Technologies Used

- Java
- IntelliJ IDEA
- Java Collections Framework
- Git
- GitHub

## Concepts Applied

- Classes and Objects
- Encapsulation
- Constructors
- Getters and Setters
- Abstraction
- List and ArrayList
- Generics
- Linear Search
- String Manipulation
- Console Input and Output
- Single Responsibility Principle
- Separation of Concerns
- Modularity and Reusability

## Sample Input and Output

### Test Case 1: Vessel Found

```text
Enter the number of vessels to be added
3
Enter vessel details
V001:Sea King:25.5:Cargo
V002:Ocean Star:18.0:Tanker
V003:Wave Rider:22.3:Cruise
Enter the Vessel Id to check speed
V001
V001 | Sea King | Cargo | 25.5 knots
High performance vessels are
V001 | Sea King | Cargo | 25.5 knots
```

### Test Case 2: Vessel Not Found and Multiple High-Performance Vessels

```text
Enter the number of vessels to be added
3
Enter vessel details
V001:Sea King:25.5:Cargo
V002:Ocean Star:18.0:Tanker
V003:Wave Rider:25.5:Cruise
Enter the Vessel Id to check speed
V004
Vessel Id V004 not found
High performance vessels are
V001 | Sea King | Cargo | 25.5 knots
V003 | Wave Rider | Cruise | 25.5 knots
```

## How to Run

1. Clone the repository.
2. Switch to the develop branch.
3. Open the project in IntelliJ IDEA.
4. Mark OceanFleet_app/src/main/java as the Sources Root.
5. Run UserInterface.java.
6. Enter vessel details in the specified format.

## Learning Outcomes

- Understood use-case-driven software development.
- Applied OOPS principles to a practical application.
- Implemented dynamic data storage using Java Collections.
- Practiced searching and filtering operations.
- Improved code organization through refactoring.
- Practiced Git branching, merging and version control.

## Author

Purvi Agarwal

BridgeLabz Java Training Program
