//overRIding

class Animallss {
  public void animalSound() {
    System.out.println("The animal makes a sound");
  }
}

class Pigss extends Animallss {
  public void animalSound() {
    System.out.println("The pig says: wee wee");
  }
}

class Doggss extends Animallss {
  public void animalSound() {
    System.out.println("The dog says: bow wow");
  }
}

class Poly123 {
  public static void main(String[] args) {
    Animallss myAnimal = new Animallss();  // Create a Animal object
    Animallss myPig = new Pigss();  // Create a Pig object
    Animallss myDog = new Doggss();  // Create a Dog object
    myAnimal.animalSound();
    myPig.animalSound();
    myDog.animalSound();
  }
}