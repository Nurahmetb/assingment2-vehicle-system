# Assignment 2 — Vehicle Management System

## A. Project Overview

This Java console application demonstrates the fundamentals of object-oriented programming using a vehicle hierarchy. It creates cars, motorcycles and trucks, assigns drivers to them, and processes the vehicles through a shared array.

- **Inheritance:** the three vehicle types extend the common `Vehicle` superclass.
- **Abstraction:** `Vehicle` defines a common contract for starting and stopping engines without prescribing how each type implements those actions.
- **Encapsulation:** data is stored in private and protected fields. Public methods control the driver assignment and display operations.
- **Aggregation:** the car and the truck share one independently created `Driver` object.
- **Composition-style ownership:** the motorcycle creates its own driver through `assignDriver(name, licenseNumber)`. That driver is held privately and not returned to outside code.
- **Polymorphism:** a single `Vehicle[]` contains all three vehicle types. Java chooses the appropriate overridden methods at runtime.

A reference to an independently created driver does not represent strict UML composition. This program demonstrates two alternative association modes using one private field: a shared external driver or an internally created, privately held driver. A vehicle may temporarily have no driver; the main program assigns one to every vehicle before processing the array.

## B. Class Hierarchy

```text
Vehicle (abstract)
├── Car
├── Motorcycle
└── Truck

Vehicle ── has a ── Driver
```

![Vehicle class hierarchy](docs/uml-diagram.png)

### Classes

| Class | Responsibility |
| --- | --- |
| Vehicle | Abstract superclass with brand, year, driver association, and the common engine and display methods. |
| Car | Adds doors and fuel type; overrides engine and display methods. |
| Motorcycle | Adds the sidecar status; overrides engine and display methods. |
| Truck | Adds cargo capacity in tonnes and number of axles; overrides engine and display methods. |
| Driver | Stores a driver's name and license number and displays them. |
| Main | Creates objects, assigns drivers and loops through a heterogeneous Vehicle array. |

Every vehicle subclass directly inherits from `Vehicle`. There is no additional indirect inheritance level in this version. Each subclass constructor calls `super(brand, year)` to initialize the fields declared in the superclass. Each subclass implements `startEngine()` and `stopEngine()` and overrides `displayInfo()`. Its display method calls `super.displayInfo()` before printing its own additional fields.

### Access Modifiers

| Modifier | Example | Explanation |
| --- | --- | --- |
| private | `Vehicle.year`, `Vehicle.driver`, `Car.doors` | Accessible only within the declaring class. |
| protected | `Vehicle.brand` | Available in the same package and to subclasses under Java's protected-access rules. |
| public | Constructors, engine methods and `assignDriver()` | Accessible to other code that can access the containing class. |
| default (package-private) | `Vehicle.displayDriverInfo()` | No access modifier; accessible in the same package, including Main. |

All source files are in the same unnamed package. The null check in `Vehicle.displayDriverInfo()` prevents dereferencing an unassigned driver.

### Method Overriding and Overloading

The `@Override` annotation identifies methods that implement or replace methods declared in the superclass. The engine methods of each concrete subclass provide distinct messages. The overloaded `assignDriver()` methods have the same name but different parameter lists: one accepts a Driver object, and the other accepts two strings and creates a Driver internally.

## C. Compile and Run

Install a Java Development Kit (JDK), not just the Java runtime. No external libraries are required. The project was validated using Java 21.

From the repository root:

```bash
cd src
javac *.java
java Main
```

Alternatively, compile into a separate output folder from the repository root (recommended):

```bash
javac -d out src/*.java
java -cp out Main
```

## D. Screenshots and Test Results

The following image is a rendered capture of the actual console output produced by a verified execution. The raw console output is also available in [program-output.txt](docs/screenshots/program-output.txt).

![Console output of the three vehicles with their assigned drivers](docs/screenshots/program-output.png)

### Tests

From the repository root:

```bash
javac -d out src/*.java tests/*.java
java -cp out VehicleTest
```

Verified results:

| Test | Result |
| --- | --- |
| Independent Car, Motorcycle and Truck behavior | Passed |
| Constructor initialization of brand, year and subclass-specific fields | Passed |
| Shared driver association and independent driver creation | Passed |
| Missing driver and removal of a shared reference | Passed |
| Mixed-type vehicle array and polymorphic calls | Passed |

The test program prints `All tests passed.` if all checks succeed. See [test-output.txt](docs/screenshots/test-output.txt).

## E. Reflection

Inheritance simplifies the implementation because the common vehicle data and behavior are defined only once in the Vehicle class. The subclasses reuse the same brand, year and driver association instead of duplicating those fields. Method overriding lets every vehicle type produce its own engine messages and display its own additional data, while the main program can process all types through one Vehicle array.

The distinction between protected and default access is important. A protected field can be used by subclasses, while a package-private method is limited to the same package. Because all classes in this project share the unnamed package, both are accessible there; their restrictions would become more visible if the project were divided into different packages. Keeping the driver reference private and checking for null also makes the association easier to use safely.

## Repository Structure

```text
assignment2-vehicle-system/
├── src/
│   ├── Vehicle.java
│   ├── Car.java
│   ├── Motorcycle.java
│   ├── Truck.java
│   ├── Driver.java
│   └── Main.java
├── tests/
│   └── VehicleTest.java
├── docs/
│   ├── screenshots/
│   └── uml-diagram.png
├── README.md
└── .gitignore
```

## Git Branches

- `main` — working release.
- `feature/vehicle` — abstract superclass and subclasses.
- `feature/driver` — driver associations.
- `feature/main` — main program, array processing and tests.
- `feature/docs` — documentation, UML and output capture.

The local repository includes the feature branches and their merge commits. Review the code and the README before submitting it to GitHub.
