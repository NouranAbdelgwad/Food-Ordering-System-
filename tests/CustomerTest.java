import exceptions.AppException;
import models.Customer;
import repositories.UserRepository;
import services.AuthService;
import services.CustomerService;
import java.util.List;

public class CustomerTest {
    static int passed = 0;
    static int failed = 0;

    static void check(String name, boolean ok) {
        if (ok) { passed++; System.out.println("[PASS] " + name); }
        else { failed++; System.out.println("[FAIL] " + name); }
    }

    public static void main(String[] args) {
        UserRepository repo = new UserRepository();
        AuthService auth = new AuthService(repo);          // seeds admin (id 1) + customer (id 2)
        CustomerService service = new CustomerService(repo);
        Customer sara = auth.registerCustomer("sara", "pass123", "Sara Ali", "01011112222", "Giza");

        // getProfile
        check("getProfile returns existing customer", service.getProfile(2).getUsername().equals("customer"));
        try { service.getProfile(999); check("getProfile unknown id throws", false); }
        catch (AppException e) { check("getProfile unknown id throws", true); }
        try { service.getProfile(1); check("getProfile on admin id throws", false); }
        catch (AppException e) { check("getProfile on admin id throws", true); }

        // updateProfile
        service.updateProfile(sara.getId(), "Sara Hassan", "01099998888", "Cairo");
        Customer updated = service.getProfile(sara.getId());
        check("updateProfile changes name/phone/address",
              updated.getName().equals("Sara Hassan") && updated.getPhone().equals("01099998888")
              && updated.getAddress().equals("Cairo"));
        check("updateProfile keeps username", updated.getUsername().equals("sara"));
        try { service.updateProfile(sara.getId(), "", "0101", "x"); check("empty name throws", false); }
        catch (AppException e) { check("empty name throws", true); }
        try { service.updateProfile(sara.getId(), "A", "abc", "x"); check("bad phone throws", false); }
        catch (AppException e) { check("bad phone throws", true); }
        try { service.updateProfile(sara.getId(), "A", "0101", " "); check("empty address throws", false); }
        catch (AppException e) { check("empty address throws", true); }
        check("failed update leaves data unchanged", service.getProfile(sara.getId()).getName().equals("Sara Hassan"));

        // listCustomers
        List<Customer> list = service.listCustomers();
        check("listCustomers returns 2 customers (admin excluded)", list.size() == 2);

        // deleteCustomer
        service.deleteCustomer(sara.getId());
        check("deleteCustomer removes customer", service.listCustomers().size() == 1);
        try { service.deleteCustomer(1); check("deleteCustomer on admin throws", false); }
        catch (AppException e) { check("deleteCustomer on admin throws", true); }

        System.out.println("Passed: " + passed + "  Failed: " + failed);
    }
}
