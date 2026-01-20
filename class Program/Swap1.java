//program of swapping number without using third variable

import java.util.Scanner;
class Swap1
{
    public static void main(String[]args)
    {
        int a,b;
        System.out.println("Enter the element of a and b");
        Scanner sc=new Scanner(System.in);
        a= sc.nextInt();
        b=sc.nextInt();
        System.out.println("Before Swapping of element\n"+a+"\n"+b);
        a=a+b;
        b=a-b;
        a=a-b;
        System.out.println("After Swapping of element\n"+a+"\n"+b);


    }
}