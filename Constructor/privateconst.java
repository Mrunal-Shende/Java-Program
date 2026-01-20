//Constructor

class privateconst  //private constructor
{
    int a;int b;
    private privateconst()
    {
        a=10;
        b=20;
        System.out.println(a+" "+b);
    }
    public static void main(String[]args)
    {
        privateconst ref=new privateconst();
        
    }
}