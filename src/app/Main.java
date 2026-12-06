package app;

import java.util.Scanner;

import models.Restaurant;
import services.FoodService;
import ui.console.LoginMenu;

/**
 * OWNER: Member 1. Program entry point. Keep it tiny:
 * create the AppContext, seed demo data (one admin + one customer), start LoginMenu.
 */
public class Main {
        public static void main(String[] args) {
        AppContext ctx = new AppContext();      
        seedDemoData(ctx);                      // demo admin, customer, restaurant, food
        Scanner scanner = new Scanner(System.in); // ONE shared scanner
        // new LoginMenu(ctx, scanner).start();    // start the app
    }
    public static void seedDemoData(AppContext ctx){
        try{
        // create customer
        ctx.getAuthService().registerCustomer("customer1", "customer123", "Customer", "01035431672", "1 st.");

        // create restuarant
        Restaurant pizza = ctx.getRestaurantService()
                .addRestaurant(20, "Pizza House", "Italian", "Main Street 1", 4.5);
        Restaurant burger = ctx.getRestaurantService()
                .addRestaurant(23, "Burger Spot", "American", "Second Street 5", 4.2);

        // create food
        FoodService food = ctx.getFoodService();
        food.addFood("Margherita", "Tomato and cheese", 8.50, pizza.getId());
        food.addFood("Pepperoni", "Spicy sausage", 10.00, pizza.getId());
        food.addFood("Cheeseburger", "Beef and cheddar", 7.50, burger.getId());
        food.addFood("Fries", "Crispy and salted", 3.00, burger.getId());
        } catch (Exception e) {
        System.out.println("Could not seed demo data: " + e.getMessage());
        }

    }
}
