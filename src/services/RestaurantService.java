package services;

import models.Restaurant;
import repositories.RestaurantRepository;
import exceptions.AppException;

import java.util.List;
import java.util.Optional;

/**
 * Business logic for restaurant management.
 * Handles validation and business rules.
 * Never prints or reads input.
 */
public class RestaurantService {

    private final RestaurantRepository repository;

    public RestaurantService(RestaurantRepository repository) {
        if (repository == null) {
            throw new AppException("Repository must not be null.");
        }
        this.repository = repository;
    }

    public Restaurant addRestaurant(int id, String name, String cuisine,
                                     String address, double rating) {

        validateId(id);
        validateFields(name, cuisine, address, rating);

        if (repository.findById(id).isPresent()) {
            throw new AppException(
                    "A restaurant with ID " + id + " already exists.");
        }

        Restaurant restaurant =
                new Restaurant(id, name, cuisine, address, rating);

        repository.add(restaurant);
        return restaurant;
    }

    public List<Restaurant> getAllRestaurants() {
        return repository.getAll();
    }

    public Optional<Restaurant> findRestaurantById(int id) {
        return repository.findById(id);
    }

    public boolean restaurantExists(int id) {
        return repository.findById(id).isPresent();
    }

    public Restaurant updateRestaurant(int id, String name,
                                       String cuisine, String address,
                                       double rating) {

        validateId(id);
        validateFields(name, cuisine, address, rating);

        if (!restaurantExists(id)) {
            throw new AppException(
                    "No restaurant found with ID " + id + ".");
        }

        Restaurant updated =
                new Restaurant(id, name, cuisine, address, rating);

        repository.update(updated);
        return updated;
    }

    public Restaurant deleteRestaurant(int id) {

        Restaurant existing = repository.findById(id)
                .orElseThrow(() -> new AppException(
                        "No restaurant found with ID " + id + "."));

        repository.delete(id);
        return existing;
    }

    public List<Restaurant> searchRestaurants(String keyword) {

        if (keyword == null || keyword.trim().isEmpty()) {
            throw new AppException("Search keyword must not be empty.");
        }

        return repository.search(keyword.trim());
    }

    private void validateId(int id) {
        if (id <= 0) {
            throw new AppException(
                    "Restaurant ID must be a positive number.");
        }
    }

    private void validateFields(String name, String cuisine,
                                String address, double rating) {

        if (name == null || name.trim().isEmpty()) {
            throw new AppException("Restaurant name must not be empty.");
        }

        if (cuisine == null || cuisine.trim().isEmpty()) {
            throw new AppException("Cuisine must not be empty.");
        }

        if (address == null || address.trim().isEmpty()) {
            throw new AppException("Address must not be empty.");
        }

        if (Double.isNaN(rating)
                || rating < Restaurant.MIN_RATING
                || rating > Restaurant.MAX_RATING) {

            throw new AppException("Rating must be between "
                    + Restaurant.MIN_RATING + " and "
                    + Restaurant.MAX_RATING + ".");
        }
    }
}