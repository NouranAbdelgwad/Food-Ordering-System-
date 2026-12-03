import exceptions.AppException;
import models.Customer;
import models.User;
import repositories.UserRepository;
import services.AuthService;

public class AuthTest {
    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("   Running Member 2: Auth & User Tests    ");
        System.out.println("==========================================\n");

        UserRepository userRepo = new UserRepository();
        AuthService authService = new AuthService(userRepo);

        // 1. اختبار تسجيل الدخول بحساب الأدمن الافتراضي
        try {
            User admin = authService.login("admin", "admin123");
            System.out.println("[PASS] Admin Login: " + admin.getName() + " | isAdmin: " + authService.isAdmin());
            admin.displayDashboard();
            authService.logout();
            System.out.println("[PASS] Admin Logout | CurrentUser is null: " + (authService.getCurrentUser() == null));
        } catch (AppException e) {
            System.out.println("[FAIL] Admin Login failed: " + e.getMessage());
        }

        System.out.println("------------------------------------------");

        // 2. اختبار تسجيل عميل جديد وتسجيل الدخول به
        try {
            Customer newCustomer = authService.registerCustomer(
                    "fibronia", "pass123", "Fibronia Shenouda", "01012345678", "New Cairo"
            );
            System.out.println("[PASS] Customer Registered: " + newCustomer.getName() + " (ID: " + newCustomer.getId() + ")");

            User loggedCustomer = authService.login("fibronia", "pass123");
            System.out.println("[PASS] Customer Login: " + loggedCustomer.getName() + " | isAdmin: " + authService.isAdmin());
            loggedCustomer.displayDashboard();
        } catch (AppException e) {
            System.out.println("[FAIL] Customer Test failed: " + e.getMessage());
        }

        System.out.println("------------------------------------------");

        // 3. اختبار رفض كلمة مرور خاطئة (AppException)
        try {
            authService.login("admin", "wrong_password");
            System.out.println("[FAIL] Invalid password should have thrown AppException!");
        } catch (AppException e) {
            System.out.println("[PASS] Invalid Login Caught Properly: " + e.getMessage());
        }

        // 4. اختبار منع تكرار اسم المستخدم (Duplicate Username)
        try {
            authService.registerCustomer("fibronia", "9999", "Another User", "01100000000", "Giza");
            System.out.println("[FAIL] Duplicate username should have thrown AppException!");
        } catch (AppException e) {
            System.out.println("[PASS] Duplicate Username Caught Properly: " + e.getMessage());
        }

        // 5. اختبار منع إدخال اسم فارغ (Validation in User Model)
        try {
            new Customer(10, "", "1234", "Empty Username", "01200000000", "Alex");
            System.out.println("[FAIL] Empty username should have thrown IllegalArgumentException!");
        } catch (IllegalArgumentException e) {
            System.out.println("[PASS] Empty Username Validation Caught Properly: " + e.getMessage());
        }

        System.out.println("\n==========================================");
        System.out.println("       All Member 2 Tests Completed!      ");
        System.out.println("==========================================");
    }
}
