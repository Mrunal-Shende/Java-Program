//polymorphism
//overloading

class polymorphism1
{
    static int polymorphism1(int a,int b)
    {
        return a+b;
//System.out.println(a+b);
    }
    static double polymorphism1(double c,double d)
    {
        return c*d;
    }

    public static void main(String[]args)
    { 
        polymorphism1 ref=new polymorphism1();
      

       System.out.println(polymorphism1 (20,50));
       System.out.println(polymorphism1(5.5,6.5));

    
}
}

    
    