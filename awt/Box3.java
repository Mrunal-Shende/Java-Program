//package desktop;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.nio.file.WatchEvent;
public class Box3
{
    Box3()
        {
            Frame f= new Frame();

            Label l1=new Label("Username");
            l1.setBounds(40,150,100,30);
            f.add(l1);
            TextField t1=new TextField();
            t1.setBounds(100,150,150,30);
            f.add(t1);
            Label l3=new Label("Password");
            l3.setBounds(40,200,100,30);
            f.add(l3);
            TextField t3=new TextField();
            t3.setBounds(100,200,150,30);
            f.add(t3);
            f.setSize(400,400);
            f.setTitle("AWT-Label");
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

            public static void main(String[]args)
            {
            Box3 l=new Box3();
            }
        }
    
