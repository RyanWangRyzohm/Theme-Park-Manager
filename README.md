# Theme Park Manager

A Java console application and simulation model for managing a theme park's guests, rides (`RollerCoaster`, `DarkRide`, `FlatRide`), purchasable stalls (`FoodStall`, `DrinkStall`, `SouvenirStore`), and restrooms (`Restroom`).

## Requirements

- **Java Development Kit (JDK)** installed (Java 17 or newer recommended).
- Verify your installation in a terminal using `java -version` and `javac -version`.

## Setup & Running on Another Computer

1. **Download or clone the repository:**
   Run `git clone https://github.com/RyanWangRyzohm/Theme-Park-Manager.git` and `cd Theme-Park-Manager` (or click **Code > Download ZIP** on GitHub, extract the folder, and open a terminal inside it).

2. **Compile the Java source files:**
   - If `.java` files are in the repository root: run `javac *.java`
   - If `.java` files are inside a `src` folder: run `javac -d out src/*.java`

3. **Run the interactive console program:**
   - From the root folder (after `javac *.java`): run `java Park`
   - Or if compiled to `out` from `src`: run `java -cp out Park`

4. **Run the automated tester (no manual input required):**
   - From the root folder: run `java ParkTester`
   - Or if compiled to `out` from `src`: run `java -cp out ParkTester`

## Documentation

All classes, constructors, interfaces (`Purchasable`, `Ridable`), methods, and test suites include Javadoc comments. To generate HTML Javadoc documentation locally, run `javadoc -d docs *.java`.

## Tester Screenshots

Passing console tester output screenshots in the repository (`Tester1.png` and `Tester2.png`):

![Tester Screenshot 1](Tester1.png)
![Tester Screenshot 2](Tester2.png)
