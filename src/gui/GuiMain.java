package gui;

import app.AppContext;
import app.Main;

import javax.swing.*;

public class GuiMain {

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception ignored) { }

        AppContext ctx = new AppContext();
        Main.seedDemoData(ctx);
        seedGuiExtras(ctx);

        SwingUtilities.invokeLater(() -> new LoginFrame(ctx).setVisible(true));
    }

    private static void seedGuiExtras(AppContext ctx) {
        try {
            ctx.getRestaurantService().addRestaurant(30, "Sushi Corner", "Japanese", "Maadi", 4.6);
            ctx.getRestaurantService().addRestaurant(31, "Pasta Paradise", "Italian", "Giza", 4.4);

            ctx.getFoodService().addFood("Salmon Roll", "Fresh salmon with rice and nori", 200.0, 30);
            ctx.getFoodService().addFood("Fettuccine Alfredo", "Creamy parmesan sauce", 190.0, 31);
            ctx.getFoodService().addFood("Pasta Primavera", "Pasta with fresh vegetables", 170.0, 31);
        } catch (RuntimeException e) {
            System.out.println("Could not seed GUI extras: " + e.getMessage());
        }
    }
}