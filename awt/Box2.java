import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.nio.file.WatchEvent;

public class Box2
{
    Box2()
        {
            Frame f=new Frame("hello frame");
            Button b=new Button("Apply");
            b.setBounds(30,40,150,60);
            f.add(b);
            f.setSize(400,500);
            f.setTitle("AWT-Button");
            f.setLayout(null);
            f.setVisible(true);
            f.addWindowListener(new WindowAdapter()
            {
            @Override

            public void windowClosing(WindowEvent e)
            {
            f.dispose();
            }
        });
        }
        public static void main(String[]args){
        Box2 obj=new Box2();
        }
 }
    

