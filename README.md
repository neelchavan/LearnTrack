# LearnTrack - Student and Course Management System

LearnTrack is a console-based Core Java application for managing students, courses, and enrollments in-memory. It is menu-driven and uses layered design (`entity`, `repository`, `service`) with validation and custom exception handling.

## Features
- Student management: add, view, search, update, deactivate
- Course management: add, view, search, update, toggle status
- Enrollment management: enroll student, view by student, mark completed, cancel
- In-memory storage using `ArrayList` repositories

## Build The App

### Using Gradle

```bash
./gradlew clean build
```

### Run the app using javac/java directly

#### Make sure you run the following commands from the root directory of the project, where the `src` folder is located.
```bash
javac -d out -sourcepath src/main/java src/main/java/com/airtribe/learntrack/Main.java
java -cp out com.airtribe.learntrack.Main
```

## Package Structure
- `com.airtribe.learntrack.entity`: domain models (`Person`, `Student`, `Course`, `Enrollment`)
- `com.airtribe.learntrack.repository`: in-memory repositories with CRUD-like methods
- `com.airtribe.learntrack.service`: business logic, validation calls, and lifecycle rules
- `com.airtribe.learntrack.util`: utility classes such as `IdGenerator` and `InputValidator`
- `com.airtribe.learntrack.exception`: custom runtime exceptions
- `com.airtribe.learntrack.enums`: status enums for courses and enrollments
- `com.airtribe.learntrack.constants`: shared app/menu constants
- `com.airtribe.learntrack.Main`: console UI and menu routing

## Diagram showing relationships between classes in the LearnTrack application:
![LearnTrack Class Diagram](docs/Class_Diagram.svg)