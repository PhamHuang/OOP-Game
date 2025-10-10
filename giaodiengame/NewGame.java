import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.*;
import javax.swing.JPanel;
import javax.swing.Timer;

public class NewGame extends JPanel implements ActionListener {
    private Timer timer = new Timer(30, this);
    public NewGame() {
        timer.start();
        setBackground(Color.BLACK);
    }
    private Ball ball = new Ball(100 ,400, 5);
    @Override
    public void paintComponent(Graphics g) {
         super.paintComponent(g);
         g.setColor(Color.WHITE);
         g.fillOval(ball.x, ball.y, ball.diameter,ball.diameter);
    }

    @Override 
    public void actionPerformed(ActionEvent e) {
        ball.x += ball.speedX;
        ball.y += ball.speedY;

        
        if(ball.y <= 0 ) {
            ball.speedY *= -1;
        }
        if(ball.x  <= 0 ) {
            ball.speedX *= -1;
        }
        if(ball.x >= 400 - ball.diameter ) {
            ball.speedX *= -1;
        }
        repaint();
    }
    class Ball {
        public int x, y, diameter;
        public int speedX = 5, speedY = -5;
        public Ball(int x, int y, int diameter) {
            this.x = x;
            this.y = y;
            this.diameter = diameter;
        }
    }
}
