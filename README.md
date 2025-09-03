# Multi-threading in Java: Kids Homework Race

## Project Description

This is a simple Java program demonstrating multi-threading concepts. It simulates two kids (represented as threads) doing their homework concurrently. Each kid solves 5 questions, with pauses to mimic thinking time, showcasing how threads can run simultaneously in Java.

## Features

- **Multi-threading Example**: Uses Java's `Thread` class to create and manage concurrent execution.
- **Thread Synchronization**: Demonstrates basic thread behavior with sleep and interruption handling.
- **Real-world Analogy**: Illustrates parallel processing through a relatable scenario of kids racing to finish homework.

## How to Run

1. **Compile the Program**:
   ```
   javac -d bin src/KidsHomeworkRace.java
   ```

2. **Run the Program**:
   ```
   java -cp bin KidsHomeworkRace
   ```

   Alternatively, if using an IDE like VS Code with Java extensions, you can run directly from the editor.

## Expected Output

When you run the program, you'll see output similar to:

```
Ali is solving question 1
Sara is solving question 1
Ali is solving question 2
Sara is solving question 2
...
Ali has finished homework!
Sara has finished homework!
```

The exact order may vary due to the concurrent nature of threads.

## Multi-threading Concepts Demonstrated

- **Thread Creation**: Extending the `Thread` class and overriding the `run()` method.
- **Thread Execution**: Using `start()` to begin thread execution.
- **Thread Sleep**: Simulating delays with `Thread.sleep()`.
- **Interruption Handling**: Catching `InterruptedException` for thread interruptions.

## Folder Structure

The workspace contains the following folders:

- `src`: Contains the source code (`KidsHomeworkRace.java`).
- `lib`: Folder for maintaining dependencies (currently empty).
- `bin`: Contains compiled `.class` files.

## Requirements

- Java Development Kit (JDK) installed on your system.
- Basic understanding of Java programming.

## Getting Started with VS Code

If you're new to Java development in VS Code:

1. Install the Java Extension Pack from the VS Code marketplace.
2. Open this project in VS Code.
3. Use the built-in terminal to compile and run the program as described above.

For more details on Java projects in VS Code, refer to the [official documentation](https://code.visualstudio.com/docs/languages/java).
