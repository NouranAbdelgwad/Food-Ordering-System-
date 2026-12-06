package gui;
import javax.swing.*;
import java.awt.*;

public class Theme {

    public static final Color MAROON = new Color(122, 12, 42);
    public static final Color MAROON_DARK = new Color(92, 6, 30);
    public static final Color LIGHT_BG = new Color(250, 240, 242);
    public static final Color TEXT_DARK = new Color(50, 20, 30);

    public static final Font TITLE_FONT = new Font("Segoe UI", Font.BOLD, 30);
    public static final Font HEADING_FONT = new Font("Segoe UI", Font.BOLD, 22);
    public static final Font NORMAL_FONT = new Font("Segoe UI", Font.PLAIN, 15);
    public static final Font BUTTON_FONT = new Font("Segoe UI", Font.BOLD, 15);

    public static JButton createButton(String text) {
        JButton btn = new JButton(text);
        btn.setBackground(MAROON);
        btn.setForeground(Color.WHITE);
        btn.setFont(BUTTON_FONT);
        btn.setFocusPainted(false);
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder(10, 22, 10, 22));
        return btn;
    }

    public static JButton createSecondaryButton(String text) {
        JButton btn = createButton(text);
        btn.setBackground(new Color(235, 235, 235));
        btn.setForeground(TEXT_DARK);
        return btn;
    }
}