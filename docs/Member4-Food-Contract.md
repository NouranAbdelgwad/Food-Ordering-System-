# Member 4 – Food & Menu module: contract

**Owner:** Member 4 | **Files:** `models/FoodItem.java`, `repositories/FoodRepository.java`, `services/FoodService.java`
(+ `interfaces/RestaurantLookup.java`; `exceptions/*` are shared and owned by Member 1 – keep only one copy.)

IDs are `int` (matches the UML). `FoodItem.restaurantId` must equal the Restaurant's `int id` (Member 3 must confirm).

## Validation rules
| Field | Rule |
|---|---|
| name | required, trimmed, max 100 characters |
| description | optional (`null` becomes `""`), trimmed |
| price | must be a number, rounded to 2 decimals, > 0 and <= 100000 |
| restaurantId | positive and must exist (checked through `RestaurantLookup`) |
| search keyword | required (not null/blank) |

A rejected request never changes data and never consumes an ID.

## FoodService (errors are thrown, never printed)
| Method | Returns | Throws |
|---|---|---|
| addFood(name, description, price, restaurantId) | FoodItem | ValidationException, NotFoundException (restaurant) |
| getMenu(restaurantId) | List<FoodItem> | NotFoundException (restaurant) |
| getAllFoods() | List<FoodItem> | – |
| getFoodById(id) | FoodItem | NotFoundException |
| updateFood(id, name, description, price) | FoodItem | ValidationException, NotFoundException |
| deleteFood(id) | void | NotFoundException |
| deleteFoodsByRestaurant(restaurantId) | int removed | – |
| searchFood(keyword) / searchFood(restaurantId, keyword) | List<FoodItem> | ValidationException, NotFoundException (restaurant) |

The restaurant of an existing food item cannot be changed (update has no restaurantId parameter).

## Wiring in AppContext (Member 1)
```java
FoodRepository foodRepository = new FoodRepository();
FoodService foodService = new FoodService(foodRepository, id -> restaurantRepository.existsById(id));
```
Create exactly one `FoodService` and share it (do not `new` it inside menus).

## Needed from others
- **Member 3:** `existsById(int)` on RestaurantRepository; call `foodService.deleteFoodsByRestaurant(id)` when deleting a restaurant (otherwise orphan food items remain). To avoid a circular dependency, RestaurantService should receive FoodService (or a `Runnable`/callback) from AppContext.
- **Member 1:** one shared copy of `exceptions/ValidationException` and `exceptions/NotFoundException`.
- **Member 6:** use `getFoodById(id)` to verify cart items. If an item is deleted while it is in a cart, `getFoodById` throws `NotFoundException`: CartService/checkout should handle that.
- **Member 7:** snapshot `getName()` / `getPrice()` into OrderItem at checkout (do not keep a reference to FoodItem).
- **Member 9:** use `getMenu(restaurantId)` and `searchFood(restaurantId, keyword)` for customer browsing.
- **Member 10:** catch `ValidationException` / `NotFoundException` in AdminMenu and show `getMessage()`. Admin-only access is enforced in the UI/AuthService, not in FoodService.

## How to compile and test (from the project root)
```
javac -d out $(find src tests -name "*.java")      # Windows: use a file list or your IDE
java -cp out FoodServiceTest
```
Expected: `Passed: 54  Failed: 0`
