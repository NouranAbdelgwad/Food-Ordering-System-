package ui.console;

import app.AppContext;

import exceptions.AppException;
import exceptions.NotFoundException;
import exceptions.ValidationException;

import models.Restaurant;
import models.FoodItem;
import models.Order;
import models.OrderItem;

import enums.OrderStatus;

import services.AuthService;
import services.RestaurantService;
import services.FoodService;
import services.CustomerService;
import services.OrderService;

import java.util.Scanner;

/**
 * OWNER: Member 10
 * PURPOSE: Admin menu: restaurants, food, customers, order status.
 * Calls services only.
 */

public class AdminMenu {

    private final AuthService authService;
    private final RestaurantService restaurantService;
    private final FoodService foodService;
    private final CustomerService customerService;
    private final OrderService orderService;
    private final Scanner scanner;

    public AdminMenu(AppContext ctx, Scanner scanner) {
        this.authService = ctx.getAuthService();
        this.restaurantService = ctx.getRestaurantService();
        this.foodService = ctx.getFoodService();
        this.customerService = ctx.getCustomerService();
        this.orderService = ctx.getOrderService();
        this.scanner = scanner;
    }

    // ==================== MAIN ADMIN MENU ====================

    public void start() {

        if (!authService.isAdmin()) {
            System.out.println("Access denied: Admin only.");
            return;
        }

        boolean running = true;

        while (running) {

            System.out.println("\n========== ADMIN MENU ==========");
            System.out.println("1. Manage Restaurants");
            System.out.println("2. Manage Food Items");
            System.out.println("3. Manage Customers");
            System.out.println("4. Manage Orders");
            System.out.println("5. Logout");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {

                case "1":
                    manageRestaurants();
                    break;

                case "2":
                    manageFoods();
                    break;

                case "3":
                    manageCustomers();
                    break;

                case "4":
                    manageOrders();
                    break;

                case "5":
                    authService.logout();
                    System.out.println("Logged out successfully.");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice. Please choose from 1 to 5.");
            }
        }
    }

    // ==================== RESTAURANT MANAGEMENT ====================

    private void manageRestaurants() {

        boolean running = true;

        while (running) {

            System.out.println("\n====== MANAGE RESTAURANTS ======");
            System.out.println("1. Add Restaurant");
            System.out.println("2. View All Restaurants");
            System.out.println("3. Search Restaurant");
            System.out.println("4. Update Restaurant");
            System.out.println("5. Delete Restaurant");
            System.out.println("6. Back to Admin Menu");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {

                case "1":
                    addRestaurant();
                    break;

                case "2":
                    viewAllRestaurants();
                    break;

                case "3":
                    searchRestaurant();
                    break;

                case "4":
                    updateRestaurant();
                    break;

                case "5":
                    deleteRestaurant();
                    break;

                case "6":
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice. Please choose from 1 to 6.");
            }
        }
    }

    // ==================== ADD RESTAURANT ====================

