import java.awt.*;
import javax.swing.ImageIcon;
public class Brick {
    public int x,y,width, height;
    public boolean isBroken = false;
    private Image image;

    public Brick(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;

        image = new ImageIcon("brick1.png").getImage();
    }
    public void draw(Graphics g) {
        if(!isBroken) {
            g.drawImage(image, x, y,width, height, null);
        }
    }
    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }
}
