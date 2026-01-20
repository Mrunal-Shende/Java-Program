import java.awt.*;
import java.awt.event.MouseMotionListener;
import java.event.awt.*;

public class MouseEventEx implements MouseListener
{
    Staic TextField tf1;
    public void MouseClicked(MouseEvent e)
    {
        tf1.setText("Mouse Clicked");
    }
    
}
public static void main(String[]args)
{
    Frame fm=new Frame();
    fm.setLayout(new FlowLayout());
    fm.setSize(1000,1000);
    fm.setVisible(True);
    TextField tf1=new TextField();
    fm.add(tf1);
}

