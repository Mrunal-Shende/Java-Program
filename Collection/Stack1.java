import java.util.*;
class Stack1
{
    public static void main(String[]args)
    {
        
        Stack s1= new Stack();
        s1.push("hot");
        s1.push("day");
        s1.push("hot");
        s1.push("brew");
        System.out.println(s1);      
       
        Stack s2= new Stack();
        s2.push("give");
        s2.push("days");
       System.out.println(s2);   
      
       s2.pop();
       System.out.println(s2);
      
       s2.empty();
       System.out.println(s2.empty());
    }
}