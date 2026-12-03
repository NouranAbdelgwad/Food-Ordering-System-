package services;

import exceptions.AppException;
import models.Customer;
import models.User;
import repositories.UserRepository;
import java.util.ArrayList;
import java.util.List;

/**
 * OWNER: Member 5
 * PURPOSE: Customer profile + admin customer list. Reuse UserRepository.
 * NO printing or Scanner. Errors are thrown as AppException.
 */
public class CustomerService {
    private final UserRepository userRepository;

    public CustomerService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Returns the customer with this id, or throws AppException.
    public Customer getProfile(int customerId) {
        User user = userRepository.findById(customerId);
        if (user == null) {
            throw new AppException("Customer not found.");
        }
        if (!(user instanceof Customer)) {
            throw new AppException("This user is not a customer.");
        }
        return (Customer) user;
    }

    // Changes name, phone and address. Username and password are not changed here.
    public Customer updateProfile(int customerId, String name, String phone, String address) {
        if (name == null || name.trim().isEmpty()) {
            throw new AppException("Name cannot be empty.");
        }
        if (phone == null || phone.trim().isEmpty()) {
            throw new AppException("Phone cannot be empty.");
        }
        if (!phone.trim().matches("[0-9]+")) {
            throw new AppException("Phone must contain digits only.");
        }
        if (address == null || address.trim().isEmpty()) {
            throw new AppException("Address cannot be empty.");
        }

        Customer customer = getProfile(customerId);
        customer.setName(name);
        customer.setPhone(phone.trim());
        customer.setAddress(address.trim());
        userRepository.save(customer);
        return customer;
    }

    // Returns all customers (admins are skipped).
    public List<Customer> listCustomers() {
        List<Customer> customers = new ArrayList<>();
        List<User> allUsers = userRepository.findAll();
        for (User user : allUsers) {
            if (user instanceof Customer) {
                customers.add((Customer) user);
            }
        }
        return customers;
    }

    // Only if the team confirms deletion is required.
    public void deleteCustomer(int customerId) {
        getProfile(customerId); // throws if not found or not a customer
        userRepository.delete(customerId);
    }
}
