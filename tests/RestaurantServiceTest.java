import models.Restaurant;
import services.RestaurantService;
import repositories.RestaurantRepository;
import exceptions.AppException;

import java.util.List;
import java.util.Optional;

public class RestaurantServiceTest {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        testAddRestaurant();
        testListAll();
        testFindExisting();
        testFindNonexistent();
        testUpdate();
        testUpdateUnknownId();
        testDelete();
        testDeleteUnknownId();
        testSearchByNameOrCuisine();
        testSearchNoMatch();
        testInvalidData();
        testDuplicateId();

        System.out.println("\nPassed: " + passed + "  Failed: " + failed);

        if (failed > 0) System.exit(1);
    }

    private static RestaurantService createService() {
        return new RestaurantService(new RestaurantRepository());
    }

    private static RestaurantService newServiceWithData() {
        RestaurantService service = createService();
        service.addRestaurant(1, "Pizza Palace", "Italian", "12 Nile St", 4.5);
        service.addRestaurant(2, "Sushi House", "Japanese", "5 Garden Rd", 4.0);
        return service;
    }

    private static void testAddRestaurant() {
        RestaurantService service = createService();

        Restaurant r = service.addRestaurant(
                1, "  Pizza Palace ", "Italian", "12 Nile St", 4.5);

        check("add: returns saved restaurant",
                r.getId() == 1 && r.getName().equals("Pizza Palace"));

        check("add: stored in service",
                service.getAllRestaurants().size() == 1);
    }

    private static void testListAll() {
        check("list: empty at start",
                createService().getAllRestaurants().isEmpty());

        check("list: returns all",
                newServiceWithData().getAllRestaurants().size() == 2);
    }

    private static void testFindExisting() {
        Optional<Restaurant> found =
                newServiceWithData().findRestaurantById(2);

        check("find: existing",
                found.isPresent() &&
                found.get().getName().equals("Sushi House"));
    }

    private static void testFindNonexistent() {
        RestaurantService service = newServiceWithData();

        check("find: nonexistent is empty",
                !service.findRestaurantById(99).isPresent());

        check("exists: false for unknown",
                !service.restaurantExists(99));
    }

    private static void testUpdate() {
        RestaurantService service = newServiceWithData();

        service.updateRestaurant(
                1, "Pizza Palace 2", "Italian", "New Address", 3.5);

        Restaurant r = service.findRestaurantById(1).get();

        check("update: values changed",
                r.getName().equals("Pizza Palace 2") &&
                r.getRating() == 3.5);

        check("update: count unchanged",
                service.getAllRestaurants().size() == 2);
    }

    private static void testUpdateUnknownId() {
        expectError("update: unknown ID rejected",
                () -> newServiceWithData().updateRestaurant(
                        99, "X", "Y", "Z", 1));
    }

    private static void testDelete() {
        RestaurantService service = newServiceWithData();

        Restaurant removed = service.deleteRestaurant(1);

        check("delete: returns removed", removed.getId() == 1);

        check("delete: gone from list",
                !service.restaurantExists(1) &&
                service.getAllRestaurants().size() == 1);
    }

    private static void testDeleteUnknownId() {
        expectError("delete: unknown ID rejected",
                () -> newServiceWithData().deleteRestaurant(99));
    }

    private static void testSearchByNameOrCuisine() {
        RestaurantService service = newServiceWithData();

        List<Restaurant> byName = service.searchRestaurants("pizza");
        List<Restaurant> byCuisine = service.searchRestaurants("JAPAN");

        check("search: by name",
                byName.size() == 1 && byName.get(0).getId() == 1);

        check("search: by cuisine",
                byCuisine.size() == 1 && byCuisine.get(0).getId() == 2);
    }

    private static void testSearchNoMatch() {
        check("search: no match gives empty list",
                newServiceWithData().searchRestaurants("burger").isEmpty());

        expectError("search: blank keyword rejected",
                () -> newServiceWithData().searchRestaurants("  "));
    }

    private static void testInvalidData() {
        RestaurantService service = createService();

        expectError("invalid: null name",
                () -> service.addRestaurant(1, null, "Italian", "A", 4));

        expectError("invalid: empty name",
                () -> service.addRestaurant(1, "   ", "Italian", "A", 4));

        expectError("invalid: empty cuisine",
                () -> service.addRestaurant(1, "A", "", "A", 4));

        expectError("invalid: null address",
                () -> service.addRestaurant(1, "A", "B", null, 4));

        expectError("invalid: rating above 5",
                () -> service.addRestaurant(1, "A", "B", "C", 5.1));

        expectError("invalid: rating below 0",
                () -> service.addRestaurant(1, "A", "B", "C", -0.1));

        expectError("invalid: ID zero",
                () -> service.addRestaurant(0, "A", "B", "C", 3));

        check("invalid: nothing was stored",
                service.getAllRestaurants().isEmpty());
    }

    private static void testDuplicateId() {
        RestaurantService service = newServiceWithData();

        expectError("duplicate: same ID rejected",
                () -> service.addRestaurant(
                        1, "Other", "Thai", "Somewhere", 3));

        check("duplicate: original untouched",
                service.findRestaurantById(1).get()
                        .getName().equals("Pizza Palace"));
    }

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + name);
        } else {
            failed++;
            System.out.println("FAIL: " + name);
        }
    }

    private static void expectError(String name, Runnable action) {
        try {
            action.run();
            failed++;
            System.out.println("FAIL: " + name + " (no exception thrown)");
        } catch (AppException e) {
            passed++;
            System.out.println("PASS: " + name + " -> \"" + e.getMessage() + "\"");
        }
    }
}
