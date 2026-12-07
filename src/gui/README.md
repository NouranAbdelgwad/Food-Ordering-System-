# Swing GUI (optional bonus)

A Java Swing interface for the Online Food Ordering System. It calls the **same services** as the console version (`AuthService`, `RestaurantService`, `FoodService`, `CartService`, `OrderService`, `PaymentService`), so no business rule is duplicated here.

## Run

Run from the **project root** (the folder that contains `src/` and `images/`), otherwise the pictures will not load.

```
javac -encoding UTF-8 -d out $(find src -name "*.java")     # Windows PowerShell: javac -encoding UTF-8 -d out (Get-ChildItem src -Recurse -Filter *.java).FullName
java -cp out gui.GuiMain
```

Or open the project in IntelliJ and run `gui.GuiMain`. (The console version still runs with `app.Main`.)

Tested with JDK 21.

## Demo logins

| Username | Password | Role |
|---|---|---|
| `admin` | `admin123` | Admin |
| `customer` | `1234` | Customer |
| `customer1` | `customer123` | Customer |

In the Login screen, the **Role** list must match the account (an Admin account with "Customer" selected is rejected).

## How it connects

```
gui (screens)  ->  adapters (DataStore, CartModel, OrderStore)  ->  services  ->  repositories  ->  models
```

- `GuiMain` creates **one** `AppContext` and passes it to `LoginFrame` and then `MainFrame`. Every screen therefore sees the same data, even after Logout.
- The adapters keep the screens simple. They hold **no data**; they only translate between what the screens need and what the services offer.
- Service errors (`AppException`, `ValidationException`, `NotFoundException`) are caught in the screens and shown in a message dialog.

## Screens

| Screen | Admin | Customer |
|---|---|---|
| Login | yes | yes |
| Dashboard / Home | counts and shortcuts | featured restaurants |
| Restaurants | add, update, delete, search | browse cards, open a menu, add to cart |
| Food Items | add, update, delete, search | - |
| My Cart | - | change items, clear, place order (Cash or Card) |
| Orders / My Orders | all orders, update status, cancel | own orders, cancel while Pending |

## Files

| File | Purpose |
|---|---|
| `GuiMain` | Entry point; creates `AppContext` and seeds demo data |
| `LoginFrame`, `MainFrame` | Login window; main window with sidebar and screen switching |
| `DashboardPanel`, `RestaurantPanel`, `FoodItemPanel`, `CustomerRestaurantsPanel`, `CartPanel`, `OrderPanel` | The screens |
| `DataStore` | Adapter over `RestaurantService` and `FoodService` |
| `CartModel` | Adapter over `CartService` (cart of the logged-in customer) |
| `OrderStore` | Adapter over `OrderService` and `PaymentService` |
| `Theme`, `ImageUtil`, `SidebarVectorIcon` | Colors, fonts, image loading, icons |

Pictures are read from the `images/` folder at the project root (`images/icons`, `images/food`). If a picture is missing, the screen shows a colored square with the first letter instead.

## Rules the screens follow (they come from the services)

- One restaurant per cart. Adding from another restaurant asks to clear the cart first.
- Card payment needs a 16-digit number; Cash always succeeds.
- A customer can cancel an order only while it is Pending. Only an Admin can change an order status. Delivered and Cancelled orders are final.
- A food item cannot be moved to another restaurant after it is created.
- Deleting a restaurant also deletes its food items.
- Data lives in memory only and resets when the application closes.

## OOP in the GUI

| Principle | Example |
|---|---|
| Inheritance | `LoginFrame` and `MainFrame` extend `JFrame`; every screen extends `JPanel` |
| Abstraction | `DataStore`, `CartModel`, `OrderStore` hide the services; `DashboardPanel.Navigator` is an interface |
| Polymorphism | The same `OrderPanel` and `MainFrame` behave differently for Admin and Customer |
| Encapsulation | Private fields with getters in the view classes (`DataStore.Restaurant`, `CartModel.Line`, `OrderStore.Order`) |

## Not included

There is no screen yet for `CustomerService` (admin customer list and customer profile editing).