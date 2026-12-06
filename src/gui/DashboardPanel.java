package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
import java.awt.image.BufferedImage;

public class DashboardPanel extends JPanel {

    public interface Navigator {
        void goTo(String screenName);
    }

    private final String username;
    private final boolean isAdmin;
    private final Navigator navigator;
    private final DataStore dataStore;
    private final OrderStore orderStore;

    private final JPanel center = new JPanel();

    private final Color ICON_COLOR = new Color(122, 12, 42);
    private final Color CARD_BORDER = new Color(230, 220, 222);

    public DashboardPanel(
            String username,
            boolean isAdmin,
            Navigator navigator,
            DataStore dataStore,
            OrderStore orderStore
    ) {
        this.username = username;
        this.isAdmin = isAdmin;
        this.navigator = navigator;
        this.dataStore = dataStore;
        this.orderStore = orderStore;

        setLayout(new BorderLayout(0, 24));
        setBackground(Theme.LIGHT_BG);
        setBorder(BorderFactory.createEmptyBorder(28, 30, 25, 30));

        add(buildHeader(), BorderLayout.NORTH);

        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.setOpaque(false);

        add(center, BorderLayout.CENTER);

        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                refreshCards();
            }
        });

        refreshCards();
    }

    // ================= HEADER =================

    private JPanel buildHeader() {

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);

        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.setOpaque(false);

        JLabel title = new JLabel(
                isAdmin ? "Admin Dashboard" : "Welcome, " + username + "!"
        );

        title.setFont(new Font("Segoe UI", Font.BOLD, 29));
        title.setForeground(Theme.MAROON);

        JLabel subtitle = new JLabel(
                isAdmin
                        ? "Manage your food ordering system"
                        : "Order delicious food from top restaurants"
        );

        subtitle.setFont(Theme.NORMAL_FONT);
        subtitle.setForeground(Theme.TEXT_DARK);

        textPanel.add(title);
        textPanel.add(Box.createVerticalStrut(5));
        textPanel.add(subtitle);

        header.add(textPanel, BorderLayout.WEST);

        if (isAdmin) {

            JLabel badge = new JLabel("ADMIN OVERVIEW");

            badge.setFont(new Font("Segoe UI", Font.BOLD, 11));
            badge.setForeground(Theme.MAROON);
            badge.setOpaque(true);
            badge.setBackground(new Color(245, 224, 229));
            badge.setBorder(BorderFactory.createEmptyBorder(9, 15, 9, 15));

            JPanel badgePanel = new JPanel(
                    new FlowLayout(FlowLayout.RIGHT, 0, 5)
            );

            badgePanel.setOpaque(false);
            badgePanel.add(badge);

            header.add(badgePanel, BorderLayout.EAST);

        } else {

            JLabel notification = new JLabel("\uD83D\uDD14");
            notification.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 24));
            notification.setForeground(Theme.MAROON);
            notification.setBorder(
                    BorderFactory.createEmptyBorder(5, 12, 5, 8)
            );

            JPanel notificationPanel = new JPanel(
                    new FlowLayout(FlowLayout.RIGHT, 0, 0)
            );

            notificationPanel.setOpaque(false);
            notificationPanel.add(notification);

            header.add(notificationPanel, BorderLayout.EAST);
        }

        return header;
    }

    // ================= REFRESH CARDS =================

    private void refreshCards() {

        center.removeAll();

        if (!isAdmin) {
            buildCustomerHome();

            center.revalidate();
            center.repaint();
            return;
        }

        // ADMIN DASHBOARD

        int restaurantCount = dataStore.getRestaurants().size();
        int foodCount = dataStore.getFoodItems().size();

        int orderCount = 0;

        for (OrderStore.Order order : orderStore.getAll()) {
            if (isAdmin ||
                    order.getCustomer().equalsIgnoreCase(username)) {
                orderCount++;
            }
        }

        JPanel statsRow = new JPanel(
                new GridLayout(1, 3, 16, 0)
        );

        statsRow.setOpaque(false);
        statsRow.setAlignmentX(Component.LEFT_ALIGNMENT);

        statsRow.setPreferredSize(new Dimension(100, 155));
        statsRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 155));
        statsRow.setMinimumSize(new Dimension(100, 155));

        statsRow.add(createStatCard(
                "restaurant",
                String.valueOf(restaurantCount),
                "Restaurants"
        ));

        statsRow.add(createStatCard(
                "utensils",
                String.valueOf(foodCount),
                "Food Items"
        ));

        statsRow.add(createStatCard(
                "cart",
                String.valueOf(orderCount),
                "Total Orders"
        ));

        center.add(statsRow);

        center.add(Box.createVerticalStrut(25));

        JPanel actionsRow = new JPanel(
                new GridLayout(1, 3, 16, 0)
        );

        actionsRow.setOpaque(false);
        actionsRow.setAlignmentX(Component.LEFT_ALIGNMENT);

        actionsRow.setPreferredSize(new Dimension(100, 200));
        actionsRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 200));
        actionsRow.setMinimumSize(new Dimension(100, 200));

        actionsRow.add(createActionCard(
                "plus",
                "Add Restaurant",
                () -> navigator.goTo("Restaurants")
        ));

        actionsRow.add(createActionCard(
                "burger",
                "Add Food Item",
                () -> navigator.goTo("Food Items")
        ));

        actionsRow.add(createActionCard(
                "orders",
                "View Orders",
                () -> navigator.goTo("Orders")
        ));

        center.add(actionsRow);

        center.add(Box.createVerticalGlue());

        center.revalidate();
        center.repaint();
    }

    // ================= CUSTOMER HOME =================

    // ================= CUSTOMER HOME =================

    private void buildCustomerHome() {

        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));

        JPanel sectionHeader = new JPanel(new BorderLayout());
        sectionHeader.setOpaque(false);
        sectionHeader.setAlignmentX(Component.LEFT_ALIGNMENT);

        sectionHeader.setPreferredSize(new Dimension(100, 40));
        sectionHeader.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        sectionHeader.setMinimumSize(new Dimension(100, 40));

        JLabel sectionTitle = new JLabel("Restaurants");
        sectionTitle.setFont(new Font("Segoe UI", Font.BOLD, 23));
        sectionTitle.setForeground(Theme.MAROON);

        JButton viewAll = new JButton("View All");
        viewAll.setFont(new Font("Segoe UI", Font.BOLD, 14));
        viewAll.setForeground(new Color(40, 90, 170));
        viewAll.setBorderPainted(false);
        viewAll.setContentAreaFilled(false);
        viewAll.setFocusPainted(false);
        viewAll.setCursor(new Cursor(Cursor.HAND_CURSOR));

        viewAll.addActionListener(e -> navigator.goTo("Restaurants"));

        sectionHeader.add(sectionTitle, BorderLayout.WEST);
        sectionHeader.add(viewAll, BorderLayout.EAST);

        center.add(sectionHeader);
        center.add(Box.createVerticalStrut(18));

        JPanel restaurantsRow = new JPanel(new GridLayout(1, 4, 14, 0));
        restaurantsRow.setOpaque(false);
        restaurantsRow.setAlignmentX(Component.LEFT_ALIGNMENT);

        restaurantsRow.setPreferredSize(new Dimension(100, 280));
        restaurantsRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 280));
        restaurantsRow.setMinimumSize(new Dimension(100, 280));

        int count = 0;

        for (DataStore.Restaurant restaurant : dataStore.getRestaurants()) {

            if (count >= 4) {
                break;
            }

            restaurantsRow.add(createRestaurantCard(
                    restaurant.getName(),
                    restaurant.getCuisine()
            ));

            count++;
        }

        while (count < 4) {
            restaurantsRow.add(new JPanel());
            count++;
        }

        center.add(restaurantsRow);
        center.add(Box.createVerticalGlue());
    }


