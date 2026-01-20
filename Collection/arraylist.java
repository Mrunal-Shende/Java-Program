//List

import java.util.ArrayList;
class arraylist
{
    public static void main(String[]args)
    {
        ArrayList r=new ArrayList();
        r.add("brain");
        r.add("heart");
        r.add("lungs");
        
        ArrayList Student =new ArrayList();
        Student.add("eyes");
        Student.add("hand");
        Student.add("nose");
        Student.addAll(r);
        System.out.println(Student);
        
        Student.remove("eyes");  //for removeval
        System.out.println(Student);

        Student.get(3);
        System.out.println(r.get(2));   //for index finding

    }
}