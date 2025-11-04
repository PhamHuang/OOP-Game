package Main;

import Entities.Ball;
import Entities.Paddle;
import Entities.PowerUp;
import Inputs.KeyHandler;
import Entities.Brick;
import levels.LevelManager;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;


public class Board extends JPanel implements ActionListener {
    public final int windowWidth = 387;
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
    public LevelManager levelManager;

    // Trong class Board
    public ArrayList<Ball> balls;
    public ArrayList<PowerUp> powerUps;

    // Power-up timers
    private long extendTimer = 0, shrinkTimer = 0;
    private final long POWERUP_DURATION = 10000; // 10s

    // Paddle size states
    private int defaultPaddleWidth = 100;
    private boolean paddleExtended = false;
    private boolean paddleShrinked = false;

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
        bricks = new ArrayList<>();

        levelManager = new LevelManager(this);
        startGame();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameState == GameStates.PLAYING) {
            paddle.update();


            // Cập nhật tất cả bóng
            for (int i = balls.size() - 1; i >= 0; i--) {
                Ball ball = balls.get(i);
                ball.update();
                if (ball.y > windowHeight + 100) {
                    balls.remove(i);
                    playSE(6);
                }
            }

            // Kiểm tra thua: tất cả bóng rơi
            if (balls.isEmpty()) {
                paddle.health--;
                if (paddle.health <= 0) {
                    gameState = GameStates.GAMEOVER;
                    stopMusic();
                    playSE(3);
                } else {
                    createBall(); // Respawn 1 bóng
                    paddle.x = windowWidth / 2 - paddle.width / 2;
                }
            }

            // Cập nhật power-up
            for (int i = powerUps.size() - 1; i >= 0; i--) {
                PowerUp pu = powerUps.get(i);
                pu.update();
                if (!pu.isActive()) powerUps.remove(i);
            }

            // Kiểm tra va chạm paddle với power-up
            checkPowerUpCollision();

            // Cập nhật hiệu ứng power-up
            updatePowerUpEffects();

            // Kiểm tra qua level
            if (brickCount == 0) {

                paddle.score += 1000;


                if (levelManager.isLastLevel()) {
                    if(paddle.score > paddle.highScore) {
                        paddle.highScore = paddle.score;
                    }
                    gameState = GameStates.WINNING;
                    stopMusic();
                    playSE(8);
                } else {
                    levelManager.nextLevel();

                    resetPaddleSize(); // Reset paddle khi qua level
                }
            }
        }
        repaint();
    }

    private void checkPowerUpCollision() {
        Rectangle paddleRect = new Rectangle(paddle.x, paddle.y, paddle.width, paddle.height);
        for (int i = powerUps.size() - 1; i >= 0; i--) {
            PowerUp pu = powerUps.get(i);
            if (pu.isActive() && paddleRect.intersects(pu.getBounds())) {
                applyPowerUp(pu.getType());
                pu.collect();
                playSE(7); // Âm thanh nhận power-up
            }
        }
    }

    private void applyPowerUp(int type) {
        switch (type) {
            case PowerUp.TYPE_EXTEND:
                if (!paddleExtended || System.currentTimeMillis() - extendTimer > POWERUP_DURATION) {
                    paddle.width = 150;
                    paddleExtended = true;
                    extendTimer = System.currentTimeMillis();
                    paddle.score += 100;
                }
                break;
            case PowerUp.TYPE_SHRINK:
                if (!paddleShrinked || System.currentTimeMillis() - shrinkTimer > POWERUP_DURATION) {
                    paddle.width = 60;
                    paddleShrinked = true;
                    shrinkTimer = System.currentTimeMillis();
                    paddle.score -= 100;
                }
                break;
            case PowerUp.TYPE_HEALTH:
                if (paddle.health < paddle.maxHealth) {
                    paddle.health++;
                    paddle.score += 100;
                } else {
                    paddle.score += 200;
                }
                break;
            case PowerUp.TYPE_BALL:
                createBall();
                paddle.score += 100;
                break;
        }
    }

    private void updatePowerUpEffects() {
        long now = System.currentTimeMillis();

        if (paddleExtended && now - extendTimer > POWERUP_DURATION) {
            if (!paddleShrinked) paddle.width = defaultPaddleWidth;
            paddleExtended = false;
        }

        if (paddleShrinked && now - shrinkTimer > POWERUP_DURATION) {
            if (!paddleExtended) paddle.width = defaultPaddleWidth;
            paddleShrinked = false;
        }
    }

    public void startGame() {
        timer = new Timer(16, this);
        timer.setRepeats(true);
        timer.start();
        config.loadConfig();
        gameState = GameStates.MAINMENU;
        playMusic(1);

        balls = new ArrayList<>();
        powerUps = new ArrayList<>();
        levelManager.reset();
    }

    public void resetGame() {
        paddle.health = paddle.maxHealth;
        paddle.score = 0;
        balls.clear();
        powerUps.clear();
        createBall();
        resetPaddleSize();
        levelManager.reset();
        gameState = GameStates.PLAYING;
        stopMusic();
        playMusic(2);
    }

    public void createBall() {
        if (balls.size() < 3) {
            Ball newBall = new Ball(this);
            newBall.setDefaultValue();
            paddle.x = windowWidth / 2 - paddle.width / 2;
            balls.add(newBall);
        }
    }

    public void resetPaddleSize() {
        paddle.width = defaultPaddleWidth;
        paddleExtended = false;
        paddleShrinked = false;
        extendTimer = 0;
        shrinkTimer = 0;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g.create();

        ui.draw(g2d);

        if (gameState == GameStates.PLAYING) {
            paddle.draw(g2d);
            for (Ball b : balls) b.draw(g2d);
            for (Brick b : bricks) b.draw(g2d);
            for (PowerUp pu : powerUps) pu.draw(g2d);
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
