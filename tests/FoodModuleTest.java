package tests;

import exceptions.AppException;
import models.FoodItem;
import repositories.FoodRepository;
import services.FoodService;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * OWNER: Member 4. Plain-Java tests for FoodItem / FoodRepository / FoodService (no JUnit needed).
 *
 * Run (from the project root):
 *   javac -d out $(find src tests -name "*.java")
 *   java -cp out tests.FoodModuleTest
 *
 * A fake restaurant check is used: restaurants 1 and 2 "exist", everything else does not.
 */
public class FoodModuleTest {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        // ---- FoodItem model ----
        check("model: valid item", () -> {
            FoodItem f = new FoodItem(1, "  Pizza ", null, 8.5, 1);
            assertEq("Pizza", f.getName());
            assertEq("", f.getDescription());
            assertTrue(f.getPrice() == 8.5);
        });
        expectError("model: empty name rejected", () -> new FoodItem(1, "   ", "x", 5, 1));
        expectError("model: null name rejected", () -> new FoodItem(1, null, "x", 5, 1));
        expectError("model: zero price rejected", () -> new FoodItem(1, "A", "x", 0, 1));
        expectError("model: negative price rejected", () -> new FoodItem(1, "A", "x", -2, 1));
        expectError("model: NaN price rejected", () -> new FoodItem(1, "A", "x", Double.NaN, 1));
        expectError("model: infinite price rejected", () -> new FoodItem(1, "A", "x", Double.POSITIVE_INFINITY, 1));
        expectError("model: bad id rejected", () -> new FoodItem(0, "A", "x", 5, 1));
        expectError("model: bad restaurantId rejected", () -> new FoodItem(1, "A", "x", 5, 0));
        expectError("model: setPrice validates", () -> new FoodItem(1, "A", "x", 5, 1).setPrice(-1));

        // ---- FoodService ----
        check("add: success + ids unique", () -> {
            FoodService s = newService();
            FoodItem a = s.addFood("Pizza", "Cheese", 8.5, 1);
            FoodItem b = s.addFood("Burger", "Beef", 6, 1);
            Set<Integer> ids = new HashSet<>();
            ids.add(a.getId());
            ids.add(b.getId());
            assertEq(2, ids.size());
            assertEq(1, a.getRestaurantId());
        });
        expectError("add: unknown restaurant", () -> newService().addFood("Pizza", "", 5, 99));
        expectError("add: restaurantId 0", () -> newService().addFood("Pizza", "", 5, 0));
        expectError("add: empty name", () -> newService().addFood("", "", 5, 1));
        expectError("add: negative price", () -> newService().addFood("Pizza", "", -5, 1));
        expectError("add: duplicate name in same restaurant (case-insensitive)", () -> {
            FoodService s = newService();
            s.addFood("Pizza", "", 5, 1);
            s.addFood("PIZZA", "", 6, 1);
        });
        check("add: same name allowed in a different restaurant", () -> {
            FoodService s = newService();
            s.addFood("Pizza", "", 5, 1);
            s.addFood("Pizza", "", 6, 2);
        });
        check("add: failed add does not burn an id", () -> {
            FoodService s = newService();
            try { s.addFood("", "", 5, 1); } catch (AppException ignored) { }
            assertEq(1, s.addFood("Pizza", "", 5, 1).getId());
        });

        check("menu: only that restaurant's items; empty menu is an empty list", () -> {
            FoodService s = newService();
            s.addFood("Pizza", "", 5, 1);
            s.addFood("Sushi", "", 9, 2);
            assertEq(1, s.getMenu(1).size());
            assertEq("Sushi", s.getMenu(2).get(0).getName());
            assertEq(0, newService().getMenu(1).size());
        });
        expectError("menu: unknown restaurant", () -> newService().getMenu(99));
        check("menu: returned list is a copy", () -> {
            FoodService s = newService();
            s.addFood("Pizza", "", 5, 1);
            s.getMenu(1).clear();
            assertEq(1, s.getMenu(1).size());
        });
        check("getAllFood", () -> {
            FoodService s = newService();
            s.addFood("Pizza", "", 5, 1);
            s.addFood("Sushi", "", 9, 2);
            assertEq(2, s.getAllFood().size());
        });

        check("getById: found", () -> {
            FoodService s = newService();
            FoodItem a = s.addFood("Pizza", "", 5, 1);
            assertEq("Pizza", s.getFoodById(a.getId()).getName());
        });
        expectError("getById: unknown id", () -> newService().getFoodById(42));

