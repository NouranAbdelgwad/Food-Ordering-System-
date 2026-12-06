package gui;

import app.AppContext;
import models.User;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class MainFrame extends JFrame {

    private final CardLayout cardLayout = new CardLayout();
    private final JPanel contentPanel = new JPanel(cardLayout);
    private final AppContext ctx;
    private final String role;
    private final boolean isAdmin;
    private final CartModel cart;
    private final OrderStore orderStore;
    private final DataStore dataStore;

    private final Map<String, JButton> menuButtons = new HashMap<>();
    private JButton activeBtn;

    public MainFrame(AppContext ctx) {
        this.ctx = ctx;
        // DataStore بقى وسيط بيكلّم RestaurantService و FoodService الحقيقيين
        this.dataStore = new DataStore(ctx.getRestaurantService(), ctx.getFoodService());
        this.orderStore = new OrderStore(ctx.getOrderService(), ctx.getAuthService(), ctx.getCustomerService());
        User currentUser = ctx.getAuthService().getCurrentUser();
        if (currentUser == null) {
            throw new IllegalStateException("No logged-in user");
        }
        this.isAdmin = ctx.getAuthService().isAdmin();
        this.role = isAdmin ? "Admin" : "Customer";
        String username = currentUser.getUsername();
        String displayName = currentUser.getName();
        this.cart = new CartModel(ctx.getCartService(), currentUser.getId(), dataStore);

        setTitle("Online Food Ordering System - " + role);
        setSize(1000, 650);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        add(buildSidebar(displayName), BorderLayout.WEST);
        add(contentPanel, BorderLayout.CENTER);

        contentPanel.add(new DashboardPanel(username, isAdmin,
                screen -> navigateTo(screen),
                dataStore, orderStore), "Dashboard");

        contentPanel.add(new OrderPanel(username, isAdmin, orderStore), "Orders");

        if (isAdmin) {
            contentPanel.add(new RestaurantPanel(true, dataStore), "Restaurants");
            contentPanel.add(new FoodItemPanel(true, dataStore), "Food Items");
        } else {
            contentPanel.add(new CustomerRestaurantsPanel(cart, dataStore), "Restaurants");
            contentPanel.add(new CartPanel(username, cart, orderStore), "My Cart");
        }

        navigateTo("Dashboard");
    }

    private void navigateTo(String card) {
        cardLayout.show(contentPanel, card);

        JButton btn = menuButtons.get(card);
        if (btn != null) {
            setActive(btn);
        }
    }

    private void setActive(JButton btn) {
        if (activeBtn != null) {
            activeBtn.setBackground(Theme.MAROON);
        }

        activeBtn = btn;
        activeBtn.setBackground(Theme.MAROON_DARK);
    }

    private JPanel buildSidebar(String username) {

        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(Theme.MAROON);
        sidebar.setPreferredSize(new Dimension(220, 0));
        sidebar.setBorder(BorderFactory.createEmptyBorder(25, 10, 20, 10));

        // Chef Logo - Vector Icon
        SidebarVectorIcon logo =
                new SidebarVectorIcon("chef-hat_white", 56, Color.WHITE);

        JLabel logoLabel = new JLabel(logo);
        logoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        sidebar.add(logoLabel);
        sidebar.add(Box.createVerticalStrut(8));

        JLabel title = new JLabel(role + " Panel");
        title.setFont(Theme.HEADING_FONT);
        title.setForeground(Color.WHITE);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel user = new JLabel("Hi, " + username);
        user.setFont(Theme.NORMAL_FONT);
        user.setForeground(new Color(255, 220, 225));
        user.setAlignmentX(Component.CENTER_ALIGNMENT);

        sidebar.add(title);
        sidebar.add(Box.createVerticalStrut(5));
        sidebar.add(user);
        sidebar.add(Box.createVerticalStrut(30));

        if (isAdmin) {
            addMenu(sidebar, "Dashboard", "Dashboard", "dashboard_white");
            addMenu(sidebar, "Restaurants", "Restaurants", "restaurant_white");
            addMenu(sidebar, "Food Items", "Food Items", "utensils_white");
            addMenu(sidebar, "Orders", "Orders", "clipboard-list_white");
        } else {
            addMenu(sidebar, "Home", "Dashboard", "home_white");
            addMenu(sidebar, "Restaurants", "Restaurants", "restaurant_white");
            addMenu(sidebar, "My Cart", "My Cart", "shopping-cart_white");
            addMenu(sidebar, "My Orders", "Orders", "clipboard-list_white");
        }

        sidebar.add(Box.createVerticalGlue());

        JButton logout = createMenuButton("Logout", "log-out_white");
        logout.addActionListener(e -> doLogout());

        sidebar.add(logout);

        return sidebar;
    }

    private void addMenu(
            JPanel sidebar,
            String label,
            String card,
            String iconName) {

        JButton btn = createMenuButton(label, iconName);

        btn.addActionListener(e -> navigateTo(card));

        menuButtons.put(card, btn);

        sidebar.add(btn);
        sidebar.add(Box.createVerticalStrut(8));
    }

    private JButton createMenuButton(String text, String iconName) {

        JButton btn = new JButton(text);
        SidebarVectorIcon icon =
                new SidebarVectorIcon(iconName, 22, Color.WHITE);

        btn.setIcon(icon);
        btn.setIconTextGap(12);

        btn.setFont(Theme.BUTTON_FONT);
        btn.setForeground(Color.WHITE);
        btn.setBackground(Theme.MAROON);
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);

        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btn.setBorder(
                BorderFactory.createEmptyBorder(10, 15, 10, 15)
        );

        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));

        btn.addMouseListener(new java.awt.event.MouseAdapter() {

            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                btn.setBackground(Theme.MAROON_DARK);
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                btn.setBackground(
                        btn == activeBtn
                                ? Theme.MAROON_DARK
                                : Theme.MAROON
                );
            }
        });

        return btn;
    }

    private void doLogout() {

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to logout?",
                "Logout",
                JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {
            ctx.getAuthService().logout();
            new LoginFrame(ctx).setVisible(true);
            dispose();
        }
    }
}
