package gui;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class OrderPanel extends JPanel {

    private static final String[] STATUSES =
            {"Pending", "Preparing", "On the way", "Delivered", "Cancelled"};

    private final OrderStore store;
    private final String username;
    private final boolean isAdmin;

    private final DefaultTableModel tableModel = new DefaultTableModel(
            new String[]{"ID", "Customer", "Items", "Total (EGP)", "Status"}, 0) {
        @Override
        public boolean isCellEditable(int row, int col) {
            return false;
        }
    };

    private final JTable table = new JTable(tableModel);

    private final Color MAROON = Theme.MAROON;
    private final Color LIGHT_MAROON = new Color(248, 235, 239);
    private final Color WHITE = Color.WHITE;
    private final Color TEXT = Theme.TEXT_DARK;
    private final Color MUTED = new Color(145, 125, 130);
    private final Color BORDER = new Color(238, 225, 229);

    public OrderPanel(String username, boolean isAdmin, OrderStore store) {
        this.username = username;
        this.isAdmin = isAdmin;
        this.store = store;

        setLayout(new BorderLayout(0, 22));
        setBackground(Theme.LIGHT_BG);
        setBorder(BorderFactory.createEmptyBorder(28, 30, 25, 30));

        add(buildTop(), BorderLayout.NORTH);
        add(buildTableCard(), BorderLayout.CENTER);
        add(buildButtons(), BorderLayout.SOUTH);

        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                refreshTable();
            }
        });

        refreshTable();
    }

    // ================= TOP SECTION =================

    private JPanel buildTop() {

        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);

        JPanel heading = new JPanel(new FlowLayout(FlowLayout.LEFT, 13, 0));
        heading.setOpaque(false);

        JPanel titleIcon = new JPanel(new GridBagLayout());
        titleIcon.setBackground(LIGHT_MAROON);
        titleIcon.setPreferredSize(new Dimension(48, 48));

        titleIcon.add(new JLabel(new MiniIcon("orders", MAROON, 27)));

        JPanel titleText = new JPanel();
        titleText.setLayout(new BoxLayout(titleText, BoxLayout.Y_AXIS));
        titleText.setOpaque(false);

        JLabel title = new JLabel(isAdmin ? "Manage Orders" : "My Orders");
        title.setFont(new Font("SansSerif", Font.BOLD, 28));
        title.setForeground(MAROON);

        JLabel subtitle = new JLabel(
                isAdmin
                        ? "Track and manage customer orders"
                        : "View and track your orders"
        );
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 14));
        subtitle.setForeground(MUTED);

        titleText.add(title);
        titleText.add(Box.createVerticalStrut(6));
        titleText.add(subtitle);

        heading.add(titleIcon);
        heading.add(titleText);

        top.add(heading, BorderLayout.WEST);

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

        JPanel tableHeading =
                new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        tableHeading.setOpaque(false);

        JLabel listIcon = new JLabel(new MiniIcon("list", MAROON, 22));

        JPanel labels = new JPanel();
        labels.setLayout(new BoxLayout(labels, BoxLayout.Y_AXIS));
        labels.setOpaque(false);

        JLabel sectionTitle = new JLabel("Orders List");
        sectionTitle.setFont(new Font("SansSerif", Font.BOLD, 18));
        sectionTitle.setForeground(TEXT);

        JLabel sectionSubtitle = new JLabel(
                isAdmin
                        ? "View and manage all customer orders"
                        : "Your recent orders and their status"
        );
        sectionSubtitle.setFont(new Font("SansSerif", Font.PLAIN, 12));
        sectionSubtitle.setForeground(MUTED);

        labels.add(sectionTitle);
        labels.add(Box.createVerticalStrut(5));
        labels.add(sectionSubtitle);

        tableHeading.add(listIcon);
        tableHeading.add(labels);

        card.add(tableHeading, BorderLayout.NORTH);
        card.add(buildTable(), BorderLayout.CENTER);

        return card;
    }

    // ================= TABLE =================

    private JScrollPane buildTable() {

        table.setFont(new Font("SansSerif", Font.PLAIN, 13));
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

        DefaultTableCellRenderer centerRenderer =
                new DefaultTableCellRenderer();

        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        centerRenderer.setVerticalAlignment(SwingConstants.CENTER);
        centerRenderer.setBorder(
                BorderFactory.createEmptyBorder(0, 8, 0, 8)
        );

        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i)
                    .setCellRenderer(centerRenderer);
        }

        table.getColumnModel().getColumn(0).setMaxWidth(75);
        table.getColumnModel().getColumn(0).setPreferredWidth(60);
        table.getColumnModel().getColumn(2).setPreferredWidth(280);

        table.getColumnModel().getColumn(4).setCellRenderer(
                new DefaultTableCellRenderer() {
                    @Override
                    public Component getTableCellRendererComponent(
                            JTable t, Object value,
                            boolean selected, boolean focus,
                            int row, int col) {

                        Component c = super.getTableCellRendererComponent(
                                t, value, selected, focus, row, col
                        );

                        setHorizontalAlignment(SwingConstants.CENTER);
                        setVerticalAlignment(SwingConstants.CENTER);
                        setFont(new Font("SansSerif", Font.BOLD, 13));

                        if (!selected) {
                            setForeground(statusColor(String.valueOf(value)));
                            setBackground(WHITE);
                        }

                        return c;
                    }
                }
        );

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createLineBorder(BORDER));
        scroll.getViewport().setBackground(WHITE);
        scroll.getVerticalScrollBar().setUnitIncrement(16);

        return scroll;
    }

    // ================= STATUS COLORS =================

    private Color statusColor(String status) {

        switch (status) {
            case "Pending":
                return new Color(200, 130, 0);

            case "Preparing":
                return new Color(30, 110, 190);

            case "On the way":
                return new Color(120, 60, 170);

            case "Delivered":
                return new Color(30, 140, 60);

            case "Cancelled":
                return new Color(205, 35, 35);

            default:
                return TEXT;
        }
    }

    // ================= BUTTONS =================

    private JPanel buildButtons() {

        JPanel buttons = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 12, 0)
        );
        buttons.setOpaque(false);

        JButton detailsBtn = makeButton(
                "View Details", MAROON, "details"
        );

        JButton cancelBtn = makeButton(
                "Cancel Order", new Color(190, 55, 65), "trash"
        );

        detailsBtn.addActionListener(e -> showDetails());
        cancelBtn.addActionListener(e -> cancelOrder());

        buttons.add(detailsBtn);

        if (isAdmin) {
            JButton statusBtn = makeButton(
                    "Update Status",
                    new Color(70, 105, 155),
                    "edit"
            );

            statusBtn.addActionListener(e -> updateStatus());
            buttons.add(statusBtn);
        }

        buttons.add(cancelBtn);

        return buttons;
    }

    private JButton makeButton(
            String text,
            Color color,
            String iconName
    ) {

        JButton btn = new JButton(
                text,
                new MiniIcon(iconName, WHITE, 18)
        );

        btn.setFont(new Font("SansSerif", Font.BOLD, 14));
        btn.setForeground(WHITE);
        btn.setBackground(color);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setIconTextGap(10);

        btn.setBorder(BorderFactory.createEmptyBorder(
                12, 20, 12, 20
        ));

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

    // ================= REFRESH TABLE =================

    private void refreshTable() {

        tableModel.setRowCount(0);

        for (OrderStore.Order o : store.getAll()) {

            if (isAdmin || o.getCustomer().equalsIgnoreCase(username)) {

                tableModel.addRow(new Object[]{
                        o.getId(),
                        o.getCustomer(),
                        o.getItems(),
                        String.format("%.2f", o.getTotal()),
                        o.getStatus()
                });
            }
        }
    }

    // ================= SELECT ORDER =================

    private OrderStore.Order getSelectedOrder() {

        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please select an order first",
                    "No Selection",
                    JOptionPane.WARNING_MESSAGE
            );
            return null;
        }

        int modelRow = table.convertRowIndexToModel(row);
        int id = (int) tableModel.getValueAt(modelRow, 0);

        for (OrderStore.Order o : store.getAll()) {
            if (o.getId() == id) return o;
        }

        return null;
    }

    // ================= VIEW DETAILS =================

    private void showDetails() {

        OrderStore.Order o = getSelectedOrder();
        if (o == null) return;

        String details =
                "Order ID: " + o.getId()
                        + "\nCustomer: " + o.getCustomer()
                        + "\nItems: " + o.getItems()
                        + "\nTotal: " + String.format("%.2f", o.getTotal()) + " EGP"
                        + "\nStatus: " + o.getStatus();

        JOptionPane.showMessageDialog(
                this,
                details,
                "Order Details",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    // ================= UPDATE STATUS =================

    private void updateStatus() {

        OrderStore.Order o = getSelectedOrder();
        if (o == null) return;

        if (o.getStatus().equals("Cancelled")
                || o.getStatus().equals("Delivered")) {

            JOptionPane.showMessageDialog(
                    this,
                    "This order is " + o.getStatus()
                            + " and cannot be changed",
                    "Not Allowed",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        JComboBox<String> box = new JComboBox<>(STATUSES);
        box.setFont(new Font("SansSerif", Font.PLAIN, 14));
        box.setSelectedItem(o.getStatus());

        int result = JOptionPane.showConfirmDialog(
                this,
                box,
                "New status for order " + o.getId(),
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (result == JOptionPane.OK_OPTION) {
            try {
                store.updateStatus(o, (String) box.getSelectedItem());
            } catch (RuntimeException ex) {
                showServiceError(ex);
            }
            refreshTable();
        }
    }

    // ================= CANCEL ORDER =================

    private void cancelOrder() {

        OrderStore.Order o = getSelectedOrder();
        if (o == null) return;

        boolean allowed = isAdmin
                ? !(o.getStatus().equals("Cancelled")
                || o.getStatus().equals("Delivered"))
                : o.getStatus().equals("Pending");

        if (!allowed) {

            JOptionPane.showMessageDialog(
                    this,
                    "This order cannot be cancelled (status: "
                            + o.getStatus() + ")",
                    "Not Allowed",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Cancel order " + o.getId() + "?",
                "Confirm Cancellation",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (choice == JOptionPane.YES_OPTION) {
            try {
                store.cancel(o);
            } catch (RuntimeException ex) {
                showServiceError(ex);
            }
            refreshTable();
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

                case "orders":
                    g2.drawRoundRect(s / 5, s / 6, s * 3 / 5,
                            s * 3 / 4, 4, 4);
                    g2.drawLine(s / 3, s / 3, s * 2 / 3, s / 3);
                    g2.drawLine(s / 3, s / 2, s * 2 / 3, s / 2);
                    g2.drawLine(s / 3, s * 2 / 3, s * 3 / 5, s * 2 / 3);
                    break;

                case "list":
                    for (int i = 0; i < 3; i++) {
                        int yy = s / 4 + i * s / 4;
                        g2.fillOval(s / 8, yy - 2, 4, 4);
                        g2.drawLine(s / 3, yy, s * 7 / 8, yy);
                    }
                    break;

                case "details":
                    g2.drawRoundRect(s / 5, s / 6, s * 3 / 5,
                            s * 3 / 4, 3, 3);
                    g2.drawLine(s / 3, s / 3, s * 2 / 3, s / 3);
                    g2.drawLine(s / 3, s / 2, s * 2 / 3, s / 2);
                    g2.drawLine(s / 3, s * 2 / 3, s * 3 / 5, s * 2 / 3);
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
                    g2.drawRoundRect(s / 3, s * 2 / 5,
                            s / 3, s / 2, 2, 2);
                    g2.drawLine(s * 2 / 5, s / 2, s * 2 / 5, s * 4 / 5);
                    g2.drawLine(s * 3 / 5, s / 2, s * 3 / 5, s * 4 / 5);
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