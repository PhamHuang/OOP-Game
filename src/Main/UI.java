package Main;

import Entities.Paddle;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class UI {
    Board board;
    Graphics2D g2;

    Font font1;
    Font font2;
    Font font3;
    Font font4;
    Font font5;

    public int hoverIndex = 0;

    BufferedImage titleScreen;
    BufferedImage healthIMG;
    BufferedImage newGameIMG;
    BufferedImage gameOverIMG;
    BufferedImage winIMG;
    BufferedImage settingIMG;

    BufferedImage normalBrick;
    BufferedImage multiBrick1;
    BufferedImage multiBrick2;
    BufferedImage unbrBrick;
    BufferedImage[] brickType;

    BufferedImage plusHealth;
    BufferedImage extendPaddle;
    BufferedImage shrinkPaddle;
    BufferedImage plusBall;
    public BufferedImage[] powerUpType;

    private long levelTransitionTime = 0;
    private boolean showLevelPopup = false;


    public UI(Board board) {
        this.board = board;
        font1 = new Font(".VnCooper", Font.ITALIC, 58);
        font2 = new Font("Arial", Font.BOLD, 30);
        font3 = new Font("Arial", Font.BOLD, 20);
        font4 = new Font("Impact", Font.BOLD, 60);
        font5 = new Font("VNI-Cooper", Font.BOLD, 28);

        loadImg();
        brickType = new BufferedImage[]{normalBrick, multiBrick1, multiBrick2, unbrBrick};
        powerUpType = new BufferedImage[]{extendPaddle, plusBall, plusHealth, shrinkPaddle};
    }

    public void draw(Graphics2D g2) {
        this.g2 = g2;

        switch(board.gameState) {
            case MAINMENU:
                drawMainMenu();
                break;
            case PLAYING:
                drawBackGround(newGameIMG);
                drawPlayerHealth();
                drawLevel();         // ← Level nhỏ góc
                drawScore();
                drawLevelPopup(g2);  // ← Popup khi chuyển level
                break;
            case SETTINGS:
                drawSettingMenu();
                break;
            case GUIDE:
                drawGuide();
                break;
            case PAUSEMENU:
                drawPauseMenu();
                break;
            case GAMEOVER:
                drawGameOver();
                break;
            case WINNING:
                drawWin();
                break;
        }
    }

    private void drawGuide() {
        //background
        drawBackGround(settingIMG);

        //Sound setting
        g2.setFont(font3);
        String[] choices = {"Control: AD or Arrow keys ",
                "Power-up: ", "+) Extend paddle", "+) Extra ball", "+) Extra health", "+) Shrink paddle",
                "Brick type:", "+) Normal brick", "+) Multi-health brick", "+) Unbreakable brick"};
        int lineSpacing = 50;
        int x = 20;
        int startY = 50;
        int y = 0;

        for (int i = 0; i < choices.length; i++) {
            String text = choices[i];
            y = startY + i * lineSpacing;

            g2.setColor(Color.WHITE);

            g2.drawString(text, x, y);
        }

        x = 230;
        startY = 107;
        for (int i = 0; i < powerUpType.length; i++) {
            y = startY + i * lineSpacing;

            g2.drawImage(powerUpType[i], x, y, 70, 70, null);
        }

        y = 360;
        g2.drawImage(brickType[0], x, y, 80, 80, null );
        y = 410;
        g2.drawImage(brickType[1], x, y, 80, 80, null );
        g2.drawImage(brickType[2], x + 80, y, 80, 80, null );
        y = 460;
        g2.drawImage(brickType[3], x, y, 80, 80, null );
    }

    private void drawWin() {
        //Background
        drawBackGround(winIMG);

        g2.setFont(font3);
        String text1 = "SCORE: " + board.paddle.score;
        int x = getCenterX(text1);
        int y = 150;

        g2.setColor(Color.CYAN);
        g2.drawString(text1, x, y);

        if(board.paddle.score >= board.paddle.highScore)
        {
            String text2 = "YOU GOT A HIGHSCORE!";
            int x1 = getCenterX(text2);
            int y1 = 180;

            g2.setColor(Color.YELLOW);
            g2.drawString(text2, x1, y1);
        }

        //Retry and Quit
        g2.setFont(font5);
        String[] texts = {"Play again", "Quit"};
        int lineSpacing = 50;
        int startY = y + 300;
        for (int i = 0; i < texts.length; i++) {
            String text = texts[i];
            x = getCenterX(texts[0]);
            y = startY + i * lineSpacing;

            if (i == hoverIndex) {
                g2.setColor(Color.YELLOW);
            } else {
                g2.setColor(Color.WHITE);
            }
            g2.drawString(text, x, y);
        }
    }

    private void drawGameOver() {
        //Background
        drawBackGround(gameOverIMG);

        //GAME OVER
        g2.setFont(font4);
        String title = "GAME OVER";
        int x = getCenterX(title);
        int y = board.windowHeight - 400;

        g2.setColor(Color.red);
        g2.drawString(title, x, y);

        //Retry and Quit
        g2.setFont(font5);
        String[] texts = {"Retry", "Quit"};
        int lineSpacing = 50;
        int startY = y + 100;
        for (int i = 0; i < texts.length; i++) {
            String text = texts[i];
            x = getCenterX(texts[0]);
            y = startY + i * lineSpacing;

            if (i == hoverIndex) {
                g2.setColor(Color.YELLOW);
            } else {
                g2.setColor(Color.WHITE);
            }
            g2.drawString(text, x, y);
        }
    }

    private void drawPlayerHealth() {
        for (int i = 1; i <= Paddle.health; i++) {
            g2.drawImage(healthIMG, 25 * i + 270, 20, 30, 30, null);
        }
    }

    private void drawBackGround(BufferedImage image) {
        g2.drawImage(image, 0, 0, board.windowWidth, board.windowHeight, null);
    }

    private void drawMainMenu() {
        //Background
        drawBackGround(titleScreen);

        //Title
        g2.setFont(font1);
        String title = "ARKANOID";
        int x = getCenterX(title);
        int y = board.windowHeight - 400;

        g2.setColor(Color.red);
        g2.drawString(title, x + 10, y + 10);
        g2.setColor(Color.blue);
        g2.drawString(title, x + 5, y + 5);
        g2.setColor(Color.white);
        g2.drawString(title, x, y);

        //Menu's choices
        g2.setFont(font2);
        String[] texts = {"NEWGAME", "SETTINGS", "GUIDE", "QUIT"};
        int lineSpacing = 50;
        int startY = y + 100;
        for (int i = 0; i < texts.length; i++) {
            String text = texts[i];
            x = getCenterX(texts[0]);
            y = startY + i * lineSpacing;

            if (i == hoverIndex) {
                g2.setColor(Color.YELLOW);
            }
            else {
                g2.setColor(Color.WHITE);
            }

            for (int glow = 0; glow < 6; glow++) {
                g2.drawString(text, x - glow / 2, y - glow / 2);
                g2.drawString(text, x + glow / 2, y + glow / 2);
            }
            g2.drawString(text, x, y);
        }
    }

    private void drawSettingMenu() {
        //background
        drawBackGround(settingIMG);

        //Sound setting
        g2.setFont(font3);
        String[] choices = {"Music", "Sound effect"};
        int lineSpacing = 50;
        int x = 70;
        int startY = 200;
        int y = 0;

        for (int i = 0; i < choices.length; i++) {
            String text = choices[i];
            y = startY + i * lineSpacing;

            if (i == hoverIndex) {
                g2.setColor(Color.YELLOW);
            } else {
                g2.setColor(Color.WHITE);
            }

            g2.drawString(text, x, y);

            int volumeWidth = 0;
            if (i == 0) {
                volumeWidth = 30 * board.music.volumeScale;
            } else if (i == 1) {
                volumeWidth = 30 * board.soundE.volumeScale;
            }

            if (i == hoverIndex) {
                g2.setColor(Color.YELLOW);
            } else {
                g2.setColor(Color.WHITE);
            }

            g2.drawRect(220, y - 25, 150, 30);
            g2.fillRect(220, y - 25, volumeWidth, 30);
        }

        //Back
        String text = "Back";
        y = board.windowHeight - 100;
        if (hoverIndex == 2) {
            g2.setColor(Color.YELLOW);
        } else {
            g2.setColor(Color.WHITE);
        }
        g2.drawString(text, x, y);

        board.config.saveConfig();
    }

    private void drawPauseMenu() {
        drawBackGround(settingIMG);
        g2.setColor(Color.RED);
        g2.fillRoundRect(75, 100, 260, 360, 35, 35);
        g2.setColor(Color.BLUE);
        g2.fillRoundRect(75, 100, 250, 350, 35, 35);
        g2.setColor(Color.BLACK);
        g2.fillRoundRect(85, 110, 230, 330, 35, 35);

        g2.setFont(font2);
        g2.setColor(Color.WHITE);
        String text = "PAUSE GAME";
        int x = getCenterX(text);
        int y = 150;
        g2.drawString(text, x, y);

        g2.setFont(font3);
        String[] choices = {"Music", "SE"};
        int lineSpacing = 50;
        x = 100;
        int startY = 210;
        y = 0;

        for (int i = 0; i < choices.length; i++) {
            String choice = choices[i];
            y = startY + i * lineSpacing;

            if (i == hoverIndex) {
                g2.setColor(Color.CYAN);
            } else {
                g2.setColor(Color.WHITE);
            }

            g2.drawString(choice, x, y);

            int volumeWidth = 0;
            if (i == 0) {
                volumeWidth = 18 * board.music.volumeScale;
            } else if (i == 1) {
                volumeWidth = 18 * board.soundE.volumeScale;
            }

            if (i == hoverIndex) {
                g2.setColor(Color.CYAN);
            } else {
                g2.setColor(Color.WHITE);
            }

            g2.drawRect(200, y - 25, 90, 30);
            g2.fillRect(200, y - 25, volumeWidth, 30);
        }

        g2.setFont(font3);
        text = "End game";
        x = 100;
        y = 350;
        if (hoverIndex == 2) {
            g2.setColor(Color.CYAN);
        } else {
            g2.setColor(Color.WHITE);
        }
        g2.drawString(text, x, y);

        g2.setFont(font3);
        text = "Back to game";
        x = getCenterX(text);
        y = 410;
        if (hoverIndex == 3) {
            g2.setColor(Color.CYAN);
        } else {
            g2.setColor(Color.WHITE);
        }
        g2.drawString(text, x, y);

        board.config.saveConfig();
    }

    public void showLevelPopup() {
        showLevelPopup = true;
        levelTransitionTime = System.currentTimeMillis();
    }

    private void drawLevelPopup(Graphics2D g2) {
        if (!showLevelPopup) return;

        long elapsed = System.currentTimeMillis() - levelTransitionTime;
        if (elapsed > 2000) { // Hiển thị 2 giây
            showLevelPopup = false;
            return;
        }

        // Nền mờ
        g2.setColor(new Color(0, 0, 0, 160));
        g2.fillRoundRect(80, 180, 240, 140, 30, 30);

        // Viền sáng
        g2.setColor(new Color(255, 255, 255, 200));
        g2.setStroke(new BasicStroke(3));
        g2.drawRoundRect(80, 180, 240, 140, 30, 30);

        // Text "LEVEL X"
        g2.setFont(font4); // Font lớn 60pt
        String text = "LEVEL " + board.levelManager.getCurrentLevelNumber();
        int x = getCenterX(text);
        int y = 260;

        // Text chính
        g2.setColor(Color.YELLOW);
        g2.drawString(text, x + 2, y + 2);
        g2.setColor(Color.WHITE);
        g2.drawString(text, x, y);

    }

    // Method: Hiển thị Level nhỏ góc trên
    private void drawLevel() {
        g2.setFont(font3);
        String text = "Level " + board.levelManager.getCurrentLevelNumber();
        int x = getCenterX(text);
        int y = 40;

        // Shadow
        g2.setColor(new Color(0, 0, 0, 120));
        g2.drawString(text, x + 55, y + 1);

        // Text sáng
        g2.setColor(Color.CYAN);
        g2.drawString(text, x + 54, y);
    }

    private void drawScore() {
        g2.setFont(font3);
        String text  = "Score: " + board.paddle.score;
        String text2 = "High score: " + board.paddle.highScore;
        int x = 34;
        int y = 25;
        int y2 = 45;

        // Shadow
        g2.setColor(new Color(0, 0, 0, 120));
        g2.drawString(text, x + 1, y + 1);
        g2.drawString(text2, x + 1, y2 + 1);

        // Text sáng
        g2.setColor(Color.CYAN);
        g2.drawString(text, x, y);
        g2.setColor(Color.YELLOW);
        g2.drawString(text2, x, y2);
    }

    private int getCenterX(String text) {
        int length = (int)g2.getFontMetrics().getStringBounds(text, g2).getWidth();
        int x = board.windowWidth / 2 - length / 2;
        return x;
    }

    private void loadImg() {
        try {
            healthIMG = ImageIO.read(getClass().getResource("/rsc/images/Health.png"));
            newGameIMG = ImageIO.read(getClass().getResource("/rsc/images/newgame.png"));
            titleScreen = ImageIO.read(getClass().getResource("/rsc/images/TitleScreen.png"));
            gameOverIMG = ImageIO.read(getClass().getResource("/rsc/images/GameOver.png"));
            winIMG      = ImageIO.read(getClass().getResource("/rsc/images/win.png"));
            settingIMG = ImageIO.read(getClass().getResource("/rsc/images/Setting.png"));
            normalBrick = ImageIO.read(getClass().getResource("/rsc/images/brick2.png"));
            multiBrick1 = ImageIO.read(getClass().getResource("/rsc/images/brick1.png"));
            multiBrick2 = ImageIO.read(getClass().getResource("/rsc/images/brick4.png"));
            unbrBrick = ImageIO.read(getClass().getResource("/rsc/images/brick3.png"));
            extendPaddle = ImageIO.read(getClass().getResource("/rsc/images/PU-Extend.png"));
            plusHealth = ImageIO.read(getClass().getResource("/rsc/images/PU-Health.png"));
            plusBall = ImageIO.read(getClass().getResource("/rsc/images/PU-Ball.png"));
            shrinkPaddle = ImageIO.read(getClass().getResource("/rsc/images/PU-Shrink.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}