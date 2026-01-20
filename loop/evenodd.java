import java.util.Scanner;
class evenodd
{
    public static void main(String[]args)
    {
        int num;
        System.out.println("Enter any number");
        Scanner r=new Scanner(System.in);
        num=r.nextInt();
        if(num%2==0)
        {
            System.out.println("number is even");
        }
        else
        {
            System.out.println("number is odd");
        }
    }
}