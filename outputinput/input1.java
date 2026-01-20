import java.io.FileInputStream;
public class input1
{
    public static void main(String[]args)
    {
        try{
            FileInputStream fin =new FileInputStream("C:\\Users\\DELL\\OneDrive\\Desktop\\Mrunal.txt");
            int i=0;
            while((i=fin.read())!=-1)
            {
                System.out.print((char)i);
            }
            fin.close();
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}