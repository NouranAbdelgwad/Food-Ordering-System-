package gui;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;

public class ImageUtil {

    private static final String FOLDER = "images/";

    public static BufferedImage loadRaw(String fileName) {
        try {
            File f = new File(FOLDER + fileName);

            if (!f.exists()) {
                return null;
            }

            return ImageIO.read(f);

        } catch (Exception e) {
            return null;
        }
    }

    public static ImageIcon load(String fileName, int w, int h) {

        BufferedImage img = loadRaw(fileName);

        if (img == null) {
            return null;
        }

        double scale = Math.max(
                (double) w / img.getWidth(),
                (double) h / img.getHeight()
        );

        int sw = (int) Math.ceil(img.getWidth() * scale);
        int sh = (int) Math.ceil(img.getHeight() * scale);

        BufferedImage out = new BufferedImage(
                w, h, BufferedImage.TYPE_INT_RGB
        );

        Graphics2D g = out.createGraphics();

        g.setRenderingHint(
                RenderingHints.KEY_INTERPOLATION,
                RenderingHints.VALUE_INTERPOLATION_BICUBIC
        );

        g.setRenderingHint(
                RenderingHints.KEY_RENDERING,
                RenderingHints.VALUE_RENDER_QUALITY
        );

        g.drawImage(
                img,
                (w - sw) / 2,
                (h - sh) / 2,
                sw,
                sh,
                null
        );

        g.dispose();

        return new ImageIcon(out);
    }

    // Restaurant Images
    public static String fileForRestaurant(String name) {

        String n = name.toLowerCase();

        if (n.contains("pizza")) return "restaurant_pizza.jpg";
        if (n.contains("burger")) return "restaurant_burger.jpg";
        if (n.contains("sushi")) return "restaurant_sushi.jpg";
        if (n.contains("pasta")) return "restaurant_pasta.png";

        return "default.jpg";
    }

    public static String fileForFoodItem(String name) {

        String n = name.toLowerCase();

        if (n.contains("margherita")) {
            return "margherita_pizza.jpg";
        }

        if (n.contains("pepperoni")) {
            return "pepperoni_pizza.jpg";
        }

        if (n.contains("burger")) {
            return "classic_burger.jpg";
        }

        if (n.contains("fries")) {
            return "fries.jpg";
        }

        if (n.contains("salmon")) {
            return "salmon_roll.jpg";
        }

        if (n.contains("fettuccine")) {
            return "food_fettuccine.png";
        }

        if (n.contains("primavera")) {
            return "pasta_primavera.jpg";
        }

        return "default.jpg";
    }

    public static ImageIcon icon(String name, int size) {

        BufferedImage img = loadRaw("icons/" + name + ".png");

        if (img == null) {
            return null;
        }

        BufferedImage scaled = new BufferedImage(
                size,
                size,
                BufferedImage.TYPE_INT_ARGB
        );

        Graphics2D g2 = scaled.createGraphics();

        g2.setRenderingHint(
                RenderingHints.KEY_INTERPOLATION,
                RenderingHints.VALUE_INTERPOLATION_BICUBIC
        );

        g2.setRenderingHint(
                RenderingHints.KEY_RENDERING,
                RenderingHints.VALUE_RENDER_QUALITY
        );

        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );

        g2.setRenderingHint(
                RenderingHints.KEY_ALPHA_INTERPOLATION,
                RenderingHints.VALUE_ALPHA_INTERPOLATION_QUALITY
        );

        g2.drawImage(img, 0, 0, size, size, null);

        g2.dispose();

        return new ImageIcon(scaled);
    }
}
