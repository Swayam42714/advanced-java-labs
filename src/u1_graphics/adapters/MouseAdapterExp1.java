package u1_graphics.adapters;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;

public class MouseAdapterExp1 extends MouseMotionAdapter{
    Frame f;
    MouseAdapterExp1(){
        f=new Frame("Mouse Adapter");
        f.addMouseMotionListener(this);

        f.setSize(300,300);
        f.setLayout(null);
        f.setVisible(true);
    }
    public void mouseDragged(MouseEvent e){
        Graphics g=f.getGraphics();
        g.setColor(Color.GREEN);
        g.fillOval(e.getX(),e.getY(),30,30);
    }
    public static void invoke(){
        new MouseAdapterExp1();
    }
}
