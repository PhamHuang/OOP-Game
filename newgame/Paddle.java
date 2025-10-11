import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.io.IOException;
import javax.imageio.ImageIO;

public class Paddle implements KeyListener {
    public int x, y, width, height, speed;
    private boolean leftPressed = false;
    private boolean rightPressed = false;
    private Image paddleImage;
    public Paddle(int x, int y, int width, int height, int speed) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.speed =speed;
        try {
            paddleImage = ImageIO.read(getClass().getResource("/Paddle.png"));
        } catch (IOException e) {
            System.err.println("Lỗi: Không tìm thấy file paddle.png trong thư mục src!");
            e.printStackTrace();
        }
    }
    
    public void draw(Graphics g) {
        if(paddleImage != null) {
            g.drawImage(paddleImage, x, y, width, height , null);
        }
    }

    public void update() {
        if (leftPressed && x > 0) {
            x -= speed;
        }
        if (rightPressed && x < 400 - width) {
            x += speed;
        }
    }
    
    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();
        if (key == KeyEvent.VK_D || key == KeyEvent.VK_RIGHT) {
            rightPressed = true;
        }
        if (key == KeyEvent.VK_A || key == KeyEvent.VK_LEFT) {
            leftPressed = true;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int key = e.getKeyCode();
        if (key == KeyEvent.VK_D || key == KeyEvent.VK_RIGHT) {
            rightPressed = false;
        }
        if (key == KeyEvent.VK_A || key == KeyEvent.VK_LEFT) {
            leftPressed = false;
        }
    }

}