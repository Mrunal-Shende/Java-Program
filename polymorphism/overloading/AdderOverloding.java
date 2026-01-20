class AdderOverloding{  
    void add()
      {
        int a=10,b=20,c;
        c=a+b;
        System.out.println(c);
    }
    void add(int x, double y,double z)
    {   double c;
        c=x*y*z;
    System.out.println(c);
    }  
    void add(int x,double y)
    {
        double c;
        c=x+y;
        System.out.println(c);
    }  
     
public static void main(String[] args)
{  AdderOverloding ref=new AdderOverloding();
    ref.add();
    ref.add(4,7,5.5);
}} 
