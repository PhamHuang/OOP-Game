package Entities;

import java.awt.*;

public abstract class Entity {
    public int x, y;

    public abstract void update();

    public abstract void draw(Graphics2D g2);
}
