//StringAppend

class StringEx1
{
    public static void main(String[]args)
    {
        String a="Mrunal";      //StringLiterals
        System.out.println(a);
        System.out.println(a.length());
        System.out.println(a.toUpperCase());
        System.out.println(a.toLowerCase());

        String b=" is my Student";  
        String c= a+b;
        System.out.println(c); //1st way to concatinate
        System.out.println(a.concat(b));  //2nd way to concatinate

    }
}