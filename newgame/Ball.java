import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.Timer;

public class Ball implements ActionListener {
    public int x, y, diameter;
    public int speedX = 5, speedY = -5;
    Timer timer;
    NewGame panel;
    public Ball(int x, int y, int diameter, NewGame panel) {
        this.x = x;
        this.y = y;
        this.diameter = diameter;
        this.panel = panel;
        timer = new Timer(30,this);
    }
    public void start() {
        timer.start();
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        x += speedX;
        y += speedY;
        if(y <= 0 ) {
            speedY *= -1;
        }
        if(x <= 0 || x >= 500 - diameter) {
            speedX *= -1;
        }
        panel.repaint();
    }

}
