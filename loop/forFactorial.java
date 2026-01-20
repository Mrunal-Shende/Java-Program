import java.util.Scanner;
class forFactorial
{
    public static void main(String[]args)
    {
        int i,fact=1,n;
        System.out.println("Enter the value");
        Scanner ref=new Scanner(System.in);
        n=ref.nextInt();
        for(i=1;i<=n;i++)
        {
            fact=fact*i;
        }
        System.out.println("factorial  "+ fact);
    }
}