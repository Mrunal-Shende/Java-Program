//Evaluate the impact of thread scheduling on the performance of a Java program


class MyThread extends Thread
 {
 private String name;
 public MyThread(String name) 
 {
 this.name = name;
 }
 public void run() {
 for (int i = 0; i < 5; i++) {
 System.out.println(name + " executing iteration: " + i);
        // Simulate some computation
 for (int j = 0; j < 1000000; j++)
  {
 Math.sin(j);
}
}
}
}
public class ThreadSchedulingDemo 
{
    public static void main(String[] args)
     {
        MyThread thread1 = new MyThread("Thread 1");
        MyThread thread2 = new MyThread("Thread 2");
    
        // Start both threads
        thread1.start();
        thread2.start();
        }
       }