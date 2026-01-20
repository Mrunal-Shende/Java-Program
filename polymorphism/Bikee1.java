//Java Program to demonstrate why we need method overriding  
//Here, we are calling the method of parent class with child  
//class object.  
//Creating a parent class  
class Vehiclle{  
  void run(){System.out.println("Vehicle is running");}  
}  
//Creating a child class  
class Bikee1 extends Vehiclle{  
  public static void main(String args[]){  
  //creating an instance of child class  
  Bikee1 obj = new Bikee1();  
  //calling the method with child class instance  
  obj.run();  
  }  
}  