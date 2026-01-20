//example of java syncronized method
class Table
{
    synchronized void printTable(int n)
    {
        for(int i=1;i<=5;i++)
        {
            System.out.println(n*i);
            try
            {
                Thread.sleep(400);
            }
            catch(Exception e)
            {
                System.out.println(e);
            }
        }
    }
}
class Threaddd extends Thread
{
    Table t;
    Threaddd(Table t)
    {
        this.t=t;
    }
    public void run()
    {
        t.printTable(1000);
    }
}
public class TestSyncronization2
{
    public static void main(String[]args)
    {
        Table obj = new Table();
        Threaddd t1=new Threaddd(obj);
        Threaddd t2=new Threaddd(obj);
        t1.start();
        t2.start();
    }
}