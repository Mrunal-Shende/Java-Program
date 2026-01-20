//Throws Input and Output Exception

import java.io.*;

class Excep1
{
    static void fun1() throws IOException      
    {
        System.out.println("Connection lost");
        throw new  IOException("i m enojiying");
       
    }
    public static void main(String[] args)
    {
            // Except1 r=new Excep1();
            // r.fun1();
        try
        {
            fun1();

        }
        catch(IOException e)
        {
            System.out.println(e);
        }
        System.out.println("Handled Exception");
    }
}
