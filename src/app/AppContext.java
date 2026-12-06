package app;

import repositories.FoodRepository;
import repositories.OrderRepository;
import repositories.RestaurantRepository;
import repositories.UserRepository;
import services.AuthService;
import services.CartService;
import services.CustomerService;
import services.FoodService;
import services.OrderService;
import services.PaymentService;
import services.RestaurantService;

/**
 * OWNER: Member 1.
 * The ONE place where repositories and services are created. Everyone gets them
 * from here, so all screens share the same data.
 * Never write "new XRepository()" anywhere else.
 *
 * ORDER MATTERS: repositories first, then services that need only repositories,
 * then services that need other services.
 */
public class AppContext {

    // ---- Repositories ----
    private final UserRepository userRepository = new UserRepository();
    private final RestaurantRepository restaurantRepository = new RestaurantRepository();
    private final FoodRepository foodRepository = new FoodRepository();
    private final OrderRepository orderRepository = new OrderRepository();

    // ---- Services ----
    private final AuthService authService = new AuthService(userRepository);
    private final RestaurantService restaurantService = new RestaurantService(restaurantRepository);
    private final FoodService foodService = new FoodService(foodRepository,
            id -> restaurantRepository.findById(id).isPresent());
    private final CustomerService customerService = new CustomerService(userRepository);
    private final CartService cartService = new CartService(foodService);
    private final PaymentService paymentService = new PaymentService();
    private final OrderService orderService = new OrderService(orderRepository, cartService, paymentService, authService);

    // ---- Getters (the UI classes use these) ----
    public AuthService getAuthService() {
        return authService;
    }

    public RestaurantService getRestaurantService() {
        return restaurantService;
    }

    public FoodService getFoodService() {
        return foodService;
    }

    public CustomerService getCustomerService() {
        return customerService;
    }

    public CartService getCartService() {
        return cartService;
    }

    public PaymentService getPaymentService() {
        return paymentService;
    }

    public OrderService getOrderService() {
        return orderService;
    }
}