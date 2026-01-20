class Array2
{
    public static void main(String[]args)
    {
        String books[]={"history","science","civics","maths","geography"} ;
        System.out.println(books[4]);
        System.out.println(books[3]);
        System.out.println(books[2]);

        books[2]="python";
        System.out.println(books[2]);
        System.out.println (books.length);
       
        
        for(int i=0;i<books.length;i++)
        {
            System.out.println(books[i]);
        }

   }
}