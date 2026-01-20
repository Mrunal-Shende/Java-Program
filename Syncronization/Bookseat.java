//its the process by which we control the accessability of multithreads to a perticular shared resources

class Bookseat
{
    int total_seats = 10;
    synchronized void bookseats(int seats)
    {
        if (total_seats >= seats)
        {
            System.out.println("seats booked successfully");
            total_seats=total_seats-seats;
            System.out.println("seats left"+ total_seats);
        }
    
    else 
    {
        System.out.println("seat cannot be looked");
        System.out.println("seats left"+total_seats);
    }
    }
}
class MovieBookAppp extends Thread
{
    static Bookseat b;
    int seats;
    public void run()
    {
        b.bookseats(seats);
    }
    public static void main(String[]args)
    {
        b=new Bookseat();
        MovieBookAppp stds=new MovieBookAppp(); //thread 1
        stds.seats=7;
        stds.start();
        MovieBookAppp empoy=new MovieBookAppp(); //thread 2
        empoy.seats=6;
        empoy.start();
    }
}