    private void addRestaurant() {

        try {

            System.out.print("Enter Restaurant ID: ");
            int id = Integer.parseInt(scanner.nextLine().trim());

            System.out.print("Enter Restaurant Name: ");
            String name = scanner.nextLine();

            System.out.print("Enter Cuisine: ");
            String cuisine = scanner.nextLine();

            System.out.print("Enter Address: ");
            String address = scanner.nextLine();

            System.out.print("Enter Rating (0-5): ");
            double rating = Double.parseDouble(scanner.nextLine().trim());

            Restaurant restaurant = restaurantService.addRestaurant(
                    id, name, cuisine, address, rating
            );

            System.out.println("\nRestaurant added successfully!");
            printRestaurant(restaurant);

        } catch (NumberFormatException e) {

            System.out.println(
                    "Invalid input. ID must be an integer and rating must be a number."
            );

        } catch (AppException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    // ==================== VIEW ALL RESTAURANTS ====================

    private void viewAllRestaurants() {

        try {

            var restaurants = restaurantService.getAllRestaurants();

            if (restaurants.isEmpty()) {
                System.out.println("No restaurants found.");
                return;
            }

            System.out.println("\n====== ALL RESTAURANTS ======");

            for (Restaurant restaurant : restaurants) {
                printRestaurant(restaurant);
            }

        } catch (AppException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    // ==================== SEARCH RESTAURANT ====================

    private void searchRestaurant() {

        try {

            System.out.print("Enter restaurant name or keyword: ");
            String keyword = scanner.nextLine();

            var restaurants = restaurantService.searchRestaurants(keyword);

            if (restaurants.isEmpty()) {
                System.out.println("No restaurants found.");
                return;
            }

            System.out.println("\n====== SEARCH RESULTS ======");

            for (Restaurant restaurant : restaurants) {
                printRestaurant(restaurant);
            }

        } catch (AppException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    // ==================== UPDATE RESTAURANT ====================

    private void updateRestaurant() {

        try {

            System.out.print("Enter Restaurant ID to update: ");
            int id = Integer.parseInt(scanner.nextLine().trim());

            Restaurant existing = restaurantService.findRestaurantById(id)
                    .orElseThrow(() ->
                            new AppException("No restaurant found with ID " + id + ".")
                    );

            System.out.println("\nCurrent Restaurant Information:");
            printRestaurant(existing);

            System.out.println("\nEnter the new information:");

            System.out.print("New Restaurant Name: ");
            String name = scanner.nextLine();

            System.out.print("New Cuisine: ");
            String cuisine = scanner.nextLine();

            System.out.print("New Address: ");
            String address = scanner.nextLine();

            System.out.print("New Rating (0-5): ");
            double rating = Double.parseDouble(scanner.nextLine().trim());

            Restaurant updated = restaurantService.updateRestaurant(
                    id, name, cuisine, address, rating
            );

            System.out.println("\nRestaurant updated successfully!");
            printRestaurant(updated);

        } catch (NumberFormatException e) {

            System.out.println(
                    "Invalid input. ID must be an integer and rating must be a number."
            );

        } catch (AppException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    // ==================== DELETE RESTAURANT ====================

    private void deleteRestaurant() {

        try {

            System.out.print("Enter Restaurant ID to delete: ");
            int id = Integer.parseInt(scanner.nextLine().trim());

            Restaurant existing = restaurantService.findRestaurantById(id)
                    .orElseThrow(() ->
                            new AppException("No restaurant found with ID " + id + ".")
                    );

            System.out.println("\nRestaurant Information:");
            printRestaurant(existing);

            System.out.print("\nAre you sure you want to delete this restaurant? (Y/N): ");
            String confirmation = scanner.nextLine().trim();

            if (!confirmation.equalsIgnoreCase("Y")) {
                System.out.println("Deletion cancelled.");
                return;
            }

            Restaurant deleted = restaurantService.deleteRestaurant(id);

            System.out.println("\nRestaurant deleted successfully!");
            System.out.println("Deleted Restaurant: " + deleted.getName());

        } catch (NumberFormatException e) {

            System.out.println("Invalid input. Restaurant ID must be an integer.");

        } catch (AppException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    // ==================== FOOD MANAGEMENT ====================

    private void manageFoods() {

        boolean running = true;

        while (running) {

            System.out.println("\n========== FOOD MANAGEMENT ==========");
            System.out.println("1. Add Food");
            System.out.println("2. View All Foods");
            System.out.println("3. View Foods by Restaurant");
            System.out.println("4. Search Food");
            System.out.println("5. Update Food");
            System.out.println("6. Delete Food");
            System.out.println("7. Back to Admin Menu");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {

                case "1":
                    addFood();
                    break;

                case "2":
                    viewAllFoods();
                    break;

                case "3":
                    viewFoodsByRestaurant();
                    break;

                case "4":
                    searchFood();
                    break;

                case "5":
                    updateFood();
                    break;

                case "6":
                    deleteFood();
                    break;

                case "7":
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice. Please choose from 1 to 7.");
            }
        }
    }

    // ==================== ADD FOOD ====================

    private void addFood() {

        try {

            System.out.print("Enter Food Name: ");
            String name = scanner.nextLine();

            System.out.print("Enter Food Description: ");
            String description = scanner.nextLine();

            System.out.print("Enter Food Price: ");
            double price = Double.parseDouble(scanner.nextLine().trim());

            System.out.print("Enter Restaurant ID: ");
            int restaurantId = Integer.parseInt(scanner.nextLine().trim());

            FoodItem food = foodService.addFood(
                    name, description, price, restaurantId
            );

            System.out.println("\nFood added successfully!");
            printFoodItem(food);

        } catch (NumberFormatException e) {

            System.out.println(
                    "Invalid input. Price must be a number and Restaurant ID must be an integer."
            );

        } catch (ValidationException | NotFoundException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    // ==================== VIEW ALL FOODS ====================

    private void viewAllFoods() {

        var foods = foodService.getAllFoods();

        if (foods.isEmpty()) {
            System.out.println("No food items found.");
            return;
        }

        System.out.println("\n========== ALL FOOD ITEMS ==========");

        for (FoodItem food : foods) {
            printFoodItem(food);
        }
    }

    // ==================== VIEW FOODS BY RESTAURANT ====================

    private void viewFoodsByRestaurant() {

        try {

            System.out.print("Enter Restaurant ID: ");
            int restaurantId = Integer.parseInt(scanner.nextLine().trim());

            var foods = foodService.getMenu(restaurantId);

            if (foods.isEmpty()) {
                System.out.println("No food items found for this restaurant.");
                return;
            }

            System.out.println("\n========== RESTAURANT MENU ==========");

            for (FoodItem food : foods) {
                printFoodItem(food);
            }

        } catch (NumberFormatException e) {

            System.out.println("Invalid input. Restaurant ID must be an integer.");

        } catch (ValidationException | NotFoundException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    // ==================== SEARCH FOOD ====================

    private void searchFood() {

        try {

            System.out.print("Enter food name or description keyword: ");
            String keyword = scanner.nextLine();

            var foods = foodService.searchFood(keyword);

            if (foods.isEmpty()) {
                System.out.println("No matching food items found.");
                return;
            }

            System.out.println("\n========== FOOD SEARCH RESULTS ==========");

            for (FoodItem food : foods) {
                printFoodItem(food);
            }

        } catch (ValidationException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    // ==================== UPDATE FOOD ====================

    private void updateFood() {

        try {

            System.out.print("Enter Food ID to update: ");
            int id = Integer.parseInt(scanner.nextLine().trim());

            FoodItem existing = foodService.getFoodById(id);

            System.out.println("\nCurrent Food Information:");
            printFoodItem(existing);

            System.out.println("\nEnter the new information:");

            System.out.print("New Food Name: ");
            String name = scanner.nextLine();

            System.out.print("New Food Description: ");
            String description = scanner.nextLine();

            System.out.print("New Food Price: ");
            double price = Double.parseDouble(scanner.nextLine().trim());

            FoodItem updated = foodService.updateFood(
                    id, name, description, price
            );

            System.out.println("\nFood updated successfully!");
            printFoodItem(updated);

        } catch (NumberFormatException e) {

            System.out.println(
                    "Invalid input. Food ID must be an integer and price must be a number."
            );

        } catch (ValidationException | NotFoundException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    // ==================== DELETE FOOD ====================

    private void deleteFood() {

        try {

            System.out.print("Enter Food ID to delete: ");
            int id = Integer.parseInt(scanner.nextLine().trim());

            FoodItem existing = foodService.getFoodById(id);

            System.out.println("\nFood Information:");
            printFoodItem(existing);

            System.out.print("\nAre you sure you want to delete this food item? (Y/N): ");
            String confirmation = scanner.nextLine().trim();

            if (!confirmation.equalsIgnoreCase("Y")) {
                System.out.println("Deletion cancelled.");
                return;
            }

            foodService.deleteFood(id);

            System.out.println("\nFood deleted successfully!");

        } catch (NumberFormatException e) {

            System.out.println("Invalid input. Food ID must be an integer.");

        } catch (ValidationException | NotFoundException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    // ==================== CUSTOMER MANAGEMENT ====================

    private void manageCustomers() {

        boolean running = true;

        while (running) {

            System.out.println("\n========== CUSTOMER MANAGEMENT ==========");
            System.out.println("1. View All Customers");
            System.out.println("2. Search Customer by ID");
            System.out.println("3. Update Customer");
            System.out.println("4. Delete Customer");
            System.out.println("5. Back to Admin Menu");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {

                case "1":
                    viewAllCustomers();
                    break;

                case "2":
                    searchCustomer();
                    break;

                case "3":
                    updateCustomer();
                    break;

                case "4":
                    deleteCustomer();
                    break;

                case "5":
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice. Please choose from 1 to 5.");
            }
        }
    }

    // ==================== VIEW ALL CUSTOMERS ====================

    private void viewAllCustomers() {

        try {

            var customers = customerService.listCustomers();

            if (customers.isEmpty()) {
                System.out.println("No customers found.");
                return;
            }

            System.out.println("\n========== ALL CUSTOMERS ==========");

            for (var customer : customers) {
                printCustomer(customer);
            }

        } catch (AppException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    // ==================== SEARCH CUSTOMER ====================

    private void searchCustomer() {

        try {

            System.out.print("Enter Customer ID: ");
            int id = Integer.parseInt(scanner.nextLine().trim());

            var customer = customerService.getProfile(id);

            System.out.println("\nCustomer Found:");
            printCustomer(customer);

        } catch (NumberFormatException e) {

            System.out.println("Invalid input. Customer ID must be an integer.");

        } catch (AppException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    // ==================== UPDATE CUSTOMER ====================

    private void updateCustomer() {

        try {

            System.out.print("Enter Customer ID to update: ");
            int id = Integer.parseInt(scanner.nextLine().trim());

            var existing = customerService.getProfile(id);

            System.out.println("\nCurrent Customer Information:");
            printCustomer(existing);

            System.out.println("\nEnter the new information:");

            System.out.print("New Name: ");
            String name = scanner.nextLine();

            System.out.print("New Phone: ");
            String phone = scanner.nextLine();

            System.out.print("New Address: ");
            String address = scanner.nextLine();

            var updated = customerService.updateProfile(
                    id, name, phone, address
            );

            System.out.println("\nCustomer updated successfully!");
            printCustomer(updated);

        } catch (NumberFormatException e) {

            System.out.println("Invalid input. Customer ID must be an integer.");

        } catch (AppException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    // ==================== DELETE CUSTOMER ====================

    private void deleteCustomer() {

        try {

            System.out.print("Enter Customer ID to delete: ");
            int id = Integer.parseInt(scanner.nextLine().trim());

            var existing = customerService.getProfile(id);

            System.out.println("\nCustomer Information:");
            printCustomer(existing);

            System.out.print("\nAre you sure you want to delete this customer? (Y/N): ");
            String confirmation = scanner.nextLine().trim();

            if (!confirmation.equalsIgnoreCase("Y")) {
                System.out.println("Deletion cancelled.");
                return;
            }

            customerService.deleteCustomer(id);

            System.out.println("\nCustomer deleted successfully!");

        } catch (NumberFormatException e) {

            System.out.println("Invalid input. Customer ID must be an integer.");

        } catch (AppException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }


    // ==================== ORDER MANAGEMENT ====================

    private void manageOrders() {
        boolean running = true;

        while (running) {
            System.out.println("\n========== ORDER MANAGEMENT ==========");
            System.out.println("1. View All Orders");
            System.out.println("2. Search Order by ID");
            System.out.println("3. Update Order Status");
            System.out.println("4. Back to Admin Menu");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    viewAllOrders();
                    break;
                case "2":
                    searchOrder();
                    break;
                case "3":
                    updateOrderStatus();
                    break;
                case "4":
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please choose from 1 to 4.");
            }
        }
    }

    // ==================== VIEW ALL ORDERS ====================

    private void viewAllOrders() {
        try {
            var orders = orderService.getAllOrders();

            if (orders.isEmpty()) {
                System.out.println("No orders found.");
                return;
            }

            System.out.println("\n========== ALL ORDERS ==========");
            for (Order order : orders) {
                printOrder(order);
            }
        } catch (AppException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ==================== SEARCH ORDER ====================

    private void searchOrder() {
        try {
            System.out.print("Enter Order ID: ");
            int orderId = Integer.parseInt(scanner.nextLine().trim());

            Order order = orderService.getOrderById(orderId);

            System.out.println("\nOrder Found:");
            printOrder(order);
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Order ID must be an integer.");
        } catch (AppException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ==================== UPDATE ORDER STATUS ====================

    private void updateOrderStatus() {
        try {
            System.out.print("Enter Order ID to update: ");
            int orderId = Integer.parseInt(scanner.nextLine().trim());

            Order existing = orderService.getOrderById(orderId);
            System.out.println("\nCurrent Order Information:");
            printOrder(existing);

            System.out.println("\nChoose the new order status:");
            System.out.println("1. PLACED");
            System.out.println("2. PREPARING");
            System.out.println("3. OUT_FOR_DELIVERY");
            System.out.println("4. DELIVERED");
            System.out.println("5. CANCELLED");
            System.out.print("Choose a status: ");

            String statusChoice = scanner.nextLine().trim();
            OrderStatus newStatus;

            switch (statusChoice) {
                case "1":
                    newStatus = OrderStatus.PLACED;
                    break;
                case "2":
                    newStatus = OrderStatus.PREPARING;
                    break;
                case "3":
                    newStatus = OrderStatus.OUT_FOR_DELIVERY;
                    break;
                case "4":
                    newStatus = OrderStatus.DELIVERED;
                    break;
                case "5":
                    newStatus = OrderStatus.CANCELLED;
                    break;
                default:
                    System.out.println("Invalid status choice. Please choose from 1 to 5.");
                    return;
            }

            Order updated = orderService.updateStatus(orderId, newStatus);
            System.out.println("\nOrder status updated successfully!");
            printOrder(updated);

        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Order ID must be an integer.");
        } catch (AppException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ==================== PRINT ORDER ====================

    private void printOrder(Order order) {
        System.out.println("----------------------------------------");
        System.out.println("Order ID: " + order.getId());
        System.out.println("Customer ID: " + order.getCustomerId());
        System.out.println("Status: " + order.getStatus());
        System.out.println("Items:");

        for (OrderItem item : order.getItems()) {
            System.out.printf(
                    "  %-25s Quantity: %-3d Unit Price: %.2f Subtotal: %.2f%n",
                    item.getFoodItemName(),
                    item.getQuantity(),
                    item.getUnitPrice(),
                    item.getSubtotal()
            );
        }

        System.out.printf("Total: %.2f%n", order.getTotal());
        System.out.println("----------------------------------------");
    }

    // ==================== PRINT CUSTOMER ====================

    private void printCustomer(models.Customer customer) {

        System.out.println("--------------------------------");
        System.out.println("Customer ID: " + customer.getId());
        System.out.println("Name: " + customer.getName());
        System.out.println("Username: " + customer.getUsername());
        System.out.println("Phone: " + customer.getPhone());
        System.out.println("Address: " + customer.getAddress());
        System.out.println("--------------------------------");
    }

    // ==================== PRINT FOOD ITEM ====================

    private void printFoodItem(FoodItem food) {

        System.out.println("--------------------------------");
        System.out.println("Food ID: " + food.getId());
        System.out.println("Name: " + food.getName());
        System.out.println("Description: " + food.getDescription());
        System.out.printf("Price: %.2f%n", food.getPrice());
        System.out.println("Restaurant ID: " + food.getRestaurantId());
        System.out.println("--------------------------------");
    }

    // ==================== PRINT RESTAURANT ====================

    private void printRestaurant(Restaurant restaurant) {

        System.out.println("----------------------------");
        System.out.println("ID: " + restaurant.getId());
        System.out.println("Name: " + restaurant.getName());
        System.out.println("Cuisine: " + restaurant.getCuisine());
        System.out.println("Address: " + restaurant.getAddress());
        System.out.println("Rating: " + restaurant.getRating());
        System.out.println("----------------------------");
    }
}
