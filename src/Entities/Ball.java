package Entities;

import Main.Board;

import java.awt.*;

public class Ball extends Entity {
    public int diameter, speedX, speedY;
    Board board;
    Paddle paddle;

    public Ball(Board board) {
        this.board = board;
        paddle = new Paddle(board);
        setDefaultValue();
    }

    public void setDefaultValue() {
        diameter = 10;
        x = board.windowWidth / 2 - diameter / 2;
        y = 530;
    }

    @Override
    public void update() {

    }

    @Override
    public void draw(Graphics2D g2) {

    }

}
