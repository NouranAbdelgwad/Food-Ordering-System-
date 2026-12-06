# Test Results (Member 10)

## Scope

This document records the test evidence collected for the Online Food Ordering System. Member 10's implementation responsibility is `src/ui/console/AdminMenu.java`; test coordination includes recording the available unit-test results and Admin-menu verification. Existing service test results below are retained as team test evidence and are not a request for Member 10 to re-test or re-implement other members' modules.

## Restaurant Management Unit Tests

**Test File:** `tests/RestaurantServiceTest.java`
**Test Date:** 2026-12-06
**Recorded Result:** 27 Passed, 0 Failed

| Scenario | Expected | Actual | Pass? |
|---|---|---|---|
| Add restaurant | Restaurant is added successfully | Restaurant added | Yes |
| List all restaurants | Return all restaurants | All restaurants returned | Yes |
| Find existing restaurant | Return the requested restaurant | Restaurant found | Yes |
| Find nonexistent restaurant | Return empty result | Empty result returned | Yes |
| Update restaurant | Restaurant information is updated | Restaurant updated | Yes |
| Update unknown restaurant | Throw an exception | Exception thrown | Yes |
| Delete restaurant | Restaurant is removed | Restaurant deleted | Yes |
| Delete unknown restaurant | Throw an exception | Exception thrown | Yes |
| Search by name or cuisine | Return matching restaurants | Matching restaurants returned | Yes |
| Search with no match | Return an empty list | Empty result returned | Yes |
| Invalid restaurant data | Reject invalid data | Exception thrown | Yes |
| Duplicate restaurant ID | Reject duplicate ID | Exception thrown | Yes |

### Test Scope

- Restaurant creation and listing.
- Searching and finding restaurants.
- Updating and deleting restaurants.
- Input validation, duplicate IDs, and nonexistent IDs.

## Food Management Unit Tests

**Test File:** `tests/FoodServiceTest.java`
**Test Date:** 2026-12-06
**Recorded Result:** 54 Passed, 0 Failed

### Test Scope

- Food creation and automatic ID generation.
- Retrieving all foods and restaurant menus.
- Searching by name and description.
- Updating and deleting food items.
- Input validation and exception handling.
- Invalid restaurant and food IDs.
- Edge cases for names, descriptions, and prices.
- Repository and service behavior.

## Customer Management Unit Tests

**Test File:** `tests/CustomerTest.java`
**Test Date:** 2026-12-06
**Recorded Result:** 12 Passed, 0 Failed

| Scenario | Expected | Actual | Pass? |
|---|---|---|---|
| Get existing customer profile | Return the requested customer | Customer profile returned | Yes |
| Get nonexistent customer | Throw an exception | Exception thrown | Yes |
| Get admin profile as customer | Reject admin ID | Exception thrown | Yes |
| Update customer profile | Update name, phone, and address | Profile updated | Yes |
| Preserve username | Keep the original username | Username unchanged | Yes |
| Empty customer name | Reject empty name | Exception thrown | Yes |
| Invalid phone number | Reject non-numeric phone | Exception thrown | Yes |
| Empty address | Reject empty address | Exception thrown | Yes |
| Failed update | Keep previous data unchanged | Data unchanged | Yes |
| List customers | Return customers and exclude admin | Correct customer list returned | Yes |
| Delete customer | Remove the customer | Customer deleted | Yes |
| Delete admin as customer | Reject admin deletion | Exception thrown | Yes |

### Test Scope

- Retrieving customer profiles and handling nonexistent IDs.
- Preventing admin accounts from being treated as customers.
- Updating customer profile information and preserving username.
- Validating customer name, phone, and address.
- Listing customers while excluding admin accounts.
- Customer deletion behavior.

**Note:** Customer deletion was tested; its inclusion in the final project still requires team confirmation.

## Order Management Unit Tests

**Test File:** `tests/OrderTest.java`
**Test Date:** 2026-12-06
**Recorded Result:** 28 Passed, 0 Failed

### Test Scope

