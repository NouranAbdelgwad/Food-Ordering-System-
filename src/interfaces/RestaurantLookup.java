package interfaces;

/**
 * Minimal view of the restaurant module needed by FoodService.
 * Keeps Member 4's code independent of Member 3's classes.
 * Wiring in AppContext (example):
 *   new FoodService(foodRepository, id -> restaurantRepository.existsById(id));
 */
@FunctionalInterface
public interface RestaurantLookup {
    boolean restaurantExists(int restaurantId);
}
