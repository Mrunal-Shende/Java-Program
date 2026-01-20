class NestedIf
{
    public static void main(String[]args)
    {
        int age=18;
        int weight=50;
        if(age>=18)
        {
            if(weight>=50)
            {
                System.out.println("you can donate blood");
            }
            else
            {
                System.out.println("you can't donate blood");
            }

        }
        else
        {
            System.out.println("Age is not Eligible");
        }
    }
}