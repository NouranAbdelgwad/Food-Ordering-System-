# Member 4 – Food & Menu module: contract

IDs are `int` (matches the UML). `restaurantId` in FoodItem must equal Restaurant's `int id` (Member 3 must confirm).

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
| searchFood(keyword) / searchFood(restaurantId, keyword) | List<FoodItem> | ValidationException |

## Wiring in AppContext (Member 1)
```java
FoodRepository foodRepository = new FoodRepository();
FoodService foodService = new FoodService(foodRepository, id -> restaurantRepository.existsById(id));
```
## Needed from others
- Member 3: `existsById(int)` on RestaurantRepository; call `foodService.deleteFoodsByRestaurant(id)` when deleting a restaurant.
- Member 1: shared `exceptions/ValidationException` and `NotFoundException` (included here; keep one copy).
- Member 6: use `getFoodById(id)` to verify cart items.
- Members 7: snapshot `getName()` / `getPrice()` into OrderItem at checkout.
- Member 10: catch `ValidationException` / `NotFoundException` in AdminMenu and show `getMessage()`.

## Behaviour notes
- A rejected request (invalid name/price/restaurant) never changes data and never consumes a food ID.
- The restaurant of an existing food item cannot be changed (`updateFood` has no restaurantId parameter).
- Member 3: when a restaurant is deleted, call `foodService.deleteFoodsByRestaurant(id)` to avoid orphan food items.
- Member 6: if a food item is deleted while it is in a cart, `getFoodById` throws `NotFoundException`; handle it in CartService/checkout.

## How to compile and test (from the project root)
```
javac -d out $(find src tests -name "*.java")      # Windows: use your IDE or a file list
java -cp out FoodServiceTest
```
Expected: `Passed: 44  Failed: 0`
