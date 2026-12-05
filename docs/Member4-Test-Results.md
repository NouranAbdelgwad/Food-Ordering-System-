# Member 4 – Test Results (FoodService)

Date: 2026-12-04  |  Java 21  |  Compiled with -Xlint:all: no warnings

```
PASS  add returns item with trimmed name
PASS  first id is 1
PASS  menu of restaurant 1 has 2 items
PASS  menu of restaurant 2 has 1 item
PASS  getAllFoods has 3 items
PASS  getFoodById works
PASS  null description becomes empty
PASS  update changes name
PASS  update changes price
PASS  update keeps restaurant
PASS  failed update does not modify item
PASS  item unchanged after failed update
PASS  search by name (case-insensitive)
PASS  search by description
PASS  search no match -> empty
PASS  search inside restaurant
PASS  search inside restaurant excludes others
PASS  deleted item gone from menu
PASS  deleteFoodsByRestaurant removes menu
PASS  empty name
PASS  null name
PASS  negative price
PASS  zero price
PASS  NaN price
PASS  unknown restaurant on add
PASS  negative restaurant id
PASS  unknown restaurant on menu
PASS  unknown food id on get
PASS  unknown food id on update
PASS  unknown food id on delete
PASS  empty search keyword
PASS  null search keyword
PASS  failed adds did not create items
PASS  failed adds do not burn IDs (next id is 5)
PASS  price rounded to 2 decimals
PASS  price that rounds to zero
PASS  price too large
PASS  infinite price
PASS  name too long
PASS  name at max length accepted
PASS  update with empty name
PASS  failed update left price unchanged
PASS  update trims and nulls description
PASS  menu of a restaurant with no items is empty
PASS  deleteFoodsByRestaurant on empty menu returns 0
PASS  searchFood(restaurant) unknown restaurant
PASS  deleting same item twice
PASS  FoodItem id 0
PASS  FoodItem restaurantId 0
PASS  setPrice rejects negative
PASS  setName rejects empty
PASS  null repository
PASS  null lookup
PASS  menu(1) only has restaurant 1 items

Passed: 54  Failed: 0
```

## Known limitations
- Food names are not required to be unique within a restaurant.
- Prices use `double` (as in the UML), rounded to 2 decimals; BigDecimal would be the production choice.
- Deleting a food item does not remove it from existing carts (Member 6 must handle NotFoundException).
