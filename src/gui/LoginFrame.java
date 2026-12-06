
package gui;

import app.AppContext;
import exceptions.AppException;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.Path2D;
import java.awt.image.BufferedImage;

public class LoginFrame extends JFrame {

    private final Color MAROON = new Color(126, 13, 48);
    private final Color DARK_MAROON = new Color(91, 8, 32);
    private final Color CREAM = new Color(255, 242, 232);
    private final Color TEXT = new Color(55, 39, 38);
    private final Color BORDER = new Color(220, 194, 185);

    private final JTextField usernameField = new JTextField();
    private final JPasswordField passwordField = new JPasswordField();

    private final JComboBox<String> roleBox =
            new JComboBox<>(new String[]{"Admin", "Customer"});

    private final JButton loginBtn = new DesignButton("Login", true);
    private final JButton clearBtn = new DesignButton("Clear", false);
    private final JButton showPasswordBtn = new JButton("◉");

    private final BufferedImage background =
            ImageUtil.loadRaw("login_background.jpg");

    private final JLabel titleLabel = new JLabel(
            "<html><center>Online Food<br>Ordering System</center></html>",
            SwingConstants.CENTER
    );

    private final JLabel subtitleLabel = new JLabel(
            "<html><center>Order your favorite food<br>" +
                    "from your favorite restaurants</center></html>",
            SwingConstants.CENTER
    );

    private final JLabel logoLabel = new JLabel();

    private final JLabel loginTitle =
            new JLabel("Login", SwingConstants.CENTER);

    private final JLabel footerLabel =
            new JLabel("Good Food  •  Good Mood", SwingConstants.CENTER);

    private final LoginBackgroundPanel root =
            new LoginBackgroundPanel();

    private JPanel usernamePanel;
    private JPanel passwordPanel;
    private JPanel rolePanel;

    private final AppContext ctx;

    public LoginFrame(AppContext ctx) {
        this.ctx = ctx;

        setTitle("Online Food Ordering System");
        setSize(1000, 650);
        setMinimumSize(new Dimension(900, 600));
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        prepareComponents();
        setContentPane(root);

        loginBtn.addActionListener(e -> doLogin());
        clearBtn.addActionListener(e -> clearFields());
        showPasswordBtn.addActionListener(e -> togglePassword());

        getRootPane().setDefaultButton(loginBtn);
    }

    private void prepareComponents() {

        root.setLayout(null);

        titleLabel.setFont(
                new Font("Georgia", Font.BOLD, 38)
        );
        titleLabel.setForeground(new Color(255, 252, 247));

        subtitleLabel.setFont(
                new Font("Segoe UI", Font.PLAIN, 17)
        );
        subtitleLabel.setForeground(new Color(255, 245, 232));

        logoLabel.setIcon(
                new VectorIcon("chef", 88, MAROON)
        );

        loginTitle.setFont(
                new Font("Segoe UI", Font.BOLD, 36)
        );
        loginTitle.setForeground(MAROON);

        footerLabel.setFont(
                new Font("Segoe Script", Font.ITALIC, 18)
        );
        footerLabel.setForeground(MAROON);

        styleTextField(usernameField);
        styleTextField(passwordField);

        usernameField.setToolTipText("Enter your username");
        passwordField.setToolTipText("Enter your password");

        showPasswordBtn.setFont(
                new Font("Segoe UI Symbol", Font.PLAIN, 18)
        );
        showPasswordBtn.setForeground(MAROON);
        showPasswordBtn.setBorderPainted(false);
        showPasswordBtn.setContentAreaFilled(false);
        showPasswordBtn.setFocusPainted(false);
        showPasswordBtn.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        roleBox.setFont(
                new Font("Segoe UI", Font.PLAIN, 15)
        );
        roleBox.setBackground(Color.WHITE);
        roleBox.setForeground(TEXT);
        roleBox.setFocusable(false);

        usernamePanel = createField(
                "user",
                usernameField,
                null
        );

        passwordPanel = createField(
                "lock",
                passwordField,
                showPasswordBtn
        );

        rolePanel = createRoleField();

        root.add(titleLabel);
        root.add(subtitleLabel);
        root.add(logoLabel);
        root.add(loginTitle);
        root.add(usernamePanel);
        root.add(passwordPanel);
        root.add(rolePanel);
        root.add(loginBtn);
        root.add(clearBtn);
        root.add(footerLabel);
    }

