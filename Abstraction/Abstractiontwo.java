//abstraction

abstract class oppo
{
    abstract void mobile();
}
class vivo extends oppo
{
    void mobile()
    {
        System.out.println("china model");
    }
}
class samsumg extends oppo
{
    void mobile()
    {
        System.out.println("indian model");
    }
}
class Abstractiontwo
{
    public static void main(String[]args)
    {
        oppo ref1=new vivo();
        oppo ref2= new samsumg();
        ref1.mobile();
        ref2.mobile();

    }
}