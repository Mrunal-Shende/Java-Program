import StudentInfo.StudentInformation;
import java.util.Scanner;
class form
{
    public static void main(String[]args)
    {
    
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the name");
        String name=sc.nextInt();
        System.out.println("Enter the rollno");
        int rollnp=sc.nextInt();
        StudentInformation s=new StudentInformation(name, rollno);
        n.display();
    }
}