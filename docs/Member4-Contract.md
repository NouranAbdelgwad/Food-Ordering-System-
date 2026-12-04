# Member 4 contract: FoodItem / FoodRepository / FoodService
(Paste these rows into docs/Class-Design.md. ID type: **int**. All errors are `AppException`.)

| Class | Method / constructor | Params -> Return | Throws | Owner |
|---|---|---|---|---|
| FoodItem | constructor | (int id, String name, String description, double price, int restaurantId) | AppException | 4 |
| FoodItem | getId / getName / getDescription / getPrice / getRestaurantId | () -> int / String / String / double / int | - | 4 |
| FoodItem | setName / setDescription / setPrice | (String) / (String) / (double) -> void | AppException | 4 |
| FoodService | constructor | (FoodRepository repo, IntPredicate restaurantExists) | - | 4 |
| FoodService | addFood | (String name, String description, double price, int restaurantId) -> FoodItem | AppException | 4 |
| FoodService | getMenu | (int restaurantId) -> List<FoodItem> | AppException (unknown restaurant) | 4 |
| FoodService | getAllFood | () -> List<FoodItem> | - | 4 |
| FoodService | getFoodById | (int foodId) -> FoodItem | AppException (unknown id) | 4 |
| FoodService | updateFood | (int foodId, String name, String description, double price) -> FoodItem | AppException | 4 |
| FoodService | deleteFood | (int foodId) -> void | AppException (unknown id) | 4 |
| FoodService | deleteFoodByRestaurant | (int restaurantId) -> int (items removed) | - | 4 |
| FoodService | searchFood | (String keyword) / (int restaurantId, String keyword) -> List<FoodItem> | AppException (blank keyword / unknown restaurant) | 4 |

## Wiring in AppContext (Member 1)
```java
foodRepository = new repositories.FoodRepository();
foodService    = new services.FoodService(foodRepository,
                     id -> restaurantRepository.findById(id) != null);   // adjust to Member 3's findById return type
```

## Needs from other members
- **Member 3**: when a restaurant is deleted, call `foodService.deleteFoodByRestaurant(id)` (or tell Member 1 to chain them) so no orphan menu items remain. Restaurant IDs are `int`.
- **Member 6 (Cart)**: use `foodService.getFoodById(id)` to verify items; `FoodItem.getRestaurantId()` gives the restaurant for the one-restaurant-per-cart rule.
- **Member 7 (Orders)**: copy `getName()` and `getPrice()` into `OrderItem` at checkout (snapshot).
- **Members 9/10 (UI)**: catch `AppException` and print `e.getMessage()`. Only Admin menus may call add/update/delete.
