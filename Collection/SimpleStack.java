//Create a program to implement a simple stack using the Stack class in Java Collections

import java.util.Stack;
public class SimpleStack
 {
 public static void main(String[] args) 
 {
        // Create a stack
 Stack<Integer> stack = new Stack<>();
        // Push elements onto the stack
 stack.push(10);
 stack.push(20);
 stack.push(30);
 stack.push(40);
        //Display the stack
 System.out.println("Stack: " + stack);
        //Pop elements from the stack
 int poppedElement = stack.pop();
 System.out.println("Popped element: " + poppedElement);
        // Display the stack after popping
 System.out.println("Stack after popping: " + stack);
        // Peek at the top element without removing it
 int topElement = stack.peek();
 System.out.println("Top element: " + topElement);
        //Display the stack after peeking
 System.out.println("Stack after peeking: " + stack);
        //Check if the stack is empty
 boolean isEmpty = stack.isEmpty();
 System.out.println("Is stack empty? " + isEmpty);
        //Get the size of the stack
 int size = stack.size();
 System.out.println("Size of the stack: " + size);
 }
}