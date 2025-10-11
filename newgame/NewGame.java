import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Image;

import javax.swing.Timer;
import javax.swing.ImageIcon;
import javax.swing.JPanel;

public class NewGame extends JPanel  {
    private Image background;
    private Ball ball;
    public NewGame() {
         background = new ImageIcon("newgame.png").getImage();

         ball = new Ball(100, 100, 10, this);
         ball.start();
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, getWidth(), getHeight());

        int imgWidth = 500;
        int x = (getWidth() - imgWidth) / 2;
        g.drawImage(background, x, 0,500,580, this);

        g.setColor(Color.WHITE);
        g.fillOval(ball.x, ball.y, ball.diameter, ball.diameter);
    }
}
