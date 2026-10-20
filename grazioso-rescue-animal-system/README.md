# Grazioso Salvare Rescue Animal System

A Java console application that manages the intake and reservation of search-and-rescue animals (dogs and monkeys) for Grazioso Salvare, a fictional company that trains animals for rescue work.

## Features
- Menu-driven interface for intake, reservation and reporting
- Intake of new dogs and monkeys, with checks for duplicate names and invalid species
- Reserves an available animal by type and service country
- Reports listing all dogs, all monkeys, or every animal that is in service and not reserved

## Design
| Class | Role |
|---|---|
| `RescueAnimal` | Base class holding the attributes every rescue animal shares (name, training status, acquisition details, reservation state, service country) |
| `Dog` | Subclass of `RescueAnimal` that adds breed |
| `Monkey` | Subclass of `RescueAnimal` that adds species and body measurements |
| `Driver` | Program entry point: holds the animal lists, runs the menu loop and validates input |

## Skills demonstrated
Object-oriented programming in Java: inheritance, encapsulation with getters and setters, `ArrayList` collections, and input validation with `Scanner`.

## Run it
```bash
cd src
javac *.java
java Driver
```

---
Completed for IT 145: Foundation in Application Development at Southern New Hampshire University.
