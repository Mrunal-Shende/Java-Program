
import java.util.Scanner;
class dowhilenaturalnumber
{ 
    public static void main(String[]args)
    {
        int i=1,n,add=0;
        System.out.println("Enter the number");
        Scanner ref=new Scanner(System.in);
        n=ref.nextInt();
         do 
         {
             add=add+i;
             i++;
             System.out.println("Addition   "+add);
            }
             while(i<=n);

        

    }
}