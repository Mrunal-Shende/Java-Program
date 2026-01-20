import java.util.Scanner;
class whileuser
{
    public static void main(String[]args)
    {
        int i=1, n; //initialize
        System.out.println("Enter the value");
        Scanner ref=new Scanner(System.in);
        n=ref.nextInt();
        while(i<=n) //condition
    {
        System.out.println(i); //increment
        i=i+1;
    }
    }
}