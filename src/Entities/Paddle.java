package Entities;

import Main.Board;
import Main.GameStates;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class Paddle extends Entity {
    public int x, y, width, height, speed;
    public static int health;
    public static int maxHealth;
    public static boolean moveLeft = false;
    public static boolean moveRight = false;
    public int score = 0, highScore = 0;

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
        width = 100;
        height = 80;
        x = board.windowWidth / 2 - width / 2;
        y = board.windowHeight - 60;
        speed = 8;

        maxHealth = 3;
        health = maxHealth;
    }

    @Override
    public void update() {

        if(score > highScore) {
            highScore = score;
        }

        if (health <= 0) {
            board.gameState = GameStates.GAMEOVER;
            health = maxHealth;
            board.stopMusic();
            board.playSE(3);
        }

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
