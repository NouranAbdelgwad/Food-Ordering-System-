# Class Design (Member 1 maintains - everyone reviews)
Write the agreed signatures here BEFORE coding. Change = tell the team.

| Class | Method / constructor | Params -> Return | Throws | Owner |
|---|---|---|---|---|
| AuthService | login | (String user, String pass) -> User | AppException | 2 |
| CartService | addItem | (int customerId, int foodId, int qty) -> void | AppException | 6 |
| ... | | | | |

**Agreed ID type:** int (all IDs)  <- Members 3 & 4 confirm
**Checkout flow:** OrderService.placeOrder -> PaymentService.processPayment -> save order  <- Members 7 & 8 confirm
