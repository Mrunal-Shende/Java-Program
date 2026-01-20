interface Book
{
    public void read();
}
public class Lambda12
{
    public static void main(String[]args)
    {
        String a="java book contain OOp's concept";
        Book b=()->
        {
            System.out.println("Message"+a);
        };
        b.read();
    }
}