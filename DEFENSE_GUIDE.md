# Defense guide: Blood Donation Management System

## 1. What the program does

This is a small console program for a blood bank. It keeps donor records, recipient requests, and the number of blood units in stock. The menu lets the operator add records, search donors by blood type, record a donation, fulfill a request, display stock, and remove a person.

## 2. How the pieces fit together

`Main` reads keyboard input and calls methods on one `BloodBank`. `BloodBank` owns the arrays and applies the rules. `Person` is the abstract parent. `Donor` and `Recipient` are concrete child classes. `BloodType` centralizes the list of allowed groups.

When a donor gives units, `BloodBank.recordDonation` finds that ID, confirms it is a `Donor`, validates positive units, increments that blood type's stock, and updates the donor's donation count. When a recipient request is fulfilled, `BloodBank.fulfill` checks the request exists and is waiting, checks stock, subtracts the requested units, and marks the request fulfilled. If there is not enough stock, it returns `false` and leaves the stock unchanged.

## 3. Class-by-class walkthrough

### `Person`

An `abstract` parent because every record has an ID, name, and phone, but the program should create a donor or recipient rather than a generic person. Fields are `private`, so other classes cannot change them directly. Constructor and setters validate input. `describe()` is abstract: each child must provide its own display text.

### `Donor extends Person`

Adds blood type, age, and donation count. Its constructor calls `super(...)` for common identity fields, then checks the blood type and age range. `recordDonation()` changes the donation count. Its `@Override describe()` prints donor-specific fields.

### `Recipient extends Person`

Adds requested blood type, number of units, and a fulfilled flag. Its constructor rejects unknown blood groups and zero/negative units. `markFulfilled()` changes the request state. Its overridden `describe()` reports WAITING or FULFILLED.

### `BloodType`

Stores the eight accepted ABO/Rh labels and provides `isValid`. This avoids slightly different blood type checks in different parts of the program.

### `BloodBank`

Owns `Person[]`, `Donor[]`, `Recipient[]`, and an integer stock array. Separate count fields tell the program how many array slots are actually occupied. Add methods check capacity and duplicate IDs. Search and filtering use `for` loops. The overloaded `findDonorsByType(String)` and `findDonorsByType(String, int)` methods filter by type alone or by type plus minimum age. Removal shifts later entries left and clears the now-unused last slot. `getPeople`, `getDonors`, and `getRecipients` return copies containing only active records.

### `Main`

Prints the menu inside a `while` loop. A `switch` selects the action. `readInt` repeats until the user enters a whole number. Business errors are caught and printed as readable messages instead of terminating the program.

### `SelfTest`

Runs eight small checks without a test framework: find, type filter, overloaded type-and-age filter, donation, fulfillment, stock deduction, removal, and invalid type rejection. An assertion failure stops the test with a clear message.

## 4. Live demonstration script

1. Compile: `javac -d out src/bloodbank/*.java`
2. Run checks: `java -cp out bloodbank.SelfTest` and point out that all checks should say `PASS`.
3. Start app: `java -cp out bloodbank.Main`.
4. Choose `3` to show two demo donors and one waiting request.
5. Choose `7`: show O+ stock is initially zero.
6. Choose `5`, enter donor ID `1`, then `3` units. Show stock becomes 3.
7. Choose `6`, enter request ID `3`. The request for two O+ units is fulfilled; stock becomes 1.
8. Choose `4`, enter `O+`, and explain the manual filter loop.
9. Try an invalid blood type or non-number at a prompt; show the friendly validation message.
10. Choose `0` to exit.

## 5. Likely questions and concise answers

**Why is `Person` abstract?** It holds fields common to people but leaves the specific description to concrete child classes.

**Where is inheritance?** `Donor` and `Recipient` use `extends Person` and reuse its ID, name, and phone behavior.

**Where is polymorphism?** A `Person[]` can contain both `Donor` and `Recipient`. Calling `describe()` uses the implementation belonging to the actual child object.

**Where is encapsulation?** Fields are private; construction and setters validate data; callers use methods rather than direct field access.

**Why arrays instead of ArrayList?** The rubric explicitly asks for object arrays and manual algorithms. The count fields identify the used prefix of each fixed-size array.

**How does removal work?** Find the index, shift later elements one place left, set the old last slot to `null`, and decrement the count.

**What if the array is full?** `ensureRoom` throws `IllegalStateException`, which `Main` catches and prints. No index beyond the array is accessed.

**What if requested stock is unavailable?** `fulfill` returns false before deducting anything, so inventory stays unchanged.

**Does data survive restart?** No. This assignment version stores data in memory. A real system would need a database, authentication, audit logs, privacy safeguards, and validated medical compatibility rules.

**Is this safe for real patient care?** No. It is an educational demo, and matching only exact labels is not a clinical compatibility algorithm.

## 6. Rubric map

| Rubric area | Where to show it |
|---|---|
| Classes and encapsulation | `Person`, `Donor`, `Recipient`; private fields and validation |
| Inheritance | `Donor extends Person`, `Recipient extends Person` |
| Polymorphism | `Person[]` and overridden `describe()` methods |
| Abstraction | Abstract `Person` and abstract `describe()` |
| Object arrays | Arrays and active counts in `BloodBank` |
| Add/search/filter/remove | `addDonor`, `findPerson`, `findDonorsByType`, `removePerson` |
| Menu loop | `while` and `switch` in `Main` |
| Business rules | Donation stock, request fulfillment, unit deduction |
| Validation | Constructors, setters, `readInt`, and caught exceptions |
| Readability | Separate classes and focused methods |

