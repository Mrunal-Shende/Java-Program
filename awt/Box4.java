import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.nio.file.WatchEvent;
public class Box4
{
    Box4()
        {
            Frame f= new Frame();

            Checkbox c= new Checkbox("Male");
            c.setBounds(30,100,60,40);
            f.add(c);
            Checkbox c1= new Checkbox("Female");
            c1.setBounds(30,140,80,40);
            f.add(c1);
            Checkbox c2= new Checkbox("others");
            c2.setBounds(30,180,100,40);
            f.add(c2);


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
            Box4 l=new Box4();
            }
    }
