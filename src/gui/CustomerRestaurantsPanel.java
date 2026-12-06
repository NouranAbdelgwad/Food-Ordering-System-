package gui;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.geom.Path2D;
import java.util.List;

public class CustomerRestaurantsPanel extends JPanel {

    private final CardLayout cards = new CardLayout();

    private final CartModel cart;
    private final DataStore store;

    private final JPanel listView = new JPanel(new BorderLayout(0, 14));
    private final JPanel menuView = new JPanel(new BorderLayout(0, 18));

    private final Color BURGUNDY = new Color(125, 10, 43);
    private final Color DARK_BURGUNDY = new Color(92, 5, 29);
    private final Color CREAM = new Color(255, 247, 244);
    private final Color LIGHT_PINK = new Color(255, 235, 232);
    private final Color BORDER = new Color(244, 215, 211);
    private final Color TEXT = new Color(83, 39, 35);

    public CustomerRestaurantsPanel(CartModel cart, DataStore store) {
        this.cart = cart;
        this.store = store;

        setLayout(cards);

        add(listView, "list");
        add(menuView, "menu");

        buildList();
        cards.show(this, "list");

        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                buildList();
                cards.show(CustomerRestaurantsPanel.this, "list");
            }
        });
    }

    // ================= RESTAURANTS LIST =================

    private void buildList() {

        listView.removeAll();
        listView.setBackground(CREAM);
        listView.setBorder(
                BorderFactory.createEmptyBorder(16, 20, 16, 20)
        );

        JPanel mainContent = new JPanel(new BorderLayout(0, 12));
        mainContent.setOpaque(false);

        mainContent.add(buildHeader(), BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridLayout(0, 2, 14, 14));
        grid.setOpaque(false);

        for (DataStore.Restaurant restaurant : store.getRestaurants()) {
            grid.add(buildRestaurantCard(restaurant));
        }

        JScrollPane scroll = new JScrollPane(grid);

        scroll.setBorder(null);
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);

        scroll.setHorizontalScrollBarPolicy(
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
        );

        scroll.setVerticalScrollBarPolicy(
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED
        );

        scroll.getVerticalScrollBar().setUnitIncrement(16);

        mainContent.add(scroll, BorderLayout.CENTER);
        listView.add(mainContent, BorderLayout.CENTER);

        listView.revalidate();
        listView.repaint();
    }

    // ================= HEADER =================

    private JPanel buildHeader() {

        JPanel header = new JPanel(new BorderLayout(16, 0));
        header.setOpaque(false);
        header.setBorder(
                BorderFactory.createEmptyBorder(0, 4, 0, 4)
        );

        JPanel iconCircle = new JPanel() {

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                Graphics2D g2 = (Graphics2D) g.create();

                g2.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON
                );

                g2.setColor(new Color(249, 211, 207));
                g2.fillOval(0, 0, getWidth(), getHeight());

                g2.setColor(BURGUNDY);
                g2.setStroke(new BasicStroke(
                        4,
                        BasicStroke.CAP_ROUND,
                        BasicStroke.JOIN_ROUND
                ));

                int forkX = 31;

                g2.drawLine(forkX, 25, forkX, 70);
                g2.drawLine(forkX - 8, 25, forkX - 8, 40);
                g2.drawLine(forkX, 25, forkX, 40);
                g2.drawLine(forkX + 8, 25, forkX + 8, 40);

                g2.drawOval(54, 23, 19, 24);
                g2.drawLine(63, 47, 63, 70);

                g2.dispose();
            }
        };

        iconCircle.setOpaque(false);
        iconCircle.setPreferredSize(new Dimension(88, 88));
        iconCircle.setMinimumSize(new Dimension(88, 88));

        JPanel textPanel = new JPanel();
        textPanel.setOpaque(false);
        textPanel.setLayout(
                new BoxLayout(textPanel, BoxLayout.Y_AXIS)
        );

        JLabel title = new JLabel("Explore Restaurants");
        title.setFont(new Font("Georgia", Font.BOLD, 29));
        title.setForeground(BURGUNDY);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitle = new JLabel(
                "Discover your favorite food and choose where to order from."
        );

        subtitle.setFont(new Font("Georgia", Font.PLAIN, 15));
        subtitle.setForeground(TEXT);
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        textPanel.add(Box.createVerticalGlue());
        textPanel.add(title);
        textPanel.add(Box.createVerticalStrut(6));
        textPanel.add(subtitle);
        textPanel.add(Box.createVerticalGlue());

        header.add(iconCircle, BorderLayout.WEST);
        header.add(textPanel, BorderLayout.CENTER);

        JPanel headerWrapper = new JPanel(new BorderLayout(0, 7));
        headerWrapper.setOpaque(false);
        headerWrapper.add(header, BorderLayout.CENTER);

        JPanel divider = new JPanel() {

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                Graphics2D g2 = (Graphics2D) g.create();

                g2.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON
                );

                int y = getHeight() / 2;

                g2.setColor(new Color(224, 116, 120));
                g2.setStroke(new BasicStroke(1.2f));
                g2.drawLine(0, y, getWidth(), y);

                int cx = getWidth() / 2;

                Path2D diamond = new Path2D.Double();
                diamond.moveTo(cx, y - 8);
                diamond.lineTo(cx + 8, y);
                diamond.lineTo(cx, y + 8);
                diamond.lineTo(cx - 8, y);
                diamond.closePath();

                g2.setColor(new Color(220, 94, 105));
                g2.fill(diamond);

                g2.dispose();
            }
        };

        divider.setPreferredSize(new Dimension(10, 16));
        divider.setOpaque(false);

        headerWrapper.add(divider, BorderLayout.SOUTH);

        return headerWrapper;
    }

    // ================= RESTAURANT CARD =================

    private JPanel buildRestaurantCard(DataStore.Restaurant restaurant) {

        String name = restaurant.getName();

        JPanel card = new JPanel(new BorderLayout(12, 0));

        card.setBackground(new Color(255, 251, 249));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER, 1),
                BorderFactory.createEmptyBorder(7, 7, 7, 10)
        ));

        // Smaller card height
        card.setPreferredSize(new Dimension(420, 185));
        card.setMinimumSize(new Dimension(300, 185));

        // Restaurant Image
        JLabel imageLabel = new JLabel("", SwingConstants.CENTER);

        Dimension imageSize = new Dimension(165, 165);

        imageLabel.setPreferredSize(imageSize);
        imageLabel.setMinimumSize(imageSize);
        imageLabel.setMaximumSize(imageSize);

        ImageIcon image = ImageUtil.load(
                ImageUtil.fileForRestaurant(name),
                165,
                165
        );

        if (image != null) {
            imageLabel.setIcon(image);
            imageLabel.setOpaque(false);
        } else {
            imageLabel.setOpaque(true);
            imageLabel.setBackground(LIGHT_PINK);

            imageLabel.setText(
                    name.isEmpty() ? "?" :
                            name.substring(0, 1).toUpperCase()
            );

            imageLabel.setFont(
                    new Font("Georgia", Font.BOLD, 42)
            );

            imageLabel.setForeground(BURGUNDY);
        }

        // Restaurant Information
        JPanel info = new JPanel();
        info.setOpaque(false);
        info.setLayout(
                new BoxLayout(info, BoxLayout.Y_AXIS)
        );

        JLabel nameLabel = new JLabel(name);
        nameLabel.setFont(
                new Font("Georgia", Font.BOLD, 20)
        );
        nameLabel.setForeground(BURGUNDY);
        nameLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel cuisineLabel = new JLabel(
                restaurant.getCuisine() + " Cuisine"
        );

        cuisineLabel.setFont(
                new Font("Georgia", Font.PLAIN, 15)
        );
        cuisineLabel.setForeground(TEXT);
        cuisineLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel addressLabel = new JLabel(
                "\u2666  " + restaurant.getAddress()
        );

        addressLabel.setFont(
                new Font("Georgia", Font.BOLD, 14)
        );
        addressLabel.setForeground(BURGUNDY);
        addressLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton viewButton = new JButton("View Menu  \u2192");
        styleViewButton(viewButton);

        viewButton.setFont(
                new Font("Georgia", Font.BOLD, 14)
        );

        viewButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        viewButton.addActionListener(e -> showMenu(name));

        info.add(Box.createVerticalGlue());
        info.add(nameLabel);
        info.add(Box.createVerticalStrut(7));
        info.add(cuisineLabel);
        info.add(Box.createVerticalStrut(8));
        info.add(addressLabel);
        info.add(Box.createVerticalStrut(12));
        info.add(viewButton);
        info.add(Box.createVerticalGlue());

        card.add(imageLabel, BorderLayout.WEST);
        card.add(info, BorderLayout.CENTER);

        return card;
    }

    // ================= BUTTON STYLE =================

    private void styleViewButton(JButton button) {

        button.setFont(
                new Font("Georgia", Font.BOLD, 14)
        );

        button.setForeground(Color.WHITE);
        button.setBackground(BURGUNDY);

        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );

        button.setOpaque(true);

        button.setBorder(
                BorderFactory.createEmptyBorder(9, 14, 9, 14)
        );

        button.addMouseListener(new java.awt.event.MouseAdapter() {

            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                button.setBackground(DARK_BURGUNDY);
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                button.setBackground(BURGUNDY);
            }
        });
    }

    // ================= RESTAURANT MENU =================

    private void showMenu(String restaurant) {

        menuView.removeAll();
        menuView.setBackground(CREAM);

        menuView.setBorder(
                BorderFactory.createEmptyBorder(22, 25, 22, 25)
        );

        JButton back = new JButton("\u2190  Back");
        styleViewButton(back);

        back.addActionListener(e -> cards.show(this, "list"));

        JLabel title = new JLabel(restaurant + " Menu");

        title.setFont(
                new Font("Georgia", Font.BOLD, 30)
        );

        title.setForeground(BURGUNDY);

        JPanel header = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 18, 0)
        );

        header.setOpaque(false);
        header.add(back);
        header.add(title);

        JPanel rows = new JPanel();
        rows.setLayout(
                new BoxLayout(rows, BoxLayout.Y_AXIS)
        );

        rows.setOpaque(false);

        List<DataStore.FoodItem> menu = store.getMenu(restaurant);

        if (menu.isEmpty()) {

            JLabel empty = new JLabel(
                    "No items in this menu yet"
            );

            empty.setFont(
                    new Font("Georgia", Font.PLAIN, 18)
            );

            empty.setForeground(TEXT);
            rows.add(empty);
        }

        for (DataStore.FoodItem item : menu) {

            rows.add(buildMenuRow(
                    restaurant,
                    item.getName(),
                    item.getPrice()
            ));

            rows.add(Box.createVerticalStrut(13));
        }

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setOpaque(false);
        wrapper.add(rows, BorderLayout.NORTH);

        JScrollPane scroll = new JScrollPane(wrapper);

        scroll.setBorder(null);
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);

        scroll.setHorizontalScrollBarPolicy(
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
        );

        scroll.setVerticalScrollBarPolicy(
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED
        );

        scroll.getVerticalScrollBar().setUnitIncrement(18);

        menuView.add(header, BorderLayout.NORTH);
        menuView.add(scroll, BorderLayout.CENTER);

        menuView.revalidate();
        menuView.repaint();

        cards.show(this, "menu");
    }

    // ================= MENU ITEM ROW =================

    private JPanel buildMenuRow(
            String restaurant,
            String name,
            double price) {

        JPanel row = new JPanel(new BorderLayout(18, 0));

        row.setBackground(Color.WHITE);

        row.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER),
                BorderFactory.createEmptyBorder(12, 12, 12, 15)
        ));

        row.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 125)
        );

        row.setPreferredSize(
                new Dimension(800, 125)
        );

        // Food Image
        JLabel imageLabel = new JLabel("", SwingConstants.CENTER);

        Dimension imageSize = new Dimension(100, 95);

        imageLabel.setPreferredSize(imageSize);
        imageLabel.setOpaque(false);

        ImageIcon icon = ImageUtil.load(
                ImageUtil.fileForFoodItem(name),
                100,
                95
        );

        if (icon != null) {
            imageLabel.setIcon(icon);
        } else {
            imageLabel.setOpaque(true);
            imageLabel.setBackground(LIGHT_PINK);

            imageLabel.setText(
                    name.isEmpty() ? "?" :
                            name.substring(0, 1).toUpperCase()
            );

            imageLabel.setFont(
                    new Font("Georgia", Font.BOLD, 30)
            );

            imageLabel.setForeground(BURGUNDY);
        }

        // Food Information
        JPanel info = new JPanel();
        info.setOpaque(false);
        info.setLayout(
                new BoxLayout(info, BoxLayout.Y_AXIS)
        );

        JLabel nameLabel = new JLabel(name);

        nameLabel.setFont(
                new Font("Georgia", Font.BOLD, 20)
        );

        nameLabel.setForeground(TEXT);

        JLabel priceLabel = new JLabel(
                String.format("%.1f EGP", price)
        );

        priceLabel.setFont(
                new Font("Georgia", Font.BOLD, 17)
        );

        priceLabel.setForeground(BURGUNDY);

        info.add(Box.createVerticalGlue());
        info.add(nameLabel);
        info.add(Box.createVerticalStrut(7));
        info.add(priceLabel);
        info.add(Box.createVerticalGlue());

        // Quantity
        JSpinner quantity = new JSpinner(
                new SpinnerNumberModel(1, 1, 20, 1)
        );

        quantity.setFont(
                new Font("Segoe UI", Font.PLAIN, 15)
        );

        // Add Button
        JButton addButton = new JButton("Add to Cart");
        styleViewButton(addButton);

        addButton.addActionListener(e ->
                addToCart(
                        restaurant,
                        name,
                        price,
                        (int) quantity.getValue()
                )
        );

        JPanel actions = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 8, 0)
        );

        actions.setOpaque(false);
        actions.add(quantity);
        actions.add(addButton);

        row.add(imageLabel, BorderLayout.WEST);
        row.add(info, BorderLayout.CENTER);
        row.add(actions, BorderLayout.EAST);

        return row;
    }

    // ================= CART =================

    private void addToCart(
            String restaurant,
            String name,
            double price,
            int quantity) {

        String current = cart.getRestaurant();

        if (current != null && !current.equals(restaurant)) {

            int choice = JOptionPane.showConfirmDialog(
                    this,
                    "Your cart has items from \"" + current +
                            "\".\nClear it and start a new cart?",
                    "Different restaurant",
                    JOptionPane.YES_NO_OPTION
            );

            if (choice != JOptionPane.YES_OPTION) {
                return;
            }

            cart.clear();
        }

        try {

            cart.add(name, restaurant, price, quantity);

            JOptionPane.showMessageDialog(
                    this,
                    quantity + " x " + name + " added to cart"
            );

        } catch (RuntimeException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Invalid",
                    JOptionPane.WARNING_MESSAGE
            );
        }
    }
}