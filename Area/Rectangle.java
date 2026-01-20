import java.util.Scanner;
class Rectangle
{
    public static void main(String[]args)
    {
        int l,b;
        System.out.println("Enter the Number");
        Scanner ref=new Scanner(System.in);
        l=ref.nextInt();
        b=ref.nextInt();
        int area=l*b;
        System.out.println("Area of Rectangle  "+ area);


    }
}