import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.*;
import com.formdev.flatlaf.FlatLightLaf;

public class Board extends JPanel {

    private static final long serialVersionUID = 490905409104883233L;
    private String[] texts = {"RESUME", "NEW START", "SETTING"};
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
            case "NEW START":

                break;
            case "SETTING":
               openSettingWindow();
                break;
        }
    }
    //Mở cửa sổ Setting
    private void openSettingWindow(){
        try {
            UIManager.setLookAndFeel(new FlatLightLaf());
        } catch (Exception e){
            e.printStackTrace();
        }

        JFrame frame = new JFrame("SETTING");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(200,300);
        frame.setLayout(new BorderLayout());

        JPanel panelDoHoa = new JPanel();
        panelDoHoa.setBorder(BorderFactory.createTitledBorder("Đồ hoạ"));
        panelDoHoa.setLayout(new FlowLayout(FlowLayout.CENTER),20,10);

        JRadioButton thap = new JRadioButton("Thấp");
        JRadioButton trungbinh = new JRadioButton("Trung Bình");
        JRadioButton cao = new JRadioButton("Cao", true);

        ButtonGroup group = new ButtonGroup();
        group.add(thap);
        group.add(trungbinh);
        group.add(cao);

        panelDoHoa.add(thap);
        panelDoHoa.add(trungbinh);
        panelDoHoa.add(cao);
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