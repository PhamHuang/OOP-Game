package Entities;

import Main.Board;

import java.awt.*;
import java.awt.geom.Ellipse2D;
import java.util.LinkedList;

public class Ball {
    public int x, y, diameter, count = 0;
    public int speedX = 0, speedY = -5;
    Board board;
    Paddle paddle;

    private final LinkedList<Point> trailPoints = new LinkedList<>();
    private final int MAX_TRAIL = 10;

    public Ball(Board board) {
        this.board = board;
        this.paddle = board.paddle;
        count ++;
        setDefaultValue();
    }

    public void setDefaultValue() {
        diameter = 10;
        x = board.windowWidth /2 - 5;
        y = 530;
    }

    public void update() {
        //Lưu vị trí hiện tại của danh sách trail 
        trailPoints.addFirst(new Point(x + diameter /2, y + diameter / 2));
        if(trailPoints.size() > MAX_TRAIL) {
            trailPoints.removeLast();
        }

        x += speedX;
        y += speedY;
        if(x < 0 || x + diameter > board.windowWidth) {

            if(x <= 0) {
                speedX = Math.abs(speedX);
            } else {
                speedX = -Math.abs(speedX);
            }
            board.playSE(5);
        }

        if(y <= 0 ) {
            speedY *= -1;
            board.playSE(5);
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
        Rectangle paddleRect = new Rectangle(paddle.x, paddle.y + 18 , paddle.width - 4, paddle.height-60);
        if(ballRect.intersects(paddleRect)) {
            board.playSE(5);
            int paddleCenter = paddle.x + paddle.width /2;
            int ballCenter = x + diameter / 2;
            int diff = ballCenter - paddleCenter;

            if (ballRect.y <= 550) {
                speedY = -Math.abs(speedY);
                speedX = diff / 10;
            } else {
                speedX *= -1;
            }


        }

    }

    public void checkCollisionWithBricks() {


        for(Brick b : board.bricks) {
            if(!b.destroyed && getBounds().intersects(b.getBounds())) {
                double ballCenterX = x + diameter / 2.0;
                double ballCenterY = y + diameter / 2.0;

                double distLeft   = ballCenterX - b.getBounds().x;
                double distRight  = b.getBounds().x + b.getBounds().width - ballCenterX;
                double distTop    = ballCenterY - b.getBounds().y;
                double distBottom = b.getBounds().y + b.getBounds().height - ballCenterY;

                if (distLeft < distRight && distLeft < distTop && distLeft < distBottom) {
                    speedX = -Math.abs(speedX);
                }
                else if (distRight < distLeft && distRight < distTop && distRight < distBottom) {
                    speedX = Math.abs(speedX);
                }
                else if (distTop < distBottom && distTop < distLeft && distTop < distRight) {
                    speedY = -Math.abs(speedY);
                }
                else {
                    speedY = Math.abs(speedY);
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
       
        if(trailPoints.size() > 1) {
            Point tail = trailPoints.getLast();
            Point head = trailPoints.getFirst();

            GradientPaint gp = new GradientPaint(
                     tail.x, tail.y, new Color(255,255,150,0), 
                     head.x, head.y, new Color(255,255,200,180)
                     );
            g2.setPaint(gp);
            Stroke oldStroke = g2.getStroke();
            
            g2.setStroke(new BasicStroke(diameter * 1.2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g2.drawLine(tail.x, tail.y, head.x, head.y);
            g2.setStroke(oldStroke);
        }
        g2.setColor(Color.white);
        g2.fillOval(x, y, diameter, diameter);
    }
   
}
