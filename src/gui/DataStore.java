package gui;

import exceptions.NotFoundException;
import services.FoodService;
import services.RestaurantService;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DataStore {

    public static class Restaurant {
        private final int id;
        private final String name;
        private final String cuisine;
        private final String address;
        private final double rating;

        public Restaurant(int id, String name, String cuisine, String address, double rating) {
            this.id = id;
            this.name = name;
            this.cuisine = cuisine;
            this.address = address;
            this.rating = rating;
        }

        public int getId() { return id; }
        public String getName() { return name; }
        public String getCuisine() { return cuisine; }
        public String getAddress() { return address; }
        public double getRating() { return rating; }
    }

    public static class FoodItem {
        private final int id;
        private final int restaurantId;
        private final String restaurant;
        private final String name;
        private final String description;
        private final double price;

        public FoodItem(int id, int restaurantId, String restaurant,
                        String name, String description, double price) {
            this.id = id;
            this.restaurantId = restaurantId;
            this.restaurant = restaurant;
            this.name = name;
            this.description = description;
            this.price = price;
        }

        public int getId() { return id; }
        public int getRestaurantId() { return restaurantId; }
        public String getRestaurant() { return restaurant; }
        public String getName() { return name; }
        public String getDescription() { return description; }
        public double getPrice() { return price; }
    }

    private final RestaurantService restaurantService;
    private final FoodService foodService;

    public DataStore(RestaurantService restaurantService, FoodService foodService) {
        this.restaurantService = restaurantService;
        this.foodService = foodService;
    }

    // ===== Restaurants =====

    public Restaurant addRestaurant(String name, String cuisine, String address) {
        models.Restaurant saved = restaurantService.addRestaurant(
                nextRestaurantId(), name, cuisine, address, 0.0);
        return toGui(saved);
    }

    public void removeRestaurant(Restaurant r) {
        restaurantService.deleteRestaurant(r.getId());
        // RestaurantService مش بيمسح الأصناف، فبنمسحها إحنا
        foodService.deleteFoodsByRestaurant(r.getId());
    }

    public void updateRestaurant(Restaurant r, String name, String cuisine, String address) {
        double rating = restaurantService.findRestaurantById(r.getId())
                .map(models.Restaurant::getRating)
                .orElse(0.0);
        restaurantService.updateRestaurant(r.getId(), name, cuisine, address, rating);
    }

    public List<Restaurant> getRestaurants() {
        List<Restaurant> list = new ArrayList<>();
        for (models.Restaurant m : restaurantService.getAllRestaurants()) {
            list.add(toGui(m));
        }
        return list;
    }

    public List<String> getRestaurantNames() {
        List<String> names = new ArrayList<>();
        for (models.Restaurant m : restaurantService.getAllRestaurants()) {
            names.add(m.getName());
        }
        return names;
    }

    // ===== Food Items =====

    public FoodItem addFood(String name, String restaurantName, double price) {
        int restaurantId = restaurantIdByName(restaurantName);
        models.FoodItem saved = foodService.addFood(name, "", price, restaurantId);
        return toGui(saved, restaurantName);
    }

    public void updateFood(FoodItem f, String name, double price) {
        foodService.updateFood(f.getId(), name, f.getDescription(), price);
    }

    public void removeFood(FoodItem f) {
        foodService.deleteFood(f.getId());
    }

    public List<FoodItem> getFoodItems() {
        Map<Integer, String> names = restaurantNames();
        List<FoodItem> list = new ArrayList<>();
        for (models.FoodItem m : foodService.getAllFoods()) {
            list.add(toGui(m, names.getOrDefault(m.getRestaurantId(), "?")));
        }
        return list;
    }

    public List<FoodItem> getMenu(String restaurantName) {
        List<FoodItem> menu = new ArrayList<>();
        Integer restaurantId = null;
        for (models.Restaurant m : restaurantService.getAllRestaurants()) {
            if (m.getName().equals(restaurantName)) {
                restaurantId = m.getId();
                break;
            }
        }
        if (restaurantId == null) return menu;

        for (models.FoodItem m : foodService.getMenu(restaurantId)) {
            menu.add(toGui(m, restaurantName));
        }
        return menu;
    }

    // ===== helpers =====

    private int nextRestaurantId() {
        int max = 0;
        for (models.Restaurant m : restaurantService.getAllRestaurants()) {
            max = Math.max(max, m.getId());
        }
        return max + 1;
    }

    private int restaurantIdByName(String name) {
        for (models.Restaurant m : restaurantService.getAllRestaurants()) {
            if (m.getName().equals(name)) return m.getId();
        }
        throw new NotFoundException("Restaurant \"" + name + "\" was not found.");
    }

    private Map<Integer, String> restaurantNames() {
        Map<Integer, String> map = new HashMap<>();
        for (models.Restaurant m : restaurantService.getAllRestaurants()) {
            map.put(m.getId(), m.getName());
        }
        return map;
    }

    private Restaurant toGui(models.Restaurant m) {
        return new Restaurant(m.getId(), m.getName(), m.getCuisine(), m.getAddress(), m.getRating());
    }

    private FoodItem toGui(models.FoodItem m, String restaurantName) {
        return new FoodItem(m.getId(), m.getRestaurantId(), restaurantName,
                m.getName(), m.getDescription(), m.getPrice());
    }
}