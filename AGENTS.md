# Instructions for AI Coding Agents

This repository is the Online Food Ordering System Java team project. Before changing code, read:

1. `CLAUDE_PROJECT_GUIDE.md`
2. `PROGRESS.md`
3. `NEXT_STEPS.md`
4. `DECISIONS.md`
5. `README.md`
6. `docs/Class-Design.md`

## Member 5 scope

The user is Member 5 (Customer Management). The only source file marked `OWNER: Member 5` in the inspected repository snapshot is:

- `src/services/CustomerService.java`

Its header describes customer profile and Admin customer-list behavior, reusing `UserRepository`, with TODOs for `getProfile`, `updateProfile`, `listCustomers`, and `deleteCustomer`.

`src/models/Customer.java`, `src/models/User.java`, and `src/repositories/UserRepository.java` are owned by Member 2. Coordinate with Member 2; do not independently change these files or create duplicates. `deleteCustomer` is conditional in the team guide and requires team confirmation.

## Mandatory working rules

- Inspect current Git status, diffs, source files, and ownership comments before editing.
- Do not modify source until the user has approved the plan and required shared contracts are confirmed.
- Do not invent method signatures, fields, packages, return types, exception behavior, test frameworks, or requirements.
- Preserve architecture: `ui -> services -> repositories -> models`.
- Keep `Scanner` and console printing out of services/repositories.
- Reuse shared `UserRepository`; do not create duplicate customer storage.
- Work only within approved Member 5 scope. Ask before touching another member's files or shared contracts.
- Do not add dependencies/build tools unless the project/team requires them.
- Test using the actual repository instructions and report commands/results honestly.
- Update `PROGRESS.md`, `NEXT_STEPS.md`, and `DECISIONS.md` after meaningful milestones.
- Never discard uncommitted changes, force-push, reset, or clean without explicit approval.
- Never request or store GitHub passwords, access tokens, or secrets.

Before ending a session, leave a handoff with completed work, modified files, tests and outcomes, branch/commit details, blockers, and the next action.
