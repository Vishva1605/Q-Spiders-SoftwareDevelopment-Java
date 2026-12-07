# Java Practice & Mini-Projects

Organized Core Java, DSA, File Handling, Multithreading, Java 8, and console mini-projects under standard `com.practice.*` packages.

## Directory Structure

All source files live under [`src/com/practice`](./src/com/practice):

| Topic / Package | Files | Description |
| :--- | :---: | :--- |
| [`basics`](./src/com/practice/basics) | 1 | Core language fundamentals (`StaticBlockExecution`) |
| [`oops`](./src/com/practice/oops) | 5 | Inheritance, interface default method conflicts, enums, and custom exceptions |
| [`math`](./src/com/practice/math) | 12 | Recursion, factorial, Fibonacci, cyclic prime, and number problems |
| [`patterns`](./src/com/practice/patterns) | 35 | Star, triangle, diamond, heart, name, and 2D array patterns |
| [`arrays`](./src/com/practice/arrays) | 10 | Rotation, second largest, union, duplicates, primes, and ThreeSum |
| [`strings`](./src/com/practice/strings) | 12 | Frequency counts, compression, sorting, palindrome rotation, and reversal |
| [`algorithms`](./src/com/practice/algorithms) | 7 | Binary/Linear search and Bubble, Selection, Insertion, Merge, Count sort |
| [`collections`](./src/com/practice/collections) | 1 | `ArrayList` filtering and file output |
| [`java8`](./src/com/practice/java8) | 14 | Lambdas and static, non-static, and constructor method references |
| [`threads`](./src/com/practice/threads) | 17 | Thread creation, daemon threads, `join`/`yield`, synchronization, deadlock, `wait`/`notify` |
| [`file_handling`](./src/com/practice/file_handling) | 45 | Byte streams, readers/writers, `ObjectInputStream`/`ObjectOutputStream`, and practice tasks |
| [`interview`](./src/com/practice/interview) | 1 | Company interview problems (`infosys/Seats`) |
| [`projects`](./src/com/practice/projects) | 35 | 11 console mini-projects (listed below) |

## Mini-Projects

- [`aadhar`](./src/com/practice/projects/aadhar) — Aadhar details lookup/management
- [`bag_ball_instanceof`](./src/com/practice/projects/bag_ball_instanceof) — Polymorphism and `instanceof` demo
- [`bank_accounts`](./src/com/practice/projects/bank_accounts) — Savings & Current account hierarchy
- [`doctor_patient_management`](./src/com/practice/projects/doctor_patient_management) — Doctor–patient assignment system
- [`enum_products`](./src/com/practice/projects/enum_products) — Product catalog with `Category` and `OrderStatus` enums
- [`flames`](./src/com/practice/projects/flames) — FLAMES game
- [`library`](./src/com/practice/projects/library) — Library & book bag management
- [`login`](./src/com/practice/projects/login) — Credential validation demo
- [`student_management_system`](./src/com/practice/projects/student_management_system) — Student, Person, and Address model
- [`tic_tac_toe`](./src/com/practice/projects/tic_tac_toe) — Multi-class Tic-Tac-Toe with Human and AI players
- [`tic_tac_toe_console`](./src/com/practice/projects/tic_tac_toe_console) — Single-file Tic-Tac-Toe vs. Robot practice

## How to Compile & Run

Run commands from the `Java/` root directory (this ensures relative paths in `file_handling` and `collections` resolve correctly):

```bash
# Compile a specific file (example)
javac -d out src/com/practice/algorithms/BinarySearch.java

# Run it
java -cp out com.practice.algorithms.BinarySearch
```

To compile all files at once:

```bash
# Linux / macOS
find src -name "*.java" > sources.txt && javac -d out @sources.txt && rm sources.txt
```

```powershell
# Windows PowerShell
Get-ChildItem src -Recurse -Filter *.java | ForEach-Object { $_.FullName } | Set-Content sources.txt
javac -d out @sources.txt
Remove-Item sources.txt
```
