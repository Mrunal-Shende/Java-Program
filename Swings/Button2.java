// Java Swing Program to Add Checkbox in the Frame
import java.awt.*;
import javax.swing.*;
class Button2 
{
	Button2()
	{
        JFrame f = new JFrame();
         Label l1 = new Label("Select your whether");
        l1.setBounds(100, 50, 120, 80);
		f.add(l1);
		Checkbox c2 = new Checkbox("Summer");// CheckBox created
		c2.setBounds(100, 110, 180, 50);
		f.add(c2);
		Checkbox c3 = new Checkbox("Winter");// CheckBox created
		c3.setBounds(100, 150, 180, 50);
		f.add(c3);
		Checkbox c4 = new Checkbox("Mansoon");// CheckBox created
		c4.setBounds(100, 190, 180, 50);
		f.add(c4);
		Button b=new Button("Submit");
		b.setBounds(100,300,180,50);
		b.setBackground(Color.black);
		b.setForeground(Color.WHITE);
		f.add(b);
        f.setSize(500, 500);
		f.setLayout(null);
		f.setVisible(true);
	}	
    public static void main(String args[])
	 { 
		new Button2();
	 }
}
