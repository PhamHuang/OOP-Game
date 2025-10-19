import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.Timer;
import java.util.*;

public class Ball implements ActionListener {
    public int x, y, diameter;
    public int speedX = 6, speedY = -6;
    Timer timer;
    NewGame panel;
    private Paddle paddle;
    private java.util.List<Point> trail = new ArrayList<>();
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

        // thêm vị trí vào vệt sáng
        trail.add(0, new Point(x,y));
        if(trail.size()>20) trail.remove(trail.size()-1);
        if(y <= 0 ) {
            speedY *= -1;
        }
        if(x <= 0 || x >= 400 - diameter) {
            speedX *= -1;
        }
        //Vẽ bóng + vệt sáng
        
        checkCollisionWithPaddle();
        paddle.update();;
        panel.repaint();
        checkCollisionWithBricks();

    }
    public void draw(Graphics2D g2d) {
            for(int i=0;i<trail.size();i++) {
                Point p = trail.get(i);
                float alpha = 1.0f - (i/20.0f);
                if(alpha < 0) alpha = 0;
                g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, alpha));
                g2d.setColor(Color.CYAN);
                g2d.fillOval(p.x, p.y, diameter, diameter);
            }

            g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1f));
            g2d.setColor(Color.white);
            g2d.fillOval(x, y, diameter, diameter);
        }

    public void checkCollisionWithPaddle() {
        Rectangle ballRect = new Rectangle(x,y,diameter,diameter);
        Rectangle paddleRect = new Rectangle(paddle.x, paddle.y + 27, paddle.width, paddle.height - 60);

        if(ballRect.intersects(paddleRect)) {
            speedY *= -1;
        
        }
    }
    public void checkCollisionWithBricks() {
         for(Brick b : panel.bricks) {
            if(!b.isBroken && new Rectangle(x, y, diameter, diameter).intersects(b.getBounds())) {
                b.isBroken = true;
                speedY *= -1;
                break;
            }
         }
    }
}

