# Vehicle Management System (Assignment 2)

**Student:** Sarina Daiana  
**Group:** ST-2607

## A. Project Overview
This is a simple Java project for Assignment 2 that implements a Vehicle Management System. It shows how to use abstract classes, inheritance, method overriding, composition, and aggregation.

- **Abstraction:** `Vehicle` is an abstract class with abstract methods `startEngine()` and `stopEngine()`.
- **Inheritance:** `Car`, `Motorcycle`, and `Truck` extend `Vehicle`.
- **Composition & Aggregation:** Each vehicle has a `Driver`, and one driver (`Alex`) is assigned to both the car and the truck.

## B. Class Hierarchy
- **`Vehicle`** (abstract class): stores `brand`, `year` (`protected`), and `driver` (default access). Has `displayInfo()`, `startEngine()`, `stopEngine()`.
- **`Car`**: adds `doors` and `fuelType` (`private`). Overrides `startEngine()`, `stopEngine()`, and `displayInfo()`.
- **`Motorcycle`**: adds `hasSidecar` (`private`). Overrides `startEngine()`, `stopEngine()`, and `displayInfo()`.
- **`Truck`**: adds `capacity` and `numAxles` (`private`). Overrides `startEngine()`, `stopEngine()`, and `displayInfo()`.
- **`Driver`**: stores `name` and `licenseNumber` (`private`). Has `displayDriverInfo()`.

### Access Modifiers
- `private` is used for specific fields in subclasses and `Driver`.
- `protected` is used for `brand` and `year` in `Vehicle` so subclasses can use them directly.
- Default (no modifier) is used for the `driver` field in `Vehicle`.

## C. How to Compile and Run
```bash
cd src
javac *.java
java Main
```

## D. Screenshots
![Program Output](docs/screenshots/output.png)

## E. Reflection
Using inheritance made my code much simpler because I did not have to repeat `brand`, `year`, and driver methods in every class. I just wrote them once in `Vehicle` and reused them in `Car`, `Motorcycle`, and `Truck`. Method overriding helped me give each vehicle its own engine messages and extra info while keeping all of them in one `Vehicle[]` array.

At first, using `protected` and default access modifiers was a bit confusing because I had to remember where each field is visible. I also added a `null` check before printing driver info so the program does not crash if a vehicle has no driver.
