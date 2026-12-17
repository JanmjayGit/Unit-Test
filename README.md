# Unit Testing Guide

This repository demonstrates Java unit testing with JUnit 5 and Spring Boot. It is a Maven multi-module project:

- The root module is a Spring Boot project.
- `unit-test` is a Maven child module containing calculator, factorial, and student-service examples.
- Test sources use JUnit Jupiter; Spring test support comes from `spring-boot-starter-test`.

## Project Structure

```text
unit-testing/
|-- pom.xml
|-- src/main/java/com/unit/test/
|   |-- Calculator.java
|   `-- UnitTestingApplication.java
`-- src/test/java/com/unit/test/
    |-- CalculatorTest.java
    `-- UnitTestingApplicationTests.java

unit-test/
|-- pom.xml
`-- src/
    |-- main/java/com/unit/test/
    |   |-- Calculator.java
    |   |-- Factorial.java
    |   |-- Main.java
    |   |-- Student.java
    |   |-- StudentNotFoundException.java
    |   `-- StudentService.java
    `-- test/java/com/unit/test/
        |-- annotations/
        |   |-- CalculatorTest.java
        |   |-- FactorialTest.java
        |   |-- BeforeAllDemoTest.java
        |   |-- BeforeEachDemoTest.java
        |   |-- AfterEachDemoTest.java
        |   `-- AfterAllDemoTest.java
        `-- assertions/
            `-- StudentServiceTest.java
```

## Maven and Java Configuration

The root project uses Spring Boot `4.2.0`, Java `21`, and package type `pom`. Its child module, `unit-test`, is compiled with source and target level `23`.

The child module declares `org.junit.jupiter:junit-jupiter-engine` as a test dependency. The root module provides JUnit and Spring test support through `spring-boot-starter-test`.

Run all tests from the repository root:

```bash
./mvnw test
```

Run tests only in the child module:

```bash
./mvnw -pl unit-test test
```

## What a Unit Test Is

A unit test verifies a small unit of behavior in isolation, usually a method or a small class. The examples follow Arrange-Act-Assert:

1. **Arrange:** Create the object and test data.
2. **Act:** Call the method under test.
3. **Assert:** Compare the result or behavior with the expected result.

```java
@Test
void subtractTest() {
    Calculator calculator = new Calculator();
    int actualResult = calculator.subtract(20, 10);
    assertEquals(10, actualResult);
}
```

Good tests are fast, independent, repeatable, deterministic, and self-explanatory.

## JUnit Jupiter Test Definitions

JUnit Jupiter is JUnit 5. Mark a test method with `@Test`.

```java
@Test
public void addTest() {
    // Arrange, act, and assert
}
```

Test classes and methods in this repository are package-visible or `public`. JUnit 5 does not require tests to be `public`; package-visible methods are valid.

Method names describe the behavior being tested. Examples include `addTest`, `factorialTest`, `getStudentByIdTestAssertNotNull`, and `getStudentsByNameTestUsingAssertThrows`.

## Test Types and Examples

### Arithmetic Unit Tests

`Calculator` exposes `add`, `subtract`, `multiply`, and `divide`.

The tests verify addition, subtraction, multiplication, and division. Division by zero throws `ArithmeticException` in `Calculator.divide`, but the suite does not yet contain an executable divide-by-zero test.

### Factorial Unit Tests

`Factorial.factorial(int number)` iteratively calculates `number!`. `FactorialTest` checks that factorial of `2` equals `2`.

Additional cases could cover zero, positive values, negative values, and integer overflow according to the required behavior.

### Student Service Tests

`StudentService` maintains an in-memory `List<Student>` and provides:

- `getStudents()`
- `addStudent(Student)`
- `getStudentById(int)`
- `getStudentsByName(String)`

`StudentNotFoundException` is a custom `RuntimeException` thrown when a name lookup has no match.

The student tests demonstrate collection state, null/non-null objects, equality, inequality, and exceptions.

### Spring Context Test

`UnitTestingApplicationTests` is a Spring integration test:

```java
@SpringBootTest
class UnitTestingApplicationTests {
    @Test
    void contextLoads() {
    }
}
```

`@SpringBootTest` loads the Spring application context. This verifies application configuration and component wiring, but is more expensive than a pure unit test.

## JUnit Annotations

### `@Test`

Marks a method as a test case.

### `@DisplayName`

Replaces the technical test or class name in reports.

```java
@DisplayName("Calculator operations test")
class CalculatorTest {
}
```

The repository also uses emojis in display names, such as `"addition of two numbers"` and `"Division of two numbers"`.

### `@Disabled`

Prevents a test from executing. JUnit reports it as skipped.

```java
@Disabled("do not test")
@Test
void addTest() {
}
```

The calculator addition test in `unit-test/src/test/java/com/unit/test/annotations/CalculatorTest.java` is disabled.

### `@BeforeAll`

Runs once before all tests in the class. The method must be static in the default JUnit lifecycle.

```java
@BeforeAll
static void setUpBeforeClass() {
    calculator = new Calculator();
}
```

Used by `BeforeAllDemoTest` and `AfterAllDemoTest`.

### `@BeforeEach`

Runs before every test method. It creates fresh test fixtures.

```java
@BeforeEach
void setUp() {
    calculator = new Calculator();
}
```

Used by `BeforeEachDemoTest` and `AfterEachDemoTest`.

### `@AfterEach`

Runs after every test method. It clears or closes test resources.

```java
@AfterEach
void tearDown() {
    calculator = null;
}
```

### `@AfterAll`

Runs once after all tests in the class.

```java
@AfterAll
static void tearDownAfterClass() {
    calculator = null;
}
```

Lifecycle order is:

```text
@BeforeAll
  @BeforeEach
    @Test
  @AfterEach
  ... repeat for each test
