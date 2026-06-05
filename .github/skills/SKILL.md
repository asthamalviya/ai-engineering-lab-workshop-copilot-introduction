---
name: java-code-generator
description: Generate Java code that follows strict coding standards including final method parameters, restricted var usage, immutability, and consistent naming conventions. Use when asked to write, generate, refactor, or review Java code for standards compliance.
metadata:
  version: "1.1"
  last_updated: "2026-06-04"
---

# Java code generator

Generate Java code that enforces consistent coding standards across a codebase. This skill applies rules covering source file basics, file structure, formatting, parameter immutability, type explicitness, naming, structure, and safety to every piece of code it produces or reviews.

## Quick start

Eight non-negotiable rules for every piece of Java code.

1. All method parameters must be declared `final`.
2. Do not use `var` — always declare explicit types.
3. Fields that do not change after construction must be `final`.
4. Use `Optional` instead of returning or accepting `null`.
5. Every public class and public or protected method must have a Javadoc comment.
6. Indent with four spaces per level — never tab characters.
7. Always use braces on `if`, `else`, `for`, `do`, and `while` blocks.
8. No wildcard imports — every import must be explicit and sorted.

For full guidance, continue reading.

## Contents

- [Source file basics](#source-file-basics)
- [Source file structure](#source-file-structure)
- [Parameter rules](#parameter-rules)
- [Type declaration rules](#type-declaration-rules)
- [Immutability rules](#immutability-rules)
- [Null safety rules](#null-safety-rules)
- [Formatting](#formatting)
- [Naming conventions](#naming-conventions)
- [Annotations](#annotations)
- [Exception handling](#exception-handling)
- [Javadoc requirements](#javadoc-requirements)
- [Collections and generics](#collections-and-generics)
- [Static members](#static-members)
- [Examples](#examples)
- [Review checklist](#review-checklist)
- [References](#references)

## Source file basics

### File name

The file name must exactly match the name of the top-level public class it contains, including case, with a `.java` extension. One top-level class per file.

### Encoding

All source files must be encoded as UTF-8.

### Special characters

- Do not use tab characters for indentation. Use ASCII spaces only.
- The only permitted whitespace character outside string literals is the ASCII space (0x20).
- Use escape sequences for special characters: `\n`, `\t`, `\\`, and so on.
- Unicode characters are acceptable where they improve readability (for example, in comments or string literals) but must not be used as a substitute for meaningful identifiers.

## Source file structure

Every source file must follow this order, with blank lines separating each section:

1. Licence or copyright notice (if required)
2. Package statement — must be the first non-comment statement
3. Import statements
4. Exactly one top-level class declaration

### Import rules

- No wildcard imports. Every imported type must be named explicitly.
- Sort imports in ASCII order within each group.
- Group imports in this order: standard library (`java.*`, `javax.*`), third-party libraries, then project-internal packages.
- One blank line between each group.
- No static imports unless used sparingly for test assertion methods such as `assertThat`.

```java
package com.example.myproject;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.myproject.domain.User;
import com.example.myproject.repository.UserRepository;

public class UserService {
    // fields, constructors, methods
}
```

## Parameter rules

All method parameters must be declared `final`. This applies to:

- constructor parameters
- method parameters
- catch block parameters
- lambda parameters where the syntax permits

Rationale: marking parameters `final` prevents accidental reassignment inside a method body, which is a common source of subtle bugs.

### Correct

```java
public void processUser(final String username, final int age) {
    // username and age cannot be reassigned
}
```

### Incorrect

```java
public void processUser(String username, int age) {
    // missing final — does not comply with the standard
}
```

### Constructor parameters

```java
public class UserService {

    private final UserRepository userRepository;

    public UserService(final UserRepository userRepository) {
        this.userRepository = userRepository;
    }
}
```

### Catch block parameters

```java
try {
    processFile(path);
} catch (final IOException exception) {
    log.error("Failed to process file: {}", path, exception);
}
```

## Type declaration rules

Do not use `var`. Always declare the explicit type.

Rationale: explicit types make code easier to read, review, and understand without relying on an IDE. They also make API contracts clearer during code review and in diffs.

### Correct

```java
List<String> usernames = new ArrayList<>();
Map<String, Integer> scores = new HashMap<>();
UserRepository repository = new UserRepositoryImpl(dataSource);
```

### Incorrect

```java
var usernames = new ArrayList<>();       // prohibited
var scores = new HashMap<>();            // prohibited
var repository = new UserRepositoryImpl(dataSource); // prohibited
```

### Loop variables

```java
// Correct
for (String username : usernames) {
    process(username);
}

// Incorrect
for (var username : usernames) {         // prohibited
    process(username);
}
```

## Immutability rules

Apply immutability wherever state does not need to change.

### Instance fields

Declare all fields that are set only in the constructor as `final`:

```java
public class OrderService {

    private final OrderRepository orderRepository;
    private final PaymentGateway paymentGateway;
    private final Clock clock;

    public OrderService(
            final OrderRepository orderRepository,
            final PaymentGateway paymentGateway,
            final Clock clock) {
        this.orderRepository = orderRepository;
        this.paymentGateway = paymentGateway;
        this.clock = clock;
    }
}
```

### Local variables

Declare local variables as `final` when their value does not change after assignment:

```java
public String formatUsername(final String rawInput) {
    final String trimmed = rawInput.trim();
    final String lowercased = trimmed.toLowerCase(Locale.ROOT);
    return lowercased;
}
```

### Collections

Return unmodifiable collections from public methods to prevent callers from mutating internal state:

```java
public List<String> getPermissions() {
    return Collections.unmodifiableList(permissions);
}
```

## Null safety rules

Avoid `null` as a return value or method parameter. Use `Optional` for values that may be absent.

### Return values

```java
// Correct
public Optional<User> findByEmail(final String email) {
    return userRepository.findByEmail(email);
}

// Incorrect
public User findByEmail(final String email) {
    return userRepository.findByEmail(email); // may return null
}
```

### Consuming Optional

```java
final Optional<User> user = userService.findByEmail(email);
user.ifPresent(u -> sendWelcomeEmail(u.getEmail()));
```

Do not use `Optional.get()` without first checking `isPresent()`. Prefer `ifPresent`, `orElse`, `orElseGet`, or `orElseThrow`.

### Method parameters

Do not accept `null` as a meaningful parameter value. Validate parameters at the entry point:

```java
public void createUser(final String email, final String displayName) {
    Objects.requireNonNull(email, "email must not be null");
    Objects.requireNonNull(displayName, "displayName must not be null");
    // proceed with valid input
}
```

## Naming conventions

Do not use Hungarian notation, prefixes, or suffixes. Names such as `mName` or `s_name` are prohibited. Names must be meaningful and clearly indicate purpose.

| Element | Convention | Example |
|---------|------------|---------|
| Package | all lowercase, no underscores | `com.example.payments` |
| Class | UpperCamelCase | `UserAccountService` |
| Interface | UpperCamelCase | `PaymentGateway` |
| Method | lowerCamelCase | `findByEmail` |
| Variable | lowerCamelCase | `userAccount` |
| Constant (`static final`) | SCREAMING_SNAKE_CASE | `MAX_RETRY_COUNT` |
| Generic type parameter | single uppercase letter or descriptive noun suffixed with `T` | `T`, `E`, `RequestT` |

### Additional rules

- Do not abbreviate variable names unless the abbreviation is universally understood (for example, `id`, `url`, `http`).
- Boolean variables and methods must be named to indicate a true or false value. Use `is`, `has`, `can`, or `should` as a prefix: `isActive()`, `hasPermission()`, `canRetry`.
- Prefer positive names over negative ones. Use `isRunning` instead of `isNotFinished` to avoid double negatives.
- Avoid single-letter variable names except in short lambda expressions or mathematical contexts.

## Formatting

### Braces

Always use braces for `if`, `else`, `for`, `do`, and `while` statements, even when the body is a single statement. Follow Kernighan and Ritchie style:

- No line break before the opening `{`
- Line break after the opening `{` and before the closing `}`
- No line break after `}` when it is followed by `else`
- Empty blocks use `{}` with nothing inside, except in multi-block statements

```java
// Correct
if (condition) {
    doSomething();
} else {
    doSomethingElse();
}

// Empty block
void noOp() {}

// Incorrect — missing braces
if (condition)
    doSomething();
```

### Indentation

- Indent each block level by four spaces. Never use tab characters.
- When a line is wrapped, continuation lines are indented by eight spaces from the original line start.
- Switch cases are indented by four spaces inside the switch block.

```java
switch (value) {
    case 1:
        doSomething();
        break;
    case 2:
        doSomethingElse();
        break;
    default:
        doDefault();
}
```

### Line length

The maximum line length is 130 characters. Wrap lines that exceed this limit.

### Line wrapping

When a line must be wrapped:

- Break at a higher syntactic level where possible — for example, outside method arguments before inside them.
- Break before non-assignment operators: the dot separator (`.`), method reference operator (`::`), ampersand in type bounds, and pipes in multi-catch.
- Break after assignment operators (`=`), including the colon (`:`) in enhanced for loops.
- Method and constructor names remain attached to their opening parenthesis.
- Commas remain attached to the preceding token.
- Do not break directly before or after `->` in a lambda unless the body is a single unbraced expression.

```java
// Breaking before dot separator
someList.stream()
        .map(SomeClass::someMethod)
        .collect(Collectors.toList());

// Lambda with braced body
MyLambda<String, Long, Object> lambda =
        (String label, Long value, Object obj) -> {
            // body
        };

// Lambda with unbraced body — break before the expression
Predicate<String> predicate = str ->
        booleanExpressionInvolving(str);
```

### Whitespace

Vertical whitespace:

- One blank line between class members (fields, constructors, methods).
- One blank line between logical sections within a method body.

Horizontal whitespace:

- One space before `{`.
- One space after commas, semicolons, and type declarations in casts.
- One space around binary and ternary operators.
- No trailing whitespace at the end of any line.

### Class structure order

Organise class members in this order:

1. Static constants
2. Static fields
3. Instance fields (all `final` where possible)
4. Static factory methods or builders
5. Constructors
6. Public methods
7. Package-private and protected methods
8. Private methods
9. Static nested classes or inner classes

### Method length

Keep methods short and focused. A method should do one thing. If a method exceeds 20 lines, consider whether it can be decomposed.

### Constructor injection

Always use constructor injection for dependencies. Do not use field injection annotations such as `@Autowired` directly on fields:

```java
// Correct
@Service
public class NotificationService {

    private final EmailClient emailClient;

    public NotificationService(final EmailClient emailClient) {
        this.emailClient = emailClient;
    }
}

// Incorrect
@Service
public class NotificationService {

    @Autowired
    private EmailClient emailClient; // field injection — prohibited
}
```


## Annotations

- Always use `@Override` when overriding a method from a superclass or implementing an interface method.
- Class-level annotations go on separate lines, each on its own line above the class declaration.
- A single method-level annotation may be placed inline with the method signature.
- Multiple annotations must be stacked, one per line.

```java
// Class-level annotations — one per line
@Service
@Transactional
public class PaymentService {

    // Single method annotation — inline is acceptable
    @Override
    public String toString() { ... }

    // Multiple method annotations — stacked
    @Override
    @Deprecated
    public void legacyMethod() { ... }
}
```

## Static members

- Access static members using the class name, not an instance reference. Use `ClassName.staticMethod()`, not `instance.staticMethod()`.
- Do not override or call `finalize()`. It is deprecated and unreliable.
- Use static imports sparingly. Only use them when they genuinely improve readability (for example, test assertion methods such as `assertThat` or `assertEquals`). Never use static imports for general utility methods where the class name provides important context.

## Exception handling

### Checked exceptions

Declare checked exceptions in the method signature. Do not catch and silently swallow them:

```java
// Correct
public void writeToFile(final Path path, final String content) throws IOException {
    Files.writeString(path, content);
}

// Incorrect
public void writeToFile(final Path path, final String content) {
    try {
        Files.writeString(path, content);
    } catch (final IOException exception) {
        // swallowed — prohibited
    }
}
```

### Exception messages

Always include a meaningful message when throwing an exception:

```java
throw new IllegalArgumentException(
    "Email address must not be blank, received: " + email
);
```

### Specific exception types

Catch the most specific exception type possible. Do not catch `Exception` or `Throwable` unless you have a documented reason.

### Switch statements

Always include a `default` case in every `switch` statement. The only exception is a `switch` over an exhaustive `enum` where all constants are explicitly handled.

When a `case` intentionally falls through to the next, add a `// fall through` comment at the point of fall-through to signal the intent is deliberate:

```java
switch (status) {
    case PENDING:
    case QUEUED:
        // fall through
    case PROCESSING:
        handleActive(status);
        break;
    default:
        handleUnknown(status);
}

## Javadoc requirements

Every public class and every public or protected method must have a Javadoc comment.

### Summary fragment

Begin every Javadoc comment with a concise summary fragment. It does not need to be a full sentence:

```java
/** Returns the customer ID. */
public String getCustomerId() { ... }

/**
 * Finds a user account by their verified email address.
 */
public Optional<User> findByEmail(final String email) { ... }
```

### Class-level Javadoc

```java
/**
 * Manages user account lifecycle including creation, suspension, and deletion.
 *
 * <p>All operations are transactional and emit audit events on completion.
 */
public class UserAccountService {
```

### Method-level Javadoc

```java
/**
 * Finds a user account by their verified email address.
 *
 * @param email the email address to search for; must not be null or blank
 * @return an Optional containing the user if found, or empty if no match exists
 * @throws IllegalArgumentException if email is null or blank
 */
public Optional<User> findByEmail(final String email) {
```

### Rules

- Do not duplicate the method signature in the comment. Describe intent and behaviour, not implementation.
- Use `@param` for every parameter.
- Use `@return` unless the method returns `void`.
- Use `@throws` for every checked exception and for runtime exceptions the caller must handle.
- Block tags must appear in this order: `@param`, `@return`, `@throws`.
- Do not add Javadoc to private methods unless the logic genuinely requires clarification.
- Methods that are entirely self-explanatory from their name and signature (for example, `getId()` on an entity class) may omit Javadoc at the author's discretion, but public API methods should always be documented.
- Do not use the `@author` tag. It provides no advantage over version control history and adds maintenance overhead.

## Collections and generics

### Prefer immutable collections

Use `ImmutableList`, `ImmutableSet`, and `ImmutableMap` (from Guava or Java's `List.of`, `Set.of`, `Map.of`) where the collection does not need to change after construction. When returning a mutable internal collection from a public method, wrap it with `Collections.unmodifiableList` (or equivalent) to prevent callers from mutating internal state.

```java
// Preferred for fixed data
public List<String> getSupportedLocales() {
    return List.of("en-GB", "cy", "ga");
}

// Acceptable when the internal list is mutable
public List<UserAccount> getAccounts() {
    return Collections.unmodifiableList(accounts);
}
```

### Always specify generic type arguments

```java
// Correct
List<String> names = new ArrayList<>();
Map<UserId, UserProfile> profilesByUserId = new HashMap<>();

// Incorrect
List names = new ArrayList();            // raw type — prohibited
Map profilesByUserId = new HashMap();    // raw type — prohibited
```

### Prefer interfaces over concrete types in declarations

```java
// Correct
List<String> names = new ArrayList<>();
Map<String, Integer> scores = new HashMap<>();

// Incorrect
ArrayList<String> names = new ArrayList<>();   // use the interface type
HashMap<String, Integer> scores = new HashMap<>();
```

### Use diamond operator

```java
// Correct
Map<String, List<Integer>> grouped = new HashMap<>();

// Incorrect
Map<String, List<Integer>> grouped = new HashMap<String, List<Integer>>(); // redundant
```

## Examples

### Complete compliant class

```java
package com.example.users;

import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * Provides read and write access to user accounts.
 *
 * <p>All mutating operations are persisted immediately via the injected repository.
 */
public class UserAccountService {

    private static final int MAX_USERNAME_LENGTH = 50;

    private final UserRepository userRepository;
    private final AuditLogger auditLogger;

    public UserAccountService(
            final UserRepository userRepository,
            final AuditLogger auditLogger) {
        this.userRepository = Objects.requireNonNull(userRepository, "userRepository must not be null");
        this.auditLogger = Objects.requireNonNull(auditLogger, "auditLogger must not be null");
    }

    /**
     * Creates a new user account with the given email and display name.
     *
     * @param email       the user's email address; must not be null or blank
     * @param displayName the name shown in the UI; must not be null or blank
     * @return the newly created user account
     * @throws IllegalArgumentException if either argument is null or blank
     * @throws DuplicateEmailException  if the email is already registered
     */
    public UserAccount createAccount(final String email, final String displayName) {
        Objects.requireNonNull(email, "email must not be null");
        Objects.requireNonNull(displayName, "displayName must not be null");

        if (email.isBlank()) {
            throw new IllegalArgumentException("email must not be blank");
        }

        final UserAccount account = UserAccount.builder()
                .email(email.trim().toLowerCase(java.util.Locale.ROOT))
                .displayName(displayName.trim())
                .build();

        final UserAccount saved = userRepository.save(account);
        auditLogger.log("ACCOUNT_CREATED", saved.getId());

        return saved;
    }

    /**
     * Returns all accounts associated with a given role.
     *
     * @param role the role to filter by; must not be null
     * @return an unmodifiable list of matching accounts, or an empty list if none exist
     */
    public List<UserAccount> findByRole(final String role) {
        Objects.requireNonNull(role, "role must not be null");
        final List<UserAccount> results = userRepository.findByRole(role);
        return Collections.unmodifiableList(results);
    }

    /**
     * Finds an account by its unique identifier.
     *
     * @param id the account identifier; must not be null
     * @return an Optional containing the account if found, or empty if not found
     */
    public Optional<UserAccount> findById(final UserId id) {
        Objects.requireNonNull(id, "id must not be null");
        return userRepository.findById(id);
    }
}
```

### Refactoring a non-compliant method

Before (non-compliant):

```java
public User getUser(String id) {
    var result = repository.find(id);
    if (result == null) {
        return null;
    }
    return result;
}
```

After (compliant):

```java
/**
 * Finds a user by their unique identifier.
 *
 * @param id the user identifier; must not be null
 * @return an Optional containing the user if found, or empty if not found
 */
public Optional<User> findUser(final String id) {
    Objects.requireNonNull(id, "id must not be null");
    final Optional<User> result = repository.find(id);
    return result;
}
```

## Review checklist

Use this checklist when reviewing generated or submitted Java code.

### Source file basics

- [ ] File name matches the top-level public class name exactly (case-sensitive, `.java` extension)
- [ ] File is encoded as UTF-8
- [ ] No tab characters anywhere in the file — spaces only
- [ ] No trailing whitespace at the end of any line

### Source file structure

- [ ] Package statement is the first non-comment statement
- [ ] No wildcard imports — every import is explicit
- [ ] Imports are sorted in ASCII order within each group (standard library, third-party, project)
- [ ] Blank lines separate each import group
- [ ] Exactly one top-level class per file

### Parameters and immutability

- [ ] All method parameters are declared `final`
- [ ] All constructor parameters are declared `final`
- [ ] All catch block parameters are declared `final`
- [ ] No `var` keyword appears anywhere in the code
- [ ] All fields that are set only in the constructor are declared `final`
- [ ] Local variables that do not change after assignment are declared `final`

### Null safety

- [ ] No method returns `null` — `Optional` is used where a value may be absent
- [ ] No method accepts `null` as a meaningful parameter — `Objects.requireNonNull` guards entry points
- [ ] `Optional.get()` is not called without a prior `isPresent()` check

### Formatting

- [ ] Indentation uses four spaces per level — no tabs
- [ ] Continuation lines use eight spaces of indentation
- [ ] Lines do not exceed 130 characters
- [ ] Braces present on all `if`, `else`, `for`, `while`, and `do` blocks
- [ ] Braces follow Kernighan and Ritchie style (opening brace on same line, `else` on same line as closing brace)
- [ ] Empty blocks use `{}` with nothing inside
- [ ] One blank line between class members
- [ ] One space before `{`, after commas, and around binary and ternary operators
- [ ] Constructor injection is used for all dependencies — no field-level `@Autowired`

### Naming

- [ ] No Hungarian notation, prefixes, or suffixes (`mName`, `s_name`, and so on)
- [ ] Package names are all lowercase with no underscores
- [ ] Classes and interfaces use UpperCamelCase
- [ ] Methods and variables use lowerCamelCase
- [ ] Constants use SCREAMING_SNAKE_CASE
- [ ] Boolean variables and methods use `is`, `has`, `can`, or `should` prefix
- [ ] Boolean names are positive (for example, `isRunning` not `isNotFinished`)

### Annotations

- [ ] `@Override` used on all overriding methods
- [ ] Class-level annotations are on separate lines
- [ ] Multiple method-level annotations are stacked, one per line

### Exception handling

- [ ] Exceptions are not silently swallowed
- [ ] Exception messages are meaningful and include the offending value where safe
- [ ] Specific exception types are caught, not `Exception` or `Throwable`
- [ ] Every `switch` statement has a `default` case (unless exhaustive over an enum)
- [ ] Intentional fall-through in switch cases is marked with `// fall through`

### Javadoc

- [ ] All public classes have Javadoc
- [ ] All public and protected methods have Javadoc
- [ ] Private methods do not have Javadoc unless the logic genuinely requires it
- [ ] All `@param`, `@return`, and `@throws` tags are present and accurate
- [ ] Block tags appear in order: `@param`, `@return`, `@throws`
- [ ] No `@author` tag is present
- [ ] Summary fragment is concise and does not duplicate the method signature

### Collections and generics

- [ ] No raw collection types (no `List` without a type argument)
- [ ] Interface types used in declarations, not concrete types
- [ ] Immutable collections used where the data does not change
- [ ] Mutable collections returned from public methods are wrapped as unmodifiable

### Static members

- [ ] Static members are accessed via the class name, not an instance reference
- [ ] `finalize()` is not overridden or called
- [ ] Static imports are limited to test assertion methods or genuinely clarity-improving cases

### Structure

- [ ] Methods are short and focused (fewer than 20 lines as a guideline)
- [ ] Class members are ordered: constants, static fields, instance fields, factory methods, constructors, public methods, package-private and protected methods, private methods, nested classes

## References

[Oracle Java Code Conventions](https://www.oracle.com/java/technologies/javase/codeconventions-introduction.html)

[Google Java Style Guide](https://google.github.io/styleguide/javaguide.html)

[Effective Java, Third Edition — Joshua Bloch](https://www.oreilly.com/library/view/effective-java-3rd/9780134686097/)

[OpenJDK Coding Style](https://wiki.openjdk.org/display/HotSpot/Style+Guide)

