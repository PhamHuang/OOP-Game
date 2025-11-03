package Entities;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;
import Main.Board;

public class PowerUp extends Entity {
    public int x, y;
    public int width = 30, height = 30;
    public int speedY = 3;
    public boolean active = true;
    public String type; // “plus3” hoặc “times3”
    private BufferedImage image;

    Board board;

    public PowerUp(Board board, int x, int y, String type) {
        this.board = board;
        this.x = x;
        this.y = y;
        this.type = type;

        try {
            if (type.equals("plus3"))
                image = ImageIO.read(getClass().getResourceAsStream("/rsc/images/PU-Ball.png"));
            else if (type.equals("times3"))
                image = ImageIO.read(getClass().getResourceAsStream("/rsc/images/PU-Extend.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void update() {
        y += speedY;
        if (y > board.windowHeight) {
            active = false;
        }

        // Khi rơi trúng paddle
        if (getBounds().intersects(board.paddle.getBounds())) {
            activateEffect();
            active = false;
        }
    }

    private void activateEffect() {
        if (type.equals("plus3")) {
            board.addBalls(3); // Thêm 3 bóng
        } else if (type.equals("times3")) {
            board.multiplyBalls(3); // Nhân 3 số bóng
        }
    }

    @Override
    public void draw(Graphics2D g2) {
        if (active && image != null)
            g2.drawImage(image, x, y, width, height, null);
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }
}