- Placing orders and clearing the cart after successful checkout.
- Rejecting checkout when the cart is empty.
- Calculating order totals.
- Preserving order item details after the original food item changes.
- Retrieving a customer's order history.
- Cancelling eligible orders and rejecting invalid cancellation attempts.
- Admin order listing and status updates.
- Preventing customers and unauthenticated users from performing admin-only actions.
- Handling unknown order IDs.
- Handling payment failures and invalid payment methods.

## Authentication Unit Tests

**Test File:** `tests/AuthTest.java`
**Test Date:** 2026-12-06
**Recorded Result:** 7 visible PASS checks. The test output did not print a numeric Passed/Failed summary.

### Test Scope

- Admin login and logout.
- Customer registration and login.
- Admin and customer role identification.
- Rejecting invalid login credentials.
- Rejecting duplicate usernames.
- Rejecting an empty username.

## Cart Unit Tests

**Test File:** `tests/CartTest.java`
**Test Date:** 2026-12-06
**Recorded Result:** 14 Passed, 0 Failed

### Test Scope

- Adding items to the cart and calculating totals.
- Increasing item quantity and updating quantities.
- Removing items from the cart.
- Rejecting zero and negative quantities.
- Handling unknown food IDs and items not in the cart.
- Preventing items from different restaurants from being mixed in one cart.
- Clearing the cart and allowing another restaurant after the cart is cleared.
- Keeping each customer's cart separate.

## AdminMenu Manual Verification

The following manual checks were observed during the application run and are specific to Member 10's Admin console:

| Area | Verification | Recorded outcome |
|---|---|---|
| Application compilation | Compile all Java source files | Completed without compiler errors |
| Admin access | Log in using the Admin account and open Admin Menu | Successful; Admin Menu displayed |
| Restaurant listing | Display existing restaurants | Successful; restaurant records displayed |
| Restaurant search | Search by restaurant name | Successful; matching restaurant displayed |
| Restaurant update | Update an existing restaurant | Successful; updated value displayed |
| Restaurant creation | Add a test restaurant and search for it | Successful; new restaurant found |
| Restaurant deletion | Confirm deletion of the test restaurant | Successful; test restaurant no longer appeared in the list |
| Food management | Admin-menu food operations | User confirmed the previously completed tests were successful; individual console outputs are not reproduced here |

**Evidence limitation:** The current record does not contain enough observed console output to claim that every Customer Management and Order Management Admin-menu screen was manually verified. Their service-level unit-test results are recorded separately above.

## Overall Recorded Unit-Test Summary

| Test Area | Recorded Checks | Passed / Visible PASS | Failed |
|---|---:|---:|---:|
| Restaurant Management | 27 | 27 | 0 |
| Food Management | 54 | 54 | 0 |
| Customer Management | 12 | 12 | 0 |
| Order Management | 28 | 28 | 0 |
| Authentication | 7 visible PASS | 7 visible PASS | Not numerically reported |
| Cart | 14 | 14 | 0 |
| **Total with numeric summaries** | **135** | **135** | **0** |
| **Additional visible Authentication checks** | **7** | **7** | **Not numerically reported** |

**Recorded result:** 135 checks passed across the five test classes that printed numeric summaries, plus 7 visible PASS checks in `AuthTest.java`. The previous combined figure of 142 passed checks is retained only as a count of all observed passing checks; it should not be interpreted as six independently printed numeric summaries.

## Current Status and Remaining Evidence

- The complete Java source tree compiled successfully; the earlier note claiming that `AdminMenu.java` was blocked by missing `AppContext` getters is obsolete.
- Admin login and display of the Admin Menu were verified in the running application.
- Restaurant management manual checks were completed successfully.
- Food management manual tests were completed successfully according to the user's confirmation; no repeat testing is requested.
- The existing six unit-test records are preserved as previously recorded evidence; they are not being rerun as part of this update.
- Customer deletion behavior was tested, but its inclusion in the final project still requires team confirmation.
- The AuthTest output displayed seven PASS checks but did not print a numeric Passed/Failed summary.
- Do not mark Customer Management or Order Management Admin-menu manual flows as verified unless their console evidence is available.
