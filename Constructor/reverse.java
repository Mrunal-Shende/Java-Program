// Reverse Number

import java.util.Scanner;
class Reverse
{
    public static void main(String[]args)
    {
        int i,rev=0;
        System.out.println("Enter any number");
        Scanner ref=new Scanner(System.in);
        i=ref.nextInt();
        while(i>0)
        {
            rev=i%10;
            System.out.print(rev);
             i=i/10;
        }
        
    }
}