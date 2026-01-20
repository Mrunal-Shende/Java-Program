class Human
 {
    private int age;
    private String name;
    private long salary;

    public int getAge()
     {
        return age;
    }
    public void setAge(int a) 
    {
        age = a;
    }
    public String getName() 
    {
        return name;
    }
    public void setName(String n) 
    {
        name = n;
    }
    public long getSalary()
     {
        return salary;
    }
    public void setSalary(long s) 
    {
        salary = s;
    }
}
public class Encap 
{
    public static void main(String[] args) 
    {
        Human obj = new Human();
        obj.setAge(20);
        obj.setName("Mrunal");
        obj.setSalary(500000);
        System.out.println(obj.getName() + " " + obj.getAge() + " " + obj.getSalary());
    }
}
