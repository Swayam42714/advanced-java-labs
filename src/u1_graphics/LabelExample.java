package u1_graphics;
import javax.swing.*;

public class LabelExample {
    public static void LabelExp(){
        JFrame frame= new JFrame("Image View");
        frame.setSize(1000,1000);
        //frame.setLocationRelativeTo(null);
        ImageIcon imageIcon = new ImageIcon(LabelExample.class.getResource("../resources/camel.jpg"));
        JLabel label = new JLabel(imageIcon);
        frame.add(label);
        frame.setVisible(true);
    }
}
