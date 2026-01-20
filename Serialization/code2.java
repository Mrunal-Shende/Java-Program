//Serialization
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

public class code2
{
    public static void main(String []args)
    {
       try{
        code1 obj=new code1("Janhavi","Nagpur",30);
        FileOutputStream fout=new FileOutputStream("C:\\Users\\DELL\\OneDrive\\Desktop\\Serializ1.txt");
        ObjectOutputStream out=new ObjectOutputStream(fout);
        out.writeObject(obj);
        out.flush();
        out.close();
        System.out.println("Success");
       } 
       catch(Exception e)
       {
        System.out.println(e);
       }
    }
}