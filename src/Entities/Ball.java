package Entities;

import Main.Board;

import java.awt.*;
import java.awt.geom.Ellipse2D;

public class Ball {
    public int x, y, diameter, count = 0;
    public int speedX = 5, speedY = -5;
    Board board;
    Paddle paddle;

    public Ball(Board board) {
        this.board = board;
        this.paddle = board.paddle;
        count ++;
        setDefaultValue();
    }

    public void setDefaultValue() {
        diameter = 10;
        x = board.windowWidth /2 - diameter / 2;
        y = 530;
    }

    public void update() {
        x += speedX;
        y += speedY;
        if(x <0 || x + diameter > board.windowWidth) {
            speedX *= -1;
        }

        if(y <= 0 ) {
            speedY *= -1;
        }

        checkCollisionWithPaddle();
        checkCollisionWithBricks();

        if (y > board.windowHeight + 100) {

            {
                board.playSE(6);
                System.out.println(paddle.health);
                if (board.balls.isEmpty()) {
                    paddle.health--;
                    paddle.x = board.windowWidth / 2 - paddle.width / 2;
                    setDefaultValue();
                    speedX = 0;
                    speedY = -5;
                }
            }
        }

    }

    public void checkCollisionWithPaddle() {
        Rectangle ballRect = new Rectangle(x,y,diameter,diameter);
        //Rectangle brickRect = new Rectangle(brick.x, brick.y,diameter,diameter);
        Rectangle paddleRect = new Rectangle(paddle.x, paddle.y + 18 , paddle.width - 4, paddle.height-60);
        if(ballRect.intersects(paddleRect)) {
            board.playSE(5);
            int paddleCenter = paddle.x + paddle.width /2;
            int ballCenter = x + diameter / 2;
            int diff = ballCenter - paddleCenter;
            /*
            System.out.println("Paddle top: " + paddleRect.y);
            System.out.println("Ball bot: " + ballRect.y);
            */
            if (ballRect.y <= 550) {
                speedY = -Math.abs(speedY);
                speedX = diff / 10;
                //System.out.println("top");
            } else {
                speedX *= -1;
                //speedX += paddle.speed ;
                //System.out.println("bottom");
            }

        }

    }

    public void checkCollisionWithBricks() {


        for(Brick b : board.bricks) {
            if(!b.destroyed && getBounds().intersects(b.getBounds())) {

                if (getBounds().y > b.getBounds().y || getBounds().y < b.getBounds().height) {
                    speedY *= -1;
                } else {
                    speedX *= -1;
                }

                b.hit();
                board.playSE(4);
                if (b.destroyed) {
                    board.brickCount--;
                }
                break;
            }
        }
    }

    private Rectangle getBounds() {
        return new Rectangle(x, y, diameter, diameter);
    }

    public void draw(Graphics2D g2) {
        g2.setColor(Color.white);
        g2.fillOval(x, y, diameter, diameter);
    }

}
