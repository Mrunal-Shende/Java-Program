//polymorphism
//overridding

class aa
{
    void m()
    {
        System.out.println("Apples");
    }
}
class bb extends aa
{
    void m()
    {
        System.out.println("are");
    }
}
class cc extends aa
{
    void m()
    {
        System.out.println("red");
    }
}
class dispatch
{
public static void main(String[]args)
{
    aa ref=new aa();
    ref.m();
    bb ref1=new bb();
    ref1.m();
    cc ref2=new cc();
    ref2.m();
}
}
