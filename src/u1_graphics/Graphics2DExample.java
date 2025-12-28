package u1_graphics;

import javax.swing.*;
import java.awt.*;

public class Graphics2DExample extends JPanel
{

    static GraphicsConfiguration gc;
    static Toolkit kit = Toolkit.getDefaultToolkit();
    static Dimension screenSize=kit.getScreenSize();
    public static void invoke(){
        JFrame frame = new JFrame(gc);
        frame.setTitle("Welcome to Advance Java Programming");
        frame.setSize(screenSize.width / 2, screenSize.height / 2);
        frame.setLocation(screenSize.width / 4, screenSize.height / 4);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                // Get panel width and height
                int panelWidth = getWidth();
                int panelHeight = getHeight();

                // Rectangle dimensions
                int rectWidth = 300;
                int rectHeight = 150;

                int rectX = (screenSize.width - rectWidth) / 2 - frame.getX();
                int rectY = (screenSize.height - rectHeight) / 2 - frame.getY();

                // Compute center position
//                int rectX = (panelWidth - rectWidth) / 2;
//                int rectY = (panelHeight - rectHeight) / 2;

                // Draw rectangle
                g.setColor(Color.WHITE);
                g.fillRect(rectX, rectY, rectWidth, rectHeight);

                // Draw border
                g.setColor(Color.BLACK);
                g.drawRect(rectX, rectY, rectWidth, rectHeight);

                // Draw circle inside rectangle
                int circleDiameter = 100;
                int circleX = rectX + (rectWidth - circleDiameter) / 2;
                int circleY = rectY + (rectHeight - circleDiameter) / 2;

                g.setColor(Color.RED);
                g.fillOval(circleX, circleY, circleDiameter, circleDiameter);
                g.setColor(Color.BLACK);
                g.drawOval(circleX, circleY, circleDiameter, circleDiameter);
            }
        };

        panel.setBackground(Color.BLACK); // Gray frame background
        frame.add(panel);
        frame.setVisible(true);
}
}