        check("update: changes name, description, price", () -> {
            FoodService s = newService();
            FoodItem a = s.addFood("Pizza", "old", 5, 1);
            s.updateFood(a.getId(), "Big Pizza", "new", 7.25);
            FoodItem again = s.getFoodById(a.getId());
            assertEq("Big Pizza", again.getName());
            assertEq("new", again.getDescription());
            assertTrue(again.getPrice() == 7.25);
            assertEq(1, again.getRestaurantId());
        });
        check("update: same name as itself is allowed", () -> {
            FoodService s = newService();
            FoodItem a = s.addFood("Pizza", "", 5, 1);
            s.updateFood(a.getId(), "pizza", "", 6);
        });
        expectError("update: name clash with another item", () -> {
            FoodService s = newService();
            s.addFood("Pizza", "", 5, 1);
            FoodItem b = s.addFood("Burger", "", 5, 1);
            s.updateFood(b.getId(), "Pizza", "", 5);
        });
        check("update: invalid price leaves item untouched (atomic)", () -> {
            FoodService s = newService();
            FoodItem a = s.addFood("Pizza", "old", 5, 1);
            try { s.updateFood(a.getId(), "Changed", "changed", -1); } catch (AppException ignored) { }
            FoodItem again = s.getFoodById(a.getId());
            assertEq("Pizza", again.getName());
            assertEq("old", again.getDescription());
            assertTrue(again.getPrice() == 5);
        });
        expectError("update: unknown id", () -> newService().updateFood(5, "A", "", 5));

        check("delete: removes item", () -> {
            FoodService s = newService();
            FoodItem a = s.addFood("Pizza", "", 5, 1);
            s.deleteFood(a.getId());
            assertEq(0, s.getAllFood().size());
        });
        expectError("delete: unknown id", () -> newService().deleteFood(7));
        check("deleteFoodByRestaurant: only that restaurant", () -> {
            FoodService s = newService();
            s.addFood("Pizza", "", 5, 1);
            s.addFood("Burger", "", 5, 1);
            s.addFood("Sushi", "", 9, 2);
            assertEq(2, s.deleteFoodByRestaurant(1));
            assertEq(1, s.getAllFood().size());
        });

        check("search: name + description, case-insensitive", () -> {
            FoodService s = newService();
            s.addFood("Margherita Pizza", "Tomato and basil", 8, 1);
            s.addFood("Burger", "Beef with PIZZA sauce", 6, 2);
            s.addFood("Sushi", "Fish", 9, 2);
            assertEq(2, s.searchFood("pizza").size());
            assertEq(1, s.searchFood("BASIL").size());
            assertEq(0, s.searchFood("pasta").size());
        });
        check("search: limited to one restaurant", () -> {
            FoodService s = newService();
            s.addFood("Margherita Pizza", "", 8, 1);
            s.addFood("Pizza Fries", "", 6, 2);
            assertEq(1, s.searchFood(1, "pizza").size());
        });
        expectError("search: blank keyword", () -> newService().searchFood("  "));
        expectError("search: null keyword", () -> newService().searchFood(null));
        expectError("search: unknown restaurant", () -> newService().searchFood(99, "pizza"));

        // ---- FoodRepository ----
        check("repository: save/find/delete", () -> {
            FoodRepository r = new FoodRepository();
            r.save(new FoodItem(r.nextId(), "A", "", 1, 1));
            assertTrue(r.findById(1) != null);
            assertTrue(r.findById(2) == null);
            assertTrue(r.delete(1));
            assertTrue(!r.delete(1));
        });
        check("repository: nextId stays above a manually saved id", () -> {
            FoodRepository r = new FoodRepository();
            r.save(new FoodItem(10, "A", "", 1, 1));
            assertEq(11, r.nextId());
        });

        System.out.println();
        System.out.println("Passed: " + passed + "   Failed: " + failed);
        if (failed > 0) System.exit(1);
    }

    // ---------- tiny test helpers ----------

    private static FoodService newService() {
        return new FoodService(new FoodRepository(), id -> id == 1 || id == 2);
    }

    private interface Body { void run(); }

    private static void check(String name, Body body) {
        try {
            body.run();
            passed++;
            System.out.println("PASS  " + name);
        } catch (Throwable t) {
            failed++;
            System.out.println("FAIL  " + name + "  -> " + t);
        }
    }

    /** The body must throw AppException (and a non-empty message). */
    private static void expectError(String name, Body body) {
        try {
            body.run();
            failed++;
            System.out.println("FAIL  " + name + "  -> no exception thrown");
        } catch (AppException e) {
            if (e.getMessage() == null || e.getMessage().isEmpty()) {
                failed++;
                System.out.println("FAIL  " + name + "  -> empty message");
            } else {
                passed++;
                System.out.println("PASS  " + name + "   (\"" + e.getMessage() + "\")");
            }
        } catch (Throwable t) {
            failed++;
            System.out.println("FAIL  " + name + "  -> wrong exception " + t);
        }
    }

    private static void assertTrue(boolean cond) {
        if (!cond) throw new AssertionError("condition was false");
    }

    private static void assertEq(Object expected, Object actual) {
        if (!expected.equals(actual)) throw new AssertionError("expected " + expected + " but was " + actual);
    }
}
