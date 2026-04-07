# Java Sports League OOP Project

A Java object-oriented programming project that models a sports league with teams, athletes, training strategies, and training equipment.

This project demonstrates core object-oriented design principles such as inheritance, polymorphism, and the Strategy design pattern.

The project was developed as part of a university assignment and received the highest possible grade (5 / full marks).

---

# Project Overview

The system models a sports league consisting of teams and athletes.  
Athletes can train using different strategies that influence their performance.

The project also introduces different types of training equipment with individual maintenance cost calculations.

The system focuses on clean domain modeling using Java object-oriented design.

---

# Key Concepts Demonstrated

Object-Oriented Programming (OOP)

- Classes and objects
- Inheritance
- Method overriding
- Polymorphism
- Aggregation / composition

Design Patterns

- Strategy Pattern for training strategies

Software Quality

- Unit testing
- Modular design
- Clean package structure

---

# Main Features

Sports League Management

- Manage multiple sports teams
- Track athletes belonging to teams

Athlete Performance

Athletes can train using different strategies:

- SpeedStrategy
- PowerStrategy
- BalancedStrategy

Each strategy influences the athlete’s performance rating.

Team Analysis

The system supports:

- listing teams without athletes
- finding the team with the lowest total performance rating
- calculating the mean performance rating of athletes

Training Equipment System

Different equipment types are modeled using inheritance:

- Pool
- Treadmill
- Weights

Each equipment type overrides the method that calculates maintenance costs.

---

# Project Structure

```

java-sports-league-oop/
├── .gitignore
├── LICENSE
├── README.md
├── Uml_and_description.pdf
│
└── F-SportsTeamAthlete/
    ├── build.xml
    ├── manifest.mf
    │
    ├── nbproject/
    │   ├── build-impl.xml
    │   ├── genfiles.properties
    │   ├── project.properties
    │   ├── project.xml
    │   │
    │   └── private/
    │       └── private.properties
    │
    ├── src/
    │   └── sportsteamathlete/
    │       ├── Athlete.java
    │       ├── BalancedStrategy.java
    │       ├── Equipment.java
    │       ├── Pool.java
    │       ├── PowerStrategy.java
    │       ├── SpeedStrategy.java
    │       ├── SportsLeague.java
    │       ├── SportsTeam.java
    │       ├── SportsTeamAthlete.java
    │       ├── TrainingStrategy.java
    │       ├── Treadmill.java
    │       └── Weights.java
    │
    └── test/
        └── sportsteamathlete/
            ├── SportsTeamAthleteBaseTest.java
            └── SportsTeamAthleteExtensionTest.java
```

---

# Technologies Used

Java  
JUnit (testing)  
Object-Oriented Design

---

# Running the Project

Compile the project using:

```

javac src/sportsteamathlete/*.java

```

Run the main program:

```

java sportsteamathlete.SportsTeamAthlete

```

---

# Running Tests

Tests are located in the `test` directory and verify both the base functionality and the extension requirements of the assignment.

# Author

Jafar Hasanli  
Computer Science Student  
Eötvös Loránd University (ELTE)