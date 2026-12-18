# Personal Fitness Tracker

Assignment 1 — Topic 8

A simple Java console program that demonstrates object-oriented programming by tracking users and workout routines. It requires JDK 17 or later and has no external dependencies.

## Classes

| Class | Attributes | Main responsibilities |
| --- | --- | --- |
| `WorkoutRoutine` | name, type, durationMinutes | Store workout details and compare workout durations |
| `User` | name, age, workouts | Add workouts, calculate total minutes and compare users |
| `FitnessApp` | name, users | Register users and show their workout information |
| `Main` | — | Create objects, demonstrate getters and setters, print and compare objects |

The three domain classes use private attributes, constructors, public getters and setters, and methods. Each class overrides `toString()` to give readable console output.

## Run in IntelliJ IDEA

1. Open this repository's folder as a project in IntelliJ IDEA.
2. Select JDK 17 or later under File → Project Structure → Project.
3. If needed, mark the `src` folder as a Sources Root.
4. Open `src/Main.java` and run the `main` method.

## Run from the terminal

```bash
javac -d out src/*.java
java -cp out Main
```

## Expected result

The program displays three workouts and two users, updates the duration of the morning run using a setter, and compares workouts and users by their durations. It also calculates the total workout time for all registered users.

Sample comparisons:

```
Strength Training is longer than Morning Run.
Alex has more workout minutes than Sam.
```
