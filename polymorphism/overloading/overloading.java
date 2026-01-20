//polimorphism
//overloading

class fruit
{
    void juice()
    {
    System.out.println("fruits");
    }
}
class mango extends fruit
{
    void juice()
    {
    System.out.println("mangoes are yellow");
    }
}
class orange extends fruit
{
    void juice()
    {
    System.out.println("oranges are orange");
    }
}

class overloading
{
    public static void main(String[]args)
{
        fruit ref=new fruit();
        mango r =new mango();
        orange r1=new orange();
        ref.juice();
        r.juice();
        r1.juice();
}
    
}
