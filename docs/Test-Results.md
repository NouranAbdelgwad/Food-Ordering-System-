# Test Results (Member 10)

## 1. Scope

This document records the available unit-test evidence and the manual verification performed for Member 10's Admin console work.

Member 10's implementation responsibility is:

`src/ui/console/AdminMenu.java`

The existing service-level unit-test results are recorded as team test evidence. They are not a request for Member 10 to repeat testing or re-implement other members' modules.

## 2. Restaurant Management Unit Tests

**Test File:** `tests/RestaurantServiceTest.java`  
**Test Date:** 2026-12-06  
**Recorded Result:** 27 Passed, 0 Failed

| Scenario | Expected | Actual | Pass? |
|---|---|---|---|
| Invalid restaurant data | Reject invalid data | Exception thrown | Yes |
| Duplicate restaurant ID | Reject duplicate ID | Exception thrown | Yes |

**Test Scope:**
- Restaurant creation and listing.
- Searching and finding restaurants.
- Updating and deleting restaurants.
- Input validation.
- Duplicate restaurant ID validation.
- Handling nonexistent restaurant IDs.

## 3. Food Management Unit Tests

**Test File:** `tests/FoodServiceTest.java`  
**Test Date:** 2026-12-06  
**Recorded Result:** 54 Passed, 0 Failed

**Test Scope:**
- Edge cases for names, descriptions, and prices.
- Repository and service behavior.

## 4. Customer Management Unit Tests

**Test File:** `tests/CustomerTest.java`  
**Test Date:** 2026-12-06  
**Recorded Result:** 12 Passed, 0 Failed

| Scenario | Expected | Actual | Pass? |
|---|---|---|---|
| Delete customer | Remove the customer | Customer deleted | Yes |
| Delete admin as customer | Reject admin deletion | Exception thrown | Yes |

**Test Scope:**
- Retrieving customer profiles.
- Handling nonexistent customer IDs.
- Preventing admin accounts from being treated as customers.
- Updating customer profile information.
- Preserving username during profile updates.
- Validating customer name, phone, and address.
- Preserving data after failed updates.
- Listing customers while excluding admin accounts.
- Customer deletion behavior.

**Note:** Customer deletion was tested, but its inclusion in the final project still requires team confirmation.

## 5. Order Management Unit Tests

**Test File:** `tests/OrderTest.java`  
**Test Date:** 2026-12-06  
**Recorded Result:** 28 Passed, 0 Failed

**Test Scope:**
- Handling unknown order IDs.
- Handling payment failures and invalid payment methods.

## 6. Authentication Unit Tests

**Test File:** `tests/AuthTest.java`  
**Test Date:** 2026-12-06  
**Recorded Result:** 7 visible PASS checks. The test output did not print a numeric Passed/Failed summary.

**Test Scope:**
- Rejecting duplicate usernames.
- Rejecting an empty username.

## 7. Cart Unit Tests

**Test File:** `tests/CartTest.java`  
**Test Date:** 2026-12-06  
**Recorded Result:** 14 Passed, 0 Failed

**Test Scope:**
- Rejecting zero and negative quantities.
- Handling unknown food IDs and items not in the cart.
- Preventing items from different restaurants from being mixed in one cart.
- Clearing the cart.
- Allowing another restaurant after the cart is cleared.
- Keeping each customer's cart separate.

## 8. AdminMenu Manual Verification

The following manual checks were observed during the application run and are specific to Member 10's Admin console.

| Area | Verification | Recorded Outcome |
|---|---|---|
| Application compilation | Compile all Java source files | Completed without compiler errors |
| Admin access | Log in using the Admin account and open Admin Menu | Successful |
| Restaurant listing | Display existing restaurants | Successful |
| Restaurant search | Search by restaurant name | Successful |
| Restaurant update | Update an existing restaurant | Successful |
| Restaurant creation | Add a test restaurant and search for it | Successful |
| Restaurant deletion | Delete the test restaurant | Successful |
| Food management | Previously completed Admin-menu food tests | User confirmed successful; individual console outputs are not reproduced here |

**Evidence limitation:** There is not enough recorded console evidence to claim that every Customer Management and Order Management Admin-menu screen was manually verified. Their service-level unit-test results are recorded separately.

## 9. Overall Recorded Unit-Test Summary

| Test Area | Recorded Checks | Passed / Visible PASS | Failed |
|---|---:|---:|---:|
| Restaurant Management | 27 | 27 | 0 |
| Food Management | 54 | 54 | 0 |
| Customer Management | 12 | 12 | 0 |
| Order Management | 28 | 28 | 0 |
| Authentication | 7 visible PASS | 7 | Not numerically reported |
| Cart | 14 | 14 | 0 |
| **Total** | **142 observed checks** | **142** | **0 reported** |

**Numeric summaries:** 135 checks passed across the five test classes that printed numeric summaries.

**Additional Authentication evidence:** 7 visible PASS checks were recorded. The AuthTest output did not print a numeric Passed/Failed summary.

The combined figure of 142 represents all observed passing checks, not six independently printed numeric summaries.

## 10. Current Status and Remaining Evidence

- The complete Java source tree compiled successfully without compiler errors.
- Admin login and display of the Admin Menu were verified.
- Restaurant management manual checks were completed successfully.
- Food management manual tests were previously completed successfully, according to the user's confirmation.
- The six existing unit-test records are retained as previously recorded team evidence; they are not being rerun as part of this update.
- Customer Management and Order Management Admin-menu manual flows are not marked as verified because sufficient console evidence is not available.
- Customer deletion behavior was tested, but its inclusion in the final project still requires team confirmation.
- The earlier note claiming that AdminMenu compilation was blocked by missing AppContext getters is obsolete and has been removed.