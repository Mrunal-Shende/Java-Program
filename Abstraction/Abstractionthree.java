//practiseprogram

abstract class doremon
{
    abstract void cartoon();
}
class Shinchan extends doremon
{
    void cartoon()
    {
        System.out.println("nohara family");
    }
}
class Tomjerry extends doremon
{
    void cartoon()
    {
        System.out.println("nobi family");
    }
}
class Abstractionthree
{
    public static void main(String[]args)
    {
      
        doremon ref1=new Shinchan();
        doremon ref2=new Tomjerry();
        ref1.cartoon();
        ref2.cartoon();
    }
}