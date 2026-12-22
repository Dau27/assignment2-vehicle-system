# Assignment 2: Vehicle Management System

A console Java program that manages vehicles and their drivers. It shows inheritance,
abstract classes, method overriding, composition/aggregation and arrays of objects.

## Table of Contents

- [A. Project Overview](#a-project-overview)
- [B. Class Hierarchy](#b-class-hierarchy)
- [C. Instructions to Compile and Run](#c-instructions-to-compile-and-run)
- [D. Screenshots](#d-screenshots)
- [E. Reflection](#e-reflection)
- [Testing](#testing)
- [Repository Structure](#repository-structure)

---

## A. Project Overview

### Purpose

The system stores different kinds of vehicles (cars, motorcycles, trucks and electric cars)
and the drivers assigned to them. All vehicles are kept in one `Vehicle[]` array. The program
goes through the array, starts each engine, prints the vehicle information, stops the engine,
and then prints the driver of every vehicle.

### How the OOP principles are used

| Principle | Where it is used |
|-----------|------------------|
| Abstraction | `Vehicle` is an abstract class. It declares `startEngine()` and `stopEngine()` without a body, and each subclass decides how they work. |
| Inheritance | `Car`, `Motorcycle` and `Truck` extend `Vehicle` directly. `ElectricCar` extends `Car`, so it inherits from `Vehicle` indirectly. |
| Constructor chaining | Every subclass constructor starts with `super(...)`. |
| Method overriding | Subclasses override `startEngine()`, `stopEngine()` and `displayInfo()`. |
| Composition (has-a) | Every `Vehicle` has a `Driver` field. |
| Aggregation | The `Driver` is created outside the vehicle, and one `Driver` object can be assigned to several vehicles. |
| Encapsulation | Fields are `private` or `protected`, and constructors reject invalid values. |

---

## B. Class Hierarchy

```
Vehicle (abstract)
├── Car
│   └── ElectricCar
├── Motorcycle
└── Truck
```

![UML class diagram](docs/uml-diagram.png)

### Superclass and subclasses

| Class | Extends | Own fields | Description |
|-------|---------|------------|-------------|
| `Vehicle` | – | `brand`, `year`, `driver` | Abstract superclass with the data and methods common to all vehicles. |
| `Car` | `Vehicle` | `doors`, `fuelType` | Passenger car. |
| `Motorcycle` | `Vehicle` | `hasSidecar` | Motorcycle with or without a sidecar. |
| `Truck` | `Vehicle` | `capacity`, `numAxles` | Cargo truck; capacity is in tons. |
| `ElectricCar` | `Car` | `batteryCapacity` | Bonus class for multi-level inheritance; battery capacity is in kWh. |

`Car`, `Motorcycle` and `Truck` are **direct** subclasses of `Vehicle`. `ElectricCar` is a
direct subclass of `Car` and an **indirect** subclass of `Vehicle`. Creating an `ElectricCar`
runs the constructors in this order: `Vehicle` → `Car` → `ElectricCar`.

### Overridden methods

| Class | `startEngine()` | `stopEngine()` | `displayInfo()` |
|-------|-----------------|----------------|-----------------|
| `Vehicle` | abstract | abstract | prints brand and year |
| `Car` | ignition key | engine stopped | adds doors and fuel type |
| `Motorcycle` | kick starter | kill switch | adds sidecar |
| `Truck` | preheated diesel engine | air brakes, then engine stopped | adds capacity and axles |
| `ElectricCar` | silent electric motor | motor switched off | adds battery capacity |

Each overridden `displayInfo()` first calls `super.displayInfo()`, so the code that prints the
brand and year is written only once.

### Driver and the association with Vehicle

`Driver` has the private fields `name` and `licenseNumber` and the method
`displayDriverInfo()`. A driver is connected to a vehicle with `assignDriver(driver)`.

- **Each vehicle has a driver (composition in the has-a sense).** The driver is stored in a
  private field of `Vehicle`.
- **One driver can have many vehicles (aggregation).** Vehicles store a reference to the same
  `Driver` object, and the driver exists independently of them. In `Main`, each of the two
  drivers is assigned to two vehicles. Because the driver is shared, the UML diagram uses the
  hollow aggregation diamond.
- **Null safety.** `assignDriver(null)` throws an `IllegalArgumentException`, and
  `displayDriver()` prints `Driver: not assigned` if there is no driver yet.

### Access modifiers

| Modifier | Where it is used | Why |
|----------|------------------|-----|
| `private` | `driver`, all subclass and `Driver` fields | Only the class itself can access them. |
| `protected` | `brand`, `year`, the `Vehicle` constructor | Subclasses need them. The fields are also `final`, so they cannot be changed after validation. |
| default (no modifier) | `Vehicle.requireText()` | A validation helper shared by classes of the same package. |
| `public` | classes, getters and the main methods | They can be used from anywhere. |

---

## C. Instructions to Compile and Run

Requirements: JDK 8 or newer. `javac` and `java` must be on your PATH and come from the same JDK.

```bash
cd assignment2-vehicle-system/src
javac *.java
java Main
```

To keep the compiled files out of `src`, run this from the project root instead:

```bash
javac -d out src/*.java
java -cp out Main
```

---

## D. Screenshots

**1. Program output**

The first section shows a car with no driver yet. The second shows the loop over the
`Vehicle[]` array: each vehicle uses its own version of the overridden methods. The last
section shows the drivers, with each driver shared by two vehicles.

![Program output](docs/screenshots/01-program-output.png)

**2. Test results**

![Test results](docs/screenshots/02-tests.png)

---

## E. Reflection

Inheritance made the design simpler because the common data and behavior are written only once.
The brand, the year, their validation and the driver logic are all in `Vehicle`, and the
subclasses contain only what is different about them. Adding `ElectricCar` showed this well: it
reuses everything from `Car` and `Vehicle` and only adds a battery and its own messages. Method
overriding made it possible to customize the behavior of each type. The loop in `Main` calls
`startEngine()` on a `Vehicle` without checking its type, and Java runs the correct version for
each object. Calling `super.displayInfo()` also allowed each class to extend the common output
instead of repeating it.

The main challenge with access modifiers was choosing how much to open. With `protected`,
subclasses can use `brand` directly, but they could also change it and skip the validation in
the constructor, so the fields were made `final`. It is also easy to forget that in Java
`protected` gives access to all classes in the same package, not only to subclasses. Default
access is stricter: it works here because all classes are in one package, but a subclass in
another package could not call `requireText()`. For this reason, the `driver` field is
`private` and can only be used through methods.

---

## Testing

`test/VehicleSystemTest.java` tests each subclass independently, the overridden methods,
constructor chaining, driver–vehicle relationships, array processing and invalid data. It needs
no external libraries. Run it from the project root:

```bash
javac -d out src/*.java test/*.java
java -cp out VehicleSystemTest
```

---

## Repository Structure

```
assignment2-vehicle-system/
├── src/
│   ├── Vehicle.java
│   ├── Car.java
│   ├── Motorcycle.java
│   ├── Truck.java
│   ├── ElectricCar.java
│   ├── Driver.java
│   └── Main.java
├── test/
│   └── VehicleSystemTest.java
├── docs/
│   ├── screenshots/
│   │   ├── 01-program-output.png
│   │   └── 02-tests.png
│   └── uml-diagram.png
├── README.md
└── .gitignore
```
