import javax.swing.*;
import java.awt.*;

class window {
    private static void initWindow() {
        JFrame window = new JFrame("akinator");
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setResizable(false);

        // 🟡 Tạo và resize ảnh nền
        ImageIcon background = new ImageIcon("background.png");
        Image originalImage = background.getImage();
        Image scaledImage = originalImage.getScaledInstance(400, 600, Image.SCALE_SMOOTH);
        ImageIcon scaledIcon = new ImageIcon(scaledImage);

        // 🟡 Tạo JLabel làm background
        JLabel backgroundLabel = new JLabel(scaledIcon);
        backgroundLabel.setLayout(new BorderLayout());
        window.setContentPane(backgroundLabel);

        // 🟡 Tạo board và đặt kích thước phù hợp
        Board board = new Board();
        board.setOpaque(false); // để ảnh nền không bị che
        board.setPreferredSize(new Dimension(400, 600));

        // 🟡 Thêm board lên trên backgroundLabel
        backgroundLabel.add(board);

        window.pack();
        window.setLocationRelativeTo(null);
        window.setVisible(true);
    }

    public static void main(String[] args){
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                initWindow();
            }
        });
    }
}
