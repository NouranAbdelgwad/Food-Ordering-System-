package models;

/**
 * OWNER: Member 2
 * PURPOSE: Admin user role.
 */
public class Admin extends User {

    public Admin(int id, String username, String password, String name) {
        super(id, username, password, name);
    }

    @Override
    public void displayDashboard() {
        System.out.println("=== Admin Dashboard: Welcome, " + getName() + " ===");
    }
}
