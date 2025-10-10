import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.*;

public class Board extends JPanel {

    private static final long serialVersionUID = 490905409104883233L;
    private String[] texts = {"RESUME", "NEW GAME", "SETTING"};
    private int hoverIndex = -1;
    public Board() {
        
        setPreferredSize(new Dimension(400,600));
        setOpaque(false);

        // Lắng nghe sự kiện di chuyển chuột 
        addMouseMotionListener(new MouseAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
                int x = e.getX();
                int y = e.getY();
                hoverIndex = getHoveredIndex(x, y);
                repaint();
            }
        });
        //click chuột
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int index = getHoveredIndex(e.getX(), e.getY());
                if(index != -1){
                    handleMenuClick(index);
                }
            }            
        });
    }
    // Xử lý khi click vào từng menu item
    private void handleMenuClick(int index) {
        String selected = texts[index];
        switch (selected) {
            case "RESUME":
                
                break;
            case "NEW GAME":
                openNewStartWindow();
                break;
            case "SETTING":
               openSettingWindow();
                break;
        }
    }
    //Mở cửa sổ Setting
    private void openSettingWindow() {
    // Lấy cửa sổ cha chứa JPanel này
    JFrame parentFrame = (JFrame) SwingUtilities.getWindowAncestor(this);
    if (parentFrame != null) {
        parentFrame.getContentPane().removeAll(); // Xóa toàn bộ thành phần trên cửa sổ
        parentFrame.getContentPane().repaint();
        parentFrame.getContentPane().revalidate();

        // Có thể thêm nội dung Setting mới vào đây
        JPanel settingPanel = new JPanel();
        settingPanel.setBackground(Color.WHITE);
        settingPanel.add(new JLabel("Đây là giao diện Setting!"));
        parentFrame.add(settingPanel);

        parentFrame.revalidate();
        parentFrame.repaint();
    }
}
    //Mở cửa sổ NEW GAME
    private void openNewStartWindow() {
        JFrame fatherFrame = (JFrame) SwingUtilities.getWindowAncestor(this);
        if(fatherFrame != null) {
            fatherFrame.getContentPane().removeAll();
            fatherFrame.getContentPane().repaint();
            fatherFrame.getContentPane().revalidate();

        JPanel settingPanel = new JPanel();
        settingPanel.setBackground(Color.WHITE);
        settingPanel.add(new JLabel("Đây là giao diện New Game!"));
        fatherFrame.add(settingPanel);

        fatherFrame.revalidate();
        fatherFrame.repaint();
        }
    }

    // Hàm kiểm tra chuột nó nằm trên dòng chữ nào không
    private int getHoveredIndex(int x, int y) {
        BufferedImage tempImage = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = tempImage.createGraphics();
        g2d.setFont(new Font("Arial",Font.BOLD,30));
        FontMetrics fm = g2d.getFontMetrics();

        int centerX  = getWidth() /2 ;
        int startY = 200;
        int lineSpacing = 50;

        for(int i=0 ;i<texts.length;i++) {
            String text = texts[i];
            int textWidth = fm.stringWidth(text);
            int textHeight = fm.getHeight();
            int textX = centerX - textWidth / 2;
            int textY = startY + i*lineSpacing - textHeight + fm.getAscent();

            Rectangle rect = new Rectangle(textX, textY - fm.getAscent(),textWidth,textHeight);
            if(rect.contains(x,y)) {
                g2d.dispose();
                return i;
            }
        }
        g2d.dispose();
        return -1;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g.create();

        g2d.setFont(new Font("Arial", Font.BOLD, 30));
        FontMetrics fm = g2d.getFontMetrics();

        int centerX = getWidth() / 2;
        int startY = 200;
        int lineSpacing = 50;

        for (int i = 0; i < texts.length; i++) {
            String text = texts[i];
            int textWidth = fm.stringWidth(text);
            int x = centerX - textWidth / 2;
            int y = startY + i * lineSpacing;
     
            if(i== hoverIndex) {
                g2d.setColor(Color.YELLOW);
            }
            else {
                g2d.setColor(Color.WHITE);
            }

            for (int glow = 0; glow < 6; glow++) {
                g2d.drawString(text, x - glow / 2, y - glow / 2);
                g2d.drawString(text, x + glow / 2, y + glow / 2);
            }
            g2d.drawString(text, x, y);
        }
        g2d.dispose();
    }
}