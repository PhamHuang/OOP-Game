package Main;

import javax.swing.*;

public class Main {
    public static void initWindow() {
        JFrame window = new JFrame("Arkanoid");
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setResizable(false);

        Board board = new Board();
        board.initLevel(1);
        window.add(board);

        window.pack();
        window.setLocationRelativeTo(null);
        window.setVisible(true);
    }

    public static void main(String[] args) {
        initWindow();

    }
}