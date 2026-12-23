# Overloaded Display Method (Statement 26)

OOP with Java (1BCS302) Micro-Project, 3rd Sem CSE, Div A

## Team Members

| Name | USN | GitHub username |
|------|-----|-----------------|
| Mohammed Mohsin Bekinalkar | 2BL25CS059 | _add your username_ |
| _teammate name_ | _USN_ | _username_ |

## Problem Statement

Write a class that has one method name, `display()`, overloaded for `int`, `double`,
`String` and an object. The program shows which version Java picks for each call,
including widening cases where there is no exact match.

## OOP Concepts Used

| Concept | Where it appears |
|---------|------------------|
| Method overloading | `src/Display.java`: four `display()` methods |
| Type promotion (widening) | `src/Main.java`, section 2: byte, short, char to int; long, float to double |
| Resolution rules | `src/Main.java`, sections 3 and 4: Integer, null, casts |
| Classes, objects, encapsulation | `src/Student.java`: private final fields, constructor |
| Method overriding | `src/Student.java`: `toString()` |

## How to Compile and Run

Run these from the project folder:

    javac src/*.java
    java -cp src Main

## Sample Input and Expected Output

The program takes no keyboard input; the test values are written in `Main.java`.

| Input | Version called | Value shown |
|-------|----------------|-------------|
| `10` | `display(int)` | 10 |
| `'A'` | `display(int)` | 65 |
| `100000L` | `display(double)` | 100000.0 |
| `Integer` 50 | `display(Object)` | 50 |
| `null` | `display(String)` | null |

The full output is in [output/output.txt](output/output.txt).
