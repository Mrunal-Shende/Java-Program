import java.util.Scanner;
class Marks
{
    public static void main(String[]args)
    {
        int marks;
        marks=77;
        if (marks<=40)
        {
            System.out.println("you are Average");
        }
        else if(marks<=60)
        {
            System.out.println("you are pass");
        }
        else if(marks>=90)
        {
            System.out.println("you are topper");
        }
        else 
        {
            System.out.println("you are fail");
        }
    }
}