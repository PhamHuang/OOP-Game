package Entities;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Random;
import javax.imageio.ImageIO;

public class Brick {
    public int x, y, width, height;
    public boolean destroyed = false;
    public int health, maxHealth;

    private BufferedImage imageBlue, imageYellow , imageRed;

    public Brick(int x, int y, int width, int height, int health) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        Random rand = new Random();
        this.health = rand.nextInt(3) + 1;
        this.maxHealth = this.health;
    
    try {
        imageRed = ImageIO.read(getClass().getResourceAsStream("/rsc/images/brick1.png"));
        imageYellow = ImageIO.read(getClass().getResourceAsStream("/rsc/images/brick4.png"));
        imageBlue = ImageIO.read(getClass().getResourceAsStream("/rsc/images/brick2.png"));
       }   catch (IOException e) {
        e.printStackTrace();
       }
    } 

    public void draw(Graphics2D g2) {
        if(!destroyed) {
            BufferedImage imgToDraw = getImageForHealth();
            g2.drawImage(imgToDraw, x, y, width, height, null);
        }
    }
    
    private BufferedImage getImageForHealth() {
        if(health == maxHealth) return imageRed;
        else if(health == 2) return imageYellow;
        else return imageBlue;
    }

    public void hit() {
        health--;
        if(health <= 0) {
            destroyed = true;
        }
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, width-5, height-10);
    }
}
