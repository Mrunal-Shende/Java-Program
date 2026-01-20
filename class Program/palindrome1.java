//program to check palindrome or not

import java.util.Scanner;
class palindrome1
{
    public static void main(String[]args)
    {
        int r,temp,sum=0,n;
        System.out.println("Enter the element");
        Scanner sc=new Scanner(System.in);
        n=sc.nextInt();
        temp=n;
        while(n>0)
        {
            r=n%10;
            sum=(sum*10)+r;
            n=n/10;
        }
        if(temp==sum)
        System.out.println("palindrome");
        else
        System.out.println("not palindrome");
    }
}