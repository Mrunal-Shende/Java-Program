import java.util.LinkedList;
import java.util.Queue;

public class Queue1
 {
    public static void main(String[]args)
    {
        Queue<String> queue =new LinkedList<String>();
        //add elements to the queue
        queue.add("apple");
        queue.add("Banana");
        queue.add("cherry");
        System.out.println("Queue:"+queue); 

        //remove the element at the front of the queue
        System.out.println(queue.remove());

        //String front=queue.remove
        queue.add("date");

        //peek at the element at the front of the queue
        String peeked =queue.peek();
        System.out.println("peeked element:" + peeked);

        //print the updated queue
        System.out.println("queue after peek:" + queue);

        System.out.println(queue.)
    }
 }