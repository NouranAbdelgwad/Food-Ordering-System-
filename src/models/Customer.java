package models;

/**
 * OWNER: Member 2
 * PURPOSE: Customer account (Member 5 coordinates fields with Member 2: ONE Customer.java only).
 *
 * TODO:
 * - extends User
 * - add phone, address + getters/setters
 *
 * RULES: keep fields private. Agree on signatures in docs/Class-Design.md BEFORE coding.
 */
public class Customer extends User {
    private String phone;
    private String address;

    public Customer(int id, String username, String password, String name, String phone, String address) {
        super(id, username, password, name);
        this.phone = phone;
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public void displayDashboard() {
        System.out.println("=== Customer Dashboard: Welcome, " + getName() + " ===");
    }
}
