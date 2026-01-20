//constructor

class Copyconst            //Copy Constructor
{
    int a;int b;String c;
    Copyconst()
        {
            String c="java";
            a=10;
            b=20;
            System.out.println(a+" "+b+" "+c);
        }
        Copyconst (Copyconst ref)
        {    
            a=ref.a;
            b=ref.b;
            c=ref.c;
            System.out.println(a+" "+b+" "+c);
        }
        public static void main(String[]args)
        {
            Copyconst r=new Copyconst();
        }
    
}