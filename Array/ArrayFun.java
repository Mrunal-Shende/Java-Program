//print Array in Method


import java.util.*;
class ArrayFun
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
    int n,i;
    System.out.println("Enter the size of array");
    Scanner sc=new Scanner(System.in);
    n=sc.nextInt();
    int arr[]=new int[n];
    System.out.println("Enter the element of array");
    for(i=0;i<n;i++)
    {
        arr[i]=sc.nextInt();
    }
    System.out.println("Array is");
    ArrayFun ar=new ArrayFun();
    ar.array(arr);
}
}

