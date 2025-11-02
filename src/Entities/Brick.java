package Entities;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;

public class Brick {
    public int x, y, width, height;
    public boolean destroyed = false;
    public int health;

    private BufferedImage imageBlue, imageYellow , imageRed, imagePur;

    public Brick(int x, int y, int width, int height, int health) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.health = health;

        try {
            imageRed = ImageIO.read(getClass().getResourceAsStream("/rsc/images/brick1.png"));
            imageYellow = ImageIO.read(getClass().getResourceAsStream("/rsc/images/brick4.png"));
            imageBlue = ImageIO.read(getClass().getResourceAsStream("/rsc/images/brick2.png"));
            imagePur = ImageIO.read(getClass().getResourceAsStream("/rsc/images/brick5.png"));
        }   catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void draw(Graphics2D g2) {
        if(!destroyed) {
            BufferedImage imgToDraw = getImageForHealth();
            g2.drawImage(imgToDraw, x, y, width + 25, height + 50, null);
        }
    }

    private BufferedImage getImageForHealth() {
        if(health == 3) return imageRed;
        else if(health == 2) return imageYellow;
        else if(health == 1) return imageBlue;
        else if (health == -2) return imagePur;
        return null;
    }

    public void hit() {
        health--;
        if(health == 0 || health == -1) {
            destroyed = true;
        }

        if(health <= -2) {
            health = -2;
        }
    }

    public Rectangle getBounds() {
        return new Rectangle(x + 20, y + 20, width , height);
    }
}
