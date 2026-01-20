//program to add all awt component

import java.awt.*;
class Comp11
{
    public static void main(String []args)
    {
        Frame fm=new Frame();
        fm.setLayout( new FlowLayout());
        fm.setSize(400,400);
        fm.setVisible(true);

        Label l1=new Label("Form");
        fm.add(l1);
        l1.setBounds(20,30,40,50);
    

        Label l2= new Label(" Enter your name");
        fm.add(l2);
        l2.setBounds(40,50,60,70);
        
        Textfield tf= new Textfield(20);
        fm.add(tf);
        tf.setBounds(200,300,400,500);
        
        Menubar mbar=new Menubar();
        MenuItem mitem= new MenuItem("File");
        Menubar.add(mitem);
        mbar.add(mitem);
        fm.setMenubar(mbar);

        Checkbox c1= new Checkbox("Math");
        fm.add(c1);
        c1.setBounds(300,400,500,600);

        Checkboxgroup cg= new Checkboxgroup();
        Checkboxgroup cg1= new Checkboxgroup("Male",cg,true);
        Checkboxgroup cg2= new Checkboxgroup("Female",cg,false);
        fm.add(cg1);
        fm.add(cg2);
        cg1.setBounds(30,40,50,60);
        cg2.setBounds(30,40,50,60);

        Choice ch= new Choice();
        ch.add("India");
        ch.add("US");
        fm.add(ch);
        ch.setBounds(20,30,40,50);

        Button b1= new Button("Submit");
        b1.setBounds(400,500,500,400);
        fm.add(b1);

    }
}