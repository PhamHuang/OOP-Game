// PowerUp.java
package Entities;

import java.awt.*;
import java.awt.image.BufferedImage;

public class PowerUp extends Entity {
    public static final int TYPE_EXTEND = 0;
    public static final int TYPE_BALL = 1;
    public static final int TYPE_HEALTH = 2;
    public static final int TYPE_SHRINK = 3;

    private int type;
    private int speedY = 2;
    private boolean active = true;
    private BufferedImage image;

    public PowerUp(int x, int y, int type, BufferedImage image) {
        this.x = x;
        this.y = y;
        this.type = type;
        this.image = image;
    }

    @Override
    public void update() {
        if (active) {
            y += speedY;
            if (y > 600) active = false;
        }
    }

    @Override
    public void draw(Graphics2D g2) {
        if (active) {
            g2.drawImage(image, x, y, 40, 40, null);
        }
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, 40, 40);
    }

    public int getType() { return type; }
    public boolean isActive() { return active; }
    public void collect() { active = false; }
}