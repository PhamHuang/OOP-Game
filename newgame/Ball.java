import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.Timer;


public class Ball implements ActionListener {
    public int x, y, diameter;
    public int speedX = 5, speedY = -5;
    Timer timer;
    NewGame panel;
    private Paddle paddle;
    public Ball(int x, int y, int diameter, NewGame panel,Paddle paddle) {
        this.x = x;
        this.y = y;
        this.diameter = diameter;
        this.panel = panel;
        this.paddle = paddle;
        timer = new Timer(30,this);
    }
    public void start() { timer.start(); }
    @Override
    public void actionPerformed(ActionEvent e) {
        x += speedX;
        y += speedY;


        if(y <= 0 ) {
            speedY *= -1;
        }
        if(x <= 0 || x >= 400 - diameter) {
            speedX *= -1;
        }
        
        checkCollisionWithPaddle();
        paddle.update();;
        panel.repaint();
    }

    public void checkCollisionWithPaddle() {
        Rectangle ballRect = new Rectangle(x,y,diameter,diameter);
        Rectangle paddleRect = new Rectangle(paddle.x, paddle.y + 27, paddle.width, paddle.height - 60);

        if(ballRect.intersects(paddleRect)) {
            speedY *= -1;
        
        }
    }
}

