public class stringbuilderinsert 
{
    public static void main(String[] args) 
    {
        StringBuilder k=new StringBuilder("hello java");
        k.insert(6, "python");
        System.out.println(k);

        StringBuilder l=new StringBuilder("hello java");
        l.insert(0, "people");
        System.out.println(l);
    }
}