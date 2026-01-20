import java.awt.*;
import java.awt.event.*;
class ComponantEx
{
public static void main (String args[])
	{
	Frame f=new Frame();
	f.setLayout(new FlowLayout());
	f.setVisible(true);
	f.setSize(500,500);
      	Button bt=new Button("Button");
	f.add(bt);
	Label l=new Label("Name");
	f.add(l);
	TextField tf=new TextField();
	f.add(tf);
	TextArea ta=new TextArea();
	f.add(ta);
	Choice ch=new Choice();
	ch.add("a");
	ch.add("b");
	ch.add("c");
	Checkbox cb=new Checkbox("Enable sound");
	f.add(cb);
	CheckboxGroup cbg=new CheckboxGroup();
	Checkbox cb1=new Checkbox("male",cbg,true);
	Checkbox cb2=new Checkbox("female",cbg,false);
	f.add(cb1);
	f.add(cb2);
	List l2=new List();
	l2.add("Mumbai");
	l2.add("Pune");
	l2.add("Amt");
	f.add(l2);
	}
}