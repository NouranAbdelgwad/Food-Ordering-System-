package gui;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class RestaurantPanel extends JPanel {

    private final DataStore store;

    private final DefaultTableModel tableModel = new DefaultTableModel(
            new String[]{"ID", "Restaurant Name", "Cuisine", "Address"}, 0) {
        @Override
        public boolean isCellEditable(int row, int col) {
            return false;
        }
    };

    private final JTable table = new JTable(tableModel);
    private final JTextField searchField = new PlaceholderField("Search restaurants...");

    private final Color MAROON = Theme.MAROON;
    private final Color LIGHT_MAROON = new Color(248, 235, 239);
    private final Color WHITE = Color.WHITE;
    private final Color TEXT = Theme.TEXT_DARK;
    private final Color MUTED = new Color(145, 125, 130);
    private final Color BORDER = new Color(238, 225, 229);

    public RestaurantPanel(boolean isAdmin, DataStore store) {
        this.store = store;

        setLayout(new BorderLayout(0, 22));
        setBackground(Theme.LIGHT_BG);
        setBorder(BorderFactory.createEmptyBorder(28, 30, 25, 30));

        add(buildTop(isAdmin), BorderLayout.NORTH);
        add(buildTableCard(), BorderLayout.CENTER);

        if (isAdmin) {
            add(buildButtons(), BorderLayout.SOUTH);
        }

        searchField.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
                refreshTable(searchField.getText());
            }

            public void removeUpdate(DocumentEvent e) {
                refreshTable(searchField.getText());
            }

            public void changedUpdate(DocumentEvent e) {
                refreshTable(searchField.getText());
            }
        });

        refreshTable("");

        addComponentListener(new java.awt.event.ComponentAdapter() {
            @Override
            public void componentShown(java.awt.event.ComponentEvent e) {
                refreshTable(searchField.getText());
            }
        });
    }

    // ================= TOP SECTION =================

    private JPanel buildTop(boolean isAdmin) {

        JPanel top = new JPanel(new BorderLayout(15, 12));
        top.setOpaque(false);

        JPanel heading = new JPanel(new FlowLayout(FlowLayout.LEFT, 13, 0));
        heading.setOpaque(false);

        JPanel titleIcon = new JPanel(new GridBagLayout());
        titleIcon.setBackground(LIGHT_MAROON);
        titleIcon.setPreferredSize(new Dimension(48, 48));

        JLabel restaurantIcon = new JLabel(new MiniIcon("restaurant", MAROON, 27));
        titleIcon.add(restaurantIcon);

        JPanel titleText = new JPanel();
        titleText.setLayout(new BoxLayout(titleText, BoxLayout.Y_AXIS));
        titleText.setOpaque(false);

        JLabel title = new JLabel(
                isAdmin ? "Manage Restaurants" : "Restaurants"
        );
        title.setFont(new Font("SansSerif", Font.BOLD, 28));
        title.setForeground(MAROON);

        JLabel subtitle = new JLabel(
                isAdmin
                        ? "Manage and organize your restaurant information"
                        : "Explore available restaurants"
        );
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 14));
        subtitle.setForeground(MUTED);

        titleText.add(title);
        titleText.add(Box.createVerticalStrut(6));
        titleText.add(subtitle);

        heading.add(titleIcon);
        heading.add(titleText);

        JPanel searchContainer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 4));
        searchContainer.setOpaque(false);

        JPanel searchBox = new JPanel(new BorderLayout(10, 0));
        searchBox.setBackground(WHITE);
        searchBox.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER, 1),
                BorderFactory.createEmptyBorder(9, 13, 9, 13)
        ));

        JLabel searchIcon = new JLabel(new MiniIcon("search", MAROON, 20));

        searchField.setFont(new Font("SansSerif", Font.PLAIN, 14));
        searchField.setForeground(TEXT);
        searchField.setBackground(WHITE);
        searchField.setBorder(null);
        searchField.setPreferredSize(new Dimension(190, 25));

        searchBox.add(searchIcon, BorderLayout.WEST);
        searchBox.add(searchField, BorderLayout.CENTER);

        searchContainer.add(searchBox);

        top.add(heading, BorderLayout.WEST);
        top.add(searchContainer, BorderLayout.EAST);

        return top;
    }

    // ================= TABLE CARD =================

    private JPanel buildTableCard() {

        JPanel card = new JPanel(new BorderLayout(0, 15));
        card.setBackground(WHITE);

        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER, 1),
                BorderFactory.createEmptyBorder(20, 20, 18, 20)
        ));

        JPanel tableHeading = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        tableHeading.setOpaque(false);

        JLabel listIcon = new JLabel(new MiniIcon("list", MAROON, 22));

        JPanel labels = new JPanel();
        labels.setLayout(new BoxLayout(labels, BoxLayout.Y_AXIS));
        labels.setOpaque(false);

        JLabel sectionTitle = new JLabel("Restaurant List");
        sectionTitle.setFont(new Font("SansSerif", Font.BOLD, 18));
        sectionTitle.setForeground(TEXT);

        JLabel sectionSubtitle = new JLabel("View and manage your restaurants");
        sectionSubtitle.setFont(new Font("SansSerif", Font.PLAIN, 12));
        sectionSubtitle.setForeground(MUTED);

        labels.add(sectionTitle);
        labels.add(Box.createVerticalStrut(5));
        labels.add(sectionSubtitle);

        tableHeading.add(listIcon);
        tableHeading.add(labels);

        JScrollPane scroll = buildTable();

        card.add(tableHeading, BorderLayout.NORTH);
        card.add(scroll, BorderLayout.CENTER);

        return card;
    }

    private JScrollPane buildTable() {

        table.setFont(new Font("SansSerif", Font.PLAIN, 14));
        table.setForeground(TEXT);
        table.setBackground(WHITE);
        table.setRowHeight(48);
        table.setShowVerticalLines(false);
        table.setShowHorizontalLines(true);
        table.setGridColor(new Color(245, 237, 240));
        table.setSelectionBackground(LIGHT_MAROON);
        table.setSelectionForeground(MAROON);
        table.setFillsViewportHeight(true);
        table.setIntercellSpacing(new Dimension(0, 1));
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        table.getTableHeader().setFont(
                new Font("SansSerif", Font.BOLD, 13)
        );

        table.getTableHeader().setBackground(MAROON);
        table.getTableHeader().setForeground(WHITE);
        table.getTableHeader().setPreferredSize(new Dimension(0, 43));
        table.getTableHeader().setReorderingAllowed(false);
        table.getTableHeader().setBorder(null);

        // Center table cell contents
        DefaultTableCellRenderer renderer = new DefaultTableCellRenderer();
        renderer.setHorizontalAlignment(JLabel.CENTER);
        renderer.setVerticalAlignment(JLabel.CENTER);
        renderer.setBorder(BorderFactory.createEmptyBorder(0, 5, 0, 5));

        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(renderer);
        }

        // Center column headers
        DefaultTableCellRenderer headerRenderer =
                (DefaultTableCellRenderer) table.getTableHeader().getDefaultRenderer();

        headerRenderer.setHorizontalAlignment(JLabel.CENTER);

        table.getColumnModel().getColumn(0).setMaxWidth(75);
        table.getColumnModel().getColumn(0).setPreferredWidth(60);

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createLineBorder(BORDER));
        scroll.getViewport().setBackground(WHITE);
        scroll.getVerticalScrollBar().setUnitIncrement(16);

        return scroll;
    }

    // ================= BUTTONS =================

    private JPanel buildButtons() {

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        buttons.setOpaque(false);

        JButton addBtn = makeButton(
                "Add Restaurant", MAROON, "plus"
        );

        JButton updateBtn = makeButton(
                "Update", new Color(70, 105, 155), "edit"
        );

        JButton deleteBtn = makeButton(
                "Delete", new Color(190, 55, 65), "trash"
        );

        addBtn.addActionListener(e -> addRestaurant());
        updateBtn.addActionListener(e -> updateRestaurant());
        deleteBtn.addActionListener(e -> deleteRestaurant());

        buttons.add(addBtn);
        buttons.add(updateBtn);
        buttons.add(deleteBtn);

        return buttons;
    }

    private JButton makeButton(String text, Color color, String iconName) {

        JButton btn = new JButton(text, new MiniIcon(iconName, WHITE, 18));

        btn.setFont(new Font("SansSerif", Font.BOLD, 14));
        btn.setForeground(WHITE);
        btn.setBackground(color);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setIconTextGap(10);
        btn.setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 20));

        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(color.darker());
            }

            @Override
            public void mouseExited(MouseEvent e) {
                btn.setBackground(color);
            }
        });

        return btn;
    }

    // ================= SEARCH & REFRESH =================

    private void refreshTable(String keyword) {

        tableModel.setRowCount(0);

        String k = keyword.trim().toLowerCase();

        for (DataStore.Restaurant r : store.getRestaurants()) {

            boolean match = k.isEmpty()
                    || r.getName().toLowerCase().contains(k)
                    || r.getCuisine().toLowerCase().contains(k)
                    || r.getAddress().toLowerCase().contains(k);

            if (match) {
                tableModel.addRow(new Object[]{
                        r.getId(),
                        r.getName(),
                        r.getCuisine(),
                        r.getAddress()
                });
            }
        }
    }

    // ================= CREATE =================

    private void addRestaurant() {

        String[] data = showDialog(
                "Add Restaurant", "", "", "", null
        );

        if (data == null) return;

        try {
            store.addRestaurant(data[0], data[1], data[2]);
        } catch (RuntimeException ex) {
            showServiceError(ex);
        }

        refreshTable(searchField.getText());
    }

    // ================= UPDATE =================

    private void updateRestaurant() {

        DataStore.Restaurant r = getSelectedRestaurant();

        if (r == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please select a restaurant first",
                    "No Selection",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        String[] data = showDialog(
                "Update Restaurant",
                r.getName(),
                r.getCuisine(),
                r.getAddress(),
                r
        );

        if (data == null) return;

        try {
            store.updateRestaurant(r, data[0], data[1], data[2]);
        } catch (RuntimeException ex) {
            showServiceError(ex);
        }

        refreshTable(searchField.getText());
    }

    // ================= DELETE =================

    private void deleteRestaurant() {

        DataStore.Restaurant r = getSelectedRestaurant();

        if (r == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please select a restaurant first",
                    "No Selection",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Delete \"" + r.getName() + "\" and all its food items?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (choice == JOptionPane.YES_OPTION) {
            try {
                store.removeRestaurant(r);
            } catch (RuntimeException ex) {
                showServiceError(ex);
            }

            refreshTable(searchField.getText());
        }
    }

    // ================= SELECT RESTAURANT =================

    private DataStore.Restaurant getSelectedRestaurant() {

        int row = table.getSelectedRow();

        if (row == -1) return null;

        int modelRow = table.convertRowIndexToModel(row);
        int id = (int) tableModel.getValueAt(modelRow, 0);

        for (DataStore.Restaurant r : store.getRestaurants()) {
            if (r.getId() == id) return r;
        }

        return null;
    }

    // ================= ADD / UPDATE DIALOG =================

    private String[] showDialog(
            String title,
            String name,
            String cuisine,
            String address,
            DataStore.Restaurant editing
    ) {

        JTextField nameField = new JTextField(name, 20);
        JTextField cuisineField = new JTextField(cuisine, 20);
        JTextField addressField = new JTextField(address, 20);

        styleDialogField(nameField);
        styleDialogField(cuisineField);
        styleDialogField(addressField);

        JPanel form = new JPanel(new GridLayout(3, 2, 12, 15));
        form.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));
        form.setBackground(WHITE);

        addFormField(form, "Restaurant Name", nameField);
        addFormField(form, "Cuisine", cuisineField);
        addFormField(form, "Address", addressField);

        while (true) {

            int result = JOptionPane.showConfirmDialog(
                    this,
                    form,
                    title,
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE
            );

            if (result != JOptionPane.OK_OPTION) return null;

            String n = nameField.getText().trim();
            String c = cuisineField.getText().trim();
            String a = addressField.getText().trim();

            if (n.isEmpty() || c.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Name and Cuisine are required",
                        "Invalid Input",
                        JOptionPane.WARNING_MESSAGE
                );
                continue;
            }

            boolean duplicate = false;

            for (DataStore.Restaurant other : store.getRestaurants()) {
                if (other != editing &&
                        other.getName().equalsIgnoreCase(n)) {
                    duplicate = true;
                    break;
                }
            }

            if (duplicate) {
                JOptionPane.showMessageDialog(
                        this,
                        "A restaurant with this name already exists",
                        "Invalid Input",
                        JOptionPane.WARNING_MESSAGE
                );
                continue;
            }

            return new String[]{n, c, a};
        }
    }

    private void addFormField(JPanel form, String label, JTextField field) {

        JLabel lbl = new JLabel(label + ":");
        lbl.setFont(new Font("SansSerif", Font.BOLD, 13));
        lbl.setForeground(TEXT);

        form.add(lbl);
        form.add(field);
    }

    private void styleDialogField(JTextField field) {

        field.setFont(new Font("SansSerif", Font.PLAIN, 14));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER),
                BorderFactory.createEmptyBorder(7, 9, 7, 9)
        ));
    }

    // ================= PLACEHOLDER FIELD =================

    private class PlaceholderField extends JTextField {

        private final String placeholder;

        public PlaceholderField(String placeholder) {
            this.placeholder = placeholder;
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            if (getText().isEmpty() && !isFocusOwner()) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setColor(new Color(170, 155, 160));
                g2.setFont(getFont());

                Insets insets = getInsets();

                g2.drawString(
                        placeholder,
                        insets.left,
                        getHeight() / 2 + g2.getFontMetrics().getAscent() / 2 - 2
                );

                g2.dispose();
            }
        }
    }

    // ================= CUSTOM ICONS =================

    private static class MiniIcon implements Icon {

        private final String type;
        private final Color color;
        private final int size;

        public MiniIcon(String type, Color color, int size) {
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
            g2.setColor(color);
            g2.setStroke(new BasicStroke(
                    2f,
                    BasicStroke.CAP_ROUND,
                    BasicStroke.JOIN_ROUND
            ));

            int s = size;

            switch (type) {

                case "search":
                    g2.drawOval(s / 5, s / 5, s / 2, s / 2);
                    g2.drawLine(s * 3 / 5, s * 3 / 5, s * 9 / 10, s * 9 / 10);
                    break;

                case "plus":
                    g2.drawLine(s / 2, s / 5, s / 2, s * 4 / 5);
                    g2.drawLine(s / 5, s / 2, s * 4 / 5, s / 2);
                    break;

                case "edit":
                    g2.drawLine(s / 4, s * 3 / 4, s * 3 / 4, s / 4);
                    g2.drawLine(s * 3 / 4, s / 4, s * 9 / 10, s * 2 / 5);
                    g2.drawLine(s * 9 / 10, s * 2 / 5, s * 2 / 5, s * 9 / 10);
                    g2.drawLine(s / 4, s * 3 / 4, s / 5, s * 9 / 10);
                    g2.drawLine(s / 5, s * 9 / 10, s * 2 / 5, s * 9 / 10);
                    break;

                case "trash":
                    g2.drawLine(s / 4, s / 3, s * 3 / 4, s / 3);
                    g2.drawLine(s * 2 / 5, s / 5, s * 3 / 5, s / 5);
                    g2.drawRoundRect(s / 3, s * 2 / 5, s / 3, s / 2, 2, 2);
                    g2.drawLine(s * 2 / 5, s / 2, s * 2 / 5, s * 4 / 5);
                    g2.drawLine(s * 3 / 5, s / 2, s * 3 / 5, s * 4 / 5);
                    break;

                case "list":
                    for (int i = 0; i < 3; i++) {
                        int yy = s / 4 + i * s / 4;
                        g2.fillOval(s / 8, yy - 2, 4, 4);
                        g2.drawLine(s / 3, yy, s * 7 / 8, yy);
                    }
                    break;

                case "restaurant":
                    g2.drawArc(s / 5, s / 4, s * 3 / 5, s / 2, 0, 180);
                    g2.drawLine(s / 5, s / 2, s / 5, s * 3 / 4);
                    g2.drawLine(s * 4 / 5, s / 2, s * 4 / 5, s * 3 / 4);
                    g2.drawLine(s / 5, s * 3 / 4, s * 4 / 5, s * 3 / 4);
                    g2.drawLine(s / 4, s * 7 / 8, s * 3 / 4, s * 7 / 8);
                    break;
            }

            g2.dispose();
        }
    }
    private void showServiceError(RuntimeException ex) {
        JOptionPane.showMessageDialog(
                this,
                ex.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE
        );
    }
}