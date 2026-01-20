public class Finally
{
    static void A()
    {
        try
        {
            System.out.println("inside A");
            throw new RuntimeException("demo");
        }
        finally
        {
            System.out.println("A's is finally");
        }
    }
    //this method is also called finally
    static void s()
    {
        try{
            System.out.println("inside s");
            return;
        }
        finally{
            System.out.println("S'sFinally");
        }
    }
    public static void main(String[]args)
    {
        try{
            A();
        }
        catch(Exception e)
        {
            System.out.println("Exception caught");
        }
        s();
    }
}