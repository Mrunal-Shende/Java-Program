//method

class addition
{
  
    void add()
    {
        int a,b,c;
        a=10;b=20;c=a+b;
        System.out.println(c);
    }
    void add (int a,int b)
    {
        int c;
        c=a+b;
        System.out.println(c);
    }
    void add (int a,double b)
    {
        double c;
        c=a+b;
        System.out.println(c);
    }

    public static void main(String[]args)
    {
        addition r=new addition();
        r.add();
        r.add(10,50);
        r.add(10,5.5);

    }
}