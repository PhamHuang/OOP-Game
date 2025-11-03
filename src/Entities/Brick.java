package Entities;

import Main.Board;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;

public class Brick {
    public int x, y, width, height;
    public boolean destroyed = false;
    public int health;

    private BufferedImage imageBlue, imageYellow , imageRed, imagePur;

    // Brick.java
    public Board board;

    public Brick(int x, int y, int width, int height, int health, Board board) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.health = health;
        this.board = board;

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

    // Trong Brick.hit()
    public void hit() {
        health--;
        if (health == 0 || health == -1) {
            destroyed = true;
            // Chỉ tạo power-up nếu gạch có thể phá (health > 0 ban đầu)
            if (health != -2) {
                createPowerUp();
            }
        }

        if (health <= -2) {
            health = -2;
        }
    }

    private void createPowerUp() {
        if (Math.random() < 0.3) { // 30% cơ hội
            int type = (int) (Math.random() * 4); // 0: extend, 1: shrink, 2: health, 3: ball
            BufferedImage img = board.ui.powerUpType[type];
            PowerUp pu = new PowerUp(x + width/2 - 20, y, type, img);
            board.powerUps.add(pu);
        }
    }

    public Rectangle getBounds() {
        return new Rectangle(x + 20, y + 20, width , height);
    }
}