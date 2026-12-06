package gui;
import javax.swing.*;
import java.awt.*;
import java.awt.geom.*;

public class SidebarVectorIcon implements Icon {

    private final String type;
    private final int size;
    private final Color color;

    public SidebarVectorIcon(String type, int size, Color color) {
        this.type = type.replace("_white", "")
                .replace("_burgundy", "");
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
    public void paintIcon(Component c, Graphics g, int x, int y) {

        Graphics2D g2 = (Graphics2D) g.create();

        g2.translate(x, y);
        g2.scale(size / 24.0, size / 24.0);

        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );

        g2.setRenderingHint(
                RenderingHints.KEY_STROKE_CONTROL,
                RenderingHints.VALUE_STROKE_PURE
        );

        g2.setColor(color);
        g2.setStroke(new BasicStroke(
                1.8f,
                BasicStroke.CAP_ROUND,
                BasicStroke.JOIN_ROUND
        ));

        switch (type) {

            case "dashboard":
                drawDashboard(g2);
                break;

            case "restaurant":
                drawRestaurant(g2);
                break;

            case "utensils":
                drawUtensils(g2);
                break;

            case "clipboard-list":
                drawClipboard(g2);
                break;

            case "home":
                drawHome(g2);
                break;

            case "shopping-cart":
                drawCart(g2);
                break;

            case "log-out":
                drawLogout(g2);
                break;

            case "chef-hat":
                drawChef(g2);
                break;
        }

        g2.dispose();
    }

    private void drawDashboard(Graphics2D g) {

        g.drawRoundRect(3, 3, 8, 8, 2, 2);
        g.drawRoundRect(14, 3, 7, 8, 2, 2);
        g.drawRoundRect(3, 14, 8, 7, 2, 2);
        g.drawRoundRect(14, 14, 7, 7, 2, 2);
    }

    private void drawRestaurant(Graphics2D g) {

        g.drawLine(3, 10, 21, 10);

        g.drawLine(5, 10, 5, 21);
        g.drawLine(19, 10, 19, 21);

        g.drawLine(4, 21, 20, 21);

        g.drawLine(3, 10, 5, 4);
        g.drawLine(21, 10, 19, 4);
        g.drawLine(5, 4, 19, 4);

        g.drawLine(9, 4, 9, 10);
        g.drawLine(15, 4, 15, 10);

        g.drawRoundRect(9, 14, 6, 7, 1, 1);
    }

    private void drawUtensils(Graphics2D g) {

        // Fork
        g.drawLine(6, 3, 6, 9);
        g.drawLine(3, 3, 3, 8);
        g.drawLine(9, 3, 9, 8);
        g.drawLine(3, 8, 9, 8);
        g.drawLine(6, 9, 6, 21);

        // Knife
        Path2D knife = new Path2D.Double();
        knife.moveTo(17, 3);
        knife.curveTo(21, 6, 21, 11, 17, 12);
        knife.lineTo(17, 21);
        g.draw(knife);
    }

    private void drawClipboard(Graphics2D g) {

        g.drawRoundRect(5, 4, 14, 18, 2, 2);
        g.drawRoundRect(9, 2, 6, 4, 1, 1);

        g.drawLine(8, 11, 10, 11);
        g.drawLine(13, 11, 16, 11);

        g.drawLine(8, 15, 10, 15);
        g.drawLine(13, 15, 16, 15);

        g.drawLine(8, 19, 10, 19);
        g.drawLine(13, 19, 16, 19);
    }

    private void drawHome(Graphics2D g) {

        Path2D roof = new Path2D.Double();

        roof.moveTo(2, 11);
        roof.lineTo(12, 3);
        roof.lineTo(22, 11);

        g.draw(roof);

        g.drawRoundRect(5, 10, 14, 11, 1, 1);

        g.drawRect(10, 15, 4, 6);
    }

    private void drawCart(Graphics2D g) {

        Path2D basket = new Path2D.Double();

        basket.moveTo(3, 4);
        basket.lineTo(6, 5);
        basket.lineTo(8, 17);
        basket.lineTo(19, 17);
        basket.lineTo(21, 8);
        basket.lineTo(7, 8);

        g.draw(basket);

        g.drawLine(8, 13, 20, 13);

        g.draw(new Ellipse2D.Double(9, 19, 3, 3));
        g.draw(new Ellipse2D.Double(17, 19, 3, 3));
    }

    private void drawLogout(Graphics2D g) {

        g.drawRoundRect(3, 3, 11, 18, 2, 2);

        g.drawLine(10, 12, 22, 12);

        g.drawLine(17, 7, 22, 12);
        g.drawLine(17, 17, 22, 12);
    }

    private void drawChef(Graphics2D g) {

        Path2D hat = new Path2D.Double();

        hat.moveTo(5, 13);

        hat.curveTo(2, 12, 2, 8, 5, 7);
        hat.curveTo(4, 3, 9, 1, 11, 5);
        hat.curveTo(14, 1, 20, 4, 19, 8);
        hat.curveTo(23, 10, 21, 14, 18, 14);

        hat.lineTo(6, 14);
        hat.closePath();

        g.draw(hat);

        g.drawLine(5, 17, 19, 17);
        g.drawLine(6, 20, 18, 20);
        g.drawLine(6, 17, 6, 20);
        g.drawLine(18, 17, 18, 20);
    }
}
