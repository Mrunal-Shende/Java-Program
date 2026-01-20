class Mrun
{
    static int b=30; //static variable
    int c=40; //instance variable
    public static void main(String [] args)
    {
        int a=20;//local variable
        Mrun ref=new Mrun();
        System.out.println(ref.c);
        System.out.println(b);
        System.out.println(a);

    
    }
}
