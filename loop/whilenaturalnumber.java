//Addition of n natural number

import java.util.Scanner;
class whilenaturalnumber
{ 
    public static void main(String[]args)
    {
        int i=1,n,add=0;
        System.out.println("Enter the number");
        Scanner ref=new Scanner(System.in);
        n=ref.nextInt();
        while(i<=n)
        {
            add=add+i;
            i++;
            System.out.println("Addition   "+add);

        }
        

    }
}