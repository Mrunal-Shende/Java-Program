//Deserialization
import java.io.*;  
class Depersist
{  
 public static void main(String args[])
   {  
        try{  
        //Creating stream to read the object  
         ObjectInputStream in=new ObjectInputStream(new FileInputStream("C:\\Users\\DELL\\OneDrive\\Desktop\\Serializ1.txt"));  
          Student s=(Student)in.readObject();  
         //printing the data of the serialized object  
          System.out.println(s.id+" "+s.name);  
          in.close();  //closing the stream  
          }
         catch(Exception e)
         {
               System.out.println(e);
          }  
 }
}