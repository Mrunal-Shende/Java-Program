public class MyThread07 implements Runnable
{
    public void run(){
        System.out.println("Now the thread is running...");
}
public static void main(String[]args)
{
    Runnable r1=new MyThread07();  //creating an object of the class MyThread07
    Thread th1=new Thread(r1,"My new thread"); 
    th1.start(); //the start()method moves the thread to the active state
    String str =th1.getName(); 
    System.out.println(str);

}
}