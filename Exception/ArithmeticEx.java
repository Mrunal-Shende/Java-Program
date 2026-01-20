class ArithmeticEx
{
    public static void main(String[]args)
    {
        try
        {
            int a=10/0;
            int b=9;
            int c=8;
        }
    catch(ArithmeticException e)
    {
        System.out.println(e);
    }
    System.out.println("Handled Exception");
}
}
