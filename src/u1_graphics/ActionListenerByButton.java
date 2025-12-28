package u1_graphics;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ActionListenerByButton {
    public static void Run(){
        JFrame frame = new JFrame();
        frame.setSize(1000,1000);

        JButton button1=new JButton("Red");
        JButton button2=new JButton("Green");
        JButton button3=new JButton("Blue");

        button1.setSize(100, 100);
        button2.setSize(100, 100);
        button3.setSize(100, 100);

        button1.setLocation(100,100);
        button2.setLocation(200,100);
        button3.setLocation(300,100);

        button1.setBackground(Color.red);
        button2.setBackground(Color.green);
        button3.setBackground(Color.blue);


        JLabel label = new JLabel("New Class");

        JPanel panel = new JPanel();
        button1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                panel.setBackground(Color.red);
                ImageIcon image = new ImageIcon("src/resources/camel.jpg");
            }
        });
        button2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                panel.setBackground(Color.green);
            }
        });
        button3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                panel.setBackground(Color.blue);
            }
        });

        panel.add(label);
        panel.add(button1);
        panel.add(button2);
        panel.add(button3);
        frame.add(panel);
        frame.setVisible(true);
    }
}
