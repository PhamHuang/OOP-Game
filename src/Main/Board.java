package Main;
import Entities.Ball;
import Entities.Paddle;
import Inputs.KeyHandler;
import Entities.Brick;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;


public class Board extends JPanel implements ActionListener {
    public final int windowWidth = 400;
    public final int windowHeight = 600;

    public static GameStates gameState;

    private Timer timer;
    public UI ui;
    KeyHandler keyHD;
    Config config;
    public Sound music;
    public Sound soundE;

    public Paddle paddle;
    public Ball ball;
    public ArrayList<Brick> bricks;

    public Board() {
        setPreferredSize(new Dimension(windowWidth, windowHeight));
        setBackground(Color.BLACK);
        setDoubleBuffered(true);

        ui = new UI(this);
        keyHD = new KeyHandler(this);
        config = new Config(this);
        soundE = new Sound();
        music = new Sound();

        this.addKeyListener(keyHD);
        this.setFocusable(true);
     
        paddle = new Paddle(this);
        ball = new Ball(this);
        initBricks();

        startGame();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(gameState == GameStates.PLAYING) {
            paddle.update();
            ball.update();
            repaint();
        }
    repaint();
    }

    private void initBricks() {
        bricks = new ArrayList<>();
        
        int rows = 5;
        int cols = 8;
        int brickWidth = 45;
        int brickHeight = 20;

        for(int i = 0; i < rows; i++) {
            for(int j = 0; j < cols; j++) {
                int x = j * (brickWidth + 5) +10;
                int y = i * (brickHeight + 5) + 50;

                Brick b = new Brick(x, y, brickWidth, brickHeight, 3);
                bricks.add(b);
            }
        }
    }


    public void startGame() {
        timer = new Timer(16, this);
        timer.setRepeats(true);
        timer.start();
        config.loadConfig();
        gameState = GameStates.MAINMENU;
        playMusic(1);
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g.create();

        ui.draw(g2d);
        
        if(gameState == GameStates.PLAYING) {
            paddle.draw(g2d);
            ball.draw(g2d);
            for(Brick b : bricks) {
                b.draw(g2d);
            }
        }
        g2d.dispose();
    }

    public void playMusic(int index) {
        music.setFile(index);
        music.play();
        music.loop();
    }

    public void stopMusic() {
        music.stop();
    }

    public void playSE(int index) {
        soundE.setFile(index);
        soundE.play();
    }
}
