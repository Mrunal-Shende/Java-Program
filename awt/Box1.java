import java.awt.*;
public class Box1 extends Frame
{
    public Box1()
        {
            Button b=new Button("Apply");
            b.setBounds(30,40,150,60);
            add(b);
            setSize(400,500);
            setTitle("AWT-Button");
            setLayout(null);
            setVisible(true);
        }
     public static void main(String[] args)
         {
            Box1 l=new Box1();      
         }
}