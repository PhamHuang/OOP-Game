package Entities;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;
import javax.imageio.ImageIO;
import Entities.PowerUp;
import Main.Board;

public class Brick {
    public int x, y, width, height;
    public boolean destroyed = false;
    public int health, maxHealth;
    public static int destroyedCount = 0;
    

    private BufferedImage imageBlue, imageYellow , imageRed;
    private Board board;

    public Brick(Board board,int x, int y, int width, int height, int health) {
        this.board = board;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.health = health;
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
            g2.drawImage(imgToDraw, x, y, width + 25, height + 50, null);
        }
    }

    private BufferedImage getImageForHealth() {
        if(health == maxHealth) return imageRed;
        else if(health == 2) return imageYellow;
        else if(health == 1) return imageBlue;
        return imageRed;
    }

    public void hit() {
        health--;
        if(health == 0 || health == -1) {
            destroyed = true;
            destroyedCount ++;
            if(Math.random() < 0.99) {
                String type = Math.random() < 0.5 ? "plus3" : "times3";
                board.spawnPowerUp(x + width / 2, y + height / 2, type);
            }
        }

        if(health <= -2) {
            health = -2;
        }
    }

    public Rectangle getBounds() {
        return new Rectangle(x + 20, y + 20, width , height);
    }
}