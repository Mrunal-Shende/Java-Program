//Here is an example of method overriding in Java: 

class Vehicle {
    // Method in the superclass
    void move() {
        System.out.println("Vehicle is moving");
    }
}

class Car extends Vehicle {
    // Overriding method in the subclass
    @Override
    void move() {
        System.out.println("Car is driving");
    }
}

class Bicycle extends Vehicle {
    // Overriding method in the subclass
    @Override
    void move() {
        System.out.println("Bicycle is cycling");
    }
}

public class MainOR {
    public static void main(String[] args) {
        Vehicle myVehicle = new Vehicle();  // Create a Vehicle object
        Vehicle myCar = new Car();          // Create a Car object
        Vehicle myBicycle = new Bicycle();  // Create a Bicycle object

        myVehicle.move();   // Output: Vehicle is moving
        myCar.move();       // Output: Car is driving
        myBicycle.move();   // Output: Bicycle is cycling
    }
}