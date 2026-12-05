import exceptions.NotFoundException;
import exceptions.ValidationException;
import models.FoodItem;
import repositories.FoodRepository;
import services.FoodService;

import java.util.List;

/** Dependency-free test runner (no JUnit needed). Run: java -cp out FoodServiceTest */
public class FoodServiceTest {
    private static int passed = 0, failed = 0;

    public static void main(String[] args) {
        // Fake restaurant module: restaurants 1 and 2 exist.
        FoodService s = new FoodService(new FoodRepository(), id -> id == 1 || id == 2);

        // --- Create / read ---
        FoodItem pizza = s.addFood("  Margherita Pizza ", "Tomato, mozzarella", 8.5, 1);
        check("add returns item with trimmed name", pizza.getName().equals("Margherita Pizza"));
        check("first id is 1", pizza.getId() == 1);
        FoodItem burger = s.addFood("Cheese Burger", "Beef patty", 6.0, 1);
        s.addFood("Sushi Roll", "Salmon", 12.0, 2);
        check("menu of restaurant 1 has 2 items", s.getMenu(1).size() == 2);
        check("menu of restaurant 2 has 1 item", s.getMenu(2).size() == 1);
        check("getAllFoods has 3 items", s.getAllFoods().size() == 3);
        check("getFoodById works", s.getFoodById(burger.getId()).getName().equals("Cheese Burger"));
        check("null description becomes empty", s.addFood("Water", null, 1.0, 2).getDescription().isEmpty());

        // --- Update ---
        s.updateFood(pizza.getId(), "Pizza Deluxe", "More cheese", 9.75);
        FoodItem updated = s.getFoodById(pizza.getId());
        check("update changes name", updated.getName().equals("Pizza Deluxe"));
        check("update changes price", updated.getPrice() == 9.75);
        check("update keeps restaurant", updated.getRestaurantId() == 1);
        expect("failed update does not modify item", ValidationException.class,
                () -> s.updateFood(pizza.getId(), "Changed", "x", -5));
        check("item unchanged after failed update", s.getFoodById(pizza.getId()).getName().equals("Pizza Deluxe"));

        // --- Search ---
        check("search by name (case-insensitive)", s.searchFood("BURGER").size() == 1);
        check("search by description", s.searchFood("salmon").size() == 1);
        check("search no match -> empty", s.searchFood("pasta").isEmpty());
        check("search inside restaurant", s.searchFood(1, "cheese").size() == 2);
        check("search inside restaurant excludes others", s.searchFood(1, "sushi").isEmpty());

        // --- Delete ---
        s.deleteFood(burger.getId());
        check("deleted item gone from menu", s.getMenu(1).size() == 1);
        check("deleteFoodsByRestaurant removes menu", s.deleteFoodsByRestaurant(2) == 2 && s.getAllFoods().size() == 1);

        // --- Invalid input ---
        expect("empty name", ValidationException.class, () -> s.addFood("  ", "d", 5, 1));
        expect("null name", ValidationException.class, () -> s.addFood(null, "d", 5, 1));
        expect("negative price", ValidationException.class, () -> s.addFood("A", "d", -1, 1));
        expect("zero price", ValidationException.class, () -> s.addFood("A", "d", 0, 1));
        expect("NaN price", ValidationException.class, () -> s.addFood("A", "d", Double.NaN, 1));
        expect("unknown restaurant on add", NotFoundException.class, () -> s.addFood("A", "d", 5, 99));
        expect("negative restaurant id", ValidationException.class, () -> s.addFood("A", "d", 5, -1));
        expect("unknown restaurant on menu", NotFoundException.class, () -> s.getMenu(99));
        expect("unknown food id on get", NotFoundException.class, () -> s.getFoodById(999));
        expect("unknown food id on update", NotFoundException.class, () -> s.updateFood(999, "A", "d", 5));
        expect("unknown food id on delete", NotFoundException.class, () -> s.deleteFood(999));
        expect("empty search keyword", ValidationException.class, () -> s.searchFood(" "));
        expect("null search keyword", ValidationException.class, () -> s.searchFood(1, null));
        check("failed adds did not create items", s.getAllFoods().size() == 1);


        // --- Extra rules (added in review) ---
        // IDs are not wasted by rejected requests
        FoodItem afterFails = s.addFood("Falafel", "Chickpeas", 3.0, 1);
        check("failed adds do not burn IDs (next id is 5)", afterFails.getId() == 5);
        // Price rounded to cents, validated after rounding
        check("price rounded to 2 decimals", s.addFood("Tea", "", 2.999, 1).getPrice() == 3.0);
        expect("price that rounds to zero", ValidationException.class, () -> s.addFood("A", "d", 0.004, 1));
        expect("price too large", ValidationException.class, () -> s.addFood("A", "d", 1_000_000, 1));
        expect("infinite price", ValidationException.class, () -> s.addFood("A", "d", Double.POSITIVE_INFINITY, 1));
        // Name length
        String longName = "x".repeat(FoodItem.MAX_NAME_LENGTH + 1);
        expect("name too long", ValidationException.class, () -> s.addFood(longName, "d", 5, 1));
        check("name at max length accepted", s.addFood("y".repeat(FoodItem.MAX_NAME_LENGTH), "d", 5, 1) != null);
        // Update edge cases
        FoodItem falafel = s.getFoodById(afterFails.getId());
        expect("update with empty name", ValidationException.class, () -> s.updateFood(falafel.getId(), " ", "d", 4));
        check("failed update left price unchanged", s.getFoodById(falafel.getId()).getPrice() == 3.0);
        check("update trims and nulls description",
                s.updateFood(falafel.getId(), " Falafel Wrap ", null, 4.0).getDescription().isEmpty()
                        && s.getFoodById(falafel.getId()).getName().equals("Falafel Wrap"));
        // Menu / search / delete edge cases
        check("menu of a restaurant with no items is empty", s.getMenu(2).isEmpty());
        check("deleteFoodsByRestaurant on empty menu returns 0", s.deleteFoodsByRestaurant(2) == 0);
        expect("searchFood(restaurant) unknown restaurant", NotFoundException.class, () -> s.searchFood(99, "a"));
        expect("deleting same item twice", NotFoundException.class, () -> { s.deleteFood(falafel.getId()); s.deleteFood(falafel.getId()); });
        // Model-level validation
        expect("FoodItem id 0", ValidationException.class, () -> new FoodItem(0, "A", "d", 5, 1));
        expect("FoodItem restaurantId 0", ValidationException.class, () -> new FoodItem(1, "A", "d", 5, 0));
        expect("setPrice rejects negative", ValidationException.class, () -> pizza.setPrice(-2));
        expect("setName rejects empty", ValidationException.class, () -> pizza.setName(""));
        // Constructor guards
        expect("null repository", IllegalArgumentException.class, () -> new FoodService(null, id -> true));
        expect("null lookup", IllegalArgumentException.class, () -> new FoodService(new FoodRepository(), null));
        // Menu items of different restaurants never mix
        check("menu(1) only has restaurant 1 items", s.getMenu(1).stream().allMatch(f -> f.getRestaurantId() == 1));

        System.out.println("\nPassed: " + passed + "  Failed: " + failed);
        if (failed > 0) System.exit(1);
    }

    private static void check(String name, boolean condition) {
        if (condition) { passed++; System.out.println("PASS  " + name); }
        else { failed++; System.out.println("FAIL  " + name); }
    }

    private static void expect(String name, Class<? extends Exception> type, Runnable action) {
        try {
            action.run();
            failed++; System.out.println("FAIL  " + name + " (no exception)");
        } catch (Exception e) {
            if (type.isInstance(e)) { passed++; System.out.println("PASS  " + name); }
            else { failed++; System.out.println("FAIL  " + name + " (got " + e.getClass().getSimpleName() + ")"); }
        }
    }
}
