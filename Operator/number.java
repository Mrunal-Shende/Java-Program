//Addition of n number

import java.util.Scanner;
class number
{
    public static void main(String[]args)
    {
        int n,sum=0,rem;
        System.out.println("Enter the number");
        Scanner r=new Scanner(System.in);
        n=r.nextInt();
        while(n>0)
        {
            rem=n%10;
            sum=rem+sum;
            n=n/10;
        }

        System.out.println("sum of digit  "+sum);
    }
}