package Main;
import Entities.Ball;
import Entities.Paddle;
import Inputs.KeyHandler;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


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
            repaint();
        }
    repaint();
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
