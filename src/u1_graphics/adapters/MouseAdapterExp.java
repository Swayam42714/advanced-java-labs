package u1_graphics.adapters;
import java.awt.*;
import java.awt.event.MouseAdapter;

public class MouseAdapterExp extends MouseAdapter{
        Frame f;
        MouseAdapterExp(){
            f=new Frame("Mouse Adapter");
            f.addMouseListener(this);

            f.setSize(300,300);
            f.setLayout(null);
            f.setVisible(true);
        }

        public static void invoke(){
            new MouseAdapterExp();
        }
}
