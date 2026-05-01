# Design Notes

## Why `ArrayList` Instead of Arrays
`ArrayList` is dynamic and grows automatically, which is useful for in-memory CRUD-style operations where the number of students, courses, and enrollments changes over time. Arrays have fixed size and require manual resizing logic, which adds complexity for no gain in this project.

`ArrayList` also provides built-in helper methods such as `add`, `removeIf`, and stream compatibility, making repository code clearer and shorter.

## Where `static` Was Used and Why
`static` members are used in `IdGenerator` for entity counters and next-ID methods. This guarantees shared counters across the whole application lifecycle without creating utility class instances.

`static final` constants are used in `AppConstants` and `MenuOptions` so menu values and message prefixes stay centralized, immutable, and easy to reuse.

## Where Inheritance Was Used and Why
Inheritance is used as `Person -> Student`. Common fields (`id`, names, `email`) and shared behavior (`getDisplayName`, `toString`) are defined once in `Person`.

`Student` extends this base and adds student-specific fields (`batch`, `active`) plus an overridden display format. This reduces duplication and keeps domain modeling aligned with OOP principles.

