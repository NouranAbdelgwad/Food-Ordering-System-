package ui.console;

import app.AppContext;
import exceptions.AppException;
import services.AuthService;

import java.util.Scanner;

/**
 * OWNER: Member 9
 * PURPOSE: Login screen. Calls AuthService only. Validates user input here.
 */
public class LoginMenu {
    private final AppContext ctx;
    private final AuthService authService;
    private final Scanner scanner = new Scanner(System.in);

    public LoginMenu(AppContext ctx) {
        this.ctx = ctx;
        this.authService = ctx.getAuthService();
    }

    public void start() {
        boolean running = true;
        while (running) {
            System.out.println("\n=== Online Food Ordering System ===");
            System.out.println("1. Login");
            System.out.println("2. Register as customer");
            System.out.println("0. Exit");
            int choice = readInt("Choose: ");
            switch (choice) {
                case 1:
                    handleLogin();
                    break;
                case 2:
                    handleRegister();
                    break;
                case 0:
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please choose 0, 1 or 2.");
            }
        }
    }

    private void handleLogin() {
        String username = readNonEmpty("Username: ");
        String password = readNonEmpty("Password: ");
        try {
            authService.login(username, password);
        } catch (AppException e) {
            System.out.println("Error: " + e.getMessage());
            return;
        }
        System.out.println("Login successful.");
        if (authService.isAdmin()) {
            new AdminMenu(ctx, scanner).start();
        } else {
            new CustomerMenu(ctx, scanner).start();
        }
        authService.logout(); // make sure nobody stays logged in
    }

    private void handleRegister() {
        String username = readNonEmpty("Username: ");
        String password = readNonEmpty("Password: ");