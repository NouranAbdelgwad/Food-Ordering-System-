package repositories;

import models.Restaurant;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * In-memory storage for restaurants.
 * Only stores and retrieves data.
 * Business rules live in RestaurantService.
 */
public class RestaurantRepository {

    private final ArrayList<Restaurant> restaurants = new ArrayList<>();

    public void add(Restaurant restaurant) {
        restaurants.add(restaurant);
    }

    public List<Restaurant> getAll() {
        return new ArrayList<>(restaurants);
    }

    public Optional<Restaurant> findById(int id) {
        for (Restaurant restaurant : restaurants) {
            if (restaurant.getId() == id) {
                return Optional.of(restaurant);
            }
        }
        return Optional.empty();
    }

    public boolean update(Restaurant updatedRestaurant) {
        for (int i = 0; i < restaurants.size(); i++) {
            if (restaurants.get(i).getId() == updatedRestaurant.getId()) {
                restaurants.set(i, updatedRestaurant);
                return true;
            }
        }
        return false;
    }

    public boolean delete(int id) {
        return restaurants.removeIf(restaurant -> restaurant.getId() == id);
    }

    public List<Restaurant> search(String keyword) {
        List<Restaurant> matches = new ArrayList<>();

        if (keyword == null || keyword.trim().isEmpty()) {
            return matches;
        }

        String lowerKeyword = keyword.trim().toLowerCase();

        for (Restaurant restaurant : restaurants) {
            if (restaurant.getName().toLowerCase().contains(lowerKeyword)
                    || restaurant.getCuisine().toLowerCase().contains(lowerKeyword)) {
                matches.add(restaurant);
            }
        }

        return matches;
    }
}