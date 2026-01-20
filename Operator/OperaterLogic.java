import java.util.Scanner;

class OperaterLogic
{
    public static void main(String[]args)
    {
        int a,b;
        System.out.println("Enter two number");
        Scanner obj= new Scanner(System.in);
        a= obj.nextInt();
        b= obj.nextInt();
        System.out.println("True/False   "+ (a>b));
    
    }
}