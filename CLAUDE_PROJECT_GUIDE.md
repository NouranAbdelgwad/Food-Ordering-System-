# CLAUDE_PROJECT_GUIDE.md
# Online Food Ordering System — Member 5: Customer Management

> Prepared from the team's `Online_Food_Ordering_Team_Guide_3225.pdf` and the uploaded GitHub repository ZIP. The repository source was inspected on 2026-12-03.
>
> **Verified Member 5-owned source file:** `src/services/CustomerService.java`.
>
> **Important:** The project is currently a skeleton. The classes and methods described in comments are not yet implemented. Do not treat TODO comments as finalized method signatures. Confirm contracts with Member 2 and Member 1 before coding.

## 1. Project overview

The project is an Online Food Ordering System for Java Programming II. The required first version is a console-based Java application with two roles: Admin and Customer.

Project scope from the team guide and repository README:

- Console application first. Swing is optional only after the console version works.
- In-memory storage using `ArrayList` and/or `HashMap`; no database is required.
- No real payment gateway. Payment is simulated (for example, Cash or Card).
- One restaurant per cart/order is the recommended first-version scope.
- Data resets when the application closes.

Repository: `https://github.com/NouranAbdelgwad/Food-Ordering-System-`

## 2. Verified project structure and technology choices

### 2.1 Architecture

The README defines one direction of communication:

`ui -> services -> repositories -> models`

- `ui`: reads input and prints output; no business rules.
- `services`: business logic and validation; never uses `Scanner` or `println`; throws `AppException` for expected errors.
- `repositories`: stores objects in `ArrayList`/`HashMap`.
- `models`: data classes with private fields.
- `app/AppContext.java`: intended single place to create shared repository and service instances.

The team PDF also states that services must not use `Scanner`, `System.out.println()`, or depend on console screens. Service methods should return useful data/results for the UI to display.

### 2.2 Repository structure actually present in the uploaded ZIP

```text
src/
  app/             AppContext.java, Main.java
  enums/           OrderStatus.java, PaymentStatus.java
  exceptions/      AppException.java
  interfaces/      PaymentMethod.java
  models/          User.java, Admin.java, Customer.java, ...
  repositories/    UserRepository.java, FoodRepository.java, ...
  services/        AuthService.java, CustomerService.java, ...
  ui/console/      LoginMenu.java, CustomerMenu.java, AdminMenu.java
  gui/             README.txt (optional Swing phase)
tests/             README.txt (test classes / test-case notes; Member 10 coordinates)
docs/              Class-Design.md, Integration-Checklist.md, Test-Results.md
screenshots/
README.md
.gitignore
```

### 2.3 Build and Java version

- The repository README documents direct compilation with `javac` and running `app.Main`.
- No `pom.xml`, `build.gradle`, or `settings.gradle` was present in the uploaded ZIP. Maven and Gradle are therefore not currently required by the repository snapshot.
- No JDK version is declared in the README or source. **Verify the required JDK with the team/lecturer and source compatibility before selecting one on your PC.**
- The uploaded `tests/README.txt` contains a placeholder instruction; no test framework or test class is present in the ZIP.
- The repository's `.gitignore` excludes `out/`, `bin/`, `.class`, IDE metadata, logs, and `.DS_Store`.

The README's Windows PowerShell compile/run commands are:

```powershell
javac -d out (Get-ChildItem src -Recurse -Filter *.java).FullName
java -cp out app.Main
```

### 2.4 Shared exception

`src/exceptions/AppException.java` is owned by Member 1. It currently extends `RuntimeException` and has a constructor accepting a message string. The README says services should throw `AppException` for expected errors and the UI catches it. Do not change this shared class without Member 1's agreement.

## 3. Your assigned responsibility — Member 5

The team guide calls your role **Customer Management**.

### 3.1 Exact source ownership confirmed from file header

| Path | Owner | Verified header purpose / TODO |
|---|---|---|
| `src/services/CustomerService.java` | Member 5 | `Customer profile + admin customer list. Reuse UserRepository.` TODO: `getProfile`, `updateProfile`, `listCustomers`, `deleteCustomer` |

This is the only source file in the uploaded ZIP marked `OWNER: Member 5`.

### 3.2 Related files that are NOT yours to independently own or rewrite

| Path | Owner | Why you need to coordinate |
|---|---|---|
| `src/models/Customer.java` | Member 2 | Customer model; its header explicitly says Member 5 coordinates fields with Member 2 and there must be only one `Customer.java`. |
| `src/models/User.java` | Member 2 | Abstract parent of Admin and Customer. |
| `src/repositories/UserRepository.java` | Member 2 | Shared in-memory user store, intended for AuthService and CustomerService. |
| `src/services/AuthService.java` | Member 2 | Authentication and role checks. |
| `src/app/AppContext.java` | Member 1 | Shared construction and wiring of repositories/services. |
| `src/exceptions/AppException.java` | Member 1 | Shared exception type used by services. |
| `docs/Class-Design.md` | Member 1 maintains | Agreed method signatures must be recorded here before coding. |
| `tests/` and `docs/Test-Results.md` | Member 10 coordinates | Coordinate test placement and shared test evidence. |

