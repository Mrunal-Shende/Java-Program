//Single inheritance

class Employee   //super class
{
    float salary =60000;
}
class Programmer extends Employee
{
    int bonus =1000;
    public static void main(String[]args)
    {
        Employee ref=new Employee();
        Programmer r=new Programmer();
        System.out.println(ref.salary);
        System.out.println(r.bonus);
    }
}