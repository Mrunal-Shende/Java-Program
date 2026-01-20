import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.event.*;
import java.awt.*;
public class allbutton

 {
    allbutton()
    

    {
		  JFrame fr=new JFrame();
		 
		  JLabel l=new JLabel("Name");
		 l.setBounds(30,50,300,50);
		  l.setForeground(Color.black);
		  l.setFont(new Font("Arial",Font.PLAIN,19));
		  fr.add(l);
		 
		  JTextField t=new JTextField();
		  t.setBounds(190,60,150,30);
		  t.setBorder(new LineBorder(Color.black,1));
		  fr.add(t);
		  
		  JLabel l1=new JLabel("Address");
		  l1.setBounds(30,100,300,50);
		  l1.setForeground(Color.black);
		  l1.setFont(new Font("Arial",Font.PLAIN,19));
		  fr.add(l1);
		  
		  JTextField t1=new JTextField();
		  t1.setBounds(190,110,150,30);
		  t1.setBorder(new LineBorder(Color.black,1));
		  fr.add(t1);
		  
		  JLabel label=new JLabel();
		  label.setBounds(40,150,100,30);
		  label.setForeground(Color.BLACK);
		  fr.add(label);
		  
		  JButton btn=new JButton("Add");
		  btn.setBounds(50,190,100,30);
		  btn.setBackground(Color.red);
		  btn.setForeground(Color.white);
		  fr.add(btn);
		  JButton mul=new JButton("skip");
		  mul.setBounds(150,190,100,30);
		  mul.setBackground(Color.black);
		  mul.setForeground(Color.WHITE);
		  fr.add(mul);
		  btn.addActionListener(new ActionListener()
          {
			@Override
			public void actionPerformed(ActionEvent e) 
            {
                String a1=t.getText();
                String a2=t1.getText();
                int b1=Integer.parseInt(a1);
                int b2=Integer.parseInt(a2);
                int c1=0;
                if(e.getSource()==btn)
                 {
                	c1=b1+b2;
                }
                String res=String.valueOf(c1);
                label.setText("Ans is:"+res);
			}
});
		  mul.addActionListener(new ActionListener()
          {
				 @Override
				public void actionPerformed(ActionEvent e) 
                {
	                String a1=t.getText();
	                String a2=t1.getText();
	                int b1=Integer.parseInt(a1);
	                int b2=Integer.parseInt(a2);
	                int c1=0;
	                if(e.getSource()==mul) 
                    {
	                	c1=b1*b2;
	                }
	                   String res=String.valueOf(c1);
	                label.setText("Ans is:"+res);
				}
			  }); 
              fr.setSize(500,500);
		  fr.setLayout(null);
		  fr.setVisible(true);   
          
          
}  
	
	   public static void main(String[] args)
        {
		allbutton obj=new allbutton();
        scrollbar obj=new scrollbar();

	}
}

