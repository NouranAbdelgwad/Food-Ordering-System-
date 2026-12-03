# Decisions and Agreements — Member 5: Customer Management

Use this file to record decisions that affect shared classes, contracts, behavior, or integration. Do not record assumptions as confirmed decisions.

## Confirmed by supplied project materials

### D-001 — Use the shared Customer model

- **Status:** Confirmed by repository ownership comment and team guide.
- **Decision:** There must be one `Customer.java`. Member 2 owns `src/models/Customer.java`; Member 5 coordinates any required Customer fields with Member 2 and must not create a duplicate.
- **Reason:** Avoid two competing Customer models and keep the shared User inheritance hierarchy consistent.

### D-002 — Reuse UserRepository

- **Status:** Confirmed by repository ownership comment and team guide.
- **Decision:** CustomerService reuses Member 2's `src/repositories/UserRepository.java`; do not create separate customer storage.
- **Reason:** The repository is explicitly described as shared by AuthService and CustomerService.

### D-003 — Preserve layered architecture

- **Status:** Confirmed by README and team guide.
- **Decision:** Follow `ui -> services -> repositories -> models`. Services contain logic/validation, return results, and do not use Scanner or println.
- **Reason:** Keep business logic independent of the console UI.

### D-004 — Deletion is not yet confirmed as required

- **Status:** Conditional / requires team confirmation.
- **Decision:** Do not implement `deleteCustomer` until the team confirms it is included.
- **Reason:** The team guide says Admin list/update/delete operations are required only as agreed and its shared contract marks `deleteCustomer(...)` as “if included”. The current CustomerService header has a delete TODO, but the team guide's conditional wording still needs to be resolved with the team.

## Pending agreements

### P-001 — CustomerService signatures

- **Status:** Pending Member 1 / team agreement.
- **Open points:** Constructor dependencies; parameter types; return types; checked/unchecked error behavior; exact signatures for `getProfile`, `updateProfile`, `listCustomers`, and conditional deletion.
- **Action:** Record final signatures in `docs/Class-Design.md`.

### P-002 — Customer fields and repository API

- **Status:** Pending Member 2 confirmation.
- **Open points:** Final Customer fields, constructor, getters/setters, user ID type, `findById` return type, `findAll` return type, delete behavior, and safe update approach.

### P-003 — Admin authorization

- **Status:** Pending team agreement.
- **Open points:** Whether CustomerService enforces Admin authorization itself or relies on a shared service/application authorization boundary; how current user/role is passed or obtained.

### P-004 — Test setup

- **Status:** Pending Member 10 / team confirmation.
- **Open points:** Test file location and whether tests use plain Java or a framework. No framework/build file is present in the uploaded ZIP.

## Decision log template

For each new decision, add:

- **ID and title:**
- **Date:**
- **Status:** Proposed / Confirmed / Rejected / Superseded
- **Decision:**
- **Reason / alternatives considered:**
- **Agreed by:**
- **Affected files/contracts:**
