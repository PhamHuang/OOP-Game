import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.*;

public class Board extends JPanel {

    private static final long serialVersionUID = 490905409104883233L;
    
    public Board() {
        
        setPreferredSize(new Dimension(400,600));
        setBackground(new Color(232, 232,232));


    }
}