    private void styleTextField(JTextField field) {

        field.setFont(
                new Font("Segoe UI", Font.PLAIN, 15)
        );

        field.setForeground(TEXT);
        field.setCaretColor(MAROON);
        field.setOpaque(false);

        field.setBorder(
                new EmptyBorder(5, 9, 5, 7)
        );
    }

    private JPanel createField(
            String iconName,
            JComponent field,
            JButton trailingButton
    ) {

        JPanel panel = new RoundedFieldPanel();

        panel.setLayout(new BorderLayout(7, 0));
        panel.setOpaque(false);
        panel.setBorder(
                new EmptyBorder(3, 3, 3, 7)
        );

        JPanel iconBox = new JPanel(new GridBagLayout());

        iconBox.setBackground(
                new Color(246, 220, 217)
        );

        iconBox.setPreferredSize(
                new Dimension(49, 47)
        );

        iconBox.add(
                new JLabel(new VectorIcon(iconName, 24, MAROON))
        );

        panel.add(iconBox, BorderLayout.WEST);
        panel.add(field, BorderLayout.CENTER);

        if (trailingButton != null) {
            panel.add(trailingButton, BorderLayout.EAST);
        }

        return panel;
    }

    private JPanel createRoleField() {

        JPanel panel = new RoundedFieldPanel();

        panel.setLayout(new BorderLayout(7, 0));
        panel.setOpaque(false);

        panel.setBorder(
                new EmptyBorder(3, 3, 3, 7)
        );

        JPanel iconBox = new JPanel(new GridBagLayout());

        iconBox.setBackground(
                new Color(246, 220, 217)
        );

        iconBox.setPreferredSize(
                new Dimension(49, 47)
        );

        iconBox.add(
                new JLabel(new VectorIcon("chef", 24, MAROON))
        );

        panel.add(iconBox, BorderLayout.WEST);
        panel.add(roleBox, BorderLayout.CENTER);

        return panel;
    }

    private void togglePassword() {

        if (passwordField.getEchoChar() == 0) {

            passwordField.setEchoChar('•');
            showPasswordBtn.setText("◉");

        } else {

            passwordField.setEchoChar((char) 0);
            showPasswordBtn.setText("⊘");
        }
    }

    private void doLogin() {

        String user = usernameField.getText().trim();
        String pass = new String(passwordField.getPassword());
        String chosenRole = (String) roleBox.getSelectedItem();

        try {
            ctx.getAuthService().login(user, pass);

            String actualRole = ctx.getAuthService().isAdmin() ? "Admin" : "Customer";

            if (!actualRole.equals(chosenRole)) {
                ctx.getAuthService().logout();
                showError("This is a " + actualRole + " account. "
                        + "Please choose \"" + actualRole + "\" in Role.");
                return;
            }

            new MainFrame(ctx).setVisible(true);
            dispose();

        } catch (AppException ex) {
            showError(ex.getMessage());
        }
    }

    private void clearFields() {

        usernameField.setText("");
        passwordField.setText("");
        usernameField.requestFocus();
    }

    private void showError(String msg) {

        JOptionPane.showMessageDialog(
                this,
                msg,
                "Login Failed",
                JOptionPane.ERROR_MESSAGE
        );
    }

    private static class VectorIcon implements Icon {

        private final String type;
        private final int size;
        private final Color color;

