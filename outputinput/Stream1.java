import java.io.*;
public class Stream1
{
public static void main(String[]args)
{
    try{
        File r= new File("C:\\Users\\DELL\\OneDrive\\Desktop\\Mrunal.txt");
        if (r.createNewFile())
        {
            System.out.println("File"+r.getName()+"created successfully");

        }
        else{
            System.out.println("file already exist");
        }
    }
    catch(Exception e)
    {
        System.out.println(e);
    }
}
}