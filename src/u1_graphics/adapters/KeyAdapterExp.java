package u1_graphics.adapters;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyAdapterExp extends KeyAdapter {
    Label I;
    TextArea area;
    Frame f;
    KeyAdapterExp(){
        f=new Frame("Key Adapter");
        I=new Label();
        I.setBounds(20,50,200,20);
        area=new TextArea();
        area.setBounds(20,80,300,300);
        area.addKeyListener(this);

        f.add(I);
        f.add(area);
        f.setSize(1000,1000);
        f.setLayout(null);
        f.setVisible(true);
    }
public void keyReleased(KeyEvent e){
        String text=area.getText();
        String words[]=text.split("\\s");
        I.setText("Words: "+words.length+"Characters: "+text.length());
}
public static void invoke(){
        new KeyAdapterExp();
}
}
