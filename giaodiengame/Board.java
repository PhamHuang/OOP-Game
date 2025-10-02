import java.awt.*;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.*;

public class Board extends JPanel {

    private static final long serialVersionUID = 490905409104883233L;
    private String[] texts = {"RESUME", "NEW START", "SETTING"};
    public Board() {
        
        setPreferredSize(new Dimension(400,600));
        setOpaque(false);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g.create();

        g2d.setFont(new Font("Arial", Font.BOLD, 30));
        FontMetrics fm = g2d.getFontMetrics();

        int centerX = getWidth() / 2;
        int startY = 200;
        int lineSpacing = 50;

        for (int i = 0; i < texts.length; i++) {
            String text = texts[i];
            int textWidth = fm.stringWidth(text);
            int x = centerX - textWidth / 2;
            int y = startY + i * lineSpacing;

            g2d.setColor(new Color(255, 255, 255, 100));
            for (int glow = 0; glow < 6; glow++) {
                g2d.drawString(text, x - glow / 2, y - glow / 2);
                g2d.drawString(text, x + glow / 2, y + glow / 2);
            }

            g2d.setColor(Color.white);
            g2d.drawString(text, x, y);
        }
        g2d.dispose();
    }
}
