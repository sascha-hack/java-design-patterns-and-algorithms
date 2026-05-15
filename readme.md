# Sadevio Java Design Patterns and Algorithms

This repository is a curated Java learning project for developers who want to study common design patterns, algorithmic exercises, data structures, and small console-based games in one place. The examples are intentionally compact so each class can be opened, executed, and discussed independently during onboarding, interview preparation, or mentoring sessions.

## Purpose

The project is designed for new Java developers who benefit from reading small, focused implementations instead of large framework-heavy applications. Each package demonstrates one concept and keeps the surrounding infrastructure minimal.

Use this repository to:

- compare classic object-oriented design patterns in Java;
- run common algorithm examples from the command line;
- inspect small data-structure implementations;
- practice reading JavaDoc and tests together;
- extend examples with better tests, edge cases, and production-ready refinements.

## Technology Stack

- Java 11
- Gradle
- JUnit 5
- Hamcrest and Mockito for test support

## Project Structure

```text
src/main/java/com/sadevio
├── binarytree/              Binary tree traversal examples
├── examples/                Algorithm and data-structure exercises
│   └── sort/                Sorting algorithm examples
├── game/
│   ├── battleship/          Console Battleship exercise
│   └── tictactoe/           Console Tic-Tac-Toe exercise
├── pattern/factory/         Factory pattern example
├── practice/                Interview-style practice problems
│   └── arraysandstrings/    Arrays and strings practice
└── patterns/
    ├── adapter/             Adapter pattern example
    ├── bridge/              Bridge pattern example
    ├── command/             Command pattern example
    ├── facade/              Facade pattern example
    ├── mediator/            Mediator pattern example
    ├── prototype/           Prototype pattern example
    ├── proxy/               Proxy pattern example
    └── singleton/           Singleton pattern example
```

Test coverage for selected patterns is located in:

```text
src/test/java/com/sadevio/patterns/test
```

## Implemented Topics

### Design Patterns

| Pattern | Package | Main classes | What it demonstrates |
| --- | --- | --- | --- |
| Factory | `com.sadevio.pattern.factory` | `ShapeFactory`, `Shape`, `Circle`, `Rectangle`, `Square` | Creating objects without exposing concrete construction logic. |
| Adapter | `com.sadevio.patterns.adapter` | `AudioPlayer`, `MediaAdapter`, `AdvancedMediaPlayer` | Adapting incompatible media-player interfaces behind one client API. |
| Bridge | `com.sadevio.patterns.bridge` | `SadevioSmsMessage`, `SmsAPI`, `SmsMessage` | Separating an abstraction from delivery implementations. |
| Command | `com.sadevio.patterns.command` | `Command`, `DeviceButton`, `TurnTVOn`, `TurnTVOff`, `TurnTVUp` | Encapsulating actions as objects with execute and undo behavior. |
| Facade | `com.sadevio.patterns.facade` | `BankAccountFacade`, `AccountNumberCheck`, `SecurityCodeCheck`, `FundsCheck` | Hiding subsystem complexity behind a single entry point. |
| Mediator | `com.sadevio.patterns.mediator` | `TextingMediator`, `ChatMediatorImpl`, `User` | Centralizing communication between related objects. |
| Prototype | `com.sadevio.patterns.prototype` | `Shape`, `ShapeCache`, concrete shapes | Cloning preconfigured objects from a cache. |
| Proxy | `com.sadevio.patterns.proxy` | `Image`, `ProxyImage`, `RealImage` | Lazy-loading an expensive object through a lightweight stand-in. |
| Singleton | `com.sadevio.patterns.singleton` | `ClassicSingleton` | Restricting object creation to one shared instance. |

### Algorithms and Data Structures

