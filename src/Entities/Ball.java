package Entities;

import Main.Board;

import java.awt.*;

public class Ball extends Entity {
    public int x, y, diameter;
    public int speedX = 5, speedY = -5;
    Board board;
    Paddle paddle;

    public Ball(Board board) {
        this.board = board;
        this.paddle = board.paddle;
        setDefaultValue();
    }

    public void setDefaultValue() {
        diameter = 10;
        x = board.windowWidth / 2 - diameter / 2;
        y = 530;
    }

    @Override
    public void update() {
        x += speedX;
        y += speedY;
        if(x <=0 || x + diameter >= board.windowWidth) {
            speedX *= -1;
        }

        if(y <= 0 ) {
            speedY *= -1;
        }

        checkCollisionWithPaddle();
        
    }
    
    public void checkCollisionWithPaddle() {
         Rectangle ballRect = new Rectangle(x,y,diameter,diameter);
        Rectangle paddleRect = new Rectangle(paddle.x, paddle.y , paddle.width +27, paddle.height-60);
        if(ballRect.intersects(paddleRect)) {
            int paddleCenter = paddle.x + paddle.width /2;
            int ballCenter = x + diameter / 2;
            int diff = ballCenter - paddleCenter;

            speedY = -Math.abs(speedY);
            speedX = diff / 10;
        }

    }
    @Override
    public void draw(Graphics2D g2) {
        g2.setColor(Color.white);
        g2.fillOval(x, y, diameter, diameter);
    }

}
