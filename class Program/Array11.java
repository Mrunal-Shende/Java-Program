//program of pass array in method

import java.util.Scanner;
class Array11
{
    public void array(int arr[])
    {
        
        for(int i=0;i<arr.length;i++)
        {
            System.out.println(arr[i]);
        }
    }
        
    public static void main(String[]args)
        {
            int n,j,i;
            System.out.println("Enter the  array size");
            Scanner sc=new Scanner(System.in);
            n=sc.nextInt();
            int arr[]=new int[n];   
            System.out.println("Enter the Element of array") ;  
            for(i=0;i<n;i++)
            {
                arr[i]=sc.nextInt();
            }
            System.out.println("Array is");
            Array1 ar=new Array1();
            ar.array(arr);

        }
 }
