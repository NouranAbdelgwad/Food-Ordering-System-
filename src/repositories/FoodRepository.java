package repositories;

import models.FoodItem;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/** In-memory storage for FoodItem objects. Contains no business rules and no console I/O. */
public class FoodRepository {
    private final Map<Integer, FoodItem> foods = new LinkedHashMap<>();
    private int nextId = 1;

    /** Returns a fresh unique ID. Used by FoodService when creating a new item. */
    public int nextId() {
        return nextId++;
    }

    public void save(FoodItem food) {
        foods.put(food.getId(), food);
    }

    public Optional<FoodItem> findById(int id) {
        return Optional.ofNullable(foods.get(id));
    }

    public boolean existsById(int id) {
        return foods.containsKey(id);
    }

    public List<FoodItem> findAll() {
        return new ArrayList<>(foods.values());
    }

    public List<FoodItem> findByRestaurantId(int restaurantId) {
        List<FoodItem> result = new ArrayList<>();
        for (FoodItem f : foods.values()) {
            if (f.getRestaurantId() == restaurantId) {
                result.add(f);
            }
        }
        return result;
    }

    /** @return true if an item was removed */
    public boolean deleteById(int id) {
        return foods.remove(id) != null;
    }

    /** @return number of items removed */
    public int deleteByRestaurantId(int restaurantId) {
        int before = foods.size();
        foods.values().removeIf(f -> f.getRestaurantId() == restaurantId);
        return before - foods.size();
    }
}
