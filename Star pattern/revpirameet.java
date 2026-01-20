class revpirameet
{
    public static void main(String[]args)
    {
        int i,j;
        for(i=6;i>=1;i--)
        {
            for(j=1;j<i;j++)
            {
                System.out.print(" ");
            }
            for(j=i;j<=6;j++)
            {
                System.out.print(j+" ");
            }
            System.out.println();

        }
    }
}