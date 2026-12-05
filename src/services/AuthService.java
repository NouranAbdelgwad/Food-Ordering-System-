package services;

import exceptions.AppException;
import models.Admin;
import models.Customer;
import models.User;
import repositories.UserRepository;
/**
 * OWNER: Member 2
 * PURPOSE: Login/logout/role check. NO printing or Scanner.
 *
 * TODO:
 *  - login(username,password), logout(), getCurrentUser(), isAdmin()
 *  - throw AppException on invalid login
 *
 * RULES: keep fields private. Agree on signatures in docs/Class-Design.md BEFORE coding.
 */
public class AuthService {
    private final UserRepository userRepository;
    private User currentUser;

    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
        seedDefaultUsers();
    }

    // حسابات افتراضية جاهزة لتجربة البرنامج فور التشغيل
    private void seedDefaultUsers() {
        if (userRepository.findAll().isEmpty()) {
            userRepository.save(new Admin(1, "admin", "admin123", "System Admin"));
            userRepository.save(new Customer(2, "customer", "1234", "Default Customer", "01000000000", "Cairo"));
        }
    }

    public User login(String username, String password) throws AppException {
        if (username == null || username.trim().isEmpty() || password == null || password.isEmpty()) {
            throw new AppException("Username and password cannot be empty.");
        }

        User user = userRepository.findByUsername(username);
        if (user == null || !user.getPassword().equals(password)) {
            throw new AppException("Invalid username or password.");
        }

        this.currentUser = user;
        return currentUser;
    }

    public Customer registerCustomer(String username, String password, String name, String phone, String address) throws AppException {
        if (userRepository.existsByUsername(username)) {
            throw new AppException("Username already exists.");
        }
        Customer customer = new Customer(0, username, password, name, phone, address);
        return (Customer) userRepository.save(customer);
    }

    public void logout() {
        this.currentUser = null;
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public boolean isAdmin() {
        return currentUser instanceof Admin;
    }

    public boolean isAdmin(User user) {
        return user instanceof Admin;
    }
}