### 3.3 Requirements from the team guide

Member 5's team-guide section says:

- Coordinate the Customer model with Member 2 to avoid two versions of `Customer.java`.
- Implement profile viewing/updating.
- Implement Admin customer-list/update/delete operations required by the team.
- Reuse `UserRepository`; do not create duplicate user storage.

The deliverables are `CustomerService`, profile update/view tests, documented method signatures, and a coordination agreement with Member 2.

The shared service-contract section suggests `getProfile(customerId)`, `updateProfile(...)`, `listCustomers()`, and `deleteCustomer(...)` if included. The repository's `CustomerService.java` header has TODOs for all four names. However, the PDF explicitly makes delete conditional (`if included`). Confirm whether delete is in the agreed scope before implementing it.

### 3.4 Ten practical work items (task breakdown, not ten separately numbered PDF requirements)

1. Coordinate the shared `Customer` model with Member 2.
2. Preserve `Customer extends User`; do not create a second Customer class.
3. Reuse the shared `UserRepository` and existing user records.
4. Implement profile retrieval (`getProfile`) using the agreed customer ID type.
5. Implement profile updating (`updateProfile`) using fields agreed with Member 2.
6. Validate profile updates using the project's conventions and `AppException` where appropriate.
7. Implement customer listing for Admin (`listCustomers`) according to the agreed contract.
8. Implement Admin customer updates only to the extent confirmed by the team and agreed method contract.
9. Implement customer deletion only if confirmed as required; the PDF marks it conditional.
10. Test profile viewing/updating and document signatures, dependencies, decisions, and test results.

These ten items decompose the assignment for planning. They are not a claim that the PDF contains ten separately numbered subpoints under Member 5.

## 4. What the current source actually contains

The uploaded snapshot is a skeleton, not a completed implementation:

- `src/services/CustomerService.java` contains the package declaration and ownership/PURPOSE/TODO comment only; no fields, constructor, or methods are implemented.
- `src/models/Customer.java` is an empty `Customer extends User` skeleton. Its header TODO says add `phone`, `address`, and getters/setters; coordinate with Member 5.
- `src/models/User.java` is an empty abstract class skeleton. Its header TODO lists private `id`, `username`, `password`, and `name` fields, constructor/getters, and empty-username validation.
- `src/repositories/UserRepository.java` is an empty skeleton. Its header TODO lists `save`, `findByUsername`, `findById`, `findAll`, and `delete`.
- `src/app/AppContext.java` contains commented placeholders for shared repositories/services; Member 1 owns it.
- `docs/Class-Design.md` is a template. It lists an AuthService login row and CartService addItem row, but it does not define CustomerService signatures.
- `src/exceptions/AppException.java` is implemented as a simple RuntimeException subclass with a message constructor.
- `tests/README.txt` says test classes/test-case notes go there and Member 10 coordinates; no framework is specified.

The class design file currently documents ID type `int` for all IDs, with a note that Members 3 and 4 should confirm. Verify the agreed Customer ID type with Member 2 / Member 1 rather than assuming the template is finalized.

## 5. Required inspection and coordination before editing

1. Check `git status`, current branch, and existing modifications in the real local clone.
2. Read the current source files again; do not rely solely on this guide if the repository has changed since the uploaded ZIP.
3. Ask Member 2 to confirm `Customer` fields, constructors, getters/setters, ID type, and repository API.
4. Ask Member 1 to confirm exact `CustomerService` signatures, return types, and exception behavior; record them in `docs/Class-Design.md`.
5. Ask the team whether Admin customer update and delete are in the agreed implementation scope. The PDF explicitly says deletion only if included.
6. Confirm how Admin authorization is represented. Reuse the agreed shared authentication/authorization mechanism; do not invent a second login/role system.
7. Confirm where tests should live and what testing approach Member 10 wants.
8. Only then propose the smallest implementation plan and request approval before editing source.

## 6. Implementation rules

- Work primarily in `src/services/CustomerService.java`.
- Modify `src/models/Customer.java`, `src/models/User.java`, or `src/repositories/UserRepository.java` only after explicit coordination with their owner.
- Do not introduce a second `Customer.java`, a second customer repository, or duplicate storage.
- Follow `services -> repositories -> models`; UI calls services and displays returned values.
- No `Scanner`, `System.out.println()`, console menu references, or UI-specific behavior inside services/repositories.
- Reuse the shared repository instance provided through the agreed constructor / `AppContext` wiring.
- Return useful data or clear results rather than printing.
- Use `AppException` for expected service errors in accordance with project convention, after confirming exact messages/behavior with the team.
- Validate only the fields and rules that are agreed and relevant to the profile update. Do not invent profile fields beyond the shared model.
- Do not add database access, persistence, Spring, web APIs, payment logic, Swing screens, Maven/Gradle, or unrelated refactoring.

## 7. Testing and verification

At minimum, plan tests for:

### Profile retrieval
- Existing customer ID returns the expected Customer.
- Unknown ID follows the agreed exception/result behavior.