        VectorIcon(String type, int size, Color color) {

            this.type = type;
            this.size = size;
            this.color = color;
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
        public void paintIcon(
                Component component,
                Graphics g,
                int x,
                int y
        ) {

            Graphics2D g2 = (Graphics2D) g.create();

            g2.translate(x, y);

            double scale = size / 24.0;
            g2.scale(scale, scale);

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            g2.setRenderingHint(
                    RenderingHints.KEY_STROKE_CONTROL,
                    RenderingHints.VALUE_STROKE_PURE
            );

            g2.setColor(color);

            g2.setStroke(
                    new BasicStroke(
                            1.9f,
                            BasicStroke.CAP_ROUND,
                            BasicStroke.JOIN_ROUND
                    )
            );

            switch (type) {

                case "user":
                    drawUser(g2);
                    break;

                case "lock":
                    drawLock(g2);
                    break;

                case "chef":
                    drawChef(g2);
                    break;
            }

            g2.dispose();
        }

        private void drawUser(Graphics2D g2) {

            g2.draw(
                    new java.awt.geom.Ellipse2D.Double(
                            9, 3.5, 6, 6
                    )
            );

            Path2D body = new Path2D.Double();

            body.moveTo(4, 21);

            body.curveTo(
                    4, 16,
                    7, 13,
                    12, 13
            );

            body.curveTo(
                    17, 13,
                    20, 16,
                    20, 21
            );

            g2.draw(body);
        }

        private void drawLock(Graphics2D g2) {

            Path2D shackle = new Path2D.Double();

            shackle.moveTo(8, 10);
            shackle.lineTo(8, 8);

            shackle.curveTo(
                    8, 2.5,
                    16, 2.5,
                    16, 8
            );

            shackle.lineTo(16, 10);

            g2.draw(shackle);

            g2.drawRoundRect(
                    5, 10,
                    14, 11,
                    2, 2
            );

            g2.draw(
                    new java.awt.geom.Ellipse2D.Double(
                            10.5, 13.5, 3, 3
                    )
            );

            g2.drawLine(12, 16, 12, 18);
        }

        private void drawChef(Graphics2D g2) {

            Path2D hat = new Path2D.Double();

            hat.moveTo(5, 13);

            hat.curveTo(
                    2, 12,
                    2, 8,
                    5, 7
            );

            hat.curveTo(
                    4, 3,
                    9, 1,
                    11, 5
            );

            hat.curveTo(
                    14, 1,
                    20, 4,
                    19, 8
            );

            hat.curveTo(
                    23, 10,
                    21, 14,
                    18, 14
            );

            hat.lineTo(6, 14);
            hat.closePath();

            g2.draw(hat);

            g2.drawLine(5, 17, 19, 17);
            g2.drawLine(6, 20, 18, 20);
            g2.drawLine(6, 17, 6, 20);
            g2.drawLine(18, 17, 18, 20);
        }
    }

    private class LoginBackgroundPanel extends JPanel {

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            g2.setRenderingHint(
                    RenderingHints.KEY_INTERPOLATION,
                    RenderingHints.VALUE_INTERPOLATION_BICUBIC
            );

            int w = getWidth();
            int h = getHeight();

            if (background != null) {

                drawCover(g2, background, 0, 0, w, h);

            } else {

                g2.setColor(DARK_MAROON);
                g2.fillRect(0, 0, w, h);
            }

            g2.setColor(new Color(25, 8, 10, 25));
            g2.fillRect(0, 0, w, h);

            Path2D burgundyShape = new Path2D.Double();

            burgundyShape.moveTo(w * 0.605, 0);

            burgundyShape.curveTo(
                    w * 0.55, h * 0.12,
                    w * 0.535, h * 0.29,
                    w * 0.565, h * 0.46
            );

            burgundyShape.curveTo(
                    w * 0.60, h * 0.70,
                    w * 0.585, h * 0.89,
                    w * 0.525, h
            );

            burgundyShape.lineTo(w, h);
            burgundyShape.lineTo(w, 0);
            burgundyShape.closePath();

            g2.setColor(MAROON);
            g2.fill(burgundyShape);

            Path2D creamShape = new Path2D.Double();

            creamShape.moveTo(w * 0.625, 0);

            creamShape.curveTo(
                    w * 0.57, h * 0.12,
                    w * 0.555, h * 0.29,
                    w * 0.585, h * 0.46
            );

            creamShape.curveTo(
                    w * 0.62, h * 0.70,
                    w * 0.605, h * 0.89,
                    w * 0.545, h
            );

            creamShape.lineTo(w, h);
            creamShape.lineTo(w, 0);
            creamShape.closePath();

            g2.setColor(CREAM);
            g2.fill(creamShape);

            g2.setColor(
                    new Color(246, 222, 211, 150)
            );

            g2.setStroke(new BasicStroke(6));

            g2.drawArc(
                    (int)(w * 0.82),
                    (int)(h * 0.84),
                    (int)(w * 0.25),
                    (int)(h * 0.28),
                    10,
                    150
            );

            g2.dispose();
        }