@AfterAll
```

## Assertions

Assertions are imported from `org.junit.jupiter.api.Assertions`.

### `assertEquals`

Checks that an expected value equals an actual value.

```java
assertEquals(30, actualResult);
assertEquals("Gaurav", actualObject.getName());
assertEquals(actualObject.getId(), 1, "Student id is equal");
```

Failure messages can be strings or `Supplier<String>` instances. A supplier is evaluated only when the assertion fails.

### `assertNotEquals`

Checks that two values are different.

```java
assertNotEquals(2, actualObject.getId());
assertNotEquals("Janmjay", actualObject.getName());
```

### `assertTrue`

Checks that a boolean condition is true.

```java
assertTrue(actualResult);
assertTrue(() -> actualResult);
assertTrue(actualResult, "List of student is Empty");
assertTrue(() -> actualResult, "List of student is Empty");
assertTrue(actualResult, () -> "List of student is Empty");
assertTrue(() -> actualResult, () -> "List of student is Empty");
```

The lambda forms use `BooleanSupplier`, a Java functional interface.

### `assertFalse`

Checks that a boolean condition is false.

```java
assertFalse(() -> actualResult, () -> "List of student is not Empty");
```

### `assertNull`

Checks that an object is `null`.

```java
assertNull(actualObject);
assertNull(actualObject, "student object id null");
assertNull(actualObject, () -> "student object is null");
```

In `StudentServiceTest`, null assertion examples are mostly commented out.

### `assertNotNull`

Checks that an object is not `null`.

```java
assertNotNull(actualObject);
assertNotNull(actualObject, "List of student is not null");
assertNotNull(actualObject, () -> "List of student is not null");
```

### `assertThrows`

Checks that the supplied executable throws an expected exception.

```java
assertThrows(StudentNotFoundException.class, () -> {
    studentService.getStudentsByName("Punit");
});
```

The lambda implements `Executable`. The assertion passes only when the exact exception type or a subclass is thrown.

Failure messages can also be supplied:

```java
assertThrows(
    StudentNotFoundException.class,
    () -> studentService.getStudentsByName("Janmjay"),
    "StudentNotFound Exception should be thrown"
);

assertThrows(
    StudentNotFoundException.class,
    () -> studentService.getStudentsByName("gaurav"),
    () -> "StudentNotFound Exception should be thrown"
);
```

## Functional Interface Types Used in Tests

| Type | Package | Abstract method | Typical use |
|---|---|---|---|
| `Test` | `org.junit.jupiter.api` | Annotation | Marks a test method |
| `BooleanSupplier` | `java.util.function` | `boolean getAsBoolean()` | Supplies a boolean assertion condition |
| `Supplier<T>` | `java.util.function` | `T get()` | Supplies a lazily evaluated failure message or value |
| `Executable` | `org.junit.jupiter.api.function` | `void execute() throws Throwable` | Executes code checked for an exception |

## Test Fixture Types

- `Calculator`: Arithmetic operations and division-by-zero handling.
- `Factorial`: Iterative factorial calculation.
- `Student`: A simple domain object with `id` and `name`.
- `StudentService`: An in-memory student collection.
- `StudentNotFoundException`: A custom runtime exception for missing student names.

Use a new `Calculator`, `Factorial`, or `StudentService` instance for isolated tests. `StudentService` should receive a new instance per test so list state does not leak between test cases.

## Test Naming and Structure

The repository organizes tests by concern:

- `annotations`: JUnit lifecycle and display annotations
- `assertions`: JUnit assertion examples
- Root module: basic Spring and calculator tests

Recommended test method structure:

```java
@Test
void behaviorUnderTest() {
    // Arrange
    StudentService service = new StudentService();
    Student student = new Student(104, "Punit");

    // Act
    service.addStudent(student);
    Student result = service.getStudentById(104);

    // Assert
    assertNotNull(result);
    assertEquals("Punit", result.getName());
}
```

## Types of Tests Demonstrated

| Test type | Status | Example |
|---|---|---|
| Basic unit test | Present | Calculator add/subtract/multiply/divide |
| Assertion examples | Present | `StudentServiceTest` |
| Lifecycle test | Present | Before/after all/each demo classes |
| Disabled test | Present | Disabled calculator addition test |
| Display-name test | Present | Calculator annotation test |
| Exception test | Present | `assertThrows` with `StudentNotFoundException` |
| Spring context test | Present | `UnitTestingApplicationTests` |
| Parameterized test | Not currently used | Requires `@ParameterizedTest` and parameter sources |
| Mock-based unit test | Not currently used | Requires a mocking library such as Mockito |

## Assertions and Edge Cases Worth Adding

- Calculator division by zero: assert `ArithmeticException`.
- Calculator negative and integer results.
- Factorial for `0`, `1`, negative values, and overflow behavior.
- Student lookup for an existing name and a missing name.
- Student list initial state and post-add state.
- `StudentNotFoundException` message text.
- Spring context loading with explicit configuration.

When setup is duplicated across tests, prefer `@BeforeEach`. Use `@BeforeAll` only for class-wide setup that is safe for every test.
