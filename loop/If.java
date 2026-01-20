import java.util.Scanner;
class If
{
    public static void main(String[]args)
    {
        int age;
        System.out.println("Enter age");
        Scanner r=new Scanner(System.in);
        age=r.nextInt();
        if(age>=18)
        {
            System.out.println("you Can Vote");
        }
        else
        {
                System.out.println("you can't vote");

        }
     }
        
 }
