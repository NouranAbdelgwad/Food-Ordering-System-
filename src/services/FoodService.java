package services;

import exceptions.NotFoundException;
import exceptions.ValidationException;
import interfaces.RestaurantLookup;
import models.FoodItem;
import repositories.FoodRepository;

import java.util.ArrayList;
import java.util.List;

/**
 * Business logic for food / menu management.
 * Returns data or throws ValidationException / NotFoundException.
 * No Scanner, no System.out: the UI decides how to display results and errors.
 */
public class FoodService {
    private final FoodRepository foodRepository;
    private final RestaurantLookup restaurantLookup;

    public FoodService(FoodRepository foodRepository, RestaurantLookup restaurantLookup) {
        if (foodRepository == null || restaurantLookup == null) {
            throw new IllegalArgumentException("Dependencies must not be null.");
        }
        this.foodRepository = foodRepository;
        this.restaurantLookup = restaurantLookup;
    }

    /** Adds a menu item to an existing restaurant. */
    public FoodItem addFood(String name, String description, double price, int restaurantId) {
        requireRestaurant(restaurantId);
        // Validate first so a rejected request never consumes an ID.
        String cleanName = FoodItem.validateName(name);
        double cleanPrice = FoodItem.validatePrice(price);
        FoodItem food = new FoodItem(foodRepository.nextId(), cleanName, description, cleanPrice, restaurantId);
        foodRepository.save(food);
        return food;
    }

    /** Returns all items of one restaurant (empty list if it has none). */
    public List<FoodItem> getMenu(int restaurantId) {
        requireRestaurant(restaurantId);
        return foodRepository.findByRestaurantId(restaurantId);
    }

    public List<FoodItem> getAllFoods() {
        return foodRepository.findAll();
    }

    public FoodItem getFoodById(int id) {
        return foodRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Food item with ID " + id + " was not found."));
    }

    /** Updates name, description and price. The restaurant of an item cannot be changed. */
    public FoodItem updateFood(int id, String name, String description, double price) {
        FoodItem food = getFoodById(id);
        // Validate everything first so a failed update never half-modifies the item.
        String cleanName = FoodItem.validateName(name);
        double cleanPrice = FoodItem.validatePrice(price);
        food.setName(cleanName);
        food.setDescription(description);
        food.setPrice(cleanPrice);
        return food;
    }

    public void deleteFood(int id) {
        if (!foodRepository.deleteById(id)) {
            throw new NotFoundException("Food item with ID " + id + " was not found.");
        }
    }

    /** Removes the whole menu of a restaurant. Call from RestaurantService when a restaurant is deleted. */
    public int deleteFoodsByRestaurant(int restaurantId) {
        return foodRepository.deleteByRestaurantId(restaurantId);
    }

    /** Case-insensitive search by name or description across all restaurants. */
    public List<FoodItem> searchFood(String keyword) {
        return filter(foodRepository.findAll(), keyword);
    }

    /** Case-insensitive search by name or description inside one restaurant's menu. */
    public List<FoodItem> searchFood(int restaurantId, String keyword) {
        requireRestaurant(restaurantId);
        return filter(foodRepository.findByRestaurantId(restaurantId), keyword);
    }

    // ---- helpers ----

    private void requireRestaurant(int restaurantId) {
        if (restaurantId <= 0) {
            throw new ValidationException("Restaurant ID must be a positive number.");
        }
        if (!restaurantLookup.restaurantExists(restaurantId)) {
            throw new NotFoundException("Restaurant with ID " + restaurantId + " was not found.");
        }
    }

    private List<FoodItem> filter(List<FoodItem> source, String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            throw new ValidationException("Search keyword cannot be empty.");
        }
        String k = keyword.trim().toLowerCase();
        List<FoodItem> result = new ArrayList<>();
        for (FoodItem f : source) {
            if (f.getName().toLowerCase().contains(k) || f.getDescription().toLowerCase().contains(k)) {
                result.add(f);
            }
        }
        return result;
    }
}
