import java.util.ArrayList;
public class ArrayListExample
 {
 public static void main(String[] args) 
 {
        // Creating an ArrayList to store integers
 ArrayList<Integer> numbers = new ArrayList<>();
        // Adding elements to the ArrayList
 numbers.add(10);
 numbers.add(20);
 numbers.add(30);
 numbers.add(40);
        // Displaying the elements of the ArrayList
 System.out.println("Elements in the ArrayList:");
 for (int num : numbers) 
 {
 System.out.println(num);
 }
        // Retrieving elements from the ArrayList
 int firstElement = numbers.get(0);
 int thirdElement = numbers.get(2);

 System.out.println("\nFirst element: " + firstElement);
 System.out.println("Third element: " + thirdElement);
 }
}