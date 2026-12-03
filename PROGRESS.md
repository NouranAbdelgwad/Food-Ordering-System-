# Progress — Member 5: Customer Management

**Last updated:** 2026-12-03  
**Project:** Online Food Ordering System (Java Programming II)  
**Status:** Repository inspected; implementation not started.

## Confirmed ownership

- `src/services/CustomerService.java` — the only Java source file in the uploaded repository snapshot marked `OWNER: Member 5`.
- Header purpose: customer profile + Admin customer list; reuse `UserRepository`.
- Header TODO: `getProfile`, `updateProfile`, `listCustomers`, `deleteCustomer`.

## Completed

- [x] Read the uploaded repository ZIP structure and source files.
- [x] Located the exact Member 5 ownership comment.
- [x] Confirmed `src/models/Customer.java` is owned by Member 2 and must be coordinated, not duplicated.
- [x] Confirmed `src/repositories/UserRepository.java` is owned by Member 2 and is intended to be shared with CustomerService.
- [x] Read `README.md`, `docs/Class-Design.md`, `docs/Integration-Checklist.md`, `docs/Test-Results.md`, and relevant Java headers.
- [x] Confirmed `CustomerService.java`, `Customer.java`, `User.java`, and `UserRepository.java` are skeletons without implemented methods.
- [x] Confirmed `docs/Class-Design.md` does not yet specify CustomerService signatures.
- [x] Compiled the uploaded source snapshot successfully with the review environment's `javac 21.0.12`.
- [x] Prepared `CLAUDE_PROJECT_GUIDE.md`, `AGENTS.md`, `NEXT_STEPS.md`, and `DECISIONS.md` for the project root.

## Not started

- [ ] No Java source files have been modified for Member 5.
- [ ] No CustomerService methods have been implemented.
- [ ] No unit or functional tests have been added or run; the repository snapshot contains only `tests/README.txt`.
- [ ] No Git commits, pushes, or pull requests have been made.

## Files inspected relevant to Member 5

| File | Owner | Finding |
|---|---|---|
| `src/services/CustomerService.java` | Member 5 | Empty service skeleton; TODO lists getProfile, updateProfile, listCustomers, deleteCustomer. |
| `src/models/Customer.java` | Member 2 | Empty subclass skeleton; TODO lists phone/address and getters/setters; coordinate with Member 5. |
| `src/models/User.java` | Member 2 | Empty abstract parent skeleton. |
| `src/repositories/UserRepository.java` | Member 2 | Empty shared repository skeleton; TODO lists save, findByUsername, findById, findAll, delete. |
| `src/services/AuthService.java` | Member 2 | Empty authentication service skeleton. |
| `src/exceptions/AppException.java` | Member 1 | Implemented RuntimeException subclass with message constructor. |
| `src/app/AppContext.java` | Member 1 | Shared construction placeholders are commented out. |
| `docs/Class-Design.md` | Member 1 maintains | Template; no CustomerService contract currently recorded. |
| `tests/README.txt` | Member 10 coordinates | Placeholder; test framework unspecified. |

## Build verification

Command equivalent used during inspection:

```powershell
javac -d out (Get-ChildItem src -Recurse -Filter *.java).FullName
```

**Result:** source compilation succeeded in the review environment with `javac 21.0.12`. This is only a compile check of the uploaded skeleton snapshot. It does not verify the user's local JDK, application business behavior, or test coverage.

## Dependencies / blockers

- Awaiting Member 2: agreed Customer fields, constructor/getters/setters, ID type, and UserRepository API.
- Awaiting Member 1: exact CustomerService signatures, constructor dependencies, return types, and exception behavior; record in `docs/Class-Design.md`.
- Team confirmation needed: whether Admin customer update and deletion are required. The team guide makes deletion conditional (`if included`).
- Awaiting Member 10 / team: test location and testing approach/framework.
- The ZIP archive does not include Git metadata, so its branch and working-tree status cannot be established from this upload.

## Next checkpoint

Do not start implementation until shared contracts and the scope of Admin operations are confirmed. See `NEXT_STEPS.md`.
