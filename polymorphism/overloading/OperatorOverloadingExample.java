public class OperatorOverloadingExample {
    public static void main(String[] args) {
        // Operator '+' used for addition
        int a = 10;
        int b = 20;
        int sum = a + b;
        System.out.println("Sum of a and b is: " + sum);

        // Operator '+' used for String concatenation
        String firstName = "Java";
        String lastName = "Programming";
        String fullName = firstName + " " + lastName;
        System.out.println("Full Name: " + fullName);
    }
}