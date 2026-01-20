import java.util.Scanner;
class Square
{
    public static void main(String[]args)
    {
        int s;
        System.out.println("Enter the Number");
        Scanner ref=new Scanner(System.in);
        s=ref.nextInt();
        
        int area=s*s;
        System.out.println("Area of Square "+ area);


    }
}