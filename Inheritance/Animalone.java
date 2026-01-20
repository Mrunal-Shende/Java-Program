//Single inheritance

class Animal //superlass
{
    void Dog()
    {
        System.out.println("Dog use to bark");
    }
}
class Animalone extends Animal //subclass
{
    public static void main(String[]args)
    {
        Animal ref = new Animal();
        ref.Dog();
    }
}