### Profile update
- A valid update changes the agreed profile fields.
- Invalid/empty values are rejected according to the agreed validation rules.
- Unknown customer ID is handled clearly.
- Fields outside the profile-update scope are not accidentally changed.

### Admin operations (only those approved)
- Customer listing returns expected customers.
- Admin update follows the approved contract and authorization rule.
- Deletion is tested only if confirmed as required.

Also verify no console I/O is in the service, and no shared class/repository was duplicated. Use the project's actual test method once Member 10 confirms it; do not claim tests passed unless they were executed.

The source-only compile command documented by the README is:

```powershell
javac -d out (Get-ChildItem src -Recurse -Filter *.java).FullName
```

Run from the project root. The uploaded ZIP compiled successfully during the initial review using the review environment's `javac 21.0.12`; this does not establish the JDK installed on the user's Windows PC or prove runtime/business behavior.

## 8. Git and team safety

The team workflow in README / PDF says:

- `main` remains stable.
- Each member works on a feature branch.
- Pull latest `main` before starting and before opening a PR.
- Make small, meaningful commits.
- Push the feature branch and open a Pull Request.
- Member 1 reviews/merges; do not push directly to `main`.
- Do not edit another member's files without coordination.
- Do not rename shared classes, fields, or signatures independently.

Suggested branch: `feature/member-5-customer-management`.

Before editing, staging, or committing, inspect `git status` and `git diff`. Stage only the intended owned files; do not blindly stage other members' work. Never discard existing uncommitted work, force-push, reset, or clean files without explaining the consequences and obtaining approval. Do not commit passwords, tokens, personal data, generated binaries, IDE clutter, or temporary files.

## 9. Progress and session continuity

Maintain these project-root files:

- `CLAUDE_PROJECT_GUIDE.md`: durable project instructions and verified requirements.
- `PROGRESS.md`: completed work, modified files, branch/commit, tests actually run, errors and blockers.
- `NEXT_STEPS.md`: ordered next actions and dependencies.
- `DECISIONS.md`: decisions, rationale, date, participants, and confirmation status.
- `AGENTS.md`: shared project instructions for Codex and other coding agents.

Inspect each file before updating it; preserve useful history. Update `PROGRESS.md` and `NEXT_STEPS.md` after every meaningful milestone and before ending a session. Never store credentials or secrets in these files.

## 10. Implementation checklist

### Inspection and coordination
- [ ] Check branch and working-tree status in the actual clone.
- [ ] Confirm Member 5-owned file list (currently one verified file: `src/services/CustomerService.java`).
- [ ] Confirm Customer model fields with Member 2.
- [ ] Confirm UserRepository API and ID type with Member 2.
- [ ] Agree exact CustomerService signatures, return types, and exceptions with Member 1.
- [ ] Confirm whether Admin update/delete operations are in scope.
- [ ] Confirm test placement/framework with Member 10.
- [ ] Record contracts in `docs/Class-Design.md` through the agreed owner/process.

### Implementation
- [ ] Implement only the approved CustomerService operations.
- [ ] Reuse shared UserRepository; do not create duplicate storage.
- [ ] Add focused profile view/update tests.
- [ ] Add Admin list/update/delete tests only for agreed operations.
- [ ] Compile against latest agreed team code.
- [ ] Review diff for ownership violations or accidental changes.

### Delivery
- [ ] Update progress, next steps, and decisions.
- [ ] Commit only approved Member 5 files and agreed documentation.
- [ ] Push the feature branch.
- [ ] Open a PR for Member 1's review.
- [ ] Tell the team what is complete, what remains, test results, and blockers.

## 11. Instructions to Claude

You are assisting Member 5 in a shared university team project. Follow these rules:

1. Inspect first: current Git state, current repository tree, ownership comments, related model/repository/service contracts, and tests.
2. Explain before changing: present exact files and a small implementation plan. Do not edit source until the user approves.
3. Respect scope: modify only confirmed Member 5 files unless the user and file owner approve additional edits.
4. Do not invent APIs: method signatures are not finalized. Mark unknowns and ask the relevant teammate.
5. Keep the architecture: no console I/O in services/repositories; no duplicate Customer model or storage.
6. Make small changes; show diffs and explain their purpose.
7. Test honestly; report commands and actual outcomes. Distinguish not run, failed, and passed.
8. Protect work: inspect status/diff before editing or staging; never discard user/team changes.
9. Obtain explicit approval before changing shared contracts, adding dependencies, making architectural changes, editing other members' files, destructive Git operations, commits, pushes, or PR creation.
10. Update progress files at meaningful milestones and provide a handoff before ending a session.
11. Never request GitHub passwords or store access tokens/secrets in files.

### First response expected from Claude

Before coding, report:

- Current branch and working-tree status.
- Exact Member 5-owned files and their OWNER/PURPOSE/TODO headers.
- Current Customer/User/UserRepository code and APIs.
- Existing AppException and testing conventions.
- Missing or conflicting signatures in `docs/Class-Design.md`.
- Questions for Member 2 / Member 1 / Member 10.
- Proposed minimal implementation plan.

**Do not modify Java source until the user approves the plan and required shared contracts are confirmed.**
