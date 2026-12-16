# Blood Donation Management System

A beginner-friendly Java console project for maintaining blood donors, recipient requests, and blood stock. It is an educational in-memory demo, not a clinical or production record system.

## Requirements covered

- Encapsulated classes with private fields, constructors, getters, and validated setters.
- Inheritance: `Donor` and `Recipient` extend abstract `Person`.
- Runtime polymorphism: both child types override `describe()` and are stored together in `Person[]`.
- Method overloading: donor search accepts a blood type alone or a blood type plus minimum age.
- Abstraction: `Person` defines common identity and the abstract `describe()` contract.
- Arrays of objects and manual add, search, filter, and remove algorithms using loops and a real count.
- Continuous `while` console menu with `switch` actions.
- Blood type and age validation, stock calculation, request fulfillment, and stock deduction.
- Friendly handling of invalid input, missing IDs, duplicate IDs, full arrays, and insufficient stock.

## Run

Requires JDK 17 or newer.

```bash
javac -d out src/bloodbank/*.java
java -cp out bloodbank.Main
```

Run the built-in checks:

```bash
java -cp out bloodbank.SelfTest
```

The application starts with two demo donors and one demo request. Choose menu option `0` to exit.

## Project structure

| File | Responsibility |
|---|---|
| `Person.java` | Abstract parent class; shared identity and encapsulation |
| `Donor.java` | Donor details and donation count |
| `Recipient.java` | Blood request and fulfillment state |
| `BloodType.java` | Allowed blood group values and validation |
| `BloodBank.java` | Arrays, search/filter/remove, inventory, and business rules |
| `Main.java` | Console input, menu, and user-facing messages |
| `SelfTest.java` | Dependency-free checks of core behavior |

## Important scope note

Data is kept in memory and resets when the program exits. The assignment rubric asks for Java OOP, arrays, menu logic, and validation; persistent storage and medical compatibility rules were not specified. The demo only matches a request to the same blood type. It must not be used for actual medical decisions.

See [`DEFENSE_GUIDE.md`](DEFENSE_GUIDE.md) for a step-by-step explanation and [`PRESENTATION.md`](PRESENTATION.md) for the slide outline. The PowerPoint file is [`Blood_Donation_Management_System.pptx`](Blood_Donation_Management_System.pptx).

