public class finally3
 {
    public static void main(String[] args)
     {
        int k=44;
        try{
            System.out.println("In try block");
            int z=k/44;
        }
        catch(ArithmeticException e)
        {
            System.out.println( "In catch block");
            System.out.println("Dividing by zero but caught");
        }
        finally
        {
            System.out.println("success");
      }
}

}