# Java Programming Portfolio

Java programs I wrote while studying Information Systems Engineering in the ITU–SUNY Binghamton dual-diploma program. They cover object-oriented design, data structures, recursion and algorithms.

## Contents

| Folder | What it shows |
| --- | --- |
| [`data-structures`](data-structures) | A `ListADT` interface with two implementations: a dynamic array (`ArrayBasedList`) and a singly linked list (`LinkedBasedList`) |
| [`tic-tac-toe`](tic-tac-toe) | Game logic with move validation and win/tie detection, plus a playable two-player console game |
| [`gradebook`](gradebook) | Encapsulation, defensive copying, constructor/method overloading, and statistics (min, max, mean, mode) |
| [`smart-home`](smart-home) | Inheritance and polymorphism: an abstract `SmartDevice` with thermostat and speaker subclasses that validate their settings |
| [`algorithms`](algorithms) | Bubble sort with early exit, recursive substring counting, array reversal and factorial, and a 2D grid search for runs that add up to a target |
| [`console-apps`](console-apps) | An ASCII shape renderer with input validation, and a parser for structured tweets |

## Running

Each folder compiles on its own (Java 17 or later):

```bash
cd data-structures
javac *.java
java ListDemo
```

| Folder | Main class |
| --- | --- |
| `data-structures` | `ListDemo` |
| `tic-tac-toe` | `TicTacToe` |
| `gradebook` | `GradeBookDemo` |
| `smart-home` | `SmartHome` |
| `algorithms` | `BubbleSort`, `SubstringCounter`, `ReverseArray`, `RecursiveFactorial`, `FindTheSums` |
| `console-apps` | `DrawingShapes`, `ParseTheTweet` |

## Author

Efe Aynacı · [github.com/efeaynaci](https://github.com/efeaynaci)
