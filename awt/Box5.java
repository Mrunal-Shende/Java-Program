import java.awt.*;
import java.awt.event.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.nio.file.WatchEvent;
public class Box5
{
    Box5()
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
            Label label =new Label();
            label.setBounds(30,300,300,30);
            f.add(label);
          
            c.addItemListener(new ItemListener()
            {
                public void itemStateChanged(ItemEvent e)
                {
                    label.setText("Male gender is:"+(e.getStateChange()==1?"checked":"unchecked"));
                }
            });
           
            c1.addItemListener(new ItemListener()
             {
                public void itemStateChanged(ItemEvent e)
                {
                    label.setText("Female gender is :"+(e.getStateChange()==1?"checked":"unchecked"));
                }
        });
        c2.addItemListener(new ItemListener()
        {
           public void itemStateChanged(ItemEvent e)
           {
               label.setText(" others is :"+(e.getStateChange()==1?"checked":"unchecked"));
           }
        });

    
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
        Box5 l=new Box5();
        }

    }
