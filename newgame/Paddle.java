import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.io.IOException;
import javax.imageio.ImageIO;

public class Paddle implements MouseMotionListener { 
    public int x, y, width, height, speed;
    private boolean leftPressed = false;
    private boolean rightPressed = false;
    private Image paddleImage;

    public Paddle(int x, int y, int width, int height, int speed) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.speed = speed;
        try {
            paddleImage = ImageIO.read(getClass().getResource("/Paddle.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void draw(Graphics g) {
        if (paddleImage != null) {
            g.drawImage(paddleImage, x, y, width, height, null);
        }
    }

    public void update() {
        if (leftPressed && x > 0) {
            x -= speed;
        }
        if (rightPressed && x < 400 - width) { // Giả sử chiều rộng màn hình là 400
            x += speed;
        }
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        this.x = e.getX();
    }

    public void mouseDragged(MouseEvent e) {}
}