package Entities;

import Main.Board;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class Paddle extends Entity {
    public int width, height, speed;
    public static int health;
    public static int maxHealth = 3;
    public static boolean moveLeft = false;
    public static boolean moveRight = false;

    BufferedImage paddleIMG;

    Board board;

    public Paddle(Board board) {
        this.board = board;
        try {
            paddleIMG = ImageIO.read(getClass().getResource("/rsc/images/Paddle.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }

        setDefaultValue();
    }

    public void setDefaultValue() {
        x = board.windowWidth/2 - width/2;
        y = 540;
        width = 110;
        height = 110;
        speed = 8;

        maxHealth = 3;
        health = maxHealth;
    }

    @Override
    public void update() {
        if (moveLeft && x > 0) {
            x -= speed;
        }
        if (moveRight && x < board.windowWidth - width) {
            x += speed;
        }
    }

    @Override
    public void draw(Graphics2D g2) {
        g2.drawImage(paddleIMG, x, y, width, height, null);
    }
}
