# Test Results (Member 10)

## Restaurant Management Tests

**Test File:** `tests/RestaurantServiceTest.java`
**Test Date:** 2026-12-06
**Test Result:** 27 Passed, 0 Failed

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

### Test Execution Summary

- **Total Checks:** 27
- **Passed:** 27
- **Failed:** 0
- **Result:** All checks passed.

### Test Scope

- Restaurant creation and listing.
- Searching and finding restaurants.
- Updating and deleting restaurants.
- Input validation.
- Duplicate restaurant ID validation.
- Handling nonexistent restaurant IDs.

## Food Management Tests

**Test File:** `tests/FoodServiceTest.java`
**Test Date:** 2026-12-06
**Test Result:** 54 Passed, 0 Failed

### Test Execution Summary

- **Total Checks:** 54
- **Passed:** 54
- **Failed:** 0
- **Result:** All checks passed.

### Test Scope

- Food creation and automatic ID generation.
- Retrieving all foods and restaurant menus.
- Searching by name and description.
- Updating and deleting food items.
- Input validation and exception handling.
- Invalid restaurant and food IDs.
- Edge cases for names, descriptions, and prices.
- Repository and service behavior.

## Customer Management Tests

**Test File:** `tests/CustomerTest.java`
**Test Date:** 2026-12-06
**Test Result:** 12 Passed, 0 Failed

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

### Test Execution Summary

- **Total Checks:** 12
- **Passed:** 12
- **Failed:** 0
- **Result:** All checks passed.

### Test Scope

- Retrieving customer profiles.
- Handling nonexistent customer IDs.
- Preventing admin accounts from being treated as customers.
- Updating customer profile information.
- Validating customer name, phone, and address.
- Preserving data after failed updates.
- Listing customers while excluding admin accounts.
- Customer deletion behavior.

**Note:** Customer deletion was tested, but its inclusion in the final project still requires team confirmation.

## Order Management Tests

**Test File:** `tests/OrderTest.java`
**Test Date:** 2026-12-06
**Test Result:** 28 Passed, 0 Failed

### Test Execution Summary

- **Total Checks:** 28
- **Passed:** 28
- **Failed:** 0
- **Result:** All checks passed.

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

## Authentication Tests

**Test File:** `tests/AuthTest.java`
**Test Date:** 2026-12-06
**Test Result:** 7 Passed, 0 Failed (7 visible PASS checks; the test output does not print a numeric summary)

### Test Scope

- Admin login and logout.
- Customer registration and login.
- Admin and customer role identification.
- Rejecting invalid login credentials.
- Rejecting duplicate usernames.
- Rejecting an empty username.

## Cart Tests

**Test File:** `tests/CartTest.java`
**Test Date:** 2026-12-06
**Test Result:** 14 Passed, 0 Failed

### Test Execution Summary

- **Total Checks:** 14
- **Passed:** 14
- **Failed:** 0
- **Result:** All checks passed.

### Test Scope

- Adding items to the cart and calculating totals.
- Increasing item quantity and updating quantities.
- Removing items from the cart.
- Rejecting zero and negative quantities.
- Handling unknown food IDs and items not in the cart.
- Preventing items from different restaurants from being mixed in one cart.
- Clearing the cart.
- Allowing another restaurant after the cart is cleared.
- Keeping each customer's cart separate.

## Overall Test Execution Summary

| Test Area | Total Checks | Passed | Failed |
|---|---:|---:|---:|
| Restaurant Management | 27 | 27 | 0 |
| Food Management | 54 | 54 | 0 |
| Customer Management | 12 | 12 | 0 |
| Order Management | 28 | 28 | 0 |
| Authentication | 7 | 7 | 0 |
| Cart | 14 | 14 | 0 |
| **Total** | **142** | **142** | **0** |

**Overall Unit Test Result:** All 142 observed checks passed across the six executed test classes.

## Limitations and Pending Integration

- The six test classes listed above were compiled and executed individually.
- `AdminMenu.java` compilation is currently blocked because `AppContext.java` does not yet provide the required getters: `getAuthService()`, `getRestaurantService()`, `getFoodService()`, `getCustomerService()`, and `getOrderService()`.
- AdminMenu console interaction and full application integration have not yet been verified.
- Customer deletion behavior was tested, but its inclusion in the final project still requires team confirmation.
- The test output for `AuthTest.java` displayed seven PASS checks but did not print a numeric Passed/Failed summary; the overall table counts those seven visible PASS checks.
