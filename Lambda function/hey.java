interface Test2
{
    void print(Integer p);
}
class hey{
    static void fun(Test2 t, Integer p)
    {
        t.print(p);
    }
    public static void main(String[]args)
    {
        fun(p -> System.out.println(p), 10);
    }
}