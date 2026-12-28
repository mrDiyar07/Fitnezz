# Fitnezz — Personal Fitness Tracker

Assignment project in Java (JDK 17 or later). Fitnezz is a console-based fitness tracker that manages users and their workout routines.

## Features

- Register users and assign multiple workouts to each user.
- Calculate individual and application-wide workout time.
- Search users and workouts by name.
- Filter workouts by type and minimum duration.
- Sort users alphabetically and workouts by duration.
- Compare workout durations and users' total workout time.
- Demonstrate encapsulation, abstraction, inheritance, and polymorphism.
- Override `toString()`, `equals()`, and `hashCode()` for domain objects.
- Validate input and return defensive copies of internal collections.

## Project structure

| Class | Responsibility |
| --- | --- |
| `FitnessActivity` | Abstract parent class defining common activity data and behavior |
| `WorkoutRoutine` | General workout model; implements the abstract activity contract |
| `CardioWorkout` | Specialized cardio workout |
| `StrengthWorkout` | Specialized strength workout |
| `FlexibilityWorkout` | Specialized flexibility workout |
| `User` | Stores user details and manages that user's workouts |
| `FitnessApp` | Manages users and provides app-wide search, filtering, and sorting |
| `Main` | Entry point and demonstration of all features |

## OOP concepts

- **Encapsulation:** fields are private; public methods validate and control access to the data.
- **Abstraction:** `FitnessActivity` is an abstract class that defines the common activity contract without exposing implementation details.
- **Inheritance:** `WorkoutRoutine` extends `FitnessActivity`; specialized workout classes extend `WorkoutRoutine`.
- **Polymorphism:** a `WorkoutRoutine` reference can refer to a cardio, strength, or flexibility workout. Overridden `getDescription()` methods provide specialized behavior.
- **Object methods:** `toString()`, `equals()`, and `hashCode()` are overridden for readable output and consistent object comparison.

## Data pool operations

The application keeps users and workouts in Java collections. It supports:
- Search: `searchUsers()`, `searchWorkouts()`.
- Filtering: `filterWorkoutsByType()`, `filterWorkoutsByMinimumDuration()`.
- Sorting: `getUsersSortedByName()`, `getAllWorkoutsSortedByDuration()`.

Searches are case-insensitive. Filtering and sorting return new lists and do not reorder the original data.

## Run

Compile all source files:

```bash
javac src/*.java
```

Run the application:

```bash
java -cp src Main
```

No external libraries or dependencies are required.
