package gui;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class CartPanel extends JPanel {

    private final CartModel cart;
    private final OrderStore store;
    private final String username;

    private final Color BURGUNDY = new Color(125, 10, 43);
    private final Color DARK_BURGUNDY = new Color(92, 5, 29);
    private final Color CREAM = new Color(255, 247, 244);
    private final Color LIGHT_PINK = new Color(249, 211, 207);
    private final Color BORDER = new Color(244, 215, 211);
    private final Color TEXT = new Color(83, 39, 35);
    private final Color MUTED = new Color(145, 112, 108);

    private final DefaultTableModel tableModel = new DefaultTableModel(
            new String[]{"Food Item", "Restaurant", "Price (EGP)", "Quantity", "Total (EGP)"}, 0
    ) {
        @Override
        public boolean isCellEditable(int row, int col) {
            return false;
        }
    };

    private final JTable table = new JTable(tableModel);
    private final JLabel totalLabel = new JLabel();
    private final JLabel itemsLabel = new JLabel();

    public CartPanel(String username, CartModel cart, OrderStore store) {

        this.username = username;
        this.cart = cart;
        this.store = store;

        setLayout(new BorderLayout(0, 18));
        setBackground(CREAM);
        setBorder(BorderFactory.createEmptyBorder(22, 25, 22, 25));

        add(buildHeader(), BorderLayout.NORTH);
        add(buildTableCard(), BorderLayout.CENTER);
        add(buildBottom(), BorderLayout.SOUTH);

        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                refreshTable();
            }
        });

        refreshTable();
    }

    // ================= HEADER =================

    private JPanel buildHeader() {

        JPanel header = new JPanel(new BorderLayout(20, 0));
        header.setOpaque(false);

        JPanel iconCircle = new JPanel() {

            @Override
            protected void paintComponent(Graphics g) {

                super.paintComponent(g);

                Graphics2D g2 = (Graphics2D) g.create();

                g2.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON
                );

                g2.setColor(LIGHT_PINK);
                g2.fillOval(0, 0, getWidth(), getHeight());

                g2.setColor(BURGUNDY);
                g2.setStroke(new BasicStroke(
                        4,
                        BasicStroke.CAP_ROUND,
                        BasicStroke.JOIN_ROUND
                ));

                // Basket
                g2.drawLine(32, 54, 88, 54);
                g2.drawLine(38, 54, 45, 82);
                g2.drawLine(82, 54, 75, 82);
                g2.drawLine(45, 82, 75, 82);

                // Basket handle
                g2.drawArc(44, 29, 32, 36, 180, 180);

                // Basket details
                g2.drawLine(52, 60, 55, 76);
                g2.drawLine(68, 60, 65, 76);

                g2.dispose();
            }
        };

        iconCircle.setOpaque(false);
        iconCircle.setPreferredSize(new Dimension(105, 105));

        JPanel textPanel = new JPanel();
        textPanel.setOpaque(false);
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("My Cart");
        title.setFont(new Font("Georgia", Font.BOLD, 34));
        title.setForeground(BURGUNDY);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitle = new JLabel(
                "Review your favorite items before placing your order."
        );

        subtitle.setFont(new Font("Georgia", Font.PLAIN, 17));
        subtitle.setForeground(TEXT);
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        textPanel.add(Box.createVerticalGlue());
        textPanel.add(title);
        textPanel.add(Box.createVerticalStrut(8));
        textPanel.add(subtitle);
        textPanel.add(Box.createVerticalGlue());

        header.add(iconCircle, BorderLayout.WEST);
        header.add(textPanel, BorderLayout.CENTER);

        JPanel wrapper = new JPanel(new BorderLayout(0, 10));
        wrapper.setOpaque(false);
        wrapper.add(header, BorderLayout.CENTER);

        wrapper.add(createDivider(), BorderLayout.SOUTH);

        return wrapper;
    }

    // ================= DIVIDER =================

    private JPanel createDivider() {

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
                int cx = getWidth() / 2;

                g2.setColor(new Color(224, 116, 120));
                g2.setStroke(new BasicStroke(1.2f));
                g2.drawLine(0, y, getWidth(), y);

                Polygon diamond = new Polygon(
                        new int[]{cx, cx + 10, cx, cx - 10},
                        new int[]{y - 10, y, y + 10, y},
                        4
                );

                g2.setColor(new Color(220, 94, 105));
                g2.fillPolygon(diamond);

                g2.dispose();
            }
        };

        divider.setOpaque(false);
        divider.setPreferredSize(new Dimension(10, 20));

        return divider;
    }

    // ================= TABLE CARD =================

    private JPanel buildTableCard() {

        JPanel card = new JPanel(new BorderLayout(0, 12));

        card.setBackground(Color.WHITE);

        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER, 1),
                BorderFactory.createEmptyBorder(17, 18, 17, 18)
        ));

        JPanel titlePanel = new JPanel(new BorderLayout());
        titlePanel.setOpaque(false);

        JLabel tableTitle = new JLabel("Shopping Cart Items");
        tableTitle.setFont(new Font("Georgia", Font.BOLD, 21));
        tableTitle.setForeground(BURGUNDY);

        JLabel tableSubtitle = new JLabel("Your selected food items");
        tableSubtitle.setFont(new Font("Georgia", Font.PLAIN, 13));
        tableSubtitle.setForeground(MUTED);

        JPanel labels = new JPanel();
        labels.setOpaque(false);
        labels.setLayout(new BoxLayout(labels, BoxLayout.Y_AXIS));

        labels.add(tableTitle);
        labels.add(Box.createVerticalStrut(5));
        labels.add(tableSubtitle);

        titlePanel.add(labels, BorderLayout.WEST);

        card.add(titlePanel, BorderLayout.NORTH);
        card.add(buildTable(), BorderLayout.CENTER);

        return card;
    }

    // ================= TABLE =================

    private JScrollPane buildTable() {

        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.setRowHeight(48);

        table.setForeground(TEXT);
        table.setBackground(Color.WHITE);

        table.setSelectionBackground(LIGHT_PINK);
        table.setSelectionForeground(BURGUNDY);

        table.setGridColor(new Color(248, 231, 228));
        table.setShowVerticalLines(false);
        table.setShowHorizontalLines(true);

        table.setIntercellSpacing(new Dimension(0, 1));
        table.setFillsViewportHeight(true);

        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        table.getTableHeader().setFont(
                new Font("Georgia", Font.BOLD, 14)
        );

        table.getTableHeader().setBackground(BURGUNDY);
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setPreferredSize(new Dimension(0, 43));
        table.getTableHeader().setReorderingAllowed(false);
        table.getTableHeader().setBorder(null);

        DefaultTableCellRenderer centerRenderer =
                new DefaultTableCellRenderer();

        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        centerRenderer.setForeground(TEXT);
        centerRenderer.setBackground(Color.WHITE);

        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel()
                    .getColumn(i)
                    .setCellRenderer(centerRenderer);
        }

        // Column widths
        table.getColumnModel().getColumn(0).setPreferredWidth(190);
        table.getColumnModel().getColumn(1).setPreferredWidth(190);
        table.getColumnModel().getColumn(2).setPreferredWidth(125);
        table.getColumnModel().getColumn(3).setPreferredWidth(100);
        table.getColumnModel().getColumn(4).setPreferredWidth(140);

        JScrollPane scroll = new JScrollPane(table);

        scroll.setBorder(BorderFactory.createLineBorder(BORDER));
        scroll.getViewport().setBackground(Color.WHITE);

        scroll.setHorizontalScrollBarPolicy(
                JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED
        );

        scroll.setVerticalScrollBarPolicy(
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED
        );

        scroll.getVerticalScrollBar().setUnitIncrement(15);

        return scroll;
    }

    // ================= BOTTOM =================

    private JPanel buildBottom() {

        JPanel bottom = new JPanel(new BorderLayout(0, 12));
        bottom.setOpaque(false);

        JPanel summary = new JPanel(new BorderLayout());
        summary.setBackground(Color.WHITE);

        summary.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER),
                BorderFactory.createEmptyBorder(12, 18, 12, 18)
        ));

        itemsLabel.setFont(new Font("Georgia", Font.PLAIN, 15));
        itemsLabel.setForeground(TEXT);

        totalLabel.setFont(new Font("Georgia", Font.BOLD, 23));
        totalLabel.setForeground(BURGUNDY);
        totalLabel.setHorizontalAlignment(SwingConstants.RIGHT);

        summary.add(itemsLabel, BorderLayout.WEST);
        summary.add(totalLabel, BorderLayout.EAST);

        JButton removeBtn = createButton("Remove Selected", false);
        JButton clearBtn = createButton("Clear Cart", false);
        JButton placeBtn = createButton("Place Order", true);

        removeBtn.addActionListener(e -> removeSelected());
        clearBtn.addActionListener(e -> clearCart());
        placeBtn.addActionListener(e -> placeOrder());

        JPanel buttons = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 12, 0)
        );

        buttons.setOpaque(false);
        buttons.add(removeBtn);
        buttons.add(clearBtn);
        buttons.add(placeBtn);

        bottom.add(summary, BorderLayout.NORTH);
        bottom.add(buttons, BorderLayout.SOUTH);

        return bottom;
    }

    // ================= BUTTON STYLE =================

    private JButton createButton(String text, boolean primary) {

        JButton button = new JButton(text);

        button.setFont(new Font("Georgia", Font.BOLD, 14));

        button.setForeground(primary ? Color.WHITE : BURGUNDY);
        button.setBackground(primary ? BURGUNDY : Color.WHITE);

        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);

        button.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );

        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        primary ? BURGUNDY : BORDER
                ),
                BorderFactory.createEmptyBorder(12, 17, 12, 17)
        ));

        button.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(
                        primary ? DARK_BURGUNDY : LIGHT_PINK
                );
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(
                        primary ? BURGUNDY : Color.WHITE
                );
            }
        });

        return button;
    }

    // ================= REFRESH TABLE =================

    private void refreshTable() {

        tableModel.setRowCount(0);

        int itemCount = 0;

        for (CartModel.Line l : cart.getLines()) {

            tableModel.addRow(new Object[]{
                    l.getName(),
                    l.getRestaurant(),
                    String.format("%.2f", l.getPrice()),
                    l.getQuantity(),
                    String.format("%.2f", l.getSubtotal())
            });

            itemCount += l.getQuantity();
        }

        itemsLabel.setText(
                "Total Items: " + itemCount
        );

        totalLabel.setText(
                "Total: " + String.format("%.2f", cart.getTotal()) + " EGP"
        );
    }

    // ================= REMOVE SELECTED =================

    private void removeSelected() {

        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please select an item first"
            );
            return;
        }

        cart.remove(cart.getLines().get(
                table.convertRowIndexToModel(row)
        ));

        refreshTable();
    }

    // ================= CLEAR CART =================

    private void clearCart() {

        if (cart.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Your cart is already empty"
            );

            return;
        }

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Remove all items from the cart?",
                "Clear Cart",
                JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {
            cart.clear();
            refreshTable();
        }
    }

    // ================= PLACE ORDER =================

    private void placeOrder() {

        if (cart.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Your cart is empty",
                    "Cannot place order",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        String[] methods = {"Cash", "Card"};

        int choice = JOptionPane.showOptionDialog(
                this,
                "Total: " + String.format("%.2f", cart.getTotal())
                        + " EGP\nChoose payment method:",
                "Payment",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                methods,
                methods[0]
        );

        if (choice == JOptionPane.CLOSED_OPTION) {
            return;
        }

        try {

            // الدفع (محاكاة): Cash بينجح دايمًا، و Card لازم 16 رقم
            interfaces.PaymentMethod method;

            if (choice == 1) {
                String cardNumber = JOptionPane.showInputDialog(
                        this,
                        "Enter your 16-digit card number:",
                        "Card Payment",
                        JOptionPane.QUESTION_MESSAGE
                );

                if (cardNumber == null) {
                    return;
                }

                method = new interfaces.PaymentMethod.CardPayment(
                        cardNumber.replaceAll("\\s+", "")
                );

            } else {
                method = new interfaces.PaymentMethod.CashPayment();
            }

            // OrderService بيعمل الطلب ويدفع ويفضّي السلة
            OrderStore.Order order = store.place(method);

            cart.clear();
            refreshTable();

            JOptionPane.showMessageDialog(
                    this,
                    "Order placed successfully!\n\n"
                            + "Order ID: " + order.getId()
                            + "\nTotal: "
                            + String.format("%.2f", order.getTotal())
                            + " EGP"
                            + "\nPayment: " + methods[choice]
                            + "\nStatus: " + order.getStatus(),
                    "Order Placed",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } catch (RuntimeException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
