import java.util.Scanner;
class foreven
{
    public static void main(String[]args)
    {
        int i,n;
        System.out.println("Enter the value");
        Scanner ref=new Scanner(System.in);
        n=ref.nextInt();
        for(i=1;i<=n;i=i+2)
        {
        System.out.println(i);
        }
    }
}