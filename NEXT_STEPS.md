# Next Steps — Member 5: Customer Management

Work in this order. Do not implement methods against guessed signatures.

## 1. Set up the actual local Git clone

- [ ] Clone the team repository to the Windows PC (or open the existing clone).
- [ ] Run `git status` and identify the current branch and any uncommitted work.
- [ ] Pull the latest agreed `main` changes.
- [ ] Create/use `feature/member-5-customer-management`.
- [ ] Do not work from the ZIP extraction as though it were a Git clone; the uploaded ZIP contains no `.git` metadata.

## 2. Confirm shared contracts

- [ ] Ask Member 2 to confirm the Customer fields (`phone`, `address`, plus inherited User data), constructor, getters/setters, ID type, and repository API.
- [ ] Ask Member 1 to confirm CustomerService constructor dependencies and exact signatures/return types/exception behavior for `getProfile`, `updateProfile`, and `listCustomers`.
- [ ] Confirm whether `deleteCustomer` is required. The project guide makes deletion conditional.
- [ ] Confirm which Admin customer update operations are required and how Admin authorization is represented.
- [ ] Ask Member 10 where tests should live and which test approach/framework to use.
- [ ] Ensure the agreed contracts are recorded in `docs/Class-Design.md` by its maintainer/team process.

## 3. Implement the approved Member 5 scope

- [ ] Inspect the current versions of Customer, UserRepository, AuthService, AppException, and AppContext in the latest clone.
- [ ] Implement the agreed methods in `src/services/CustomerService.java` only, unless a helper file is explicitly approved.
- [ ] Reuse the shared UserRepository; do not create a duplicate customer store.
- [ ] Keep Scanner/println and UI dependencies out of CustomerService.
- [ ] Use the existing AppException convention for expected errors.
- [ ] Add tests for profile retrieval and profile updates, plus only those Admin operations the team has confirmed.

## 4. Verify and deliver

- [ ] Compile using the current repository's documented PowerShell command.
- [ ] Run the agreed tests and record actual results.
- [ ] Inspect `git status` and `git diff`; stage only intended Member 5 files.
- [ ] Update `PROGRESS.md`, `NEXT_STEPS.md`, and `DECISIONS.md`.
- [ ] Commit with a meaningful message, push the feature branch, and open a PR for Member 1's review when ready.

## Questions that must be resolved

1. What are the final `CustomerService` method signatures and return types?
2. Is customer deletion part of the team's agreed scope?
3. Is there an explicit Admin customer update requirement beyond profile management?
4. What exact role-check mechanism should CustomerService use, if Admin-only operations are placed there?
5. What test framework/location should Member 5 use?