        @Override
        public void doLayout() {

            int w = getWidth();
            int h = getHeight();

            titleLabel.setBounds(
                    (int)(w * 0.045),
                    (int)(h * 0.025),
                    (int)(w * 0.49),
                    (int)(h * 0.20)
            );

            subtitleLabel.setBounds(
                    (int)(w * 0.075),
                    (int)(h * 0.190),
                    (int)(w * 0.43),
                    (int)(h * 0.12)
            );

            int panelX = (int)(w * 0.625);
            int panelWidth = (int)(w * 0.345);

            logoLabel.setBounds(
                    panelX + (panelWidth - 82) / 2,
                    (int)(h * 0.055),
                    82,
                    82
            );

            loginTitle.setBounds(
                    panelX,
                    (int)(h * 0.19),
                    panelWidth,
                    55
            );

            int fieldX = panelX + 15;
            int fieldWidth = panelWidth - 30;
            int fieldHeight = 49;

            usernamePanel.setBounds(
                    fieldX,
                    (int)(h * 0.315),
                    fieldWidth,
                    fieldHeight
            );

            passwordPanel.setBounds(
                    fieldX,
                    (int)(h * 0.415),
                    fieldWidth,
                    fieldHeight
            );

            rolePanel.setBounds(
                    fieldX,
                    (int)(h * 0.515),
                    fieldWidth,
                    fieldHeight
            );

            loginBtn.setBounds(
                    fieldX,
                    (int)(h * 0.65),
                    (int)(fieldWidth * 0.51),
                    51
            );

            clearBtn.setBounds(
                    fieldX + (int)(fieldWidth * 0.54),
                    (int)(h * 0.65),
                    (int)(fieldWidth * 0.46),
                    51
            );

            footerLabel.setBounds(
                    panelX,
                    (int)(h * 0.80),
                    panelWidth,
                    38
            );
        }
    }

    private static void drawCover(
            Graphics2D g,
            BufferedImage img,
            int x,
            int y,
            int w,
            int h
    ) {

        double scale = Math.max(
                (double) w / img.getWidth(),
                (double) h / img.getHeight()
        );

        int dw = (int)(img.getWidth() * scale);
        int dh = (int)(img.getHeight() * scale);

        g.drawImage(
                img,
                x + (w - dw) / 2,
                y + (h - dh) / 2,
                dw,
                dh,
                null
        );
    }

    private class RoundedFieldPanel extends JPanel {

        RoundedFieldPanel() {
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            g2.setColor(
                    new Color(255, 249, 246)
            );

            g2.fillRoundRect(
                    0, 0,
                    getWidth() - 1,
                    getHeight() - 1,
                    15, 15
            );

            g2.setColor(BORDER);
            g2.setStroke(new BasicStroke(1.3f));

            g2.drawRoundRect(
                    0, 0,
                    getWidth() - 1,
                    getHeight() - 1,
                    15, 15
            );

            g2.dispose();

            super.paintComponent(g);
        }
    }

    private class DesignButton extends JButton {

        private final boolean primary;
        private boolean hovered;

        DesignButton(String text, boolean primary) {

            super(text);

            this.primary = primary;

            setFont(
                    new Font("Segoe UI", Font.BOLD, 15)
            );

            setForeground(
                    primary ? Color.WHITE : DARK_MAROON
            );

            setFocusPainted(false);
            setBorderPainted(false);
            setContentAreaFilled(false);
            setOpaque(false);

            setCursor(
                    new Cursor(Cursor.HAND_CURSOR)
            );

            addMouseListener(new MouseAdapter() {

                @Override
                public void mouseEntered(MouseEvent e) {
                    hovered = true;
                    repaint();
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    hovered = false;
                    repaint();
                }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            if (primary) {

                g2.setColor(
                        new Color(80, 5, 28, 45)
                );

                g2.fillRoundRect(
                        2, 5,
                        getWidth() - 4,
                        getHeight() - 5,
                        18, 18
                );

                g2.setColor(
                        hovered ? DARK_MAROON : MAROON
                );

            } else {

                g2.setColor(
                        hovered
                                ? new Color(246, 224, 216)
                                : CREAM
                );
            }

            g2.fillRoundRect(
                    0, 0,
                    getWidth() - 1,
                    getHeight() - 5,
                    17, 17
            );

            if (!primary) {

                g2.setColor(MAROON);
                g2.setStroke(new BasicStroke(1.4f));

                g2.drawRoundRect(
                        0, 0,
                        getWidth() - 1,
                        getHeight() - 5,
                        17, 17
                );
            }

            g2.dispose();

            super.paintComponent(g);
        }
    }

    public static void main(String[] args) {
        GuiMain.main(args);
    }
}
