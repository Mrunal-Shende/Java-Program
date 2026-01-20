//Deserialization
import java.io.*;  
class code3
{  
 public static void main(String args[])
   {  
        try
        {  
         ObjectInputStream in=new ObjectInputStream(new FileInputStream("C:\\Users\\DELL\\OneDrive\\Desktop\\Serializ1.txt"));  
          code1 s=(code1)in.readObject();  
          System.out.println(s.name+" "+s.addr+""+s.age); 
          in.close();  
          }
         catch(Exception e)
         {
               System.out.println(e);
          }  
 }
}