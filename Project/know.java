import javax.swing.*;
import java.awt.event.*;

class know implements ActionListener
{
    JLabel j;
    JRadioButton rb1,rb2,rb3,r4,r5;
    JCheckBox c1,c2,c3,c4,c5;  
    JFrame f; 
    JTextArea area;   
    JButton b1;
    know()
    {
        f=new JFrame();
        JScrollBar s=new JScrollBar();  
        s.setBounds(1400,20, 40,750);
        s.getBackground()  ;
        f.add(s);  

        j=new JLabel("CHOOSE  GENDER :");
        j.setBounds(40,5,200,80);
        f.add(j);

        rb1=new JRadioButton("Male");    
        rb1.setBounds(80,60,100,30);      
        rb2=new JRadioButton("Female");     
        rb2.setBounds(80,100,100,30);  
        ButtonGroup bg=new ButtonGroup();    
        bg.add(rb1);
        bg.add(rb2);  
        bg.add(rb3);
        f.add(rb1);f.add(rb2);f.add(rb3);

        j=new JLabel("CHOOSE  LANGUAGE : " );
        j.setBounds(40,190,200,80);
        f.add(j);
        final JLabel label = new JLabel();          
        label.setHorizontalAlignment(JLabel.CENTER);  
        label.setSize(400,100);  



        String languages[]={"C","C++","C#","Java","PHP","HTML","CSS","Javascript"};        
        final JComboBox cb=new JComboBox(languages);    
        cb.setBounds(90, 250,90,20); 
        f.add(cb);

        j=new JLabel("CHOOSE  COLOR :");
        j.setBounds(40,265,200,80);
        f.add(j);

        c1=new JCheckBox("SKY BLUE");
        c1.setBounds(100,310,200,40);
        c2=new JCheckBox("BLUE ");
        c2.setBounds(100,350,200,40);
        c3=new JCheckBox("DARK BLUE");
        c3.setBounds(100,400,200,40);
        c4=new JCheckBox("LIGHT BLUE ");
        c4.setBounds(100,450,200,40);
        c5=new JCheckBox("WATER BLUE");
        c5.setBounds(100,500,200,40);

        f.add(c1);f.add(c2);f.add(c3);f.add(c4);f.add(c5);

        
        r4=new JRadioButton("I ACCEPT CONDITION");    
        r4.setBounds(40,560,400,30);      
        r5=new JRadioButton("I  DON'T  ACCEPT CONDITION");     
        r5.setBounds(40,610,400,30);    
        ButtonGroup g=new ButtonGroup();    
        g.add(r4);
        g.add(r5);  
        f.add(r4);f.add(r5);

        j=new JLabel("THOUGHT: ");
        j.setBounds(180,665,200,80);
        f.add(j);


        area=new JTextArea();  
        area.setBounds(250,680,900,50);  
        f.add(area);

        final JTextField tf=new JTextField();  
        tf.setBounds(50,50, 150,20);  

        JButton b1 = new JButton("SUBMIT");
		b1.setBounds(550, 750, 200, 30);
		f.add(b1);




         f.setSize(300,300);    
         f.setLayout(null);    
         f.setVisible(true);    
    }

    public void actionPerformed(ActionEvent e)
    {
     
        String text=area.getText();


        b1.setText("Welcome to Javatpoint.");
    }
    
    
    public static void main(String[] args) 
    {
         new    know();
            }
}  
        


  
