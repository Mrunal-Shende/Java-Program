class Throw1
{
    public static void main(String[]args) 
    {
        for(int i=1;i<=10;i++)
        {     
        try{
            System.out.println(i);
            Thread.sleep(1000);   //interrutedException
        }

        catch(InterruptedException e)
        {
        System.out.println(e);
        }
        System.out.println("code executed");
    }
}
}