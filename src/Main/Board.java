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
    public int brickCount = 0;
    private int currentLevel = 1;
    private int maxLevel = 3;

    private int[][] Blevel =
            {
                    {0, 0, 0, 0, 0, 0, 0, 0,
                    0, 0, 0, 2, 0, 0, 0, 0,
                    0, 0, 0, 0, 0, -2, 0, 0},

                    {0, 0, 0, 2, 0, 0, 0, 0,
                    0, 0, 0, 0, 0, 0, 0, 0,
                    0, 0, 0, 0, 1, 0, 1, 0},

                    {0, 0, 2, 0, 0, 0, 0, 0,
                    0, 0, 0, 0, 0, 0, 0, 0,
                    0, 0, 0, 0, 0, 0, 0, 0}

            };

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

        startGame();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(gameState == GameStates.PLAYING) {
            paddle.update();
            ball.update();

            //ĐIỀU KIỆN QUA VÁN (HẾT GẠCH)
            if (brickCount == 0) {
                currentLevel++;
                if (currentLevel > maxLevel) {
                    gameState = GameStates.MAINMENU;
                } else {
                    initLevel(currentLevel);
                }
            } else {
                System.out.println("con gach");
            }


        }
        repaint();
    }


    public void initLevel(int level) {
        bricks = new ArrayList<>();
        brickCount = 0;

        bricks.clear();


        int brickWidth = 45;
        int brickHeight = 20;

        for(int i = 0; i < 24; i++) {

                int j = i/8;
                int x = (i - j * 8) * (brickWidth );

                int y = i/8 * (brickHeight ) + 60;

                if ( Blevel[currentLevel - 1][i] != 0) {
                    bricks.add(new Brick(x, y, brickWidth, brickHeight, Blevel[currentLevel - 1][i]));
                    if (Blevel[currentLevel - 1][i] > 0) {
                        brickCount++;
                    }
                }

        }

        ball.setDefaultValue();
        paddle.setDefaultValue();
    }



    /*
    private void initBricks() {


        int rows = 5;
        int cols = 8;
        int brickWidth = 45;
        int brickHeight = 20;

        for(int i = 0; i < rows; i++) {
            for(int j = 0; j < cols; j++) {
                int x = j * (brickWidth ) ;
                int y = i * (brickHeight ) + 60;

                Brick b = new Brick(x, y, brickWidth, brickHeight, 3);
                bricks.add(b);
            }
        }
    }
    */

    public void startGame() {
        timer = new Timer(16, this);
        timer.setRepeats(true);
        timer.start();
        config.loadConfig();
        gameState = GameStates.MAINMENU;
        playMusic(1);
        currentLevel = 1;
        initLevel(1);
    }

    public void resetGame() {
        currentLevel = 1;
        paddle.health = paddle.maxHealth;
        brickCount = 0;
        bricks.clear();
        initLevel(1);
        ball.setDefaultValue();
        paddle.setDefaultValue();
        gameState = GameStates.PLAYING;
        stopMusic();
        playMusic(2);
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

