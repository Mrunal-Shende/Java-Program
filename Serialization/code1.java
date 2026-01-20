import java.io.Serializable;
public class code1 implements Serializable
{
    String name;
    String addr;
    int age;

    public code1(String name,String addr,int age)
    {
        this.name=name;
        this.addr=addr;
        this.age=age;
    }
}