// ================= CUSTOMER RESTAURANT CARD =================

    private JPanel createRestaurantCard(String name, String cuisine) {

        DashboardCard card = new DashboardCard(true);

        card.setLayout(new BorderLayout());
        card.setBorder(BorderFactory.createEmptyBorder(14, 11, 13, 11));
        card.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JPanel content = new JPanel();
        content.setOpaque(false);
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));

        // Image
        RestaurantImage image = new RestaurantImage(name);

        image.setAlignmentX(Component.CENTER_ALIGNMENT);
        image.setPreferredSize(new Dimension(190, 120));
        image.setMaximumSize(new Dimension(Integer.MAX_VALUE, 120));
        image.setMinimumSize(new Dimension(90, 110));

        // Restaurant name
        JLabel restaurantName = new JLabel(name);
        restaurantName.setFont(new Font("Segoe UI", Font.BOLD, 15));
        restaurantName.setForeground(Color.BLACK);
        restaurantName.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Cuisine
        JLabel restaurantCuisine = new JLabel(cuisine);
        restaurantCuisine.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        restaurantCuisine.setForeground(new Color(75, 65, 65));
        restaurantCuisine.setAlignmentX(Component.CENTER_ALIGNMENT);

        // View Menu button
        JButton viewMenu = new JButton("View Menu");
        styleCustomerButton(viewMenu);

        viewMenu.setAlignmentX(Component.CENTER_ALIGNMENT);
        viewMenu.setPreferredSize(new Dimension(145, 39));
        viewMenu.setMaximumSize(new Dimension(160, 39));
        viewMenu.setMinimumSize(new Dimension(115, 39));

        viewMenu.addActionListener(e -> navigator.goTo("Restaurants"));

        // Spacing and alignment
        content.add(Box.createVerticalStrut(5));
        content.add(image);
        content.add(Box.createVerticalStrut(11));
        content.add(restaurantName);
        content.add(Box.createVerticalStrut(4));
        content.add(restaurantCuisine);
        content.add(Box.createVerticalStrut(19));
        content.add(viewMenu);
        content.add(Box.createVerticalStrut(3));

        card.add(content, BorderLayout.CENTER);

        card.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {
                navigator.goTo("Restaurants");
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                card.setHovered(true);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                card.setHovered(false);
            }
        });

        return card;
    }

    // ================= CUSTOMER BUTTON =================

    private void styleCustomerButton(JButton button) {

        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setBackground(Theme.MAROON);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.setBorder(
                BorderFactory.createEmptyBorder(8, 17, 8, 17)
        );

        button.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(new Color(150, 20, 55));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(Theme.MAROON);
            }
        });
    }

    // ================= RESTAURANT IMAGE =================

    private class RestaurantImage extends JPanel {

        private final BufferedImage image;

        RestaurantImage(String restaurantName) {
            setOpaque(false);
            image = loadRestaurantImage(restaurantName);
        }

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            if (image == null) {
                return;
            }

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            g2.setRenderingHint(
                    RenderingHints.KEY_INTERPOLATION,
                    RenderingHints.VALUE_INTERPOLATION_BICUBIC
            );

            g2.setRenderingHint(
                    RenderingHints.KEY_RENDERING,
                    RenderingHints.VALUE_RENDER_QUALITY
            );

            g2.setRenderingHint(
                    RenderingHints.KEY_ALPHA_INTERPOLATION,
                    RenderingHints.VALUE_ALPHA_INTERPOLATION_QUALITY
            );

            int w = getWidth();
            int h = getHeight();

            Shape clip = new RoundRectangle2D.Double(
                    0, 0, w, h, 14, 14
            );

            g2.setClip(clip);

            double scale = Math.max(
                    (double) w / image.getWidth(),
                    (double) h / image.getHeight()
            );

            int drawW = (int) Math.ceil(image.getWidth() * scale);
            int drawH = (int) Math.ceil(image.getHeight() * scale);

            int x = (w - drawW) / 2;
            int y = (h - drawH) / 2;

            g2.drawImage(
                    image,
                    x,
                    y,
                    drawW,
                    drawH,
                    null
            );

            g2.dispose();
        }
    }

    // ================= LOAD RESTAURANT IMAGE =================

    private BufferedImage loadRestaurantImage(String restaurantName) {

        String fileName = ImageUtil.fileForRestaurant(restaurantName);

        return ImageUtil.loadRaw(fileName);
    }

    // ================= STAT CARD =================

    private JPanel createStatCard(
            String iconName,
            String number,
            String label
    ) {

        DashboardCard card = new DashboardCard(false);

        card.setLayout(new BorderLayout(12, 0));
        card.setBorder(
                BorderFactory.createEmptyBorder(12, 15, 12, 12)
        );

        JPanel iconPanel = new JPanel(new GridBagLayout());
        iconPanel.setOpaque(false);
        iconPanel.setPreferredSize(new Dimension(65, 65));

        iconPanel.add(new JLabel(
                new DashboardIcon(iconName, ICON_COLOR, 47)
        ));

        card.add(iconPanel, BorderLayout.WEST);

        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
        infoPanel.setOpaque(false);

        JLabel num = new JLabel(number);
        num.setFont(new Font("Segoe UI", Font.BOLD, 32));
        num.setForeground(Color.BLACK);
        num.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel text = new JLabel(label);
        text.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        text.setForeground(Theme.TEXT_DARK);
        text.setAlignmentX(Component.LEFT_ALIGNMENT);

        infoPanel.add(Box.createVerticalGlue());
        infoPanel.add(num);
        infoPanel.add(Box.createVerticalStrut(1));
        infoPanel.add(text);
        infoPanel.add(Box.createVerticalGlue());

        card.add(infoPanel, BorderLayout.CENTER);

        return card;
    }

    // ================= ACTION CARD =================

    private JPanel createActionCard(
            String iconName,
            String label,
            Runnable onClick
    ) {

        DashboardCard card = new DashboardCard(true);

        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(
                BorderFactory.createEmptyBorder(13, 10, 13, 10)
        );

        card.setCursor(new Cursor(Cursor.HAND_CURSOR));

        card.add(Box.createVerticalGlue());

        JLabel icon = new JLabel(
                new DashboardIcon(iconName, ICON_COLOR, 48)
        );

        icon.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(icon);

        card.add(Box.createVerticalStrut(9));

        JLabel title = new JLabel(label);
        title.setFont(new Font("Segoe UI", Font.BOLD, 16));
        title.setForeground(Theme.MAROON);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(title);
        card.add(Box.createVerticalGlue());

        card.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {
                onClick.run();
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                card.setHovered(true);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                card.setHovered(false);
            }
        });

        return card;
    }

    // ================= CUSTOM DASHBOARD ICONS =================

    private static class DashboardIcon implements Icon {

        private final String type;
        private final Color color;
        private final int size;

        DashboardIcon(String type, Color color, int size) {
            this.type = type;
            this.color = color;
            this.size = size;
        }

        @Override
        public int getIconWidth() {
            return size;
        }

        @Override
        public int getIconHeight() {
            return size;
        }

        @Override
        public void paintIcon(Component c, Graphics g, int x, int y) {

            Graphics2D g2 = (Graphics2D) g.create();

            g2.translate(x, y);
            g2.scale(size / 64.0, size / 64.0);

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            g2.setColor(color);

            g2.setStroke(new BasicStroke(
                    4.5f,
                    BasicStroke.CAP_ROUND,
                    BasicStroke.JOIN_ROUND
            ));

            switch (type) {

                case "restaurant":
                    drawRestaurant(g2);
                    break;

                case "utensils":
                    drawUtensils(g2);
                    break;

                case "cart":
                    drawCart(g2);
                    break;

                case "plus":
                    drawPlus(g2);
                    break;

                case "burger":
                    drawBurger(g2);
                    break;

                case "orders":
                    drawOrders(g2);
                    break;
            }

            g2.dispose();
        }

        private void drawRestaurant(Graphics2D g) {

            g.fillRoundRect(9, 24, 46, 7, 3, 3);

            Path2D roof = new Path2D.Double();

            roof.moveTo(11, 23);
            roof.lineTo(16, 12);
            roof.lineTo(48, 12);
            roof.lineTo(53, 23);
            roof.closePath();

            g.fill(roof);
            g.fillRect(14, 34, 36, 20);

            g.setColor(Color.WHITE);

            g.fillRect(21, 37, 7, 13);
            g.fillRect(36, 37, 7, 13);

            g.setColor(color);

            g.fillRect(18, 33, 5, 4);
            g.fillRect(29, 33, 6, 4);
            g.fillRect(41, 33, 5, 4);
            g.fillRect(8, 55, 48, 4);
        }

        private void drawUtensils(Graphics2D g) {

            g.fillRoundRect(13, 26, 6, 31, 3, 3);
            g.fillRoundRect(8, 7, 4, 20, 2, 2);
            g.fillRoundRect(15, 7, 4, 20, 2, 2);
            g.fillRoundRect(22, 7, 4, 20, 2, 2);
            g.fillRoundRect(8, 23, 18, 6, 3, 3);

            Path2D knife = new Path2D.Double();

            knife.moveTo(42, 7);
            knife.curveTo(57, 13, 56, 29, 46, 32);
            knife.lineTo(46, 57);
            knife.lineTo(39, 57);
            knife.lineTo(39, 7);
            knife.closePath();

            g.fill(knife);
        }

        private void drawCart(Graphics2D g) {

            Path2D basket = new Path2D.Double();

            basket.moveTo(10, 13);
            basket.lineTo(17, 13);
            basket.lineTo(23, 43);
            basket.lineTo(49, 43);
            basket.lineTo(56, 22);
            basket.lineTo(20, 22);

            g.draw(basket);

            g.setStroke(new BasicStroke(5));

            g.drawLine(23, 49, 50, 49);

            g.fill(new Ellipse2D.Double(24, 52, 8, 8));
            g.fill(new Ellipse2D.Double(43, 52, 8, 8));
        }

        private void drawPlus(Graphics2D g) {

            g.fill(new Ellipse2D.Double(7, 7, 50, 50));

            g.setColor(Color.WHITE);

            g.setStroke(new BasicStroke(
                    6,
                    BasicStroke.CAP_ROUND,
                    BasicStroke.JOIN_ROUND
            ));

            g.drawLine(32, 19, 32, 45);
            g.drawLine(19, 32, 45, 32);
        }

        private void drawBurger(Graphics2D g) {

            Path2D bun = new Path2D.Double();

            bun.moveTo(8, 29);
            bun.curveTo(8, 10, 22, 6, 32, 6);
            bun.curveTo(44, 6, 56, 15, 56, 29);
            bun.closePath();

            g.fill(bun);

            g.setColor(Color.WHITE);

            g.fill(new Ellipse2D.Double(20, 13, 3, 3));
            g.fill(new Ellipse2D.Double(31, 10, 3, 3));
            g.fill(new Ellipse2D.Double(42, 15, 3, 3));

            g.setColor(color);

            g.fillRoundRect(7, 31, 50, 8, 3, 3);

            Path2D cheese = new Path2D.Double();

            cheese.moveTo(10, 40);
            cheese.lineTo(54, 40);
            cheese.lineTo(48, 46);
            cheese.lineTo(15, 46);
            cheese.closePath();

            g.fill(cheese);
            g.fillRoundRect(9, 47, 46, 10, 5, 5);
        }

        private void drawOrders(Graphics2D g) {

            g.fillRoundRect(13, 12, 38, 47, 5, 5);

            g.setColor(Color.WHITE);

            g.fillRoundRect(23, 7, 18, 11, 3, 3);

            g.setStroke(new BasicStroke(3));

            g.drawLine(23, 29, 41, 29);
            g.drawLine(23, 38, 41, 38);
            g.drawLine(23, 47, 41, 47);

            g.setColor(color);

            g.fillRoundRect(18, 27, 3, 3, 2, 2);
            g.fillRoundRect(18, 36, 3, 3, 2, 2);
            g.fillRoundRect(18, 45, 3, 3, 2, 2);
        }
    }

    // ================= CUSTOM CARD =================

    private class DashboardCard extends JPanel {

        private final boolean hoverable;
        private boolean hovered = false;

        DashboardCard(boolean hoverable) {
            this.hoverable = hoverable;
            setOpaque(false);
        }

        public void setHovered(boolean value) {

            if (hoverable) {
                hovered = value;
                repaint();
            }
        }

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            int w = getWidth();
            int h = getHeight();

            g2.setColor(
                    hovered
                            ? new Color(255, 239, 240)
                            : Color.WHITE
            );

            g2.fill(new RoundRectangle2D.Double(
                    0, 0, w - 1, h - 1, 18, 18
            ));

            g2.setColor(
                    hovered
                            ? new Color(205, 153, 166)
                            : CARD_BORDER
            );

            g2.setStroke(new BasicStroke(1.2f));

            g2.draw(new RoundRectangle2D.Double(
                    0, 0, w - 1, h - 1, 18, 18
            ));

            g2.dispose();
        }
    }

    // ================= BACKGROUND DECORATIONS =================

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );

        int w = getWidth();
        int h = getHeight();

        Graphics2D hat = (Graphics2D) g2.create();

        hat.translate(w - 145, 8);
        hat.scale(1.25, 1.25);

        drawChefHat(hat);

        hat.dispose();

        Graphics2D cloche = (Graphics2D) g2.create();

        cloche.translate(w - 170, h - 105);
        cloche.scale(1.55, 1.55);

        drawCloche(cloche);

        cloche.dispose();

        g2.dispose();
    }

    private void drawChefHat(Graphics2D g) {

        g.setColor(new Color(122, 12, 42, 24));

        g.setStroke(new BasicStroke(
                3,
                BasicStroke.CAP_ROUND,
                BasicStroke.JOIN_ROUND
        ));

        Path2D hat = new Path2D.Double();

        hat.moveTo(15, 43);
        hat.lineTo(15, 32);
        hat.curveTo(3, 24, 8, 9, 22, 10);
        hat.curveTo(28, -2, 46, 0, 50, 12);
        hat.curveTo(65, 10, 68, 27, 56, 33);
        hat.lineTo(56, 43);
        hat.closePath();

        g.draw(hat);
        g.drawRoundRect(14, 43, 44, 10, 3, 3);
    }

    private void drawCloche(Graphics2D g) {

        g.setColor(new Color(122, 12, 42, 25));

        g.setStroke(new BasicStroke(
                3,
                BasicStroke.CAP_ROUND,
                BasicStroke.JOIN_ROUND
        ));

        g.draw(new Arc2D.Double(
                5, 17, 70, 55,
                0, 180,
                Arc2D.OPEN
        ));

        g.drawLine(5, 44, 75, 44);

        g.draw(new Ellipse2D.Double(
                34, 7, 12, 12
        ));

        g.drawRoundRect(1, 44, 78, 7, 3, 3);
    }
}