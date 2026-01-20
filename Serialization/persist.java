//Serialization
import java.io.*;
class persist
{
    public static void main(String[]args)
    {
        try
        {
            //Creating th object
            Student s1=new Student(211,"janhavi");
            //creating stream and writing the object
            FileOutputStream fout=new FileOutputStream("C:\\Users\\DELL\\OneDrive\\Desktop\\Serializ.txt");
            ObjectOutputStream out=new ObjectOutputStream(fout);
            out.writeObject(s1);
            out.flush();
            //closing the stream
            out.close();
            System.out.println("success");
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}