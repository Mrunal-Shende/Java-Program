import java.io.FileOutputStream;
public class output1
{
    public static void main(String[]args)
    {
        try{
            FileOutputStream fout=new FileOutputStream("C:\\Users\\DELL\\OneDrive\\Desktop\\Mrunal.txt");
            String M="i like to do java programming\n";
            String M1="i also like to read";
            byte [] b=M.getBytes();
            byte [] b1=M1.getBytes();
            fout.write(b);
            fout.write(b1);
            fout.close();
        }
        catch(Exception e)
        {
            System.err.println(e);
        }
        System.out.println("Success");
    }
}