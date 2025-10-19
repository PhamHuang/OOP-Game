import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.util.ArrayList;

import javax.swing.ImageIcon;
import javax.swing.JPanel;

public class NewGame extends JPanel  {
    public static final int GAME_WIDTH = 400;
    public static final int GAME_HEIGHT = 600;
    private Image background;
    Ball ball;
    Paddle paddle;
    ArrayList<Brick> bricks;


    public NewGame() {
         background = new ImageIcon("newgame.png").getImage();
         paddle = new Paddle(200, 540, 110, 110, 8);
         ball = new Ball(100, 100, 10, this, paddle);
         ball.start();

         //Tạo danh sách gạch
         bricks = new ArrayList<>();
         int brickWidth = 50, brickHeight =20;
         for(int i=0; i <6 ; i++) {
            for(int j = 0; j<4;j++){
                bricks.add(new Brick(10 + i*(brickWidth + 10), 40 + j*(brickHeight + 5), brickWidth, brickHeight));
            }
         }
        requestFocusInWindow();
        setFocusable(true);
        addMouseMotionListener(this.paddle);

    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, getWidth(), getHeight());

        int imgWidth = 500;
        int x = (getWidth() - imgWidth) / 2;
        g.drawImage(background, x, 0,500,580, this);

        g.setColor(Color.WHITE);
        g.fillOval(ball.x, ball.y, ball.diameter, ball.diameter);
        
        if(paddle != null) {
            paddle.draw(g);
        }
        for(Brick b : bricks) {
            b.draw(g);
        }
        //vẽ bóng sao băng
        ball.draw(g2d);
    }
}

