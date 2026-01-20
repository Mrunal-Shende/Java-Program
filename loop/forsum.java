import java.util.Scanner;
class forsum
{
    public static void main(String[]args)
    {
        int i,sum=1,n;
        System.out.println("Enter the value");
        Scanner ref=new Scanner(System.in);
        n=ref.nextInt();
        for(i=1;i<=n;i++)
        {
            sum=sum+i;
        }
        System.out.println("Addition   "+ sum);
    }
}