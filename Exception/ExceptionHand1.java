import java.io.IOException;
class Throw2
{
    void method() throws IOException
    {
        throw new IOException ("Occured Error");   //inputOutput Exception
    }
    
}
public class ExceptionHand1
{
        public static void main(String[]args)
        {
            try
            {
            Throwtwo obj=new Throwtwo();
            obj.method();
            }

            catch(IOException e)
            {
            System.out.println("Handled Exception");
            }

        }
}