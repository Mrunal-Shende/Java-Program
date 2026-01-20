//Multilevel inheritance

class flower
{
    void rose()   //method
    {
        System.out.println("rose is red");
    }
}
class roses extends flower
{
    void sunflower()
    {
        System.out.println("sunflower is yellow");
    }
}
class sunflowerss extends roses
{
    void jasmine()
    {
        System.out.println("jasmine is white");
    }

public static void main(String[]args)
{
    sunflowerss ref=new sunflowerss();
    ref.rose();
    ref.sunflower();
    ref.jasmine();
}
}