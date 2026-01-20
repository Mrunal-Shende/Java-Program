public class final2 
{
    public static void main(String[] args) 
    {
        int a=10;   //non final variable
        final int b=6;      //final variable
        a++;        //modifying the non final variable"allowed
        System.out.println(a);
        //modifying the final variablr:immediately gives compiler time error

        //b++(error because it have the final keyword so it can't be change);
        System.out.println(b);      //but it can be print

}

}