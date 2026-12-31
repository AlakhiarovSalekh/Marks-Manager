# Java Marks Manager — Console, Swing & CSV

[![Java](https://img.shields.io/badge/Java-Console%20%2B%20Swing-ED8B00?logo=openjdk&logoColor=white)](https://www.java.com/)
[![License](https://img.shields.io/github/license/AlakhiarovSalekh/Marks-Manager)](LICENSE)
[![Stars](https://img.shields.io/github/stars/AlakhiarovSalekh/Marks-Manager?style=social)](https://github.com/AlakhiarovSalekh/Marks-Manager/stargazers)

A Java student-marks management system with both console and Swing interfaces, CSV persistence, grade calculations, search, and class-level statistics.

## Features

- Add student records
- View and search students
- Delete student records
- Store marks for three subjects
- Calculate total marks
- Calculate percentage
- Calculate grade and pass/fail result
- Calculate class average percentage
- Save and load records using CSV
- Console interface
- Swing GUI

## Project Files

```text
ConsoleApp.java
MarksManagerGUI.java
MarksStorage.java
Student.java
StudentManager.java
statement.md
```

## Tech Stack

- Java
- Java Swing
- File I/O
- CSV-based persistence

## Build & Run

The Java source files are stored in the repository root:

```bash
git clone https://github.com/AlakhiarovSalekh/Marks-Manager.git
cd Marks-Manager
javac *.java

# Console version
java ConsoleApp

# GUI version
java MarksManagerGUI
```

## Run the tests

From the repository root, run these commands with a JDK. The tests use a
temporary CSV file and leave existing marks files untouched.

```bash
javac -d . Student.java MarksStorage.java tests/MarksTest.java
java MarksTest
```

## Contributing

Tests, validation improvements, UI polish, documentation fixes, and maintainability improvements are welcome.

> If this project is useful to you, consider starring the repository. It helps you find it again and helps other developers discover the project.

## More Projects by Salekh

- [University Room Booking Application](https://github.com/AlakhiarovSalekh/University-Room-Booking-Application) — Java Swing/MVC booking system with JUnit.
- [Parking Lot System](https://github.com/AlakhiarovSalekh/Parking-Lot-System) — Java OOP system design.
- [Food Ordering App](https://github.com/AlakhiarovSalekh/Food-Ordering-App) — Java Swing client-server application.

## Author

**Salekh Alakhiarov** · [GitHub](https://github.com/AlakhiarovSalekh)

## License

See [LICENSE](LICENSE).
