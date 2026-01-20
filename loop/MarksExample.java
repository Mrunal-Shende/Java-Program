class MarksExample
{
    public static void main(String[]args)
    {
        int marks;
        marks=66;
        if(marks<=40)
        {
            System.out.println("you are fail");
        }
        else if((marks>=40) && (marks<=60))
        {
            System.out.println("you are good");
        }
        else if((marks>=60) && (marks<=80))
        {
            System.out.println("you are Better");
        }
        else if((marks>=80) && (marks<=100))
        {
            System.out.println("you are Best");
        }
    }
}