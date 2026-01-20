//practiseprogram
//overridding

class science
{
    void m()
        {
            System.out.println("Physics");
        }

}
class maths extends science
{
    void m()
    {
        System.out.println("Geometry");
    }
}
class overridding
{
    public static void main(String[]args)
    {
        science obj1=new science();
        obj1.m();
        maths obj2= new maths();
        obj2.m();
    }
}