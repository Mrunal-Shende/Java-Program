//Throw Input and Output Exception

import java.io.*;
class Throwtwo
{
    void fun() throws IOException
    {
        System.out.println("Getting Error");
        throw new IOException("Error Handling");
    }
}
class Throw3
{
    public static void main(String[]args)
    {
        try
        {
            Throwtwo r=new Throwtwo();
            r.fun();
        }
        catch(IOException e)
        {
            System.out.println(e);
        }
        System.out.println("Successfull");
    }
}