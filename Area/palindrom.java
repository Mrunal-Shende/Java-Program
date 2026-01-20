
import java.util.Scanner;
class palindrom
{
    public static void main(String[]args)
    {
        int n,rev,sum=0,comp;
        System.out.println("Enter any number");
        Scanner ref=new Scanner(System.in);
        n=ref.nextInt();
        comp=n;
        while(n>0)
        {
            rev=n%10;
            sum=(sum*10)+rev;
            n=n/10;

        }
        System.out.print(sum);
        if(comp==sum)
        {
            System.out.println("number is palindrom");
        }
        else
        {
            System.out.println("number is not palindrom");
        }

        
    }
}