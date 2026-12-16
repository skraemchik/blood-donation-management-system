# Blood Donation Management System — presentation

## Slide 1 — Blood Donation Management System
Java console application for donor records, blood stock, and recipient requests.

## Slide 2 — The problem and solution
Blood bank staff need a simple way to find donors and track incoming and requested units. This demo records donors, requests, and stock in memory.

## Slide 3 — Main workflow
Register donor → record donation → update stock → register request → check availability → fulfill request and deduct units.

## Slide 4 — Class model
`Person` (abstract) is the parent. `Donor` and `Recipient` extend it. `BloodBank` owns records and rules. `Main` handles the menu. `BloodType` validates groups.

## Slide 5 — OOP criteria
Encapsulation: private fields and validation. Inheritance: donor/recipient reuse Person. Abstraction: abstract Person contract. Polymorphism: Person[] holds both child types and overridden `describe()` prints each correctly. Overloading: donor search accepts a blood type or a type plus minimum age.

## Slide 6 — Arrays and algorithms
Fixed object arrays plus active counts. Loops implement adding, ID search, blood type filtering, and deletion by shifting elements left.

## Slide 7 — Business rules
A donation must have positive units and a valid donor. A request is fulfilled only if matching stock is sufficient; then stock is reduced and request state changes.

## Slide 8 — Validation and resilience
Reject invalid type, age, units, duplicate/missing ID, and full arrays. Console input retries non-integer values. Errors are presented as readable messages.

## Slide 9 — Demo and checks
Run `SelfTest`; show PASS results. In the menu, add units for donor 1, fulfill request 3, and show inventory before and after.

## Slide 10 — Limits and next steps
Data resets at exit; no login or database. Real deployment would require persistent storage, access control, audit trail, privacy controls, and medically validated compatibility logic. This student demo is not for clinical decisions.

