# P06E02 — Call Me Maybe (Java Phone Book)

Welcome! This small Java project is designed to help beginner to intermediate developers practice core Java concepts using a simple, familiar domain: a phone book. You will explore classes and objects, collections, streams and lambdas, method references, and more — all within a compact, approachable codebase.

## 1. Introduction

The goal of this project is educational: to show how everyday tasks (adding, finding, updating, and removing contacts) can be implemented cleanly in Java. By reading and extending this code, you’ll get hands-on practice with:

- Modeling data using classes
- Working with Java Collections
- Using the Streams API with lambdas and method references
- Practicing encapsulation and immutability trade-offs
- Reasoning about side effects and collection operations

You can run and modify the app locally with Gradle, experiment in the `main` method, and try your own enhancements.

## 2. Core Concepts Demonstrated

Below are the key Java features highlighted in this project, with direct pointers to where they appear in the code.

- Classes, Objects, and Encapsulation
  - See `src/de/tum/cit/fop/Contact.java` for a simple data model with private fields, a constructor, and getters/setters (`getName`, `setPhoneNumber`, etc.).
  - The `toString()` override in `Contact` demonstrates customizing text representation.

- Java Collections (List, ArrayList)
  - See `src/de/tum/cit/fop/PhoneBook.java` — the `contacts` field is a `List<Contact>` backed by an `ArrayList`.
  - Methods like `addNewContact`, `removeContact`, and `getContacts` show common collection operations.

- Java Streams and Lambdas
  - `findContactNumber(String name)` uses a stream pipeline with `filter` and a method reference `map(Contact::getPhoneNumber)`, then a terminal operation `findAny()`.
    - File: `PhoneBook.java`, method: `findContactNumber`.
  - `removeContact(String name)` shows searching via streaming and then removing from the underlying list.
    - File: `PhoneBook.java`, method: `removeContact`.
  - `updateContactNumber(String name, String newNumber)` demonstrates `findFirst()` and `List#replaceAll` combined with a lambda to update items conditionally.
    - File: `PhoneBook.java`, method: `updateContactNumber`.
  - `findBayernPlayers()` filters by a boolean predicate using a method reference to a getter (`Contact::getIsBayernPlayer`).
    - File: `PhoneBook.java`, method: `findBayernPlayers`.

- Method References
  - `Contact::getPhoneNumber` and `Contact::getIsBayernPlayer` are used in `PhoneBook` stream pipelines.

- Optionals (via stream terminal operations)
  - While the code currently unwraps Optionals using `orElse(null)`, it’s a good place to discuss `Optional<T>` returned by `findAny()`/`findFirst()` and alternatives like `orElseThrow`.
    - File: `PhoneBook.java`, methods: `findContactNumber`, `removeContact`, `updateContactNumber`.

- Overriding `toString()`
  - `Contact#toString()` conditionally formats output based on `isBayernPlayer`.
    - File: `Contact.java`, method: `toString`.

## 3. Project Structure at a Glance

- `src/de/tum/cit/fop/Contact.java`
  - Data class representing a contact with `name`, `phoneNumber`, and `isBayernPlayer`.
  - Provides getters/setters and an overridden `toString()`.

- `src/de/tum/cit/fop/PhoneBook.java`
  - Manages a `List<Contact>` and provides operations to add, find, update, remove, and filter contacts.
  - Demonstrates Streams, lambdas, method references, and list transformation with `replaceAll`.

- `src/de/tum/cit/fop/Main.java`
  - Entry point with a TODO area where you can instantiate `PhoneBook`/`Contact` and experiment with methods using `System.out.println`.

Build tooling:

- Gradle wrapper is included (`gradlew`, `gradlew.bat`).
- Build: `./gradlew build`
- Run (simple console experimentation): place your test code in `Main.main` and run your IDE’s run configuration or:
  - `./gradlew run` if you add the Application plugin/mainClass config, or run via your IDE.

## 4. Ideas for Expansion/Learning

Try some of these small, focused enhancements to deepen your understanding. Each suggestion includes the main concept you’ll practice.

1. Case-insensitive and partial-name search (Streams, Predicates)
   - Extend `findContactNumber` or add `findContactsByName(String query)` to support `contains` and case-insensitive matching.

2. Prevent duplicates using a `Set` and proper equality (Collections, equals/hashCode)
   - Implement `equals`/`hashCode` in `Contact` and store contacts in a `Set<Contact>` or keep a parallel `Map<String, Contact>` for fast lookup by name.

3. Sorting contacts (Comparator, method references)
   - Add a method like `listSortedByName()` using `contacts.stream().sorted(Comparator.comparing(Contact::getName))`.

4. Embrace `Optional`
   - Refactor methods that return `null` to return `Optional<String>` or `Optional<Contact>`. Use `orElse`, `orElseGet`, and `orElseThrow` responsibly.

5. Make `Contact` immutable (Immutability, defensive copying)
   - Replace setters with constructor-only initialization and create updated copies when changing data. Update `PhoneBook` methods accordingly.

6. Implement `Iterable<Contact>` for `PhoneBook`
   - Let `PhoneBook` implement `Iterable<Contact>` so it can be used in enhanced for-loops, practicing custom iterator exposure while preserving encapsulation.

7. Grouping and statistics (Streams collectors)
   - Add methods like `groupByTeam()` or compute counts/percentages of Bayern vs. Augsburg players with `Collectors.groupingBy` and `Collectors.counting`.

8. Persistence layer (I/O, JSON)
   - Save/load contacts to/from a JSON file using a library (e.g., Jackson). Discuss exception handling and resource management (`try-with-resources`).

9. Unit tests (JUnit)
   - Add tests for each `PhoneBook` operation. Practice arranging data, making assertions, and testing both positive and negative paths.

10. Error handling and validation
   - Validate phone numbers and names; throw meaningful exceptions or return error types. Consider using a `Result` pattern.

## Getting Started Quickly

1. Open the project in IntelliJ IDEA (or your preferred IDE).
2. Explore `Contact.java` and `PhoneBook.java` to familiarize yourself with the model and operations.
3. Add sample code to `Main.main` to create contacts and call `PhoneBook` methods.
4. Build with `./gradlew build`. Run your `main` method from the IDE for quick experiments.

Have fun exploring, and don’t hesitate to modify the code — experimentation is one of the best ways to learn Java!
