package u1_graphics;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RadioButton {
    public static void Run() {
        JFrame frame = new JFrame("Main Frame");
        frame.setSize(1000,1000);
        JPanel panel = new JPanel();
        JCheckBox bold = new JCheckBox("Bold");
        JCheckBox italic = new JCheckBox("Italic");
        JLabel label = new JLabel("Text Here");

        ActionListener actionListener = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int mode = 0;
                if(bold.isSelected()){
                    mode+=Font.BOLD;
                }
                if(italic.isSelected()){
                    mode+=Font.ITALIC;
                }
                label.setFont(new Font(Font.SERIF,mode,40));
            }
        };

        bold.setSelected(true);
        bold.addActionListener(actionListener);
        italic.addActionListener(actionListener);

        panel.add(label);
        panel.add(bold);
        panel.add(italic);
        frame.add(panel);
        frame.setVisible(true);
    }
}
