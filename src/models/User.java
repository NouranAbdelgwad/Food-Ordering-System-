package models;

/**
 * OWNER: Member 2
 * PURPOSE: Parent of Admin and Customer.
 *
 * TODO:
 * - fields: id, username, password, name (private)
 * - constructor + getters
 * - validate empty username
 *
 * RULES: keep fields private. Agree on signatures in docs/Class-Design.md BEFORE coding.
 */
public abstract class User {
    private int id;
    private String username;
    private String password;
    private String name;

    public User(int id, String username, String password, String name) {
        if (username == null || username.trim().isEmpty()) {
            throw new IllegalArgumentException("Username cannot be empty.");
        }
        if (password == null || password.trim().isEmpty()) {
            throw new IllegalArgumentException("Password cannot be empty.");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }

        this.id = id;
        this.username = username.trim();
        this.password = password;
        this.name = name.trim();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        if (username == null || username.trim().isEmpty()) {
            throw new IllegalArgumentException("Username cannot be empty.");
        }
        this.username = username.trim();
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        if (password == null || password.trim().isEmpty()) {
            throw new IllegalArgumentException("Password cannot be empty.");
        }
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        this.name = name.trim();
    }

    public abstract void displayDashboard();
}
