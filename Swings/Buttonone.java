import javax.swing.*;
import java.awt.*;
public class Buttonone
 {
		   Buttonone()
		   {
		  JFrame fr=new JFrame();
		  JButton btn=new JButton("Submit");
		  btn.setBounds(100,50,300,50);
		  btn.setBackground(Color.blue);
		  btn.setForeground(Color.black);
		  btn.setFont(new Font("Arial",Font.PLAIN,30));
		  fr.add(btn);
		  fr.setSize(500,500);
		  fr.setLayout(null);
		  fr.setVisible(true); 
		   }
		   public static void main(String[] args)
		    {
		Buttonone obj=new Buttonone();
}
}