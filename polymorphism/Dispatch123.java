// A Java program to illustrate Dynamic Method 
// Dispatch using hierarchical inheritance 
class Aa 
{ 
    void m1() 
    { 
        System.out.println("Inside A's m1 method"); 
    } 
} 
class Bb extends Aa 
{ void m1()   // overriding m1() 
    { 
        System.out.println("Inside B's m1 method"); 
    } 
} 
class Cc extends Aa 
{ void m1() // overriding m1() 
    { 
        System.out.println("Inside C's m1 method"); 
    } 
} 
class Dispatch123 
{ 
    public static void main(String args[]) 
    { 
        
        Aa a = new Aa(); // object of type A 
        Bb b = new Bb(); 
        Cc c = new Cc(); 
        Aa ref; // obtain a reference of type A 
        ref = a; 
        ref.m1();  // calling A's version of m1()  
        ref = b; 
        ref.m1();  // calling B's version of m1() 
        ref = c; // now ref refers to a C object 
        ref.m1(); // calling C's version of m1() 
    } 
} 