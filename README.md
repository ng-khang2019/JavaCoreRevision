# JavaCore

My personal repo for learning Java, from the basics to intermediate/advanced level. It holds small, independent examples and exercises grouped by topic.

There is no build tool and there are no external dependencies: all you need is **JDK 25**.

## Getting started

```bash
git clone https://github.com/ng-khang2019/JavaAdvancedTopics.git JavaCore
cd JavaCore
```

Run any example directly from the repo root:

```bash
java src/_01LanguageBasics/_05Operators/Main.java
```

Or compile everything, then run a class by its fully qualified name:

```bash
javac -d out $(find src -name '*.java')
java -cp out _05OOP.ClassAndInheritance._02Constructor.Main
```

In IntelliJ IDEA, open the folder, set the project SDK to JDK 25, and run any `Main` class.

Some examples, such as `_03ControlFlow/_07ConsoleInput` and those in `_09Exceptions`, read input from the terminal.

## Roadmap

Topics are listed in study order. Exceptions is ahead of the rest because I wrote some early examples.

| # | Topic | Covers | Status |
|---|---|---|---|
| 01 | [Language Basics](src/_01LanguageBasics) | Variables, primitive types, casting, operators | Done |
| 02 | [Methods](src/_02Methods) | Parameters, varargs, overloading, pass-by-value | Done |
| 03 | [Control Flow](src/_03ControlFlow) | Conditionals, switch, loops, console input | Done |
| 04 | [String](src/_04String) | Formatting, String methods, StringBuilder | In progress |
| 05 | [OOP](src/_05OOP) | Classes, constructors, inheritance, composition, polymorphism | In progress |
| 06 | Arrays | Single and multi-dimensional arrays | Planned |
| 07 | Lists and Enums | ArrayList, LinkedList, wrapper classes, enums | Planned |
| 08 | Abstraction and Interfaces | Abstract classes, interfaces | Planned |
| 09 | [Exceptions](src/_09Exceptions) | try/catch/finally, custom exceptions | Started |
| 10 | Generics | Generic types, bounds, comparators | Planned |
| 11 | Nested Classes | Nested, inner, local, anonymous classes | Planned |
| 12 | Lambdas | Functional interfaces, method references | Planned |
| 13 | Collections | Sets, maps, the collections framework | Planned |
| 14 | Immutability | `final`, records, sealed classes | Planned |
| 15 | Streams | Stream pipelines, Optional | Planned |
| 16 | Math and Date/Time | BigDecimal, Random, dates, localization | Planned |
| 17 | Regex | Regular expressions | Planned |
| 18 | IO and NIO | Files, byte and character streams | Planned |
| 19 | Concurrency | Threads, synchronization, executors | Planned |
| 20 | JDBC | Databases | Planned |
| 21 | Networking | Sockets, HTTP | Planned |
| 22 | Debugging and Testing | Debugging, unit testing, logging | Planned |
| 23 | JavaFX | Desktop UI | Planned |
| 24 | Modules | The module system | Planned |
| 25 | Modern Java | Features from Java 21–25 | Planned |

## How the code is organized

- `src/_NN<Topic>/` is a topic, numbered in study order.
- `_NN<Lesson>` folders inside a topic demonstrate one concept each.
- `ExerciseN` folders are practice problems. Many contain only the classes, with no `main` method.
- Each folder is self-contained, so class names like `Main` and `Account` repeat across packages.
- Lines commented out with `// Compile error` are deliberate: they show code that Java rejects.

## Learning resources

- *Java Masterclass* by Tim Buchalka (Udemy), which sets most of the topic order
- *OCFA Java Foundations Exam Fundamentals 1Z0-811*, used for topics 01–03
