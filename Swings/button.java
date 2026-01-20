//Java program to create three buttons with caption OK, SUBMIT, CANCEL
import javax.swing.*;    //for closing box
import java.awt.*;

class button
{
	button()
	{
		JFrame f = new JFrame();
       JButton b1 = new JButton("OK");// Button 1 created OK button
		b1.setBounds(100, 50, 300, 50);
		f.add(b1);
       Button b2 = new Button("SUBMIT");// Button 2 created Submit button
		b2.setBounds(100, 100, 50, 50);
		f.add(b2);
		JButton b3 = new JButton("CANCEL");// Button 3 created Cancel button
		b3.setBounds(100, 150, 80, 50);
		f.add(b3);
        f.setSize(500, 500);
		f.setLayout(null);
		f.setVisible(true);
	}
	public static void main(String []args) 
	{
		 new button();
	 }
}
