//program of swapping with using third variable

import java.util.Scanner;
class Swap2
{
    public static void main(String[]arsg)
    {
        int a, b,c;
        System.out.println("Enter the element od a and b");
        Scanner sc=new Scanner(System.in);
        a=sc.nextInt();
        b=sc.nextInt();
        System.out.println("Before Swapping of element\n"+a+"\n"+b);
        c=a;
        a= b;
        b= c;
         System.out.println("After Swapping pf element\n"+a+"\n"+b);
    }
}