| Topic | Class | Notes |
| --- | --- | --- |
| Binary search | `BinarySearch` | Iterative and recursive search on sorted arrays. |
| Bracket validation | `BracketsBalanced` | Stack-based matching for `{}`, `[]`, and `()`. |
| Fibonacci | `Fibonacci` | Recursive and iterative implementations. |
| Look-and-say sequence | `LookAndSay` | Builds the next sequence value by grouping repeated digits. |
| Prime checking | `PrimeSieve` | Trial division example for prime detection. |
| Queue | `Queue` | Generic FIFO queue backed by a singly linked list. |
| Matrix spiral traversal | `Spiral` | Reads a matrix in clockwise spiral order. |
| Coordinate spiral | `Spiral2` | Prints bounded coordinates moving outward from an origin. |
| String-to-int conversion | `StringToIntCast` | Manual digit conversion examples. |
| Matrix transpose | `Transpose` | In-place transpose for a square matrix. |
| Sorting | `MyBubbleSort`, `MyInsertionSort`, `MyMergeSort`, `MyQuickSort`, `MyHeapSort` | Basic sorting implementations and placeholders for extension. |
| Binary tree traversal | `BinaryTreeDemo`, `BNode` | Pre-order, in-order, post-order, BFS, and DFS traversal. |

### Practice Problems

| Topic | Package | Problem | Approach |
| --- | --- | --- | --- |
| Arrays and Strings | `com.sadevio.practice.arraysandstrings.reversestring` | Reverse String | Two-pointer in-place swap using `O(1)` extra memory. |
| Arrays and Strings | `com.sadevio.practice.arraysandstrings.squaresofsortedarray` | Squares of a Sorted Array | Two-pointer result fill from right to left in `O(n)` time. |

## Getting Started

### Prerequisites

Install Java 11 or newer and use the included Gradle wrapper.

```bash
java -version
./gradlew --version
```

### Build and Test

Run the full test suite:

```bash
./gradlew clean test
```

Compile the project without running tests:

```bash
./gradlew clean build -x test
```

Generate a source JAR:

```bash
./gradlew sourceJar
```

## Running Specific Examples

The examples are regular Java classes with `main` methods. Compile first:

```bash
./gradlew classes
```

Then run a specific class with the Gradle runtime classpath:

```bash
java -cp build/classes/java/main com.sadevio.examples.BinarySearch
java -cp build/classes/java/main com.sadevio.binarytree.BinaryTreeDemo
java -cp build/classes/java/main com.sadevio.patterns.adapter.AdapterPatternDemo
java -cp build/classes/java/main com.sadevio.patterns.proxy.ProxyPatternDemo
java -cp build/classes/java/main com.sadevio.patterns.facade.TestBankAccount
java -cp build/classes/java/main com.sadevio.practice.arraysandstrings.reversestring.ReverseStringDemo
java -cp build/classes/java/main com.sadevio.practice.arraysandstrings.squaresofsortedarray.SquaresOfSortedArrayDemo
```

Run a specific practice test:

```bash
./gradlew test --tests com.sadevio.practice.arraysandstrings.reversestring.SolutionTest
./gradlew test --tests com.sadevio.practice.arraysandstrings.squaresofsortedarray.SolutionTest
```

Interactive examples such as Tic-Tac-Toe and Battleship read from standard input:

```bash
java -cp build/classes/java/main com.sadevio.game.tictactoe.GameMain
java -cp build/classes/java/main com.sadevio.game.battleship.BattleShipDemo
```

## Implementation Notes

- Examples favor readability over micro-optimizations.
- JavaDoc is used to explain the intent of classes and public methods.
- Pattern examples print to the console so behavior is easy to observe without a UI.
- Tests currently cover the main behavior of selected design-pattern examples.
- Some examples intentionally remain small exercises, making them good candidates for contributors to add edge-case handling and stronger tests.

## Development Guidelines

When adding or improving examples:

- keep each concept isolated in its own package or class;
- add JavaDoc for public classes, interfaces, constructors, and methods;
- add JUnit tests for reusable logic;
- avoid unrelated refactoring in teaching examples;
- prefer clear names over abbreviations;
- document any known limitation in the class JavaDoc or README.

## Suggested Exercises for Contributors

- Add unit tests for all algorithm classes.
- Complete `MyHeapSort` with a full heap-sort implementation.
- Add benchmark notes comparing sorting algorithms on small and large arrays.
- Refactor interactive games so input can be mocked in tests.
- Add package-level documentation with `package-info.java` files.

## License

No project license file is currently defined for this learning repository. Add a license before publishing or accepting external contributions.
