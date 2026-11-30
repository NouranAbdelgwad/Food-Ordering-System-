package app;

/**
 * OWNER: Member 1.
 * The ONE place where repositories and services are created. Everyone gets them from here,
 * so all screens share the same data. Never write "new XRepository()" anywhere else.
 *
 * HOW TO USE: when your class is merged and compiles, UNCOMMENT your lines
 * (field, creation in constructor, getter). Keep the order: repositories first, then services.
 */
public class AppContext {

    // --- Repositories (Members 2,3,4,7) ---
    // private final repositories.UserRepository userRepository;
    // private final repositories.RestaurantRepository restaurantRepository;
    // private final repositories.FoodRepository foodRepository;
    // private final repositories.OrderRepository orderRepository;

    // --- Services (Members 2-8) ---
    // private final services.AuthService authService;
    // private final services.RestaurantService restaurantService;
    // ... add the rest the same way

    public AppContext() {
        // userRepository = new repositories.UserRepository();
        // authService = new services.AuthService(userRepository);
        // (pass the repositories each service needs through its constructor)
    }

    // public services.AuthService getAuthService() { return authService; }
}
