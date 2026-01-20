//Constructor

class parameter     //parameterized Constructor
{
    int x;
    String name;
    parameter(int y,String name)
    {
        x=y;
        name=name;
    }
    public static void main(String[]args)
    {
        parameter r=new parameter(9,"mrunal");
        System.out.println(r.x+" "+r.name);
    
    }
}